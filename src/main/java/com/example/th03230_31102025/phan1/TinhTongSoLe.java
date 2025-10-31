package com.example.th03230_31102025.phan1;

public class TinhTongSoLe {
    public int tinhTong(int start, int end) {
        if (start > end || start < 0 || end < 0) throw new IllegalArgumentException("Khoang khong hop le");
        int tong = 0;
        for (int i = start; i <= end; i++) {
            if (i % 2 != 0) {
                tong += i;
            }
        }
        return tong;
    }
}
