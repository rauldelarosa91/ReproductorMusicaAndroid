# 🎧 Simple Music Player
Un reproductor de audio ligero y minimalista para Android que permite gestionar listas de reproducción locales con una interfaz limpia.

---

## 🌟 Funcionalidades Principales

* **Control Total:** Botones de Reproducir, Pausar, Anterior y Siguiente.
* **Barra de Progreso (SeekBar):** Visualización del tiempo transcurrido y posibilidad de adelantar/atrasar la pista manualmente.
* **Gestión de Recursos:** Carga de archivos de audio desde la carpeta `raw` de la aplicación.
* **Modo Background:** Mantiene la reproducción activa mientras navegas por la app (si implementaste Services).

## 🛠️ Detalles Técnicos

* **Lenguaje:** Kotlin
* **API de Audio:** `MediaPlayer` de Android para el manejo del flujo de sonido.
* **Interfaz:** Diseñada con `Material Components` para asegurar botones táctiles cómodos.
* **Optimización:** Gestión eficiente de la memoria para evitar fugas al detener la música.

## 📂 Organización del Código

* **`MusicController`**: Clase dedicada a la lógica de reproducción (start, pause, stop).
* **`res/raw`**: Directorio donde se alojan las pistas de audio de muestra.
* **`MainActivity`**: Manejo de los eventos de la interfaz de usuario y actualización de la barra de progreso.

## ⚙️ Instalación y Uso

1. Clonar el repositorio: `git clone https://github.com/TU_USUARIO/SimpleMusicPlayer.git`
2. Abrir en **Android Studio**.
3. Ejecutar y seleccionar cualquier pista de la lista para comenzar la experiencia auditiva.

---
📧 *Proyecto desarrollado para demostrar el manejo de estados y flujos de medios en Android.*