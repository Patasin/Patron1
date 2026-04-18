package patron1;

import Fabrica.EmailFactory;
import Fabrica.SMSFactory;
import Fabrica.NotificacionFactory ;

public class Patron1 {

    public static void main(String[] args) {
        
        NotificacionFactory factory;

        String tipo = "MSG";
        
        if (tipo.equalsIgnoreCase("Mail")) {
            factory = new EmailFactory();
        } else if (tipo.equalsIgnoreCase("MSG")) {
            factory = new SMSFactory();
        } else {
            throw new IllegalArgumentException("Incorrecto");
        }
        Notificacion noti = factory.crearNotificacion();
        noti.enviar("Prueba ");
    }
}