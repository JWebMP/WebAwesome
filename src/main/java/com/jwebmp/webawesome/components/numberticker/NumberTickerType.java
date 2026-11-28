package com.jwebmp.webawesome.components.numberticker;

public enum NumberTickerType
{
    Currency("currency"),
    Decimal("decimal"),
    Percent("percent");

    private final String token;

    NumberTickerType(String token)
    {
        this.token = token;
    }

    @Override
    public String toString()
    {
        return token;
    }
}
