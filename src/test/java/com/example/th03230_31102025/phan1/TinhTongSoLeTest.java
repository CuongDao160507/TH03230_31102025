package com.example.th03230_31102025.phan1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoLeTest {
    TinhTongSoLe tinhTongSoLe;
    @BeforeEach
    void setUp() {
        tinhTongSoLe = new TinhTongSoLe();
    }

    @Test
    public void tuongDuong_TestHopLe() {
        assertEquals(75, tinhTongSoLe.tinhTong(10, 20));
    }

    @Test
    public void tuongDuong_TestKhongHopLe() {
        assertThrows(IllegalArgumentException.class, () -> tinhTongSoLe.tinhTong(-10, -20));
    }

    @Test
    public void bienDuoi_TestHopLe() {
        assertEquals(1, tinhTongSoLe.tinhTong(1, 2));
    }

    @Test
    public void bienDuoi_TestKhongHopLe() {
        assertThrows(IllegalArgumentException.class, () -> tinhTongSoLe.tinhTong(-1, 0));
    }

    @Test
    public void bienTren_TestHopLe() {
        assertEquals(999, tinhTongSoLe.tinhTong(999, 1000));
    }

    @Test
    public void testStratLonHonEnd() {
        assertThrows(IllegalArgumentException.class, () -> tinhTongSoLe.tinhTong(10, 1));
    }

    @AfterEach
    void tearDown() {
        tinhTongSoLe = null;
    }
}