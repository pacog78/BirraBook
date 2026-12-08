
# Birrabook

Birrabook es una aplicación móvil nativa para Android desarrollada en Java dentro del marco de la asignatura *Programación Dirigida por Eventos* (Grado en Ingeniería Informática UAX).
La aplicación permite a los amantes de la cerveza registrar, consultar, editar y eliminar su catálogo personal de cervezas de forma intuitiva y persistente.

---

## Tabla de Contenidos
1. [Descripción y Historias de Usuario](#descripción-y-historias-de-usuario)
2. [Funcionalidades Principales](#funcionalidades-principales)
3. [Estructura del Proyecto y Arquitectura](#estructura-del-proyecto-y-arquitectura)
4. [Componentes Técnicos y Patrones](#componentes-técnicos-y-patrones)
5. [Posibles Mejoras Futuras](#posibles-mejoras-futuras)
6. [Autor y Créditos](#autor-y-créditos)

---

## Descripción y Historias de Usuario

**Historia de usuario principal**: *"Como usuario aficionado a la cerveza, 
quiero disponer de una aplicación para registrar las cervezas que voy probando,
ver sus detalles (estilo, graduación, IBU, país), editar sus datos o eliminarlas
para mantener mi colección actualizada."*

---

## Funcionalidades Principales

* **Listado Principal (`MainActivity`)**: Muestra todas las cervezas guardadas en la base de datos local mediante un `ListView`, refrescándose automáticamente en el método del ciclo de vida `onResume()`.
* **Alta de Cerveza (`AnadirBirraActivity`)**: Formulario completo para capturar el nombre, tipo, nacionalidad, IBU, porcentaje de alcohol y descripción con validación de campos obligatorios.
* **Detalle, Edición y Borrado (`DetalleBirraActivity`)**: Permite ver la ficha completa de una cerveza, modificar sus campos o eliminarla de la base de datos mediante un diálogo modal de confirmación `AlertDialog`.
* **Navegación Ancestral**: Flecha superior de retorno (`←`) habilitada en la `ActionBar` para volver de manera intuitiva a la pantalla principal.
* **Menú de Opciones (`ActionBar`)**: Menú superior con acceso directo a la pantalla de alta y al diálogo con la información de *"Acerca de"*.

---

## Estructura del Proyecto y Arquitectura

El código está organizado siguiendo la estructura modular por paquetes recomendada para Android:

pacogonzalez.BirraBook/
├── activities/
│   ├── MainActivity.java           // Pantalla principal y listado
│   ├── AnadirBirraActivity.java     // Formulario de captura y alta
│   └── DetalleBirraActivity.java    // Ficha de detalle, edición y eliminación
├── db/
│   └── SqliteManager.java           // Gestor de base de datos SQLite (Singleton)
└── model/
    └── Birra.java                   // Entidad de modelo de datos


---

## Componentes Técnicos y Patrones

* **Persistencia Local (`SQLiteOpenHelper`)**: Gestión de la base de datos SQLite (`birras.db`) parametrizando las consultas CRUD (`addBirra`, `getBirra`, `getAllBirras`, `updateBirra`, `deleteBirra`) para garantizar la integridad de los datos.
* **Patrón Singleton**: Instancia única y compartida de `SqliteManager` en toda la aplicación para evitar fugas de memoria y conflictos de apertura de la base de datos.
* **Navegación con `Intents` Explícitos**: Comunicación y paso de datos clave (`BIRRA_ID`) entre actividades.
* **Gestión del Ciclo de Vida**: Sincronización automática de datos en `onResume()` para reflejar los cambios realizados en las pantallas secundarias al volver a la actividad principal.

---

## Posibles Mejoras Futuras

* **Migración a Room y LiveData/ViewModel**: Implementar el patrón reactivo MVVM para separar aún más la lógica de negocio y gestionar de forma asíncrona las consultas en hilos secundarios.
* **Adaptador Personalizado (`ArrayAdapter`)**: Diseñar un `layout` personalizado para cada fila del `ListView` que incluya la bandera del país de origen y un icono distintivo por tipo de cerveza.
* **Búsqueda y Filtros**: Incorporar un `SearchView` en la `ActionBar` para buscar cervezas por nombre o filtrarlas por estilo (IPA, Stout, Lager, etc.).
* **Internacionalización**: Soporte multilingüe centralizado en ficheros `strings.xml` para español e inglés.

---

## Autor

* **Alumno**: Francisco José González Moreno
* **Asignatura**: Programación Dirigida por Eventos (PDE)
* **Grado**: Ingeniería Informática — Universidad Alfonso X el Sabio (UAX)
