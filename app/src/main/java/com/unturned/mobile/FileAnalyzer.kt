
package com.unturned.mobile

object FileAnalyzer {

    fun analyze(fileName: String): String {
        return when (fileName.substringAfterLast(".", "").lowercase()) {
            "dat" -> "Datos del juego"
            "assets" -> "Recursos Unity"
            "bundle" -> "Paquete de recursos"
            "dll" -> "Biblioteca de Windows"
            "exe" -> "Ejecutable de Windows"
            "png", "jpg", "jpeg" -> "Imagen"
            "ogg", "wav", "mp3" -> "Audio"
            "unity3d" -> "Paquete Unity"
            else -> "Formato desconocido"
        }
    }
}
