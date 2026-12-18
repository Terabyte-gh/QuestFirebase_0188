package com.example.questfirebase_0188.modeldata

data class Siswa(
    val id: Long = 0,
    val name: String = "",
    val alamat: String = "",
    val telpon: String = ""
)

data class DetailSiswa(
    val id: Long = 0,
    val name: String = "",
    val alamat: String = "",
    val telpon: String = ""
)
fun DetailSiswa.toDataSiswa(): Siswa = Siswa(id, name, alamat, telpon)
fun Siswa.toDetailSiswa(): DetailSiswa = DetailSiswa(id, name, alamat, telpon)

data class UIStateSiswa(
    val detailSiswa: DetailSiswa= DetailSiswa(),
    val iEntryValid: Boolean = false
)