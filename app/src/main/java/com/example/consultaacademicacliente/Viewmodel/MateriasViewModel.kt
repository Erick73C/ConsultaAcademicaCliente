package com.example.consultaacademicacliente.Viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.compose.runtime.mutableStateListOf
import com.example.consultaacademicacliente.data.Materia

class MateriasViewModel(application: Application) : AndroidViewModel(application) {

    private val URI_PROVIDER = Uri.parse(
        "content://com.example.sicenet.provider/carga_academica"
    )

    var materias = mutableStateListOf<Materia>()
        private set

    fun cargarMaterias() {

        val resolver = getApplication<Application>().contentResolver

        val cursor = resolver.query(
            URI_PROVIDER,
            null,
            null,
            null,
            null
        )

        cursor?.let {

            materias.clear()

            while (it.moveToNext()) {

                val materia = it.getString(it.getColumnIndexOrThrow("nombreMateria"))
                val grupo = it.getString(it.getColumnIndexOrThrow("grupo"))

                materias.add(
                    Materia(
                        nombre = materia,
                        grupo = grupo
                    )
                )
            }

            it.close()
        }
    }
}