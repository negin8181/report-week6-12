
package com.example.report12;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.util.SparseBooleanArray;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayAdapter<String> adapter;
    private ArrayList<String> fruits;
    private TextView btnInput;
    private TextView btnResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        btnInput = findViewById(R.id.btnInput);
        btnResult = findViewById(R.id.btnResult);

        fruits = new ArrayList<>();
        fruits.add("사과");
        fruits.add("배");
        fruits.add("귤");
        fruits.add("바나나");
        fruits.add("복숭아");
        fruits.add("수박");

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_multiple_choice,
                fruits
        );

        listView.setAdapter(adapter);
        listView.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);

        btnInput.setOnClickListener(v -> showInputDialog());
        btnResult.setOnClickListener(v -> showResultDialog());
    }

    private void showInputDialog() {
        EditText editText = new EditText(this);
        editText.setHint("과일 이름을 입력해주세요");
        editText.setSingleLine(true);
        editText.setInputType(InputType.TYPE_CLASS_TEXT);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 12, 24, 12);
        layout.setBackgroundColor(0xFF33B5E5);

        TextView label = new TextView(this);
        label.setText("과일 이름 :");
        label.setTextSize(16);
        label.setTextColor(0xFF555555);

        layout.addView(label);
        layout.addView(editText);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("과일 입력")
                .setView(layout)
                .setPositiveButton("확인", (d, which) -> {
                    String fruit = editText.getText().toString().trim();

                    if (!fruit.isEmpty()) {
                        fruits.add(fruit);
                        adapter.notifyDataSetChanged();

                        Toast.makeText(
                                this,
                                "입력하였습니다",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .setNegativeButton("취소", null)
                .create();

        dialog.show();
    }

    private void showResultDialog() {
        SparseBooleanArray checked =
                listView.getCheckedItemPositions();

        ArrayList<String> selected = new ArrayList<>();

        for (int i = 0; i < fruits.size(); i++) {
            if (checked.get(i)) {
                selected.add(fruits.get(i));
            }
        }

        if (selected.isEmpty()) {
            Toast.makeText(
                    this,
                    "과일을 선택해주세요",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        StringBuilder result = new StringBuilder();

        for (String fruit : selected) {
            result.append(fruit).append("\n\n");
        }

        new AlertDialog.Builder(this)
                .setTitle("선택한 과일 목록")
                .setMessage(result.toString().trim())
                .setNegativeButton("삭제", (dialog, which) -> {
                    for (int i = fruits.size() - 1; i >= 0; i--) {
                        if (checked.get(i)) {
                            fruits.remove(i);
                        }
                    }

                    listView.clearChoices();
                    adapter.notifyDataSetChanged();

                    Toast.makeText(
                            this,
                            selected.size() + "개 삭제하였습니다",
                            Toast.LENGTH_SHORT
                    ).show();
                })
                .setPositiveButton("확인", (dialog, which) -> {
                    listView.clearChoices();
                })
                .show();
    }
}
