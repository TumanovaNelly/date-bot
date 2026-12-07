require: dateTime/dateTime.sc
    module = sys.zb-common

theme: /

    # 1. Обработка запроса текущей даты
    state: Date
        intent!: /Date
        script:
            // Получение текущего времени в UTC и форматирование в dd.mm.yyyy
            $temp.currentDate = currentDate().utc().format("DD.MM.YYYY");
        a: {{$temp.currentDate}}

    # 2. Обработка запроса дня недели
    state: Week Day
        intent!: /Week Day
        script:
            // Получение текущего дня недели в UTC, локаль en, первая буква заглавная
            $temp.dayOfWeek = currentDate().utc().locale("en").format("dddd");
        a: {{$temp.dayOfWeek}}

    # 3. Обработка исключений (если интент не распознан)
    state: NoMatch || noContext = true
        event!: noMatch
        a: Извините, я не понял ваш запрос. Пожалуйста, спросите о дате или дне недели.