package RbSE;

import RbSE.mapper.JsonExporter;
import RbSE.mapper.SvgExporter;
import RbSE.model.*;

import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SvgExporter exporter = new SvgExporter();

        SvgCircle circle = SvgCircle.builder()
                .cx(10)
                .cy(10)
                .r(10)
                .build();

        SvgText text = SvgText.builder()
                .x(20)
                .y(20)
                .fill(SvgColor.RED)
                .fontSize(20)
                .content("Hello World!")
                .build();

        List<Object> list = List.of(circle, text);

        SvgDocument svgDocument = SvgDocument.builder()
                .xmlns("http://www.w3.org/2000/svg")
                .width(400)
                .height(300)
                .title(text)
                .shapes(list)
                .author("me")
                .build();

        System.out.println(circle);
        try {
            System.out.println(exporter.toSvg(circle));
            exporter.exportToFile(text, Path.of(System.getProperty("user.dir"), "test.svg"));
            System.out.println(exporter.toSvg(svgDocument));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ### JSON ###
        JsonExporter  jsonExporter = new JsonExporter();
        JsonPerson jsonPerson = JsonPerson.builder()
                .name("Odysseus")
                .age(20)
                .email("odysseus@example.invalid")
                .build();

        try {
            System.out.println(jsonExporter.toJson(jsonPerson));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
