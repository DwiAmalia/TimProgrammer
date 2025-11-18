package com.adnan.bph.database

import com.adnan.bph.R
import com.adnan.bph.model.ListModel

object Data {
    private val database = arrayOf(
        arrayOf(
            "Rangkas Andreansyah",
            "S1",
            "Analisis",
            "Menguraikan suatu masalah atau objek menjadi bagian-bagian yang lebih kecil. Memahami hubungan antar bagian tersebut. Menilai pola, penyebab, atau struktur di balik suatu fenomena dan Memberikan dasar untuk pengambilan keputusan, perencanaan, atau pemecahan masalah.isasi dengan baik dan bijaksana. Mengkoordinasi semua rapat pengurus. Menetapkan kebijaksanaan yang telah dipersiapkan dan direncanakan dalam keputusan bersama mengambil keputusan dan mengawasi keseluruhan progja himpunan menjadi muka terdepan di himpunan",

         R.drawable.rangkas
        ),
        arrayOf(
            "Aan Sanova",
            "S1",
            "Frontend",
            "Membangun tampilan antarmuka pengguna (UI), Mengatur interaksi pengguna (UX), dan Menghubungkan tampilan dengan data dari backend",
          R.drawable.aan
        ),
        arrayOf(
            "Dwi Amalia",
            "S1",
            "Mobile Developer",
            "Membangun aplikasi mobile, Mengimplementasikan desain UI/UX, dan Menghubungkan aplikasi dengan backend",
          R.drawable.dwi
        ),
        arrayOf(
            "Susi",
            "S1",
            "Backend",
            "Membangun dan mengelola server, Merancang dan mengelola database, dan Membuat API (Application Programming Interface) ",
          R.drawable.susi
        ),
        arrayOf(
            "Agus Prasetio",
            "S1",
            "Database Administrator",
            "Mengelola dan mengatur database",
            R.drawable.agus
        ),
        arrayOf(
            "Gayu Gumilar",
            "S2",
            "CyberSecurity",
            "Melakukan keamanan pada server dan menjaga dari serangan baik melalui dos dan jaringan",
           R.drawable.gayu
        ),

    )

    val listData: ArrayList<ListModel>
        get(){
            val list = ArrayList<ListModel>()
            for (data in database) {
                val listModel = ListModel()
                listModel.nama = data[0] as String
                listModel.tahun = data[1] as String
                listModel.jabatan = data[2] as String
                listModel.bio = data[3] as String
                listModel.pic = data[4] as Int


                list.add(listModel)
            }
            return list
        }
}