package com.codurance.dip;

import java.time.MonthDay;

interface ClockService {
    MonthDay monthDay();
}

public class Clock implements ClockService {
    @Override
    public MonthDay monthDay() {
        return MonthDay.now();
    }
}