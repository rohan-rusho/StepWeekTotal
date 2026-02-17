package free.swadeshi.vpn;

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

public class MainActivity extends AppCompatActivity {

    private EditText editTextDailySteps, editTextDays;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textStepWeekTotalResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextDailySteps = findViewById(R.id.editTextDailySteps);
        editTextDays = findViewById(R.id.editTextDays);
        btnCalculate = findViewById(R.id.btnCalculateStepWeekTotal);
        btnCopy = findViewById(R.id.btnCopyStepWeekTotal);
        btnShare = findViewById(R.id.btnShareStepWeekTotal);
        btnReset = findViewById(R.id.btnResetStepWeekTotal);
        resultCard = findViewById(R.id.resultCardStepWeekTotal);
        textStepWeekTotalResult = findViewById(R.id.textStepWeekTotalResult);

        resultCard.setVisibility(View.VISIBLE);
        textStepWeekTotalResult.setText("Weekly steps will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateStepWeekTotal();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateStepWeekTotal() {
        String stepsStr = editTextDailySteps.getText().toString().trim();
        String daysStr = editTextDays.getText().toString().trim();

        if (stepsStr.isEmpty() || daysStr.isEmpty()) {
            Toast.makeText(this, "Enter daily steps and days.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int steps = Integer.parseInt(stepsStr);
            int days = Integer.parseInt(daysStr);

            if (steps < 0 || days <= 0) {
                resultText = "Daily steps must be ≥ 0 and days > 0.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                int weekTotal = steps * days;
                resultText = "Weekly Steps: " + weekTotal;
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textStepWeekTotalResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textStepWeekTotalResult.setText("Weekly steps will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("StepWeekTotal Result", resultText);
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
        editTextDailySteps.setText("");
        editTextDays.setText("");
        resultText = "";
        textStepWeekTotalResult.setText("Weekly steps will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}