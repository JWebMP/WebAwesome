package com.jwebmp.webawesome.components.numberticker;

public enum CurrencyDisplay
{
    Symbol("symbol"),
    NarrowSymbol("narrowSymbol"),
    Code("code"),
    Name("name");

    private final String token;

    CurrencyDisplay(String token)
    {
        this.token = token;
    }

    @Override
    public String toString()
    {
        return token;
    }
}
