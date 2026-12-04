package com.example.pertemuan11

import com.example.pertemuan11.modeldata.DataSiswa
import com.example.pertemuan11.modeldata.DetailSiswa
import com.example.pertemuan11.modeldata.toDataSiswa
import com.example.pertemuan11.modeldata.toDetailSiswa
import com.example.pertemuan11.modeldata.toUiStateSiswa
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit test lokal untuk memverifikasi mapper model DataSiswa.
 */
class ExampleUnitTest {
    @Test
    fun detailSiswa_toDataSiswa_mapsAllFields() {
        val detail = DetailSiswa(id = 7, nama = "Budi", alamat = "Yogyakarta", telpon = "08123456789")
        val data = detail.toDataSiswa()

        assertEquals(7, data.id)
        assertEquals("Budi", data.nama)
        assertEquals("Yogyakarta", data.alamat)
        assertEquals("08123456789", data.telpon)
    }

    @Test
    fun dataSiswa_toUiStateSiswa_mapsFieldsAndValidity() {
        val data = DataSiswa(id = 3, nama = "Siti", alamat = "Sleman", telpon = "08987654321")
        val uiState = data.toUiStateSiswa(isEntryValid = true)

        assertTrue(uiState.isEntryValid)
        assertEquals(data.toDetailSiswa(), uiState.detailSiswa)
    }
}
