package com.jwebmp.webawesome.components.lightbox;

public enum LightboxItemType
{
    Image("image"),
    Video("video");

    private final String token;

    LightboxItemType(String token)
    {
        this.token = token;
    }

    @Override
    public String toString()
    {
        return token;
    }
}
