package com.example.kiemtra_nguyen_van_dao;

public class Sach {
    public String ma, ten, loai, tacgia;
    public double dongia;
    public String nxb;

    public Sach(String ma, String ten, String loai, String tacgia, double dongia, String nxb) {
        this.ma = ma;
        this.ten = ten;
        this.loai = loai;
        this.tacgia = tacgia;
        this.dongia = dongia;
        this.nxb = nxb;
    }

    @Override
    public String toString() {
        return ma + " - " + ten + " - " + loai + " - " + tacgia + " - " + dongia + " - " + nxb;
    }
}