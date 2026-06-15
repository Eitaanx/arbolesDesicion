# Árboles de decisión para inventario

Este repositorio contiene dos formas de representar un árbol de decisión en Java. Ambas analizan el estado de un producto y devuelven una acción de inventario, pero usan estructuras diferentes.

## 1. Implementación directa

`ArbolDecisionS` representa el árbol mediante bloques `if/else`:

1. Compara `stockActual` con `stockMinimo`.
2. Si el stock es bajo, pregunta si el producto es perecedero.
3. Si hay stock suficiente, pregunta si faltan menos de tres días para caducar.
4. Cada `return` es una hoja y finaliza la evaluación.

Esta versión funciona porque las condiciones son excluyentes: en cada nivel solo puede recorrerse una rama. Es sencilla para árboles pequeños, aunque agregar muchas preguntas produce condiciones anidadas difíciles de mantener.

## 2. Implementación con nodos

La segunda versión divide el problema en tres clases:

- `Producto`: almacena los datos que consultan las reglas.
- `NodoDecision<T>`: representa una pregunta o una respuesta final.
- `ArbolInventario`: crea los nodos, conecta las ramas y ejecuta el árbol.

Un nodo de decisión guarda un `Predicate<T>`. Este tipo de Java representa una función que recibe un objeto y devuelve `true` o `false`. Por ejemplo:

```java
producto -> producto.stockActual <= producto.stockMinimo
```

`evaluar` aplica esa función y llama recursivamente a `ramaSi` o `ramaNo`. La recursión termina cuando encuentra un nodo hoja, identificado porque contiene un `resultado`.

### Recorrido del ejemplo

El tomate de prueba tiene stock actual `4`, mínimo `5`, es perecedero y se usa en el menú:

```text
stockActual <= stockMinimo?  sí
producto perecedero?         sí
usado en el menú?            sí
resultado: alerta roja
```

### Por qué funciona

- Todos los nodos de pregunta tienen una condición booleana.
- Cada pregunta está conectada a una rama para `true` y otra para `false`.
- Cada recorrido avanza hacia un hijo, nunca vuelve al nodo anterior.
- Todas las rutas terminan en una hoja con un texto de resultado.
- El genérico `<T>` garantiza que todos los nodos del árbol evalúan el mismo tipo de dato.

La estructura debe mantenerse completa: si una pregunta no tiene ambas ramas configuradas, la evaluación intentará acceder a una referencia nula. También deben evitarse ciclos entre nodos para garantizar que la recursión termine.

## Comparación

| Aspecto | `if/else` | `NodoDecision<T>` |
|---|---|---|
| Facilidad inicial | Mayor | Requiere construir nodos |
| Reutilización | Baja | Alta |
| Agregar o reorganizar reglas | Modifica el método | Cambia conexiones entre nodos |
| Riesgo principal | Exceso de condiciones anidadas | Ramas incompletas o ciclos |

## Compilar y ejecutar

Requiere un JDK instalado y disponible en `PATH`.

```powershell
javac -encoding UTF-8 -d out src\*.java
java -cp out ArbolDecisionS
java -cp out ArbolInventario
```

