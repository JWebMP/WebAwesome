package com.jwebmp.webawesome.components.step;

public enum StepAttention {
    None,
    Pulse,
    Bounce;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
