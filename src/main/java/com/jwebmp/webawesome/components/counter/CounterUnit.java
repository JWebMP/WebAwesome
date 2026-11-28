package com.jwebmp.webawesome.components.counter;

public enum CounterUnit
{
    Years("years"),
    Months("months"),
    Days("days"),
    Hours("hours"),
    Minutes("minutes"),
    Seconds("seconds");

    private final String token;

    CounterUnit(String token)
    {
        this.token = token;
    }

    @Override
    public String toString()
    {
        return token;
    }
}
