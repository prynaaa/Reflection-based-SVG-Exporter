package RbSE;

import RbSE.mapper.SvgExporter;
import RbSE.model.SvgCircle;
import RbSE.model.SvgColor;
import RbSE.model.SvgText;

import java.nio.file.Path;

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

        System.out.println(circle);
        try {
            System.out.println(exporter.toSvg(circle));
            exporter.exportToFile(text, Path.of(System.getProperty("user.dir"), "test.svg"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
