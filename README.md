# Evento Evaluativo #3: Lista Doblemente Enlazada (Java)

Este proyecto implementa una lista doblemente enlazada usando una única clase `Nodo` (tipo `Object`) y un menú interactivo basado en `JOptionPane` para gestionar todas las operaciones solicitadas.

Incluye:
- Inserción al inicio y al final
- Impresión desde cabeza (→) y desde cola (←)
- Búsqueda por ID
- Inserción antes/después de un ID de referencia
- Eliminación por ID, al inicio y al final
- Vaciado (liberar) y tamaño de la lista
- Validaciones de entradas de usuario y de lista vacía

La lista usa exclusivamente la clase `ListaDoble` provista/derivada del material (sin `ArrayList` u otras estructuras de Java). Cada `Nodo` almacena un `Object`. Para soportar “búsqueda por ID”, el objeto almacenado debe exponer un identificador accesible; para ello se provee la interfaz `Identificable` y la clase de ejemplo `Elemento` (puede adaptar el modelo al tipo usado en su Pila del evento anterior, manteniendo `Object` en `Nodo`).

## Estructura del proyecto

```
src/
  edu/evaluacion/listadoble/
    Identificable.java     # Contrato para objetos con getId()
    Elemento.java          # Ejemplo de modelo con id/nombre/descripcion
    Nodo.java              # Nodo unificado (simple/doble), dato=Object
    ListaDoble.java        # Implementación de lista doble con operaciones
    ManejoListaDoble.java  # Capa de validación e I/O con JOptionPane
    Main.java              # Menú interactivo con JOptionPane
index.html                 # Página informativa para despliegue en Vercel
vercel.json                # Configuración de despliegue estático
```

## Requisitos
- JDK 8 o superior

## Compilación y ejecución (local)

Desde la raíz del proyecto:

```bash
# Compilar (generará .class en ./out)
javac -d out $(find src -name "*.java")

# Ejecutar
java -cp out edu.evaluacion.listadoble.Main
```

Nota: En entornos sin interfaz gráfica, `JOptionPane` puede requerir un entorno con soporte gráfico.

## Empaquetar JAR (opcional)
Si dispone de `jar` en su entorno, puede crear un JAR ejecutable:

```bash
# Crear manifiesto
printf "Main-Class: edu.evaluacion.listadoble.Main\n" > MANIFEST.MF

# Empaquetar
jar cfm public/app.jar MANIFEST.MF -C out .
```
Luego, puede distribuir `public/app.jar`.

## Validaciones implementadas
- Verificación de lista vacía antes de imprimir/eliminar
- Ingreso robusto de enteros (ID) y textos no vacíos
- Inserciones antes/después solamente si existe el ID de referencia

## Opciones del menú (JOptionPane)
1. Insertar al inicio
2. Insertar al final
3. Imprimir desde cabeza
4. Imprimir desde cola
5. Buscar por ID
6. Insertar ANTES de ID
7. Insertar DESPUÉS de ID
8. Eliminar por ID
9. Eliminar al inicio
10. Eliminar al final
11. Vaciar lista
12. Mostrar tamaño
0. Salir

## Despliegue (Vercel)
Este repositorio incluye un sitio estático con instrucciones en:

- Producción: https://agentic-98478eb4.vercel.app

El despliegue usa `index.html` y `vercel.json` (estático). Si genera `public/app.jar`, quedará disponible en `/public/app.jar`.

## Adaptación al tipo de datos de su Pila
- Mantenga `Nodo` con `Object`.
- Asegure que su objeto implementa `Identificable` (o provea un `getId()` compatible) para búsquedas por ID.
- Puede reemplazar `Elemento` por su propio tipo del evento anterior, sin cambiar la firma de `Nodo`.
