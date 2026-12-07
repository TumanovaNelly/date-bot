require: dateTime/dateTime.sc
    module = sys.zb-common

theme: /

    state: Date
        intent!: /дата
        script:
            $temp.currentDate = currentDate().utc().format("DD.MM.YYYY");
        a: {{$temp.currentDate}}

    state: Week Day
        intent!: /день недели
        script:
            $temp.dayOfWeek = currentDate().utc().locale("en").format("dddd");
        a: {{$temp.dayOfWeek}}

    state: NoMatch || noContext = true
        event!: noMatch
        a: Извините, я не понял ваш запрос. Пожалуйста, спросите о дате или дне недели.