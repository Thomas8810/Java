package com.example.kiemtra_nguyen_van_dao;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;

public class Bai1Activity extends AppCompatActivity {

    EditText edtA, edtB, edtC;
    TextView txtKQ;
    Button btnGiai;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai1);

        edtA = findViewById(R.id.edtA);
        edtB = findViewById(R.id.edtB);
        edtC = findViewById(R.id.edtC);
        txtKQ = findViewById(R.id.txtKQ);
        btnGiai = findViewById(R.id.btnGiai);

        btnGiai.setOnClickListener(v -> giaiPT());
    }

    void giaiPT() {
        double a = Double.parseDouble(edtA.getText().toString());
        double b = Double.parseDouble(edtB.getText().toString());
        double c = Double.parseDouble(edtC.getText().toString());

        double delta = b*b - 4*a*c;

        if (delta < 0) {
            txtKQ.setText("Phương trình vô nghiệm");
        } else if (delta == 0) {
            double x = -b / (2*a);
            txtKQ.setText("Nghiệm kép x = " + x);
        } else {
            double x1 = (-b + Math.sqrt(delta)) / (2*a);
            double x2 = (-b - Math.sqrt(delta)) / (2*a);
            txtKQ.setText("x1 = " + x1 + "\nx2 = " + x2);
        }
    }
}