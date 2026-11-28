package com.jwebmp.webawesome.components.codehighlighter;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.webawesome.components.WaElement;
import com.jwebmp.webawesome.components.WaTemplate;

/** Displays syntax-highlighted source code. Use the default slot for projected code or bind its live code property. */
@NgImportReference(value = "WaCodeHighlighterDirective", reference = "angular-awesome")
@NgImportModule("WaCodeHighlighterDirective")
public class WaCodeHighlighter<J extends WaCodeHighlighter<J>> extends WaElement<J>
{
    public WaCodeHighlighter()
    {
        super("wa-code-highlighter");
    }

    public J setLanguage(String value)
    {
        return attribute("language", value);
    }

    public J setLabel(String value)
    {
        return attribute("label", value);
    }

    public J setWithoutCopy(Boolean value)
    {
        return booleanAttribute("without-copy", value);
    }

    public J setWithoutDedent(Boolean value)
    {
        return booleanAttribute("without-dedent", value);
    }

    public J setWrap(Boolean value)
    {
        return booleanAttribute("wrap", value);
    }

    public J setCommentColor(String value)
    {
        return styleInput("commentColor", value);
    }

    public J setKeywordColor(String value)
    {
        return styleInput("keywordColor", value);
    }

    public J setOperatorColor(String value)
    {
        return styleInput("operatorColor", value);
    }

    public J setStringColor(String value)
    {
        return styleInput("stringColor", value);
    }

    public J setConstantColor(String value)
    {
        return styleInput("constantColor", value);
    }

    public J setFunctionColor(String value)
    {
        return styleInput("functionColor", value);
    }

    public J setTypeColor(String value)
    {
        return styleInput("typeColor", value);
    }

    public J setVariableColor(String value)
    {
        return styleInput("variableColor", value);
    }

    public J setPropertyColor(String value)
    {
        return styleInput("propertyColor", value);
    }

    public J setTagColor(String value)
    {
        return styleInput("tagColor", value);
    }

    public J setSelectorColor(String value)
    {
        return styleInput("selectorColor", value);
    }

    public J setInsertedColor(String value)
    {
        return styleInput("insertedColor", value);
    }

    public J setDeletedColor(String value)
    {
        return styleInput("deletedColor", value);
    }

    public J onLoad(String expression)
    {
        return event("waLoad", expression);
    }

    public J onError(String expression)
    {
        return event("waError", expression);
    }

    public J bindCode(String expression)
    {
        return bindInput("code", expression);
    }

    /** Binds literal source code verbatim. A null value removes the binding and leaves the default slot in use. */
    public J setCode(String code)
    {
        return bindCode(code == null ? null : WaTemplate.literal(code));
    }
}
