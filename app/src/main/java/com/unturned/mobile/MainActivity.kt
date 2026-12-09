
package com.unturned.mobile

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.OpenableColumns
import android.widget.*

class MainActivity : Activity() {

    private lateinit var status: TextView
    private lateinit var fileList: LinearLayout

    private val selectedFiles = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 40, 28, 28)
        }

        val title = TextView(this).apply {
            text = "UNTURNED MOBILE"
            textSize = 26f
        }

        status = TextView(this).apply {
            text = "Converter v0.1 | ARMv7"
            textSize = 16f
        }

        val importButton = Button(this).apply {
            text = "IMPORTAR ARCHIVOS"
            setOnClickListener { openFiles() }
        }

        fileList = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val launchButton = Button(this).apply {
            text = "INICIAR JUEGO"
            isEnabled = false
            setOnClickListener {
                status.text = "El motor Android todavía no está disponible."
            }
        }

        root.addView(title)
        root.addView(status)
        root.addView(importButton)
        root.addView(fileList)
        root.addView(launchButton)

        setContentView(root)
    }

    private fun openFiles() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            type = "*/*"
            addCategory(Intent.CATEGORY_OPENABLE)
            putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true)
        }

        startActivityForResult(intent, 100)
    }

    @Deprecated("Legacy document picker callback")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode != 100 || resultCode != RESULT_OK || data == null)
            return

        val uris = mutableListOf<android.net.Uri>()

        data.clipData?.let {
            for (i in 0 until it.itemCount) {
                uris.add(it.getItemAt(i).uri)
            }
        } ?: data.data?.let { uris.add(it) }

        selectedFiles.clear()
        fileList.removeAllViews()

        for (uri in uris) {
            val name = contentResolver.query(
                uri, null, null, null, null
            )?.use { cursor ->
                val index = cursor.getColumnIndex(
                    OpenableColumns.DISPLAY_NAME
                )
                if (cursor.moveToFirst() && index >= 0)
                    cursor.getString(index)
                else "Archivo desconocido"
            } ?: "Archivo desconocido"

            selectedFiles.add(name)

            fileList.addView(TextView(this).apply {
                text = "• $name"
                textSize = 15f
                setPadding(0, 10, 0, 10)
            })
        }

        status.text = "Archivos seleccionados: ${selectedFiles.size}"
    }
}
