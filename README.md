Game Tracker & Wishlist

Aplicación Android desarrollada en Kotlin con arquitectura MVVM, ViewBinding, Room y Retrofit para explorar ofertas de videojuegos desde la CheapShark API, consultar detalles y precios por tienda, y gestionar una lista de deseos (wishlist) local por usuario.

Características principales

Acceso por usuario (LoginActivity): gestión sencilla de sesión de usuario persistida en base de datos local con Room.

Panel principal (DashboardActivity): acceso rápido al catálogo de ofertas, la wishlist del usuario y el estado de su lista.

Catálogo paginado y buscador (CatalogoActivity): listado de ofertas con carga progresiva por páginas (scroll infinito) y búsqueda por título mediante la API de CheapShark (deals).

Detalle del juego y tiendas (DetalleActivity): consulta de información del juego, mínimo histórico y ofertas disponibles en distintas tiendas, con opción para añadir o quitar el título de la wishlist.

Lista de deseos (WishlistActivity): visualización y filtrado de los juegos guardados por el usuario en la base de datos local.

Arquitectura y tecnologías

Lenguaje: Kotlin

Arquitectura: MVVM (Activity + ViewModel + LiveData / Corrutinas)

Interfaz: XML Layouts, ViewBinding, RecyclerView y MaterialComponents (Theme.MaterialComponents.NoActionBar)

Red y serialización: Retrofit + Gson Converter (consumiendo https://www.cheapshark.com/api/1.0/)

Carga de imágenes: Coil

Persistencia local: Room (AppDatabase, UsuarioDao, WishlistDao)

Estructura del proyecto

app/src/main/java/com/example/gametrackerwishlist/
├── LoginActivity.kt / LoginViewModel.kt
├── DashboardActivity.kt / DashboardViewModel.kt
├── CatalogoActivity.kt / CatalogoViewModel.kt / CatalogoAdapter.kt
├── DetalleActivity.kt / DetalleViewModel.kt / TiendasAdapter.kt
├── WishlistActivity.kt / WishlistViewModel.kt / WishlistAdapter.kt
├── ApiJuegos.kt
├── AppBBDD.kt
├── JuegoOferta.kt / JuegoDetalle.kt / JuegoWishlist.kt / Usuario.kt
└── UsuarioDAO.kt / WishlistDao.kt


Requisitos y ejecución

Clona el repositorio y ábrelo en Android Studio.

Asegúrate de que el dispositivo o emulador tenga conexión a Internet (la aplicación consulta la API pública de CheapShark y descarga portadas).

Sincroniza Gradle y ejecuta el módulo app en un emulador o dispositivo físico Android.

Nota: los datos de ofertas, precios y disponibilidad de tiendas provienen de la API pública de CheapShark.
