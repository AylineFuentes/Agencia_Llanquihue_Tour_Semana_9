# Agencia_Llanquihue_Tour_Semana_9

## Descripción
Proyecto en Java enfocado en el desarrollo orientado a objetos para la Evaluación Final Transversal (EFT) de la asignatura *Desarrollo Orientado a Objetos I* (Duoc UC). El sistema digitaliza la gestión básica de la agencia **Llanquihue Tour**, integrando encapsulamiento, composición, validación mediante excepciones personalizadas, herencia, polimorfismo con validación de tipos (`instanceof`), interfaces, colecciones dinámicas (`ArrayList`) y carga de datos desde archivos externos (`.txt`). En esta versión se utiliza la interfaz `Registrable` como contrato común para gestionar de forma unificada los recursos operativos de la empresa (guías turísticos, vehículos y colaboradores externos) y sus servicios turísticos, permitiendo visualizar registros, agregar nuevos guías con validación de RUT, buscar servicios por nombre y generar un resumen polimórfico por tipo desde un menú interactivo en consola.

## Estructura
### `cl.duoc.llanquihuetour.model`
- `Registrable`: Interfaz que define el contrato de comportamiento común mediante el método `mostrarDatos()`.
- `Rut`: Clase de apoyo que encapsula y valida el formato del RUT (con guion y largo mínimo), lanzando `RutInvalidoException` si no cumple las reglas.
- `Direccion`: Clase que encapsula calle y ciudad, utilizada mediante composición en guías y colaboradores.
- `RecursoAgencia`: Superclase abstracta que implementa `Registrable` y agrupa el atributo base (`nombre`) de los recursos internos y externos de la agencia.
- `GuiaTuristico`: Subclase que hereda de `RecursoAgencia`, compone `Rut` y `Direccion`, incorpora su idioma principal e implementa `mostrarDatos()`.
- `Vehiculo`: Subclase que hereda de `RecursoAgencia`, incorpora patente y capacidad de pasajeros, e implementa `mostrarDatos()`.
- `ColaboradorExterno`: Subclase que hereda de `RecursoAgencia`, compone `Rut` y `Direccion`, incorpora el rubro de servicio e implementa `mostrarDatos()`.
- `ServicioTuristico`: Superclase abstracta base de los tours que implementa `Registrable` y agrupa los atributos comunes (`nombre`, `precio`, `horas`).
- `RutaGastronomica`: Subclase que hereda de `ServicioTuristico`, incorpora su plato principal y sobrescribe `mostrarDatos()`.
- `PaseoLacustre`: Subclase que hereda de `ServicioTuristico`, incorpora el tipo de embarcación y sobrescribe `mostrarDatos()`.
- `ExcursionCultural`: Subclase que hereda de `ServicioTuristico`, incorpora el lugar destacado y sobrescribe `mostrarDatos()`.

### `cl.duoc.llanquihuetour.data`
- `GestorEntidades`: Clase encargada de almacenar instancias de guías, colaboradores y vehículos en una colección genérica `ArrayList<Registrable>`, cargarlos desde `entidades.txt`, recorrerlos mediante `for-each` y utilizar `instanceof` para contar cuántos registros hay de cada tipo.
- `GestorServicios`: Clase encargada de gestionar el catálogo de tours en un `ArrayList<ServicioTuristico>`, cargarlos desde `servicios.txt`, listarlos y filtrarlos por nombre.

### `cl.duoc.llanquihuetour.utils`
- `LectorArchivos`: Clase utilitaria que lee los archivos `.txt` línea por línea usando `BufferedReader` y separa los datos por punto y coma (`;`).
- `RutInvalidoException`: Excepción personalizada utilizada para validar el ingreso correcto del RUT.

### `cl.duoc.llanquihuetour.ui`
- `Main`: Punto de entrada del programa que carga los archivos de prueba e inicia un menú interactivo por consola con manejo de errores (`try/catch`) para evitar caídas ante opciones inválidas.

### `src/main/resources`
- `entidades.txt`: Archivo de texto con datos de prueba de guías, colaboradores y vehículos.
- `servicios.txt`: Archivo de texto con datos de prueba de paseos lacustres, excursiones culturales y rutas gastronómicas.

## Instrucciones de uso
- Abre el proyecto en IntelliJ IDEA y ejecuta la clase `Main`.

## Autor
Ayline Fuentes.
