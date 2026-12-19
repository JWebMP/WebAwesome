package com.jwebmp.webawesome.components.card;

import com.jwebmp.webawesome.components.BorderTokenCapable;
import com.jwebmp.webawesome.components.ShadowTokenCapable;
import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.TypographyTokenCapable;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.*;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.VariantCapable;
import com.jwebmp.webawesome.components.Size;
import com.jwebmp.webawesome.components.button.Appearance;
import lombok.Getter;
/**
 * The WaCard component represents a flexible container to group related content such as text, images, headers, and footers.
 * <p>
 * Attributes:
 * - `appearance`: Visual appearance style (accent, filled, outlined, plain)
 * - `size`: Size of the card (small, medium, large, inherit)
 * - `withHeader`: Indicates if the card has a header section
 * - `withImage`: Indicates if the card has an image section
 * - `withFooter`: Indicates if the card has a footer section
 * <p>
 * Styling Properties:
 * - `color`: Text color
 * - `backgroundColor`: Background color
 * - `fontSize`: Font size
 * - `borderRadius`: Corner radius (--border-radius)
 * - `borderColor`: Border color (--border-color)
 * - `innerBorderColor`: Divider line color (--inner-border-color)
 * - `borderWidth`: Border thickness (--border-width)
 * - `spacing`: Internal layout spacing (--spacing)
 * <p>
 * Slots:
 * - default: The main content of the card
 * - header: Optional content for the header area
 * - footer: Optional content for the footer area
 * - image: Optional image for the card top
 * <p>
 * CSS Parts:
 * - `image`: Wrapper for image slot
 * - `header`: Wrapper for header content
 * - `body`: Wrapper for main content
 * - `footer`: Wrapper for footer content
 * <p>
 * Usage examples:
 * <pre>
 * // Basic card with header and text
 * WaCard card = new WaCard();
 * card.setAppearance(Appearance.Outlined);
 * card.setSize(Size.Medium);
 * card.withHeader("Card Title");
 * card.withText("This is the card content.");
 *
 * // Card with image, header, text, and footer
 * WaCard card = new WaCard();
 * card.setAppearance(Appearance.Filled);
 * card.withImage(new Image("cat.jpg"));
 * card.withHeader("Cute Cat");
 * card.withText("This is a very adorable kitten that likes being inside cards.");
 * DivSimple&lt;?&gt; footer = new DivSimple&lt;&gt;();
 * footer.add(new WaButton("Adopt", Variant.Brand));
 * card.withFooter(footer);
 * </pre>
 */
@Getter
@NgImportReference(value = "WaCardDirective", reference = "angular-awesome")
@NgImportModule("WaCardDirective")
public class WaCard<J extends WaCard<J>> extends DivSimple<J>
        implements VariantCapable<J>,
                BorderTokenCapable<J>,
                ShadowTokenCapable<J>,
                SpaceTokenCapable<J>,
                TypographyTokenCapable<J> {
    /**
     * The appearance of the card (accent, filled, outlined, plain)
     */
    private Appearance appearance;

    /**
     * The size of the card (small, medium, large)
     */
    private Size size;

    /**
     * Whether the card has a header
     */
    private Boolean withHeader;

    /**
     * Whether the card has an image
     */
    private Boolean withImage;

    /**
     * Whether the card has a footer
     */
    private Boolean withFooter;

    /**
     * Whether the card has media content
     */
    private Boolean withMedia;

    /**
     * Card layout orientation (horizontal or vertical)
     */
    private CardOrientation orientation;

    /**
     * The color of the card text
     */
    private String color;

    /**
     * The background color of the card
     */
    private String backgroundColor;

    /**
     * The font size of the card text
     */
    private String fontSize;

    /**
     * The border radius of the card
     */
    private String borderRadius;

    /**
     * The border color of the card
     */
    private String borderColor;

    /**
     * The inner border color of the card
     */
    private String innerBorderColor;

    /**
     * The border width of the card
     */
    private String borderWidth;

    /**
     * The spacing inside the card
     */
    private String spacing;

    /**
     * Creates a new WaCard component
     */
    @SuppressWarnings("unchecked")
    public J setAppearance(Appearance appearance) {
        this.appearance = appearance;
        return (J) this;
    }

    /**
     * Sets the size property: the size of the card (small, medium, large).
     *
     * @param size the size of the card (small, medium, large)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSize(Size size) {
        this.size = size;
        return (J) this;
    }

    /**
     * Sets the with header property: whether the card has a header.
     *
     * @param withHeader whether the card has a header
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithHeader(Boolean withHeader) {
        this.withHeader = withHeader;
        return (J) this;
    }

    /**
     * Sets the with image property: whether the card has an image.
     *
     * @param withImage whether the card has an image
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithImage(Boolean withImage) {
        this.withImage = withImage;
        return (J) this;
    }

    /**
     * Sets the with footer property: whether the card has a footer.
     *
     * @param withFooter whether the card has a footer
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithFooter(Boolean withFooter) {
        this.withFooter = withFooter;
        return (J) this;
    }

    /**
     * Sets the with media property: whether the card has media content.
     *
     * @param withMedia whether the card has media content
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithMedia(Boolean withMedia) {
        this.withMedia = withMedia;
        return (J) this;
    }

    /**
     * Sets the orientation property: card layout orientation (horizontal or vertical).
     *
     * @param orientation card layout orientation (horizontal or vertical)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setOrientation(CardOrientation orientation) {
        this.orientation = orientation;
        return (J) this;
    }

    /**
     * Sets the color property: the color of the card text.
     *
     * @param color the color of the card text
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setColor(String color) {
        this.color = color;
        return (J) this;
    }

    /**
     * Sets the background color property: the background color of the card.
     *
     * @param backgroundColor the background color of the card
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
        return (J) this;
    }

    /**
     * Sets the font size property: the font size of the card text.
     *
     * @param fontSize the font size of the card text
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setFontSize(String fontSize) {
        this.fontSize = fontSize;
        return (J) this;
    }

    /**
     * Sets the border radius property: the border radius of the card.
     *
     * @param borderRadius the border radius of the card
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBorderRadius(String borderRadius) {
        this.borderRadius = borderRadius;
        return (J) this;
    }

    /**
     * Sets the border color property: the border color of the card.
     *
     * @param borderColor the border color of the card
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBorderColor(String borderColor) {
        this.borderColor = borderColor;
        return (J) this;
    }

    /**
     * Sets the inner border color property: the inner border color of the card.
     *
     * @param innerBorderColor the inner border color of the card
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setInnerBorderColor(String innerBorderColor) {
        this.innerBorderColor = innerBorderColor;
        return (J) this;
    }

    /**
     * Sets the border width property: the border width of the card.
     *
     * @param borderWidth the border width of the card
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBorderWidth(String borderWidth) {
        this.borderWidth = borderWidth;
        return (J) this;
    }

    /**
     * Sets the spacing property: the spacing inside the card.
     *
     * @param spacing the spacing inside the card
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSpacing(String spacing) {
        this.spacing = spacing;
        return (J) this;
    }

    public WaCard() {
        setTag("wa-card");
    }

    /**
     * Sets the width of the card
     *
     * @param width The width of the card
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J withWidth(String width) {
        addStyle("width", width);
        return (J) this;
    }

    /**
     * Adds an image to the card
     *
     * @param image The image to add
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J withImage(Image<?> image) {
        image.addAttribute("slot", "image");
        setWithImage(true);
        add(image);
        return (J) this;
    }

    /**
     * Adds a header to the card
     *
     * @param header The header text
     * @return This object
     */
    public J withHeader(String header) {
        DivSimple<?> headerDiv = new DivSimple<>();
        headerDiv.setText(header);
        setWithHeader(true);
        return withHeader(headerDiv);
    }

    /**
     * Adds text to the card
     *
     * @param text The text to add
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J withText(String text) {
        add(new Paragraph<>(text).setTextOnly(true));
        return (J) this;
    }

    /**
     * Adds a component to the card body
     *
     * @param body The component to add
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J withBody(IComponentHierarchyBase<?, ?> body) {
        add(body);
        return (J) this;
    }

    /**
     * Adds subtext to the card
     *
     * @param text The subtext to add
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J withSubText(String text) {
        add(new SmallText<>(text));
        return (J) this;
    }

    /**
     * Adds a header component to the card
     *
     * @param header The header component
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J withHeader(DivSimple<?> header) {
        header.addAttribute("slot", "header");
        setWithHeader(true);
        add(header);
        return (J) this;
    }

    /**
     * Adds a footer component to the card
     *
     * @param footer The footer component
     * @return This object
     */
    @SuppressWarnings("unchecked")
    public J withFooter(DivSimple<?> footer) {
        footer.addAttribute("slot", "footer");
        setWithFooter(true);
        add(footer);
        return (J) this;
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (appearance != null) {
                addAttribute("appearance", appearance.toString());
            }
            if (size != null) {
                addAttribute("size", size.toString().toLowerCase());
            }
            if (withHeader != null && withHeader) {
                addAttribute("with-header", "");
            }
            if (withImage != null && withImage) {
                addAttribute("with-media", "");
            }
            if (withFooter != null && withFooter) {
                addAttribute("with-footer", "");
            }
            if (withMedia != null && withMedia) {
                addAttribute("with-media", "");
            }
            if (orientation != null) {
                addAttribute("orientation", orientation.toString());
            }
            if (color != null) {
                addStyle("color", color);
            }
            if (backgroundColor != null) {
                addStyle("background-color", backgroundColor);
            }
            if (fontSize != null) {
                addStyle("font-size", fontSize);
            }
            if (borderRadius != null) {
                addStyle("--border-radius", borderRadius);
            }
            if (borderColor != null) {
                addStyle("--border-color", borderColor);
            }
            if (innerBorderColor != null) {
                addStyle("--inner-border-color", innerBorderColor);
            }
            if (borderWidth != null) {
                addStyle("--border-width", borderWidth);
            }
            if (spacing != null) {
                addStyle("--spacing", spacing);
            }
        }
        super.init();
    }

    @Override
    public @org.jspecify.annotations.NonNull J setDanger() {

        return VariantCapable.super.setDanger();
    }
}
