package com.jwebmp.webawesome.components.animatedimage;

import com.jwebmp.core.base.html.DivSimple;

/**
 * Optional play icon to use instead of the default. Works best with {@code <wa-icon>}.
 */
public class WaAnimatedImagePlayIconSlot<J extends WaAnimatedImagePlayIconSlot<J>> extends DivSimple<J> {
    public WaAnimatedImagePlayIconSlot() {
        addAttribute("slot", "play-icon");
    }
}
