
package com.example.report12;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Report2Activity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CountryAdapter adapter;
    private ArrayList<String> countries;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report2);

        recyclerView = findViewById(R.id.recyclerView);

        countries = new ArrayList<>();

        countries.add("신라");
        countries.add("고구려");
        countries.add("백제");
        countries.add("발해");
        countries.add("옥저");
        countries.add("동예");
        countries.add("부여");
        countries.add("대한민국");

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new CountryAdapter(this, countries);
        recyclerView.setAdapter(adapter);
    }
}
