package RbSE.model;

import RbSE.annotations.SvgAttribute;
import RbSE.annotations.SvgElement;
import RbSE.annotations.SvgTextContent;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@SvgElement(tagName = "text")
public class SvgText {

    @SvgAttribute(value = "x")
    private Integer x;

    @SvgAttribute(value = "y")
    private Integer y;

    @SvgAttribute(value = "font-size")
    private Integer fontSize;

    @SvgAttribute(value = "fill")
    private SvgColor fill;

    @SvgTextContent
    private String content;
}
