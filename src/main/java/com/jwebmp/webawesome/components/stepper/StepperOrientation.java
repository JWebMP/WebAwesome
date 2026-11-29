package com.jwebmp.webawesome.components.stepper;

public enum StepperOrientation {
    Horizontal,
    Vertical,
    Auto;

    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
