package RbSE.exceptions;

public class SvgExportException extends RuntimeException {
    public SvgExportException(String message) {
        super(message);
    }

    public SvgExportException(String message, Throwable cause) {
        super(message, cause);
    }
}
