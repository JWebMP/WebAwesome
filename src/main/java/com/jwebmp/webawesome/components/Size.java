package com.jwebmp.webawesome.components;

/**
 * Defines the possible sizes for components.
 */
public enum Size
{
    /**
     * Small size
     */
    Small,

    /**
     * Medium size
     */
    Medium,

    /**
     * Large size
     */
    Large,

    /**
     * Inherit size from parent
     */
    Inherit,

    Xs,
    S,
    M,
    L,
    Xl;

    @Override
    public String toString()
    {
        return name().toLowerCase(java.util.Locale.ROOT);
    }
}
