# Registro de cambios de iTube

Cambios destacados de **iTube**.

## 1.17.3 — 2026-12-18

### Correcciones y mejoras
- **Navegación por gestos en Shorts:** Corregido el salto al Short anterior y siguiente en el feed de Shorts (con paginación automática al final) evitando que los gestos devuelvan al modo en ventana.
- **Carga más rápida de Shorts:** Precarga inmediata del siguiente Short y de su fuente DASH incluso con el bucle de Shorts activo, junto con miniaturas verticales en caché.
- **Animaciones de reproducción en Shorts:** Eliminado el destello inicial de la página de reproducción, conservada la proporción vertical en la apertura y añadidas transiciones direccionales entre Shorts.

## 1.17.2 — 2026-12-18

### Cambios y novedades
- **Pestaña de Shorts y tarjetas verticales:** Añadida la pestaña Shorts en la barra inferior con cuadrícula vertical de 2 columnas e iconos dedicados.
- **Reproducción y gestos en Shorts:** Deslizamiento vertical para pasar al siguiente o anterior Short, pantalla completa automática y reproducción continua adaptada a Shorts.
- **Cabecera de la pestaña Tú:** Añadido el selector de `Cuentas` y el botón de Ajustes en la barra superior de la pestaña Tú.
- **Corrección de la pestaña Videojuegos:** Actualizado el identificador del feed de Videojuegos para cargar la categoría correctamente.

## 1.17.1 — 2026-12-01

### Cambios y novedades
- **Identidad y firma de iTube:** Usa el ID de aplicación `com.itube.android`, cabecera `[i]Tube` e icono adaptativo propio.
- **Diseño inspirado en iOS:** Barra superior plegable, chips tipo cápsula, miniaturas a ancho completo en vertical, guardado rápido en Ver más tarde y barra inferior flotante.
- **Gestos por defecto:** Deslizamiento vertical para pantalla completa y horizontal para buscar activos; gestos de volumen y brillo desactivados por defecto.
- **Estabilidad del decodificador:** Los fallos de inicio del decodificador aplican respaldo solo al vídeo actual sin alterar la calidad elegida.
