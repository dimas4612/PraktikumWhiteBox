package com.praktikum.whitebox.service;
import com.praktikum.whitebox.model.Produk;
import com.praktikum.whitebox.repository.RepositoryProduk;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
@DisplayName("Test Service Inventaris dengan Mocking")
public class ServiceInventarisTest {
    @Mock
    private RepositoryProduk mockRepositoryProduk;
    private ServiceInventaris serviceInventaris;
    private Produk produkTest;
    @BeforeEach
    void setUp() {
        serviceInventaris = new ServiceInventaris(mockRepositoryProduk);
        produkTest = new Produk("PROD001", "Laptop Gaming", "Elektronik",
                15000000, 10, 5);
    }
    @Test
    @DisplayName("Tambah produk berhasil - semua kondisi valid")
    void testTambahProdukBerhasil() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.empty());
        when(mockRepositoryProduk.simpan(produkTest)).thenReturn(true);
// Act
        boolean hasil = serviceInventaris.tambahProduk(produkTest);
// Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).cariByKode("PROD001");
        verify(mockRepositoryProduk).simpan(produkTest);
    }
    @Test
    @DisplayName("Tambah produk gagal - produk sudah ada")
    void testTambahProdukGagalSudahAda() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));

// Act
        boolean hasil = serviceInventaris.tambahProduk(produkTest);
// Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk).cariByKode("PROD001");
        verify(mockRepositoryProduk, never()).simpan(any(Produk.class));
    }
    @Test
    @DisplayName("Keluar stok berhasil - stok mencukupi")
    void testKeluarStokBerhasil() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001",
                5)).thenReturn(true);
// Act
        boolean hasil = serviceInventaris.keluarStok("PROD001", 5);
// Assert
        assertTrue(hasil);
        verify(mockRepositoryProduk).updateStok("PROD001", 5);
    }
    @Test
    @DisplayName("Keluar stok gagal - stok tidak mencukupi")
    void testKeluarStokGagalStokTidakMencukupi() {
// Arrange
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
// Act
        boolean hasil = serviceInventaris.keluarStok("PROD001", 15);
// Assert
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(),
                anyInt());
    }
    @Test
    @DisplayName("Hitung total nilai inventaris")
    void testHitungTotalNilaiInventaris() {
// Arrange
        Produk produk1 = new Produk("PROD001", "Laptop", "Elektronik",
                10000000, 2, 1);
        Produk produk2 = new Produk("PROD002", "Mouse", "Elektronik",
                500000, 5, 2);
        Produk produkNonAktif = new Produk("PROD003", "Keyboard",
                "Elektronik", 300000, 3, 1);
        produkNonAktif.setAktif(false);
        List<Produk> semuaProduk = Arrays.asList(produk1, produk2,
                produkNonAktif);
        when(mockRepositoryProduk.cariSemua()).thenReturn(semuaProduk);
// Act
        double totalNilai =
                serviceInventaris.hitungTotalNilaiInventaris();
// Assert
        double expected = (10000000 * 2) + (500000 * 5); // hanya produkaktif
        assertEquals(expected, totalNilai, 0.001);
        verify(mockRepositoryProduk).cariSemua();
    }
    @Test
    @DisplayName("Get produk stok menipis")
    void testGetProdukStokMenipis() {
// Arrange
        Produk produkStokAman = new Produk("PROD001", "Laptop",
                "Elektronik", 10000000, 10, 5);
        Produk produkStokMenipis = new Produk("PROD002", "Mouse",
                "Elektronik", 500000, 3, 5);
        List<Produk> produkMenipis =
                Collections.singletonList(produkStokMenipis);
        when(mockRepositoryProduk.cariProdukStokMenipis()).thenReturn(produkMenipis);
// Act
        List<Produk> hasil = serviceInventaris.getProdukStokMenipis();
// Assert
        assertEquals(1, hasil.size());
        assertEquals("PROD002", hasil.get(0).getKode());
        verify(mockRepositoryProduk).cariProdukStokMenipis();
    }

    // Tambah TestCase

    @Test
    @DisplayName("Tambah produk gagal karena produk tidak valid")
    void testTambahProdukGagal_ProdukTidakValid() {
        Produk produkTidakValid = new Produk("P1", "a", "b", 0, -1, -1);
        boolean hasil = serviceInventaris.tambahProduk(produkTidakValid);
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).simpan(any(Produk.class));
    }

    @Test
    @DisplayName("Hapus produk berhasil")
    void testHapusProdukBerhasil() {
        produkTest.setStok(0); // Stok harus 0 untuk bisa dihapus
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.hapus("PROD001")).thenReturn(true);
        boolean hasil = serviceInventaris.hapusProduk("PROD001");
        assertTrue(hasil);
        verify(mockRepositoryProduk).hapus("PROD001");
    }

    @Test
    @DisplayName("Hapus produk gagal karena kode tidak valid")
    void testHapusProdukGagal_KodeTidakValid() {
        boolean hasil = serviceInventaris.hapusProduk("P1");
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).hapus(anyString());
    }

    @Test
    @DisplayName("Hapus produk gagal karena produk tidak ditemukan")
    void testHapusProdukGagal_ProdukTidakDitemukan() {
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.empty());
        boolean hasil = serviceInventaris.hapusProduk("PROD001");
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).hapus(anyString());
    }

    @Test
    @DisplayName("Hapus produk gagal karena stok masih ada")
    void testHapusProdukGagal_StokMasihAda() {
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        boolean hasil = serviceInventaris.hapusProduk("PROD001");
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).hapus(anyString());
    }

    @Test
    @DisplayName("Cari produk by kode gagal karena kode tidak valid")
    void testCariProdukByKodeGagal_KodeTidakValid() {
        Optional<Produk> hasil = serviceInventaris.cariProdukByKode("P1");
        assertFalse(hasil.isPresent());
    }

    @Test
    @DisplayName("Cari produk by nama")
    void testCariProdukByNama() {
        when(mockRepositoryProduk.cariByNama("Laptop")).thenReturn(Collections.singletonList(produkTest));
        List<Produk> hasil = serviceInventaris.cariProdukByNama("Laptop");
        assertFalse(hasil.isEmpty());
        assertEquals("PROD001", hasil.get(0).getKode());
    }

    @Test
    @DisplayName("Cari produk by kategori")
    void testCariProdukByKategori() {
        when(mockRepositoryProduk.cariByKategori("Elektronik")).thenReturn(Collections.singletonList(produkTest));
        List<Produk> hasil = serviceInventaris.cariProdukByKategori("Elektronik");
        assertFalse(hasil.isEmpty());
        assertEquals("PROD001", hasil.get(0).getKode());
    }

    @Test
    @DisplayName("Update stok berhasil")
    void testUpdateStokBerhasil() {
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001", 20)).thenReturn(true);
        boolean hasil = serviceInventaris.updateStok("PROD001", 20);
        assertTrue(hasil);
        verify(mockRepositoryProduk).updateStok("PROD001", 20);
    }

    @Test
    @DisplayName("Update stok gagal karena input tidak valid")
    void testUpdateStokGagal_InputTidakValid() {
        assertFalse(serviceInventaris.updateStok("P1", 10)); // Kode invalid
        assertFalse(serviceInventaris.updateStok("PROD001", -1)); // Stok invalid
        verify(mockRepositoryProduk, never()).updateStok(anyString(), anyInt());
    }

    @Test
    @DisplayName("Update stok gagal karena produk tidak ditemukan")
    void testUpdateStokGagal_ProdukTidakDitemukan() {
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.empty());
        boolean hasil = serviceInventaris.updateStok("PROD001", 20);
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(), anyInt());
    }

    @Test
    @DisplayName("Keluar stok gagal karena input tidak valid")
    void testKeluarStokGagal_InputTidakValid() {
        assertFalse(serviceInventaris.keluarStok("P1", 5)); // Kode invalid
        assertFalse(serviceInventaris.keluarStok("PROD001", 0)); // Jumlah invalid
    }

    @Test
    @DisplayName("Keluar stok gagal karena produk tidak aktif")
    void testKeluarStokGagal_ProdukTidakAktif() {
        produkTest.setAktif(false);
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        boolean hasil = serviceInventaris.keluarStok("PROD001", 5);
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(), anyInt());
    }

    @Test
    @DisplayName("Masuk stok berhasil")
    void testMasukStokBerhasil() {
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        when(mockRepositoryProduk.updateStok("PROD001", 15)).thenReturn(true);
        boolean hasil = serviceInventaris.masukStok("PROD001", 5);
        assertTrue(hasil);
        verify(mockRepositoryProduk).updateStok("PROD001", 15);
    }

    @Test
    @DisplayName("Masuk stok gagal karena input tidak valid")
    void testMasukStokGagal_InputTidakValid() {
        assertFalse(serviceInventaris.masukStok("P1", 5)); // Kode invalid
        assertFalse(serviceInventaris.masukStok("PROD001", 0)); // Jumlah invalid
    }

    @Test
    @DisplayName("Masuk stok gagal karena produk tidak aktif")
    void testMasukStokGagal_ProdukTidakAktif() {
        produkTest.setAktif(false);
        when(mockRepositoryProduk.cariByKode("PROD001")).thenReturn(Optional.of(produkTest));
        boolean hasil = serviceInventaris.masukStok("PROD001", 5);
        assertFalse(hasil);
        verify(mockRepositoryProduk, never()).updateStok(anyString(), anyInt());
    }

    @Test
    @DisplayName("Get produk stok habis")
    void testGetProdukStokHabis() {
        Produk produkHabis = new Produk("PROD003", "Stok Habis", "Elektronik", 100, 0, 5);
        when(mockRepositoryProduk.cariProdukStokHabis()).thenReturn(Collections.singletonList(produkHabis));
        List<Produk> hasil = serviceInventaris.getProdukStokHabis();
        assertEquals(1, hasil.size());
        assertEquals("PROD003", hasil.get(0).getKode());
        verify(mockRepositoryProduk).cariProdukStokHabis();
    }

    @Test
    @DisplayName("Hitung total stok")
    void testHitungTotalStok() {
        Produk produk1 = new Produk("P001", "A", "Cat", 1, 10, 5);
        Produk produk2 = new Produk("P002", "B", "Cat", 1, 20, 5);
        when(mockRepositoryProduk.cariSemua()).thenReturn(Arrays.asList(produk1, produk2));
        int totalStok = serviceInventaris.hitungTotalStok();
        assertEquals(30, totalStok);
        verify(mockRepositoryProduk).cariSemua();
    }
}