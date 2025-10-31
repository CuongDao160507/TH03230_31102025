package com.example.th03230_31102025.phan2;

import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    List<SanPham> listSP = new ArrayList<>();
    SanPham sanPham = new SanPham("1", "NuocHoa", 2025, 100.00f, 50, "Suc khoe");
    List<SanPham> getAll() {
        return listSP;
    }

    public void addSP(SanPham sp) {
        if (sp == null) throw new IllegalArgumentException("SanPham is null");
        if (sp.getMa() == null || sp.getMa().trim().isEmpty()
        || sp.getTen() == null || sp.getTen().trim().isEmpty()
        || sp.getNamBaoHanh() == null
        || sp.getGia() == null
        || sp.getSoLuong() == null
        || sp.getDanhMuc() == null || sp.getDanhMuc().trim().isEmpty()) throw new IllegalArgumentException("Cac truong khong duoc de trong");
        if (sp.getSoLuong() < 1 || sp.getSoLuong() > 100) throw new IllegalArgumentException("So luong chi nhan tu 1 - 100");
        listSP.add(sp);
    }
}
