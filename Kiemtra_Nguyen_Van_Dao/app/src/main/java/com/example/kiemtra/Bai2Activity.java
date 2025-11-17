package com.example.kiemtra;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.*;

public class Bai2Activity extends AppCompatActivity {
    ArrayList<String> ds = new ArrayList<>();
    ArrayAdapter<String> adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai2);
        ListView lv=findViewById(R.id.lv);
        EditText txt=findViewById(R.id.txt);
        adapter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, ds);
        lv.setAdapter(adapter);
        findViewById(R.id.add).setOnClickListener(v->{
            ds.add(txt.getText().toString());
            adapter.notifyDataSetChanged();
        });
        findViewById(R.id.del).setOnClickListener(v->{
            ds.remove(txt.getText().toString());
            adapter.notifyDataSetChanged();
        });
    }
}
