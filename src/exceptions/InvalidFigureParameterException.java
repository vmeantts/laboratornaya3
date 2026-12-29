package exceptions;

public class InvalidFigureParameterException extends IllegalArgumentException {

    public InvalidFigureParameterException(String parameter, String reason) {
        super("Параметр '" + parameter + "': " + reason);
    }
}
