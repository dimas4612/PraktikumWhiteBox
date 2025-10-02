package com.praktikum.whitebox.util;

import com.praktikum.whitebox.model.Kategori;
import com.praktikum.whitebox.model.Produk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Test Class ValidationUtils")
public class ValidationUtilsTest {

    @ParameterizedTest
    @ValueSource(strings = {"PROD1", "ABC1234567", "12345"})
    @DisplayName("Test kode produk valid")
    void testIsValidKodeProduk_Valid(String kode) {
        assertTrue(ValidationUtils.isValidKodeProduk(kode));
    }

    @ParameterizedTest
    @ValueSource(strings = {"P1", "PROD-123", "PRODTOOOOOOLONG", ""})
    @DisplayName("Test kode produk tidak valid")
    void testIsValidKodeProduk_Invalid(String kode) {
        assertFalse(ValidationUtils.isValidKodeProduk(kode));
    }

    @Test
    @DisplayName("Test kode produk null")
    void testIsValidKodeProduk_Null() {
        assertFalse(ValidationUtils.isValidKodeProduk(null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Laptop", "Buku Tulis Ukuran A5"})
    @DisplayName("Test nama valid")
    void testIsValidNama_Valid(String nama) {
        assertTrue(ValidationUtils.isValidNama(nama));
    }

    @ParameterizedTest
    @ValueSource(strings = {"LG", ""})
    @DisplayName("Test nama tidak valid")
    void testIsValidNama_Invalid(String nama) {
        assertFalse(ValidationUtils.isValidNama(nama));
    }

    @Test
    @DisplayName("Test nama null")
    void testIsValidNama_Null() {
        assertFalse(ValidationUtils.isValidNama(null));
    }

    @ParameterizedTest
    @CsvSource({"1000.0, true", "0.0, false", "-100.0, false"})
    @DisplayName("Test validasi harga")
    void testIsValidHarga(double harga, boolean expected) {
        assertEquals(expected, ValidationUtils.isValidHarga(harga));
    }

    @ParameterizedTest
    @CsvSource({"10, true", "0, true", "-1, false"})
    @DisplayName("Test validasi stok")
    void testIsValidStok(int stok, boolean expected) {
        assertEquals(expected, ValidationUtils.isValidStok(stok));
    }

    @ParameterizedTest
    @CsvSource({"5, true", "0, true", "-1, false"})
    @DisplayName("Test validasi stok minimum")
    void testIsValidStokMinimum(int stokMinimum, boolean expected) {
        assertEquals(expected, ValidationUtils.isValidStokMinimum(stokMinimum));
    }

    @ParameterizedTest
    @CsvSource({"1, true", "0, false", "-1, false"})
    @DisplayName("Test validasi kuantitas")
    void testIsValidKuantitas(int kuantitas, boolean expected) {
        assertEquals(expected, ValidationUtils.isValidKuantitas(kuantitas));
    }

    @ParameterizedTest
    @CsvSource({"0.0, true", "50.5, true", "100.0, true", "-0.1, false", "100.1, false"})
    @DisplayName("Test validasi persentase")
    void testIsValidPersentase(double persentase, boolean expected) {
        assertEquals(expected, ValidationUtils.isValidPersentase(persentase));
    }

    @Test
    @DisplayName("Test produk valid")
    void testIsValidProduk_Valid() {
        Produk produk = new Produk("P001", "Valid Product", "Category", 100, 10, 5);
        assertTrue(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("Test produk tidak valid karena null")
    void testIsValidProduk_Null() {
        assertFalse(ValidationUtils.isValidProduk(null));
    }

    @Test
    @DisplayName("Test produk tidak valid karena field tidak valid")
    void testIsValidProduk_InvalidField() {
        Produk produk = new Produk("P1", "Invalid", "Cat", 100, 10, 5); // Kode invalid
        assertFalse(ValidationUtils.isValidProduk(produk));
    }

    @Test
    @DisplayName("Test kategori valid")
    void testIsValidKategori_Valid() {
        Kategori kategori = new Kategori("C001", "Valid Category", "Description");
        assertTrue(ValidationUtils.isValidKategori(kategori));
    }

    @Test
    @DisplayName("Test kategori tidak valid karena null")
    void testIsValidKategori_Null() {
        assertFalse(ValidationUtils.isValidKategori(null));
    }

    @Test
    @DisplayName("Test kategori tidak valid karena field tidak valid")
    void testIsValidKategori_InvalidField() {
        Kategori kategori = new Kategori("C1", "Invalid", "Desc"); // Kode invalid
        assertFalse(ValidationUtils.isValidKategori(kategori));
    }

    @Test
    @DisplayName("Test kategori valid dengan deskripsi null")
    void testIsValidKategori_NullDescription() {
        Kategori kategori = new Kategori("C001", "Valid Category", null);
        assertTrue(ValidationUtils.isValidKategori(kategori));
    }
}