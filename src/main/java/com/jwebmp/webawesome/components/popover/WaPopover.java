package com.jwebmp.webawesome.components.popover;


import com.jwebmp.webawesome.components.BorderTokenCapable;
import com.jwebmp.webawesome.components.ColourCapable;
import com.jwebmp.webawesome.components.ShadowTokenCapable;
import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.TransitionTokenCapable;
import com.jwebmp.webawesome.components.TypographyTokenCapable;
import com.jwebmp.webawesome.components.Variant;
import com.jwebmp.webawesome.tokens.WaBorderToken;
import com.google.common.base.Strings;
import com.jwebmp.core.base.ComponentHierarchyBase;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.webawesome.components.WaTemplate;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import lombok.Getter;
import java.io.Serial;

/**
 * Popovers display contextual content and interactive elements in a floating panel.
 * <p>
 * Popovers display interactive content when their anchor element is clicked. Unlike tooltips, popovers can contain links, buttons, and form controls.
 * They appear without an overlay and will close when you click outside or press Escape. Only one popover can be open at a time.
 *
 * <p>Make sure the anchor element exists in the DOM before the popover connects. If it doesn't exist, the popover won't attach and you'll see a console warning.</p>
 *
 * <p>Popovers show when you click their anchor element. You can also control them programmatically by setting the open property to true or false.</p>
 *
 * <p>Use data-popover="close" on any button inside a popover to close it automatically.</p>
 *
 * <p>Use the autofocus global attribute to move focus to a specific form control when the popover opens.</p>
 *
 * <h3>CSS Custom Properties</h3>
 * <ul>
 *   <li>--arrow-size: The size of the tiny arrow that points to the popover (set to zero to remove). Default: 0.375rem</li>
 *   <li>--max-width: The maximum width of the popover's body content. Default: 25rem</li>
 *   <li>--show-duration: The speed of the show animation. Default: var(--wa-transition-fast)</li>
 *   <li>--hide-duration: The speed of the hide animation. Default: var(--wa-transition-fast)</li>
 * </ul>
 */
@Getter
@NgImportReference(value = "WaPopoverDirective", reference = "angular-awesome")
@NgImportModule("WaPopoverDirective")


public class WaPopover<J extends WaPopover<J>> extends DivSimple<J> implements INgComponent<J>, BorderTokenCapable<J>, ShadowTokenCapable<J>, SpaceTokenCapable<J>, TransitionTokenCapable<J>, ColourCapable<J>, TypographyTokenCapable<J>
{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * The ID of the popover's anchor element. This must be an interactive/focusable element such as a button.
     */
    private String forElement;

    /**
     * Shows or hides the popover. Default is false.
     */
    private Boolean open;

    /**
     * The preferred placement of the popover. Note that the actual placement may vary as needed to keep the popover inside of the viewport.
     * Default is 'top'.
     */
    private WaPopoverPlacements placement;

    /**
     * The distance in pixels from which to offset the popover away from its target. Default is 8.
     */
    private Integer distance;

    /**
     * The distance in pixels from which to offset the popover along its target. Default is 0.
     */
    private Integer skidding;

    /**
     * Removes the arrow from the popover. Default is false.
     */
    private Boolean withoutArrow;

    /**
     * Default constructor
     */
    public WaPopover()
    {
        setTag("wa-popover");
    }

    /**
     * Constructor with anchor element
     *
     * @param anchor The element to anchor the popover to
     */
    public WaPopover(IComponentHierarchyBase<?, ?> anchor)
    {
        this();
        setForElement((ComponentHierarchyBase) anchor);
    }

    /**
     * Sets the ID of the popover's anchor element.
     *
     * @param forElement The anchor element ID
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J setForElement(String forElement)
    {
        this.forElement = forElement;
        return WaTemplate.attribute(this, "for", Strings.emptyToNull(forElement));
    }

    /**
     * Sets the anchor element for this popover
     *
     * @param anchor The element to anchor the popover to
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J setForElement(ComponentHierarchyBase anchor)
    {
        if (anchor != null)
        {
            setForElement(anchor.asBase().getID());
            anchor.setRenderIDAttribute(true);
            setRenderIDAttribute(true);
        }
        else
        {
            setForElement((String) null);
        }
        return (J) this;
    }

    /**
     * Shows or hides the popover.
     *
     * @param open True to show, false to hide
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J setOpen(Boolean open)
    {
        this.open = open;
        return Boolean.TRUE.equals(open) ? addAttribute("open", "") : removeAttribute("open");
    }

    /**
     * Sets the preferred placement of the popover.
     *
     * @param placement The placement value
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J setPlacement(WaPopoverPlacements placement)
    {
        this.placement = placement;
        return (J) this;
    }

    /**
     * Sets the distance in pixels from which to offset the popover away from its target.
     *
     * @param distance The distance value
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J setDistance(Integer distance)
    {
        this.distance = distance;
        return (J) this;
    }

    /**
     * Sets the distance in pixels from which to offset the popover along its target.
     *
     * @param skidding The skidding value
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J setSkidding(Integer skidding)
    {
        this.skidding = skidding;
        return (J) this;
    }

    /**
     * Removes the arrow from the popover
     *
     * @param withoutArrow True to remove the arrow, false to show it
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J setWithoutArrow(Boolean withoutArrow)
    {
        this.withoutArrow = withoutArrow;
        return (J) this;
    }

    @Override
    protected void init()
    {
        if (!isInitialized())
        {
            if (placement != null)
            {
                addAttribute("placement", placement.toString());
            }

            if (distance != null)
            {
                addAttribute("distance", distance + "");
            }

            if (skidding != null)
            {
                addAttribute("skidding", skidding + "");
            }

            if (withoutArrow != null && withoutArrow)
            {
                addAttribute("without-arrow", "");
            }
        }
        super.init();
    }


    /**
     * Shows the popover
     *
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J show()
    {
        return setOpen(true);
    }

    /**
     * Hides the popover
     *
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J hide()
    {
        return setOpen(false);
    }

    /**
     * Adds a handler for the wa-show event
     *
     * @param handlerScript The JavaScript to execute when the event occurs
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J onShow(String handlerScript)
    {
        addAttribute("(wa-show)", handlerScript);
        return (J) this;
    }

    /**
     * Adds a handler for the wa-after-show event
     *
     * @param handlerScript The JavaScript to execute when the event occurs
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J onAfterShow(String handlerScript)
    {
        addAttribute("(wa-after-show)", handlerScript);
        return (J) this;
    }

    /**
     * Adds a handler for the wa-hide event
     *
     * @param handlerScript The JavaScript to execute when the event occurs
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J onHide(String handlerScript)
    {
        addAttribute("(wa-hide)", handlerScript);
        return (J) this;
    }

    /**
     * Adds a handler for the wa-after-hide event
     *
     * @param handlerScript The JavaScript to execute when the event occurs
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J onAfterHide(String handlerScript)
    {
        addAttribute("(wa-after-hide)", handlerScript);
        return (J) this;
    }

    /**
     * Sets the popover's --border-color CSS custom property using a variant token.
     */
    @SuppressWarnings("unchecked")
    public J setPopoverBorderColor(Variant variant)
    {
        addStyle("--border-color", "var(--wa-color-" + variant.name().toLowerCase() + "-normal)");
        return (J) this;
    }

    /**
     * Sets the popover's --border-color CSS custom property.
     */
    @SuppressWarnings("unchecked")
    public J setPopoverBorderColor(String color)
    {
        addStyle("--border-color", color);
        return (J) this;
    }

    /**
     * Sets the popover's --border-width CSS custom property using a border token.
     */
    @SuppressWarnings("unchecked")
    public J setPopoverBorderWidth(WaBorderToken token)
    {
        addStyle("--border-width", token.var());
        return (J) this;
    }

    /**
     * Sets the popover's --border-radius CSS custom property using a border token.
     */
    @SuppressWarnings("unchecked")
    public J setPopoverBorderRadius(WaBorderToken token)
    {
        addStyle("--border-radius", token.var());
        return (J) this;
    }

    /**
     * Sets the popover's --arrow-color CSS custom property using a variant token.
     */
    @SuppressWarnings("unchecked")
    public J setArrowColor(Variant variant)
    {
        addStyle("--arrow-color", "var(--wa-color-" + variant.name().toLowerCase() + "-normal)");
        return (J) this;
    }

    /**
     * Sets the popover's --arrow-color CSS custom property.
     */
    @SuppressWarnings("unchecked")
    public J setArrowColor(String color)
    {
        addStyle("--arrow-color", color);
        return (J) this;
    }

    /**
     * Sets the arrow size CSS custom property
     *
     * @param size The size value (e.g., "8px" or "0")
     * @return This object
     */
    public @org.jspecify.annotations.NonNull J setArrowSize(String size)
    {
        addStyle("--arrow-size", size);
        return (J) this;
    }

    /**
     * Sets the maximum width CSS custom property
     *
     * @param width The width value (e.g., "160px")
     * @return This object
     */
    public @org.jspecify.annotations.NonNull J setMaxWidth(String width)
    {
        addStyle("--max-width", width);
        return (J) this;
    }

    /**
     * Sets the show animation duration CSS custom property
     *
     * @param duration The duration value (e.g., "200ms")
     * @return This object
     */
    public @org.jspecify.annotations.NonNull J setShowDuration(String duration)
    {
        addStyle("--show-duration", duration);
        return (J) this;
    }

    /**
     * Sets the hide animation duration CSS custom property
     *
     * @param duration The duration value (e.g., "200ms")
     * @return This object
     */
    public @org.jspecify.annotations.NonNull J setHideDuration(String duration)
    {
        addStyle("--hide-duration", duration);
        return (J) this;
    }

    /**
     * Sets the arrow size CSS custom property
     * to make it automatically close the popover when clicked
     *
     * @param component The component to add the close attribute to
     * @return The component with the close attribute added
     */
    public static IComponentHierarchyBase<?, ?> addCloseAttribute(IComponentHierarchyBase<?, ?> component)
    {
        if (component != null)
        {
            component.asAttributeBase()
                     .addAttribute("data-popover", "close");
        }
        return component;
    }

    /**
     * Adds the autofocus attribute to a form control inside the popover
     * to move focus to it when the popover opens
     *
     * @param component The component to add the autofocus attribute to
     * @return The component with the autofocus attribute added
     */
    public static IComponentHierarchyBase<?, ?> addAutofocusAttribute(IComponentHierarchyBase<?, ?> component)
    {
        if (component != null)
        {
            component.asAttributeBase()
                     .addAttribute("autofocus", "");
        }
        return component;
    }

    /** Binds an Element, virtual anchor, trigger ID, or null to the Angular anchor input. */
    public J bindAnchor(String expression)
    {
        return WaTemplate.binding(this, "anchor", expression);
    }

    /** Returns an Angular expression that opens the live popover. */
    public String showExpression()
    {
        return WaTemplate.call(this, "show");
    }

    /** Returns an Angular expression that closes the live popover. */
    public String hideExpression()
    {
        return WaTemplate.call(this, "hide");
    }

    /** Returns an Angular event expression that repositions the live popover. */
    public String repositionExpression()
    {
        var popover = WaTemplate.reference(this);
        return popover + ".reposition ? " + popover + ".reposition() : " + popover + ".popup?.reposition()";
    }
}
