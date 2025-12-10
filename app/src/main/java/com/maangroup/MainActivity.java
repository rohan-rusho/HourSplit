package com.maangroup;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTotalHours, editTextTasks;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textHourSplitResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTotalHours = findViewById(R.id.editTextTotalHours);
        editTextTasks = findViewById(R.id.editTextTasks);
        btnCalc = findViewById(R.id.btnCalculateHourSplit);
        btnCopy = findViewById(R.id.btnCopyHourSplit);
        btnShare = findViewById(R.id.btnShareHourSplit);
        btnReset = findViewById(R.id.btnResetHourSplit);
        resultCard = findViewById(R.id.resultCardHourSplit);
        textHourSplitResult = findViewById(R.id.textHourSplitResult);

        resultCard.setVisibility(View.VISIBLE);
        textHourSplitResult.setText("Hours per task will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateHourSplit();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateHourSplit() {
        String totalStr = editTextTotalHours.getText().toString().trim();
        String tasksStr = editTextTasks.getText().toString().trim();

        if (totalStr.isEmpty() || tasksStr.isEmpty()) {
            Toast.makeText(this, "Enter both total hours and tasks.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double total = Double.parseDouble(totalStr);
            double tasks = Double.parseDouble(tasksStr);

            if (total < 0 || tasks <= 0) {
                Toast.makeText(this, "Total hours must be non-negative, tasks positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double perTask = total / tasks;
            resultText = "Hours per task: " + format.format(perTask);
            textHourSplitResult.setText(resultText);

            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("HourSplit Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextTotalHours.setText("");
        editTextTasks.setText("");
        resultText = "";
        textHourSplitResult.setText("Hours per task will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}