package sn.supdeco.academie.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String ressource, Object id) {
        super(ressource + " introuvable : " + id);
    }
}