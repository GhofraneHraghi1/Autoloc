package tn.esprit.autoloc.exception;

public class ResourceNotFoundException extends RuntimeException {

    // Constructeur avec 2 arguments
    public ResourceNotFoundException(String ressource, String id) {
        // Appelle le constructeur à 3 arguments
        this(ressource, "l'identifiant", id);
    }

    // Constructeur avec 3 arguments (suppression de l'accolade en trop)
    public ResourceNotFoundException(String ressource, String field, String value) {
        super(ressource + " introuvable avec " + field + " '" + value + "'");
    }
}