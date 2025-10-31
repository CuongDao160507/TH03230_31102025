package com.example.th03230_31102025.phan2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    SanPhamService sanPhamService;
    @BeforeEach
    void setUp() {
        sanPhamService = new SanPhamService();
    }

    @Test
    public void tuongDuong_testAddHopLe() {
        sanPhamService.addSP(new SanPham("2", "NuocHoa", 2025, 100.00f, 50, "Suc khoe"));
        assertEquals(1,  sanPhamService.getAll().size());
    }

    @Test
    public void tuongDuong_testAddKhongHopLe() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            sanPhamService.addSP(new SanPham("2", "NuocHoa", 2025, 100.00f, -50, "Suc khoe"));
            assertEquals(1,  sanPhamService.getAll().size());
        });
        assertEquals(ex.getMessage(), "So luong chi nhan tu 1 - 100");
    }

    @Test
    public void bienDuoi_testAddHopLe() {
        sanPhamService.addSP(new SanPham("2", "NuocHoa", 2025, 100.00f, 1, "Suc khoe"));
        assertEquals(1,  sanPhamService.getAll().size());
    }

    @Test
    public void bienDuoi_testAddKhongHopLe() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            sanPhamService.addSP(new SanPham("2", "NuocHoa", 2025, 100.00f, 0, "Suc khoe"));
            assertEquals(1,  sanPhamService.getAll().size());
        });
        assertEquals(ex.getMessage(), "So luong chi nhan tu 1 - 100");
    }

    @Test
    public void bienTren_testAddHopLe() {
        sanPhamService.addSP(new SanPham("2", "NuocHoa", 2025, 100.00f, 100, "Suc khoe"));
        assertEquals(1,  sanPhamService.getAll().size());
    }

    @Test
    public void bienTren_testAddKhongHopLe() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            sanPhamService.addSP(new SanPham("2", "NuocHoa", 2025, 100.00f, 101, "Suc khoe"));
            assertEquals(1,  sanPhamService.getAll().size());
        });
        assertEquals(ex.getMessage(), "So luong chi nhan tu 1 - 100");
    }

    @AfterEach
    void tearDown() {
        sanPhamService = null;
    }
}