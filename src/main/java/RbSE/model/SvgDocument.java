package RbSE.model;

import RbSE.annotations.SvgAttribute;
import RbSE.annotations.SvgElement;
import RbSE.annotations.SvgIgnore;
import RbSE.annotations.SvgIncludeNonNull;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@SvgElement(tagName = "svg")
public class SvgDocument {

    @SvgAttribute(value = "xmlns")
    private String xmlns;

    @SvgAttribute(value = "width")
    private Integer width;

    @SvgAttribute(value = "height")
    private Integer height;

    @SvgAttribute(value="viewBox")
    @SvgIncludeNonNull
    private String viewBox;

    @SvgElement(tagName = "text")
    private SvgText title;

    @SvgElement(tagName = "")
    private List<Object> shapes;

    @SvgIgnore
    private String author;
}
