package com.example.poeticvernissage

object QuestionRepository {

    // Тест 1: «Установи соответствие между картиной и стихотворением»
    fun getMatchLevels(): List<QuestionMatch> {
        return listOf(
            // Раунд 1
            QuestionMatch(
                title = "Раунд 1",
                pairs = listOf(
                    MatchPair("Шарль Бодлер «На картину «Тассо в темнице» Эжена Делакруа»", R.drawable.tasso, 1),
                    MatchPair("Леонид Хаустов «Джоконда»", R.drawable.jokonda, 2),
                    MatchPair("Николай Рубцов «Над вечным покоем»", R.drawable.nad_vechnym, 3)
                )
            ),
            // Раунд 2
            QuestionMatch(
                title = "Раунд 2",
                pairs = listOf(
                    MatchPair("Александр Прокофьев «Алёнушка»", R.drawable.alena, 1),
                    MatchPair("Афанасий Фет «Мадонна»", R.drawable.madona, 2),
                    MatchPair("Алексей Сидоров «Ван Гог»", R.drawable.vangog, 3)
                )
            ),
            // Раунд 3
            QuestionMatch(
                title = "Раунд 3",
                pairs = listOf(
                    MatchPair("Валерий Брюсов «М. А. Врубелю»", R.drawable.vrubel, 1),
                    MatchPair("Евгений Винокуров «Мир разложил на части Пикассо»", R.drawable.picasso, 2),
                    MatchPair("Данте Габриэль Россетти «Весна» Боттичелли", R.drawable.vesna, 3)
                )
            ),
            // Раунд 4
            QuestionMatch(
                title = "Раунд 4",
                pairs = listOf(
                    MatchPair("Александр Городницкий «Камиль Коро»", R.drawable.kamil, 1),
                    MatchPair("Август Вильгельм Шлегель «Благовещенье»", R.drawable.blago, 2),
                    MatchPair("Николай Гумилёв «Портрет мужчины»", R.drawable.portret, 3)
                )
            ),
            // Раунд 5
            QuestionMatch(
                title = "Раунд 5",
                pairs = listOf(
                    MatchPair("Галина Гампер у картины Брейгеля «Ландшафт с тонущим Икаром»", R.drawable.landshavt, 1),
                    MatchPair("Осип Мандельштам «Улыбнись, ягненок гневный с Рафаэлева холста»", R.drawable.smile, 2),
                    MatchPair("Андрей Карп «Всадница»", R.drawable.horser, 3)
                )
            ),
            // Раунд 6
            QuestionMatch(
                title = "Раунд 6",
                pairs = listOf(
                    MatchPair("Артюр Рембо «Офелия»", R.drawable.ofelia, 1),
                    MatchPair("Ян Якоб Слауэрхоф «Корабль дураков»", R.drawable.ship, 2),
                    MatchPair("Афанасий Фет «Диана, Эндимион и Сатир»", R.drawable.diana, 3)
                )
            ),
            // Раунд 7
            QuestionMatch(
                title = "Раунд 7",
                pairs = listOf(
                    MatchPair("Шарль Бодлер «Путешествие на остров Цитеру»", R.drawable.adventure, 1),
                    MatchPair("Шарль Бодлер на картину Эдуарда Мане «Лола из Валенсии»", R.drawable.lola, 2),
                    MatchPair("Теофиль Готье «Прометей»", R.drawable.promitey, 3)
                )
            ),
            // Раунд 8
            QuestionMatch(
                title = "Раунд 8",
                pairs = listOf(
                    MatchPair("Иван Шишкин и Константин Савицкий «Утро в сосновом лесу» ", R.drawable.utro, 1),
                    MatchPair("Давид Самойлов «Грачи прилетели»", R.drawable.grachi, 2),
                    MatchPair("Теодор Кёрнер «Перед «Мадонной» Рафаэля»", R.drawable.front_madona, 3)
                )
            ),
            // Раунд 9
            QuestionMatch(
                title = "Раунд 9",
                pairs = listOf(
                    MatchPair("Аполлон Майков «Айвазовскому»", R.drawable.vazovskiy, 1),
                    MatchPair("Август Шлегель «Три волхва»", R.drawable.tri_volhva, 2),
                    MatchPair("Поль Валери «Рождение Венеры»", R.drawable.birth_venera, 3)
                )
            ),
            // Раунд 10
            QuestionMatch(
                title = "Раунд 10",
                pairs = listOf(
                    MatchPair("Яков Полонский «На портрет М.Лопухиной»", R.drawable.portret_lapuhinoi, 1),
                    MatchPair("Август Шлегель «MATER DOLOROSA»", R.drawable.matter_dolorosa, 2),
                    MatchPair("Самуил Маршак «Художнику Юрию Васнецову»", R.drawable.on_60_y_o, 3)
                )
            )
        )
    }
    // Тест 2: «Угадай художника по картине»
    fun getArtistQuestions(): List<Question> {
        return listOf(
            Question(
                text = "Картина «Последний день Помпеи»",
                options = listOf("Карл Брюллов", "Питер Брейгель", "Михаил Врубель", "Игорь Грабарь"),
                correctAnswer = "Карл Брюллов",
                imageResId = R.drawable.posledniy_den_pompei
            ),
            Question(
                text = "Картина «Шествие на Голгофу»",
                options = listOf("Фра Беато Анджелико", "Эрколе де Роберти", "Рембрандт", "Марк Шагал"),
                correctAnswer = "Эрколе де Роберти",
                imageResId = R.drawable.shestvie_na_golhofu
            ),
            Question(
                text = "Картина «Две лошади возле ворот на лугу»",
                options = listOf("Герхард Кюгельген", "Тинторетто", "Хосе де Рибейра", "Паулюс Поттер"),
                correctAnswer = "Паулюс Поттер",
                imageResId = R.drawable.dve_loshadi
            ),
            Question(
                text = "Картина «Прометей»",
                options = listOf("Иероним Босх", "Джорджоне", "Хосе де Рибейра", "Альберт Кёйп"),
                correctAnswer = "Хосе де Рибейра",
                imageResId = R.drawable.prometey
            ),
            Question(
                text = "Картина «Портрет Т. С. Любатович»",
                options = listOf("Константин Коровин", "Илья Репин", "Владимир Боровиковский", "Фёдор Рокотов"),
                correctAnswer = "Константин Коровин",
                imageResId = R.drawable.portret_lyubatovich
            ),
            Question(
                text = "Картина «Портрет живописцу»",
                options = listOf("Хосе де Рибейра", "Жан-Батист Камиль Коро", "Рафаэль", "Эль Греко"),
                correctAnswer = "Эль Греко",
                imageResId = R.drawable.portret_zhivopistsu
            ),
            Question(
                text = "Картина «Коронование Марии»",
                options = listOf("Фра Беато Анджелико", "Рафаэль", "Леонардо да Винчи", "Альбрехт Дюрер"),
                correctAnswer = "Фра Беато Анджелико",
                imageResId = R.drawable.koronovanie_marii
            ),
            Question(
                text = "Картина «Любовь на итальянской сцене»",
                options = listOf("Джорджоне", "Антуан Ватто", "Сандро Боттичелли", "Фра Анджелико"),
                correctAnswer = "Антуан Ватто",
                imageResId = R.drawable.lyubov_na_italyanskoy_scene
            ),
            Question(
                text = "Картина «Натюрморт с яблоками»",
                options = listOf("Поль Сезанн", "Винсент Ван Гог", "Антонис ван Дейк", "Поль Сезанн"),
                correctAnswer = "Поль Сезанн",
                imageResId = R.drawable.natyurmort_s_yablokami
            ),
            Question(
                text = "Картина «Мокрый луг»",
                options = listOf("Илья Репин", "Иван Айвазовский", "Фёдор Васильев", "Исаак Левитан"),
                correctAnswer = "Фёдор Васильев",
                imageResId = R.drawable.mokryy_lug
            )
        )
    }

    // Тест 3: «Определи, кому из поэтов принадлежат строки»
    fun getPoetQuestions(): List<Question> {
        return listOf(
            Question(
                text = "Живописцы, окуните ваши кисти\nв суету дворов арбатских и в зарю,\nчтобы были ваши кисти словно листья.\nСловно листья,\nсловно листья к ноябрю.\nОкуните ваши кисти в голубое,\nпо традиции забытой городской,\nнарисуйте и прилежно и с любовью,\nкак с любовью мы проходим по Тверской.",
                options = listOf(
                    "К. Д. Бальмонт",
                    "Б. Ш. Окуджава",
                    "Р. И. Рождественский",
                    "А. Н. Толстой"
                ),
                correctAnswer = "Б. Ш. Окуджава"
            ),
            Question(
                text = "Я твердо, я так сладко знаю,\nС искусством иноков знаком,\nЧто лик жены подобен раю,\nОбетованному Творцом.\n\nНос – это древа ствол высокий,\nДве тонкие дуги бровей\nНад ним раскинулись, широки,\nИзгибом пальмовых ветвей.",
                options = listOf(
                    "Н. С. Гумилев",
                    "Ш. Бодлер",
                    "М. Пруст",
                    "В. Гюго"
                ),
                correctAnswer = "Н. С. Гумилев"
            ),
            Question(
                text = "О молодость, чье имя — Тициан,\nв чьей музыке и ритм и жар движений,\nчьей красотой им строй высокий дан,\nв чьей грации так много выражений.\nПора веселья, алый, золотой,\nвкус диспропорции в гармонии простой.",
                options = listOf(
                    "В. С. Шефнер",
                    "Д. Уолкотт",
                    "С. С. Орлов",
                    "Р. Альберти"
                ),
                correctAnswer = "Р. Альберти"
            ),
            Question(
                text = "Сумерки. Медленно в воду вошла\nДевочка цвета луны.\nТихо. Не мучат уснувшей волны\nМерные всплески весла.",
                options = listOf(
                    "М. И. Цветаева",
                    "А. А. Фет",
                    "М. Ю. Лермонтов",
                    "Н. А. Заболоцкий"
                ),
                correctAnswer = "М. И. Цветаева"
            ),
            Question(
                text = "Восстав, в океане неистовость вод\nТяжелыми всплесками бьет до высот,\nПод яростный рев строит призраки гор,\nИ буря безбрежный, безгранный простор\nОдевает, как в дым,\nДуновеньем своим.",
                options = listOf(
                    "А. М. Городницкий",
                    "П. Валери",
                    "О. Т. Туманян",
                    "Т. Кёрнер"
                ),
                correctAnswer = "О. Т. Туманян"
            ),
            Question(
                text = "Улыбнись, ягненок гневный с Рафаэлева холста, –\nНа холсте уста вселенной, но она уже не та:\n\nВ легком воздухе свирели раствори жемчужин боль,\nВ синий, синий цвет синели океана въелась соль.",
                options = listOf(
                    "А. С. Пушкин",
                    "О. Э. Мандельштам",
                    "Н. М. Рубцов",
                    "Э. Б. Межелайтис"
                ),
                correctAnswer = "О. Э. Мандельштам"
            ),
            Question(
                text = "Сирый цветок из породы\nрепейников,\nно его синий не знает соперников.\nМарка Шагала,\nЗагадка Шагала –\nрупь у Савеловского вокзала!",
                options = listOf(
                    "Н. Н. Матвеева",
                    "М. С. Луцкий",
                    "А. С. Пушкин",
                    "А. А. Вознесенский"
                ),
                correctAnswer = "А. А. Вознесенский"
            ),
            Question(
                text = "Мы все той ночью крепко спали,\nИ кто не ел, и тот, кто сыт.\nПроснулись — а его распяли.\nГлядим — а он уже висит...\n\nИ словно бы на карусели\nВдруг завертелось все вдали:\nИ мимо окон фарисеи,\nжестикулируя, прошли.",
                options = listOf(
                    "М. А. Волошин",
                    "Е. М. Винокуров",
                    "Г. В. Иванов",
                    "П. С. Майков"
                ),
                correctAnswer = "Е. М. Винокуров"
            ),
            Question(
                text = "От всех юнцов со всех концов\nРодной земли Советской\nТебе привет наш, Васнецов,\nХудожник сказки детской.\n\nТы отыскал заветный путь\nК волшебной русской сказке,\nЧтоб снова душу ей вернуть,\nЕе живые краски.",
                options = listOf(
                    "А. А. Блок",
                    "И. П. Павлов",
                    "С. Я. Маршак",
                    "Г. С. Гампер"
                ),
                correctAnswer = "С. Я. Маршак"
            ),
            Question(
                text = "Счастливец! ты его узрела с высоты,\nИ небо для него должна покинуть ты.\nДевическую грудь невольный жар объемлет.\nДиана, берегись! старик Сатир не дремлет.\nЯ слышу стук копыт. Рога прикрыв венцом,\nВот он, любовник нимф, с пылающим лицом,\nОбезображенным порывом страсти зверской,\nУж стана нежного рукой коснулся дерзкой.",
                options = listOf(
                    "А. А. Фет",
                    "С. В. Шервинский",
                    "А. В. Шлегель",
                    "Д. В. Хаустов"
                ),
                correctAnswer = "А. А. Фет"
            )
        )
    }

}