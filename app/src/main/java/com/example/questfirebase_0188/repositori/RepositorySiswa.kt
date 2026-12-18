package com.example.questfirebase_0188.repositori

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun getStatusSiswa(id: Long): Siswa?
    suspend fun editSatuSiswa(id: Long, siswa: Siswa)
    suspend fun hapusSatuSiswa(id: Long)
}
class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    override suspend fun getDataSiswa(): List<siswa> {
        return try {
            collection.get().await().documents.map { doc ->
                Siswa {
                    id = doc.getLong("id") ?: 0,
                    nama = doc.getString("nama") ?: "",
                    alamat = doc getString("alamat") ?: "",
                    telpon = doc.getString("telpon") ?: ""
                }
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

}

