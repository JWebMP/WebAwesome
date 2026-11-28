package com.jwebmp.webawesome.components.counter;

public enum CounterFormat
{
    Long("long"),
    Short("short"),
    Narrow("narrow");

    private final String token;

    CounterFormat(String token)
    {
        this.token = token;
    }

    @Override
    public String toString()
    {
        return token;
    }
}
