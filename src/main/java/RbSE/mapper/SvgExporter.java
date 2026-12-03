package RbSE.mapper;

import RbSE.annotations.*;
import RbSE.exceptions.SvgExportException;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class SvgExporter {

    public String toSvg(Object obj) throws IllegalAccessException {
        if(obj == null) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"400\" height=\"300\" viewBox=\"\">\n");

        if (obj.getClass().isAnnotationPresent(SvgElement.class)) {
            boolean isTextElement = false;

            SvgElement annotation = obj.getClass().getAnnotation(SvgElement.class);
            if(annotation.tagName().equals("text")) {
                isTextElement = true;
            }
            sb.append(" <").append(annotation.tagName()).append(" ");
            List<Field> fields = Arrays.stream(obj.getClass().getDeclaredFields()).toList();
            for (Field field : fields) {
                field.setAccessible(true);
                if(field.isAnnotationPresent(SvgElement.class)) {
                    if(field.get(obj) instanceof List<?>) {
                        for(Object o : (List<?>) field.get(obj)) {
                            sb.append(childSvg(o));
                        }
                    } else {
                        sb.append(childSvg(obj.getClass().getResource(field.getName())));
                    }
                } else if (!field.isAnnotationPresent(SvgIgnore.class) && !field.isAnnotationPresent(SvgTextContent.class) && !field.isAnnotationPresent(SvgIncludeNonNull.class)) {
                    Object value = field.get(obj);
                    if(value != null) {
                        SvgAttribute svgAttribute = field.getAnnotation(SvgAttribute.class);

                        if (svgAttribute.value().isEmpty()) {
                            sb.append("attribute=\"").append(value).append("\" ");
                        } else {
                            sb.append(svgAttribute.value()).append("=\"").append(value).append("\" ");
                        }
                    }
                } else if(field.isAnnotationPresent(SvgTextContent.class)) {
                    sb.append(">");
                    Object value = obj.getClass().getResource(field.getName());
                    sb.append(field.get(obj));
                    sb.append("</").append(annotation.tagName()).append(">");
                }
            }
            if(!isTextElement) {
                sb.append("/>\n");
            }
        } else {
            throw new SvgExportException(obj.getClass() + " is not annotated with @SvgElement");
        }

        sb.append("</svg>");

        return sb.toString();
        // throw new UnsupportedOperationException("Not implemented yet");
    }

    private String childSvg(Object obj) throws IllegalAccessException {
        if(obj == null) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        if (obj.getClass().isAnnotationPresent(SvgElement.class)) {
            boolean isTextElement = false;

            SvgElement annotation = obj.getClass().getAnnotation(SvgElement.class);
            if(annotation.tagName().equals("text")) {
                isTextElement = true;
            }
            sb.append(" <").append(annotation.tagName()).append(" ");
            List<Field> fields = Arrays.stream(obj.getClass().getDeclaredFields()).toList();
            for (Field field : fields) {
                field.setAccessible(true);
                if(field.isAnnotationPresent(SvgElement.class)) {
                    sb.append(childSvg(obj.getClass().getResource(field.getName())));
                } else if (!field.isAnnotationPresent(SvgIgnore.class) && !field.isAnnotationPresent(SvgTextContent.class) && !field.isAnnotationPresent(SvgIncludeNonNull.class)) {
                    Object value = field.get(obj);
                    if(value != null) {
                        SvgAttribute svgAttribute = field.getAnnotation(SvgAttribute.class);

                        if (svgAttribute.value().isEmpty()) {
                            sb.append("attribute=\"").append(value).append("\" ");
                        } else {
                            sb.append(svgAttribute.value()).append("=\"").append(value).append("\" ");
                        }
                    }
                } else if(field.isAnnotationPresent(SvgTextContent.class)) {
                    sb.append(">");
                    SvgAttribute svgAttribute = field.getAnnotation(SvgAttribute.class);
                    Object value = field.get(obj);
                    sb.append(value);
                    sb.append("</").append(annotation.tagName()).append(">\n");
                }
            }
            if(!isTextElement) {
                sb.append("/>\n");
            }
        } else {
            throw new SvgExportException(obj.getClass() + " is not annotated with @SvgElement");
        }

        return sb.toString();
    }

    public void exportToFile(Object obj, Path path) throws IOException, IllegalAccessException {
        Files.writeString(path, toSvg(obj));
    }
}
