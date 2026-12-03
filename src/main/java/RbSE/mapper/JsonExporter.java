package RbSE.mapper;

import RbSE.annotations.JsonAttribute;
import RbSE.annotations.JsonElement;
import RbSE.exceptions.JsonExportException;

import java.lang.reflect.Field;
import java.util.List;

public class JsonExporter {
    public String toJson(Object object) throws IllegalAccessException {
        if(object == null) {
            throw new JsonExportException("Object is null");
        }

        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        if(object.getClass().isAnnotationPresent(JsonElement.class)) {
            JsonElement element = object.getClass().getAnnotation(JsonElement.class);
            sb.append(" \"").append(element.name()).append("\" : {\n");
            List<Field> fields = List.of(object.getClass().getDeclaredFields());

            int fieldSize = 0;
            for(Field field : fields) {
                if(field.isAnnotationPresent(JsonAttribute.class)) {
                    JsonAttribute attribute = field.getAnnotation(JsonAttribute.class);
                    sb.append("  \"").append(attribute.name()).append("\": ");
                    Object value = field.get(object);
                    if(value != null) {
                        sb.append("\"").append(value).append("\"");
                    } else {
                        sb.append("\"").append("null").append("\"");
                    } if(fieldSize != fields.size() - 1) {
                        sb.append(",");
                        fieldSize++;
                    }
                    sb.append("\n");
                }
            }
            sb.append(" }\n");
            sb.append("}");
        } else {
            throw new JsonExportException(object.getClass() + "is not a JsonElement");
        }

        return sb.toString();
    }
}
