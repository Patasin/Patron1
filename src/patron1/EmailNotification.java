
package patron1;

public class EmailNotification implements Notificacion {
    
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando mail: " + mensaje);
    }
    
}