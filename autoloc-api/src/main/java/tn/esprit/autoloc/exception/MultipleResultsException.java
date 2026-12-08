package tn.esprit.autoloc.exception;

public class MultipleResultsException extends RuntimeException {
    public MultipleResultsException(String resource, String attribute, Object value) {
        super("Plusieurs " + resource + " trouvés pour " + attribute + " = " + value);
    }
}