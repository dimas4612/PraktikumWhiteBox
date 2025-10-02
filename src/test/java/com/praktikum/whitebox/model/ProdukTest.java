package com.praktikum.whitebox.model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;
@DisplayName("Test Class Produk - White Box Testing")
public class ProdukTest {
    private Produk produk;
    @BeforeEach
    void setUp() {
        produk = new Produk("PROD001",
                "Laptop Gaming",
                "Elektronik",
                15000000,
                10,
                5);
    }
    @Test
    @DisplayName("Test status stok - stok aman")
    void testStokAman() {
        produk.setStok(10);
        produk.setStokMinimum(5);
        assertTrue(produk.isStokAman());
        assertFalse(produk.isStokMenipis());
        assertFalse(produk.isStokHabis());
    }
    @Test
    @DisplayName("Test status stok - stok menipis")
    void testStokMenipis() {
        produk.setStok(5);
        produk.setStokMinimum(5);
        assertFalse(produk.isStokAman());
        assertTrue(produk.isStokMenipis());
        assertFalse(produk.isStokHabis());
    }
    @Test
    @DisplayName("Test status stok - stok habis")
    void testStokHabis() {
        produk.setStok(0);
        produk.setStokMinimum(5);
        assertFalse(produk.isStokAman());
        assertFalse(produk.isStokMenipis());
        assertTrue(produk.isStokHabis());
    }
    //Anotasi untuk menjalankan tes dengan berbagai parameter
    @ParameterizedTest
    @DisplayName("Test kurangi stok dengan berbagai nilai")
//Anotasi untuk menyediakan data parameterized test dari sumber CSV
    @CsvSource({
            "5, 5", // kurangi 5 dari 10, sisa 5
            "3, 7", // kurangi 3 dari 10, sisa 7
            "10, 0" // kurangi semua stok
    })
    void testKurangiStokValid(int jumlah, int expectedStok) {
        produk.kurangiStok(jumlah);
        assertEquals(expectedStok, produk.getStok());
    }
    @Test
    @DisplayName("Test kurangi stok - jumlah negatif")
    void testKurangiStokNegatif() {
        Exception exception =
                assertThrows(IllegalArgumentException.class, () -> {
                    produk.kurangiStok(-5);
                });
        assertEquals("Jumlah harus positif", exception.getMessage());
    }
    @Test
    @DisplayName("Test kurangi stok - stok tidak mencukupi")
    void testKurangiStokTidakMencukupi() {
        Exception exception =
                assertThrows(IllegalArgumentException.class, () -> {
                    produk.kurangiStok(15);
                });
        assertEquals("Stok tidak mencukupi", exception.getMessage());
    }
    @Test
    @DisplayName("Test tambah stok valid")
    void testTambahStokValid() {
        produk.tambahStok(5);
        assertEquals(15, produk.getStok());
    }
    @Test
    @DisplayName("Test tambah stok - jumlah negatif")
    void testTambahStokNegatif() {
        Exception exception =
                assertThrows(IllegalArgumentException.class, () -> {
                    produk.tambahStok(-5);
                });
        assertEquals("Jumlah harus positif", exception.getMessage());
    }
    //Anotasi untuk menjalankan tes dengan berbagai parameter
    @ParameterizedTest
    @DisplayName("Test hitung total harga")
//Anotasi untuk menyediakan data parameterized test dari sumber CSV
    @CsvSource({
            "1, 15000000",
            "2, 30000000",

            "5, 75000000"
    })
    void testHitungTotalHarga(int jumlah, double expectedTotal) {
        double total = produk.hitungTotalHarga(jumlah);
        assertEquals(expectedTotal, total, 0.001);
    }
    @Test
    @DisplayName("Test hitung total harga - jumlah negatif")
    void testHitungTotalHargaNegatif() {
        Exception exception =
                assertThrows(IllegalArgumentException.class, () -> {
                    produk.hitungTotalHarga(-1);
                });
        assertEquals("Jumlah harus positif", exception.getMessage());
    }
    @Test
    @DisplayName("Test equals dan hashCode")
    void testEqualsAndHashCode() {
        Produk produk1 = new Produk("PROD001", "Laptop", "Elektronik",
                1000000, 5, 2);
        Produk produk2 = new Produk("PROD001", "Laptop Baru",
                "Elektronik", 1200000, 3, 1);
        Produk produk3 = new Produk("PROD002", "Mouse", "Elektronik",
                50000, 10, 5);
        assertEquals(produk1, produk2); // kode sama
        assertNotEquals(produk1, produk3); // kode berbeda
        assertEquals(produk1.hashCode(), produk2.hashCode());
    }

    // Tambah TestCase

    @Test
    @DisplayName("Test konstruktor default dan setter/getter")
    void testDefaultConstructorAndSetters() {
        Produk produkBaru = new Produk();
        produkBaru.setKode("PROD002");
        produkBaru.setNama("Mouse Gaming");
        produkBaru.setKategori("Aksesoris");
        produkBaru.setHarga(500000);
        produkBaru.setStok(20);
        produkBaru.setStokMinimum(10);
        produkBaru.setAktif(false);

        assertEquals("PROD002", produkBaru.getKode());
        assertEquals("Mouse Gaming", produkBaru.getNama());
        assertEquals("Aksesoris", produkBaru.getKategori());
        assertEquals(500000, produkBaru.getHarga());
        assertEquals(20, produkBaru.getStok());
        assertEquals(10, produkBaru.getStokMinimum());
        assertFalse(produkBaru.isAktif());
    }

    @Test
    @DisplayName("Test kurangi stok dengan jumlah nol")
    void testKurangiStokDenganJumlahNol() {
        assertThrows(IllegalArgumentException.class, () -> {
            produk.kurangiStok(0);
        }, "Jumlah harus positif");
    }

    @Test
    @DisplayName("Test tambah stok dengan jumlah nol")
    void testTambahStokDenganJumlahNol() {
        assertThrows(IllegalArgumentException.class, () -> {
            produk.tambahStok(0);
        }, "Jumlah harus positif");
    }

    @Test
    @DisplayName("Test hitung total harga dengan jumlah nol")
    void testHitungTotalHargaDenganJumlahNol() {
        assertThrows(IllegalArgumentException.class, () -> {
            produk.hitungTotalHarga(0);
        }, "Jumlah harus positif");
    }

    @Test
    @DisplayName("Test metode equals dengan objek null dan kelas berbeda")
    void testEqualsWithNullAndDifferentClass() {
        assertNotEquals(produk, null);
        assertNotEquals(produk, new Object());
    }

    @Test
    @DisplayName("Test metode toString")
    void testToString() {
        String expected = "Produk{" +
                "kode='" + produk.getKode() + '\'' +
                ", nama='" + produk.getNama() + '\'' +
                ", kategori='" + produk.getKategori() + '\'' +
                ", harga=" + produk.getHarga() +
                ", stok=" + produk.getStok() +
                ", stokMinimum=" + produk.getStokMinimum() +
                ", aktif=" + produk.isAktif() +
                '}';
        assertEquals(expected, produk.toString());
    }
}