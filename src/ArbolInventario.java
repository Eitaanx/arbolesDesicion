/**
 * Construye y ejecuta un árbol de decisión para administrar inventario.
 */
public class ArbolInventario {
    public static void main(String[] args) {
        /*
         * Nodos hoja: representan las seis decisiones finales posibles.
         * No tienen hijos porque al alcanzarlos termina la evaluación.
         */
        NodoDecision<Producto> alertaRoja =
                new NodoDecision<>("Generar alerta roja: notificar al chef y al proveedor");

        NodoDecision<Producto> alertaAmarilla =
                new NodoDecision<>("Generar alerta amarilla: añadir a compras prioritarias");

        NodoDecision<Producto> esperarEntrega =
                new NodoDecision<>("No hacer nada: esperar entrega programada");

        NodoDecision<Producto> agregarOrdenSemanal =
                new NodoDecision<>("Añadir producto a la orden de compra semanal");

        NodoDecision<Producto> promocion =
                new NodoDecision<>("Generar alerta de promoción por caducidad cercana");

        NodoDecision<Producto> estadoOK =
                new NodoDecision<>("Estado OK: no se requiere ninguna acción");

        /*
         * Pregunta usada cuando falta un producto perecedero. La expresión
         * lambda recibe un Producto y devuelve el valor booleano usadoEnMenu.
         */
        NodoDecision<Producto> usadoEnMenu = new NodoDecision<>(
                "¿Hay recetas programadas que requieren este producto?",
                producto -> producto.usadoEnMenu
        );
        usadoEnMenu.setRamaSi(alertaRoja);
        usadoEnMenu.setRamaNo(alertaAmarilla);

        /*
         * Pregunta usada cuando falta un producto no perecedero. Si ya existe
         * una compra en tránsito se espera; de lo contrario se crea una orden.
         */
        NodoDecision<Producto> ordenTransito = new NodoDecision<>(
                "¿Existe una orden de compra en tránsito?",
                producto -> producto.ordenEnTransito
        );
        ordenTransito.setRamaSi(esperarEntrega);
        ordenTransito.setRamaNo(agregarOrdenSemanal);

        /*
         * Separa el tratamiento del stock bajo según el tipo de producto.
         */
        NodoDecision<Producto> esPerecedero = new NodoDecision<>(
                "¿El producto es perecedero?",
                producto -> producto.perecedero
        );
        esPerecedero.setRamaSi(usadoEnMenu);
        esPerecedero.setRamaNo(ordenTransito);

        /*
         * Cuando hay stock suficiente, todavía se revisa la caducidad para
         * evitar desperdicios. Menos de tres días conduce a una promoción.
         */
        NodoDecision<Producto> caducidadCercana = new NodoDecision<>(
                "¿La fecha de caducidad es menor a 3 días?",
                producto -> producto.diasParaCaducar < 3
        );
        caducidadCercana.setRamaSi(promocion);
        caducidadCercana.setRamaNo(estadoOK);

        /*
         * Nodo raíz: es la primera pregunta y divide el problema entre falta
         * de stock y existencia de stock suficiente.
         */
        NodoDecision<Producto> raiz = new NodoDecision<>(
                "¿El stock actual es menor o igual al mínimo permitido?",
                producto -> producto.stockActual <= producto.stockMinimo
        );
        raiz.setRamaSi(esPerecedero);
        raiz.setRamaNo(caducidadCercana);

        /*
         * Caso de prueba: 4 <= 5, el tomate es perecedero y se usa en el menú.
         * El recorrido esperado es raíz -> esPerecedero -> usadoEnMenu -> alertaRoja.
         */
        Producto tomate = new Producto(4, 5, true, true, false, 5);
        String decision = raiz.evaluar(tomate);

        System.out.println("Decisión del sistema: " + decision);
    }
}

