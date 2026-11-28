package com.jwebmp.webawesome.components.counter;

public enum CounterDirection
{
    Down("down"),
    Up("up");

    private final String token;

    CounterDirection(String token)
    {
        this.token = token;
    }

    @Override
    public String toString()
    {
        return token;
    }
}
