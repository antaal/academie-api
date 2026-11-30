package sn.supdeco.academie.config;

public interface Notificateur {
    void envoyer(String destinataire, String message);
}