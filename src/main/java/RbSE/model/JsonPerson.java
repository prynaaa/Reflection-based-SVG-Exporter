package RbSE.model;

import RbSE.annotations.JsonAttribute;
import RbSE.annotations.JsonElement;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonElement
public class JsonPerson {
    @JsonAttribute(name = "name")
    public String name;

    @JsonAttribute(name = "age")
    public int age;

    @JsonAttribute(name = "email")
    public String email;
}
