
package com.example.report12;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Report3Activity extends AppCompatActivity {

    private Spinner spinnerFruit;

    private final String[] fruits = {
            "과일을 고르세요",
            "사과",
            "딸기",
            "수박",
            "바나나",
            "감",
            "복숭아",
            "자두"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report3);

        spinnerFruit = findViewById(R.id.spinnerFruit);

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                this,
                android.R.layout.simple_spinner_item,
                fruits
        ) {
            @Override
            public View getDropDownView(
                    int position, View convertView,
                    android.view.ViewGroup parent) {

                View view = super.getDropDownView(
                        position, convertView, parent
                );

                TextView textView = (TextView) view;

                if (position == 0) {
                    textView.setTextColor(0xFFFF0000);
                } else {
                    textView.setTextColor(0xFF222222);
                }

                textView.setPadding(12, 16, 12, 16);

                return view;
            }
        };

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerFruit.setAdapter(adapter);

        spinnerFruit.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        if (position > 0) {
                            Toast.makeText(
                                    Report3Activity.this,
                                    fruits[position] + "는 맛있다",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onNothingSelected(
                            AdapterView<?> parent) {
                    }
                }
        );
    }
}
