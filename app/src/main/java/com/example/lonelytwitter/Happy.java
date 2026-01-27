package com.example.lonelytwitter;

import java.util.Date;

public class Happy extends CurrentMood{
    public Happy() {
        super();
    }
    public Happy(Date date) {
        super(date);
    }
    @Override
    public String getMoodName() {
        return "Happy";
    }
}
