package com.example.poeticvernissage

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MatchSilentTestActivity : AppCompatActivity() {

    private lateinit var rvLeft: RecyclerView
    private lateinit var rvRight: RecyclerView
    private lateinit var btnNext: Button
    private lateinit var tvQuestionTitle: TextView
    private lateinit var drawingView: DrawingView

    private var currentLevel = 0
    private lateinit var levels: List<QuestionMatch>
    private val results = mutableListOf<Boolean>()

    private lateinit var currentPairs: List<MatchPair>
    private lateinit var leftItems: List<String>
    private lateinit var leftIds: List<Int>
    private lateinit var rightImageRes: List<Int>
    private lateinit var rightIds: List<Int>

    private val matchedLeftIds = mutableSetOf<Int>()
    private val matchedRightIds = mutableSetOf<Int>()
    private val userMatches = mutableMapOf<Int, Int>()

    private var selectedLeftId: Int? = null
    private var selectedRightId: Int? = null

    private lateinit var leftAdapter: MatchSilentAdapter
    private lateinit var rightAdapter: MatchSilentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_match_silent_test)

        rvLeft = findViewById(R.id.rvLeftItems)
        rvRight = findViewById(R.id.rvRightItems)
        btnNext = findViewById(R.id.btnNext)
        tvQuestionTitle = findViewById(R.id.tvQuestionTitle)
        drawingView = findViewById(R.id.drawingView)

        levels = QuestionRepository.getMatchLevels()
        if (levels.isEmpty()) {
            finish()
            return
        }

        loadLevel(0)  // ← здесь вызывается loadLevel

        rvLeft.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                updateLines()
            }
        })
        rvRight.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                updateLines()
            }
        })

        btnNext.setOnClickListener { onNextClicked() }
    }

    // ---------- Функция loadLevel (здесь происходит перемешивание) ----------
    private fun loadLevel(level: Int) {
        matchedLeftIds.clear()
        matchedRightIds.clear()
        userMatches.clear()
        selectedLeftId = null
        selectedRightId = null
        btnNext.isEnabled = false

        val q = levels[level]
        tvQuestionTitle.text = "${q.title} (${level + 1}/${levels.size})"
        currentPairs = q.pairs

        leftItems = currentPairs.map { it.leftText }
        leftIds = currentPairs.map { it.pairId }

        // === ПЕРЕМЕШИВАНИЕ КАРТИНОК ===
        val shuffled = currentPairs.map { it.rightImageRes to it.pairId }.shuffled()
        rightImageRes = shuffled.map { it.first }
        rightIds = shuffled.map { it.second }

        leftAdapter = MatchSilentAdapter(
            items = leftItems,
            itemIds = leftIds,
            matchedIds = matchedLeftIds,
            onItemClick = { leftId -> handleLeftClick(leftId) }
        )
        rightAdapter = MatchSilentAdapter(
            items = List(rightImageRes.size) { "" },
            itemIds = rightIds,
            matchedIds = matchedRightIds,
            onItemClick = { rightId -> handleRightClick(rightId) },
            imageResIds = rightImageRes
        )

        rvLeft.layoutManager = LinearLayoutManager(this)
        rvLeft.adapter = leftAdapter
        rvRight.layoutManager = LinearLayoutManager(this)
        rvRight.adapter = rightAdapter

        rvLeft.post { updateLines() }
    }

    // ------ Обработка кликов (разрыв пар) ------
    private fun handleLeftClick(leftId: Int) {
        if (userMatches.containsKey(leftId)) {
            val oldRightId = userMatches.remove(leftId)!!
            matchedLeftIds.remove(leftId)
            matchedRightIds.remove(oldRightId)
            clearSelections()
            refresh()
            checkAllMatched()
            updateLines()
            return
        }
        if (selectedLeftId == leftId) {
            clearSelections()
            refresh()
            return
        }
        if (selectedRightId != null) {
            val rightId = selectedRightId!!
            if (!matchedLeftIds.contains(leftId) && !matchedRightIds.contains(rightId)) {
                userMatches[leftId] = rightId
                matchedLeftIds.add(leftId)
                matchedRightIds.add(rightId)
                clearSelections()
                refresh()
                checkAllMatched()
                updateLines()
            }
            return
        }
        selectedLeftId = leftId
        leftAdapter.setSelectedId(leftId)
        rightAdapter.setSelectedId(null)
    }

    private fun handleRightClick(rightId: Int) {
        val oldLeftId = userMatches.entries.find { it.value == rightId }?.key
        if (oldLeftId != null) {
            userMatches.remove(oldLeftId)
            matchedLeftIds.remove(oldLeftId)
            matchedRightIds.remove(rightId)
            clearSelections()
            refresh()
            checkAllMatched()
            updateLines()
            return
        }
        if (selectedRightId == rightId) {
            clearSelections()
            refresh()
            return
        }
        if (selectedLeftId != null) {
            val leftId = selectedLeftId!!
            if (!matchedLeftIds.contains(leftId) && !matchedRightIds.contains(rightId)) {
                userMatches[leftId] = rightId
                matchedLeftIds.add(leftId)
                matchedRightIds.add(rightId)
                clearSelections()
                refresh()
                checkAllMatched()
                updateLines()
            }
            return
        }
        selectedRightId = rightId
        rightAdapter.setSelectedId(rightId)
        leftAdapter.setSelectedId(null)
    }

    private fun clearSelections() {
        selectedLeftId = null
        selectedRightId = null
        leftAdapter.setSelectedId(null)
        rightAdapter.setSelectedId(null)
    }

    private fun refresh() {
        leftAdapter.notifyDataSetChanged()
        rightAdapter.notifyDataSetChanged()
    }

    private fun checkAllMatched() {
        btnNext.isEnabled = userMatches.size == currentPairs.size
    }

    // ------ ЛИНИИ (от края к краю) ------
    private fun updateLines() {
        val lines = mutableListOf<Pair<Pair<Float, Float>, Pair<Float, Float>>>()
        for ((leftId, rightId) in userMatches) {
            val leftView = findViewByLeftId(leftId)
            val rightView = findViewByRightId(rightId)
            if (leftView != null && rightView != null) {
                val leftPoint = getRightEdgeCenter(leftView)
                val rightPoint = getLeftEdgeCenter(rightView)
                val relativeLeft = getRelativePoint(drawingView, leftPoint)
                val relativeRight = getRelativePoint(drawingView, rightPoint)
                lines.add(Pair(relativeLeft, relativeRight))
            }
        }
        drawingView.setLines(lines)
    }

    private fun getRightEdgeCenter(view: View): Pair<Float, Float> {
        val loc = IntArray(2)
        view.getLocationOnScreen(loc)
        return Pair((loc[0] + view.width).toFloat(), loc[1] + view.height / 2f)
    }

    private fun getLeftEdgeCenter(view: View): Pair<Float, Float> {
        val loc = IntArray(2)
        view.getLocationOnScreen(loc)
        return Pair(loc[0].toFloat(), loc[1] + view.height / 2f)
    }

    private fun getRelativePoint(parent: View, point: Pair<Float, Float>): Pair<Float, Float> {
        val parentLoc = IntArray(2)
        parent.getLocationOnScreen(parentLoc)
        return Pair(point.first - parentLoc[0], point.second - parentLoc[1])
    }

    private fun findViewByLeftId(id: Int): View? {
        val pos = leftIds.indexOf(id)
        return if (pos != -1) rvLeft.layoutManager?.findViewByPosition(pos) else null
    }

    private fun findViewByRightId(id: Int): View? {
        val pos = rightIds.indexOf(id)
        return if (pos != -1) rvRight.layoutManager?.findViewByPosition(pos) else null
    }

    // ------ Переход к следующему раунду / завершение ------
    private fun onNextClicked() {
        val allCorrect = currentPairs.all { pair ->
            userMatches[pair.pairId] == pair.pairId
        }
        results.add(allCorrect)

        if (currentLevel + 1 < levels.size) {
            currentLevel++
            loadLevel(currentLevel)
        } else {
            finishTest()
        }
    }

    private fun finishTest() {
        val correct = results.count { it }
        AlertDialog.Builder(this)
            .setTitle("Результат")
            .setMessage("Правильно пройдено $correct из ${levels.size} раундов")
            .setPositiveButton("Завершить") { _, _ -> finish() }
            .setCancelable(false)
            .show()
    }
}