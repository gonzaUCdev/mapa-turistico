# Mapa Turístico

Examen final de Estructuras de Datos (Unidad 4, caso 9). Aplicación Java de consola que organiza lugares turísticos de Colombia en una **jerarquía (árbol)** y representa las **rutas entre lugares (grafo)** dentro de una misma solución.

## Las dos estructuras

| Parte del problema | Estructura | Por qué |
|---|---|---|
| País → Región → Ciudad → Categoría → Lugar | Árbol general | Cada elemento pertenece a un solo padre y puede tener cualquier cantidad de hijos (una ciudad tiene 1, 2 o más categorías). |
| Rutas entre lugares turísticos | Grafo no dirigido y ponderado | Un lugar se conecta con varios lugares de otras ciudades o regiones; no hay jerarquía. La ruta sirve en ambos sentidos y su peso es la distancia en km. |

**Integración:** los lugares turísticos son las hojas del árbol y, al mismo tiempo, los vértices del grafo. Registrar un lugar en el árbol lo agrega a la red; eliminarlo del árbol cancela todas sus rutas; solo se pueden crear rutas entre lugares que existan en la jerarquía.

![Árbol](docs/arbol.svg)

![Grafo](docs/grafo.svg)

## Decisiones

- **Eliminación en el árbol:** solo se elimina un elemento sin descendientes. Borrar una ciudad con categorías y lugares haría desaparecer rutas sin que el usuario lo note, así que primero deben eliminarse sus hijos.
- **Modificación:** se cambia el nombre, nunca el código, para no romper referencias del árbol ni del grafo.
- **Adyacencias:** `Map<T, List<Edge<T>>>`; cada ruta se guarda en los dos extremos porque el grafo es no dirigido.
- **Algoritmos del grafo:** BFS (por niveles de paradas), DFS recursivo, ruta con menos paradas (BFS), ruta más corta en km (Dijkstra) y zonas conectadas (componentes conexos: San Andrés queda aislado del continente).

## Estructura del proyecto

```
src/main/java
├── model/    ElementoTuristico, TipoElemento     (entidades)
├── tree/     TreeNode, Tree, TreePrinter          (árbol general)
├── graph/    Edge, Graph, Ruta                    (grafo con lista de adyacencia)
├── service/  MapaTuristico, DatosIniciales        (lógica e integración)
├── ui/       MenuMapa, Consola                    (interacción con el usuario)
└── Main.java
src/test/java/PruebasMapa.java                     (pruebas automáticas)
```

## Cómo ejecutar

Requiere Java 17 o superior.

```bash
bash run.sh     # abre el menú
bash test.sh    # ejecuta las pruebas
```

En Windows, desde la carpeta del proyecto:

```bat
chcp 65001
javac -encoding UTF-8 -d out src\main\java\Main.java src\main\java\model\*.java src\main\java\tree\*.java src\main\java\graph\*.java src\main\java\service\*.java src\main\java\ui\*.java
java -cp out Main
```

También se puede abrir la carpeta en IntelliJ o VS Code y ejecutar `Main`.

## Datos de prueba

- Árbol: 38 elementos en 5 niveles (altura 4): 1 país, 3 regiones, 6 ciudades, 10 categorías y 18 lugares.
- Grafo: 18 lugares y 24 rutas, con dos zonas: el continente (15 lugares) y San Andrés (3 lugares).
