
package com.example.ternak.ui.theme

import com.example.ternak.R

fun getHewanImage(nama: String, jenis: String): Int {
    val data = "$nama $jenis".lowercase()

    return when {
        "limousin" in data || "limusin" in data ->
            R.drawable.limusin

        "sapi" in data ->
            R.drawable.sapijantan

        "kambing" in data ->
            R.drawable.kambing

        "domba" in data ->
            R.drawable.domba

        "ayam" in data ->
            R.drawable.ayam

        "bebek" in data ->
            R.drawable.bebek

        "kelinci" in data ->
            R.drawable.kelinci

        "burung" in data || "puyuh" in data ->
            R.drawable.burung

        else -> android.R.drawable.ic_menu_gallery
    }
}
