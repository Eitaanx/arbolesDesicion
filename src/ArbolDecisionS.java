/**
 * Versión sencilla del árbol de inventario implementada con if/else.
 *
 * Sirve para comparar un árbol escrito directamente con la versión formada
 * por objetos NodoDecision del resto del proyecto.
 */
public class ArbolDecisionS {

    /**
     * Modelo mínimo requerido por esta versión. Es una clase estática interna
     * porque solo se usa dentro del ejemplo ArbolDecisionS.
     */
    static class Producto {
        int stockActual;
        int stockMinimo;
        boolean perecedero;
        int diasParaCaducar;

        public Producto(int stockActual, int stockMinimo, boolean perecedero,
                        int diasParaCaducar) {
            this.stockActual = stockActual;
            this.stockMinimo = stockMinimo;
            this.perecedero = perecedero;
            this.diasParaCaducar = diasParaCaducar;
        }
    }

    /**
     * Evalúa un producto mediante condiciones anidadas. Cada return representa
     * una hoja del árbol y termina inmediatamente el recorrido elegido.
     */
    public static String evaluarProducto(Producto producto) {
        // Nodo raíz: determina si hace falta reponer existencias.
        if (producto.stockActual <= producto.stockMinimo) {
            // Con stock bajo, el tipo de producto define la urgencia de compra.
            if (producto.perecedero) {
                return "Generar alerta roja: comprar urgentemente";
            }
            return "Añadir a la orden de compra semanal";
        }

        // Con stock suficiente, se controla la caducidad para evitar pérdidas.
        if (producto.diasParaCaducar < 3) {
            return "Generar promoción para evitar desperdicio";
        }
        return "Estado OK: no se requiere acción";
    }

    public static void main(String[] args) {
        // 4 <= 5 y el producto es perecedero, por lo que genera alerta roja.
        Producto tomate = new Producto(4, 5, true, 6);
        String decision = evaluarProducto(tomate);

        System.out.println("Decisión del sistema: " + decision);
    }
}

