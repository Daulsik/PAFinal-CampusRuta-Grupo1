# Contrato entre módulos (uso interno del equipo)

> Este archivo es para que los cinco trabajen en paralelo sin romper `Main`.
> Cuando el proyecto esté terminado se puede borrar o dejar como documentación.

`Main.java` (Actividad 8) ya está terminado y llama a los módulos de cada actividad.
Cada módulo de los compañeros llega hoy como **esqueleto vacío** (marcado `ESQUELETO VACÍO`
en su cabecera): tiene las firmas y lanza `UnsupportedOperationException`, así que el proyecto
compila y el menú no se cae; solo avisa "aún no está implementado".
**Cada responsable debe implementar su módulo con su propio código** manteniendo
las **firmas públicas** de esta tabla. Si necesitas cambiar una firma, avisa en el grupo
antes de hacerlo, porque `Main` dejaría de compilar.

## Qué reemplaza cada responsable

| Actividad | Archivos a reemplazar | Firmas que NO se pueden cambiar | Qué debe quedar en la versión final |
| --- | --- | --- | --- |
| A2 vector y matriz | `src/lineales/OperacionesEstaticas.java` | `double[] promedioPorFranja(int[][])`, `int[] ordenarPorAfluencia(int[][], int)` (ids de menor a mayor afluencia), `long ultimasComparaciones()`, `int buscarAmbiente(Ambiente[], String)` | Burbuja propia con contador de comparaciones; recorrido, búsqueda y consolidación sobre vector y matriz; complejidad comentada |
| A3 lista doble | `src/lineales/ListaDoble.java` | `agregarAlInicio(Ambiente)`, `agregarAlFinal(Ambiente)`, `boolean eliminar(int id)`, `int buscar(int id)`, `String recorrerAdelante()`, `String recorrerAtras()`, `int tamanio()`, `boolean estaVacia()`, `Ambiente ultimo()`, `Ambiente[] aArreglo()` | Clase `Nodo` propia (dato, siguiente, anterior), punteros primero y último, sin `java.util`; casos borde probados (vacía, un nodo, primero, último, intermedio) |
| A4 pila y cola | `src/pilacola/Pila.java`, `src/pilacola/Cola.java` | `Pila<T>`: `push`, `pop`, `peek`, `estaVacia`, `tamanio`. `Cola<T>`: `encolar`, `desencolar`, `frente`, `estaVacia`, `tamanio`, `List<T> elementos()` | Implementación propia (vector o nodos); `pop`, `peek`, `desencolar` y `frente` lanzan `IllegalStateException` si está vacía; explicación de por qué pila y por qué cola |
| A5 recursividad | `src/recursividad/Recursion.java`, `src/recursividad/MergeSort.java` | `int distanciaTotal(int[] ids, int[][] distancias, int i)`, `Solicitud[] ordenarPorPrioridad(Solicitud[])` (devuelve copia, estable, prioridad 1 primero) | Versión RECURSIVA con `CASO BASE` y `LLAMADA RECURSIVA` comentados; Merge Sort propio |
| A6 grafos | `src/grafos/Grafo.java` | Constructor `Grafo(Ambiente[], int[][])`, `int[] bfs(int origen, int destino)`, `int[] aEstrella(int origen, int destino)`, `int ultimosNodosExplorados()` (caminos con ids, incluidos origen y destino; arreglo vacío si no hay camino) | Lista de adyacencia propia, BFS con cola propia, A* real con f = g + h (heurística: distancia euclidiana entre coordenadas) |
| A7 árbol de decisión | `src/decision/ArbolDecision.java` | Constructor `ArbolDecision(Ambiente[], int[][])`, `NECESIDADES`, `Ambiente recomendar(int necesidad, int franja)`, `String explicacion()` | Árbol con nodos de decisión, ramas y hojas (no `if` anidados); `explicacion()` devuelve el camino recorrido |

## Datos compartidos (no cambiar sin avisar)

Están en `src/datos/DatosCampus.java`: 9 ambientes, 13 pasillos (matriz de distancias, `0` = sin pasillo) y matriz de afluencia 9 × 5.
Las coordenadas de los ambientes hacen que la distancia euclidiana sea una heurística **admisible** para A*
(cada pasillo mide al menos lo que mide la línea recta entre sus extremos).

## Cómo probar tu módulo

```text
javac -encoding UTF-8 -d out @fuentes.txt      (ver README, sección "Cómo ejecutar")
java -cp out Main                               (opción 9 = demostración del flujo completo)
```

- Los métodos que aún no tengas pueden seguir lanzando `UnsupportedOperationException`: `Main` avisa "el módulo ... aún no está implementado" y sigue funcionando. La opción 9 (demostración) solo corre completa cuando los cinco módulos estén listos.
- Caso de prueba útil para A6: ubicación **Auditorio**, destino **Laboratorio de sistemas** (necesidad "Usar un laboratorio"). La ruta más corta (A*) mide **145 m** (Auditorio, Cafetería, Biblioteca, Sala de estudio, Laboratorio). Una búsqueda BFS encuentra un camino de 4 tramos, que puede medir más.
- Caso para A7: necesidad "Estudiar" en la franja 4 (14:00-17:00) debe devolver **Sala de estudio** (70 % de afluencia contra 85 % de la Biblioteca); en la franja 5 devuelve **Biblioteca** (75 % contra 80 %).

## Flujo de trabajo con Git

1. Cada integrante crea una rama por actividad: `git checkout -b feature/a6-grafos`.
2. Commits pequeños y con mensaje claro: `A6: agrega BFS con cola propia`.
3. Antes de unir a `main`: compilar y correr la opción 9 del menú sin errores.
4. Unir con pull request o `git merge`; el dueño del repositorio revisa que `Main` siga compilando.
5. Cada uno debe tener commits propios: el historial es evidencia del criterio de seguimiento.
