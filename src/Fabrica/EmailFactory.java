package Fabrica;

import patron1.Notificacion;
import patron1.EmailNotification;

public class EmailFactory extends NotificacionFactory {
    
    @Override
    public Notificacion crearNotificacion() {
        return new EmailNotification();
    }
    
}