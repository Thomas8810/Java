package com.example.kiemtra_nguyen_van_dao;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.util.ArrayList;

public class Bai2Activity extends AppCompatActivity {

    EditText edtMa, edtTen, edtLoai, edtTacGia, edtGia, edtNXB;
    Button btnThem, btnXoa;
    ListView lvSach;
    ArrayList<Sach> ds;
    ArrayAdapter<Sach> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai2);

        edtMa = findViewById(R.id.edtMa);
        edtTen = findViewById(R.id.edtTen);
        edtLoai = findViewById(R.id.edtLoai);
        edtTacGia = findViewById(R.id.edtTacGia);
        edtGia = findViewById(R.id.edtGia);
        edtNXB = findViewById(R.id.edtNXB);

        btnThem = findViewById(R.id.btnThem);
        btnXoa = findViewById(R.id.btnXoa);
        lvSach = findViewById(R.id.lvSach);

        ds = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, ds);
        lvSach.setAdapter(adapter);

        btnThem.setOnClickListener(v -> themSach());
        btnXoa.setOnClickListener(v -> xoaSach());
    }

    void themSach() {
        Sach s = new Sach(
                edtMa.getText().toString(),
                edtTen.getText().toString(),
                edtLoai.getText().toString(),
                edtTacGia.getText().toString(),
                Double.parseDouble(edtGia.getText().toString()),
                edtNXB.getText().toString()
        );
        ds.add(s);
        adapter.notifyDataSetChanged();
    }

    void xoaSach() {
        String maXoa = edtMa.getText().toString();

        for (Sach s : ds) {
            if (s.ma.equals(maXoa)) {
                ds.remove(s);
                adapter.notifyDataSetChanged();
                return;
            }
        }
        Toast.makeText(this, "Không tìm thấy mã sách!", Toast.LENGTH_LONG).show();
    }
}