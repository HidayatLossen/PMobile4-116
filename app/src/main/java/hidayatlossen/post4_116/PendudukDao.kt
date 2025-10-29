package hidayatlossen.post4_116

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PendudukDao {
    @Insert
    fun insert(data: Penduduk)

    @Query("DELETE FROM penduduk")
    fun deleteAll()

    @Query("SELECT * FROM penduduk ORDER BY id ASC")
    fun getAllPenduduk(): LiveData<List<Penduduk>>
}