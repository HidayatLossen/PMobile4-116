package hidayatlossen.post4_116

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Penduduk(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nik: String,
    val nama: String,
    val kabupaten: String,
    val kecamatan: String,
    val desa: String,
    val rt: Int,
    val rw: Int,
    val jenisKelamin: String,
    val statusPernikahan: String
)
