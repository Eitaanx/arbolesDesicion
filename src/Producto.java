/**
 * Datos que el árbol necesita para decidir qué acción tomar sobre un producto.
 *
 * Los campos tienen acceso de paquete porque las expresiones lambda de
 * ArbolInventario los consultan directamente. En una aplicación mayor sería
 * preferible hacerlos privados y exponer métodos de consulta.
 */
public class Producto {
    int stockActual;
    int stockMinimo;
    boolean perecedero;
    boolean usadoEnMenu;
    boolean ordenEnTransito;
    int diasParaCaducar;

    /**
     * Construye un producto con todos los datos utilizados por las preguntas
     * del árbol. El constructor solo almacena información; no toma decisiones.
     */
    public Producto(int stockActual, int stockMinimo, boolean perecedero,
                    boolean usadoEnMenu, boolean ordenEnTransito, int diasParaCaducar) {
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.perecedero = perecedero;
        this.usadoEnMenu = usadoEnMenu;
        this.ordenEnTransito = ordenEnTransito;
        this.diasParaCaducar = diasParaCaducar;
    }
}

