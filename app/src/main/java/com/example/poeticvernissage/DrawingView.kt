package com.example.poeticvernissage

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class DrawingView(context: Context, attrs: AttributeSet?) : View(context, attrs) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#4CAF50")
        strokeWidth = 8f
        style = Paint.Style.STROKE
    }
    private val lines = mutableListOf<Pair<Pair<Float, Float>, Pair<Float, Float>>>()

    fun setLines(newLines: List<Pair<Pair<Float, Float>, Pair<Float, Float>>>) {
        lines.clear()
        lines.addAll(newLines)
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        for ((start, end) in lines) {
            canvas.drawLine(start.first, start.second, end.first, end.second, paint)
        }
    }
}