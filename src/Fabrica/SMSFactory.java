package Fabrica;

import patron1.Notificacion;
import patron1.SMSNotificacion;

public class SMSFactory extends NotificacionFactory {

    @Override
    public Notificacion crearNotificacion() {
        return new SMSNotificacion();
    }
    
}
