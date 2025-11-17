package com.example.kiemtra;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Bai1Activity extends AppCompatActivity {
    EditText a,b,c;
    TextView kq;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai1);
        a=findViewById(R.id.a);
        b=findViewById(R.id.b);
        c=findViewById(R.id.c);
        kq=findViewById(R.id.kq);
        findViewById(R.id.btn).setOnClickListener(v->{
            double A=Double.parseDouble(a.getText().toString());
            double B=Double.parseDouble(b.getText().toString());
            double C=Double.parseDouble(c.getText().toString());
            double d=B*B-4*A*C;
            if(d<0) kq.setText("Vô nghiệm");
            else if(d==0) kq.setText("x="+(-B/(2*A)));
            else {
                double x1=(-B+Math.sqrt(d))/(2*A);
                double x2=(-B-Math.sqrt(d))/(2*A);
                kq.setText("x1="+x1+" x2="+x2);
            }
        });
    }
}
