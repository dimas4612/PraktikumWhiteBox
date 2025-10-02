package com.praktikum.whitebox.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Test Class Kategori")
public class KategoriTest {

    private Kategori kategori;

    @BeforeEach
    void setUp() {
        kategori = new Kategori("CAT001", "Elektronik", "Perangkat Elektronik Konsumen");
    }

    @Test
    @DisplayName("Test konstruktor default dan setter/getter")
    void testDefaultConstructorAndSetters() {
        Kategori kategoriBaru = new Kategori();
        kategoriBaru.setKode("CAT002");
        kategoriBaru.setNama("Pakaian");
        kategoriBaru.setDeskripsi("Pakaian Pria dan Wanita");
        kategoriBaru.setAktif(false);

        assertEquals("CAT002", kategoriBaru.getKode());
        assertEquals("Pakaian", kategoriBaru.getNama());
        assertEquals("Pakaian Pria dan Wanita", kategoriBaru.getDeskripsi());
        assertFalse(kategoriBaru.isAktif());
    }

    @Test
    @DisplayName("Test konstruktor berparameter dan getter")
    void testParameterizedConstructorAndGetters() {
        assertEquals("CAT001", kategori.getKode());
        assertEquals("Elektronik", kategori.getNama());
        assertEquals("Perangkat Elektronik Konsumen", kategori.getDeskripsi());
        assertTrue(kategori.isAktif());
    }

    @Test
    @DisplayName("Test equals dan hashCode")
    void testEqualsAndHashCode() {
        Kategori kategori2 = new Kategori("CAT001", "Elektronik Lain", null);
        Kategori kategori3 = new Kategori("CAT003", "Buku", "Buku Edukasi");

        assertEquals(kategori, kategori2); // Kode sama
        assertNotEquals(kategori, kategori3); // Kode berbeda
        assertEquals(kategori.hashCode(), kategori2.hashCode());
        assertNotEquals(kategori.hashCode(), kategori3.hashCode());

        // Test dengan objek null dan kelas berbeda
        assertNotEquals(kategori, null);
        assertNotEquals(kategori, new Object());
    }

    @Test
    @DisplayName("Test self-equality")
    void testSelfEquality() {
        assertEquals(kategori, kategori);
    }

    @Test
    @DisplayName("Test metode toString")
    void testToString() {
        String expected = "Kategori{" +
                "kode='" + kategori.getKode() + '\'' +
                ", nama='" + kategori.getNama() + '\'' +
                ", deskripsi='" + kategori.getDeskripsi() + '\'' +
                ", aktif=" + kategori.isAktif() +
                '}';
        assertEquals(expected, kategori.toString());
    }
}