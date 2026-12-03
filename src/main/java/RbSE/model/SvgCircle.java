package RbSE.model;

import RbSE.annotations.SvgAttribute;
import RbSE.annotations.SvgElement;
import RbSE.annotations.SvgIgnore;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@SvgElement(tagName = "circle")
public class SvgCircle {

    @SvgAttribute(value = "cx")
    private Integer cx;

    @SvgAttribute(value = "cy")
    private Integer cy;

    @SvgAttribute(value = "r")
    private Integer r;

    @SvgAttribute(value = "fill")
    private SvgColor fill;

    @SvgAttribute(value = "stroke")
    private SvgColor stroke;

    @SvgAttribute(value = "strokeWidth")
    private Integer strokeWidth;

    @SvgIgnore
    private String editorNote;
}
