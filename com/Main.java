import com.tienda.patrones.decorator.*;
import com.tienda.patrones.facade.TiendaFacade;
import com.tienda.patrones.factory.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- PRUEBA FACTORY METHOD ---");
        IFabricaTarjetaCredito fabrica = new FabricaTarjetaVIP(); 
        ITarjetaCredito miTarjeta = fabrica.crearTarjeta();
        System.out.println("Tarjeta Creada: " + miTarjeta.obtenerTipoTarjeta());
        System.out.println("Límite: " + miTarjeta.obtenerLimiteCredito());
        System.out.println("Costo Anual: " + miTarjeta.obtenerCostoAnual());

        System.out.println("\n--- PRUEBA DECORATOR ---");
        INotificador notificador = new NotificadorBase();
        notificador = new WhatsAppDecorador(notificador);
        notificador = new TelegramDecorador(notificador);
        notificador.enviar("Tu pago vence en 1 semana.");

        System.out.println("\n--- PRUEBA FACADE ---");
        TiendaFacade fachada = new TiendaFacade();
        boolean afiliado = fachada.gestionarAfiliacionCliente("Datos del Cliente Juan Perez");
        System.out.println("Resultado de afiliación: " + (afiliado ? "Éxito" : "Fallido"));
    }
}
