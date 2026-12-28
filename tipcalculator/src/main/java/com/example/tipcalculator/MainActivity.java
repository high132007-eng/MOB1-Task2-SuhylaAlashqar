package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private TextInputEditText billInput;
    private TextInputEditText percentageInput;
    private MaterialSwitch roundSwitch;
    private TextView tipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        billInput = findViewById(R.id.billInput);
        percentageInput = findViewById(R.id.percentageInput);
        roundSwitch = findViewById(R.id.roundSwitch);
        tipResult = findViewById(R.id.tipResult);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                updateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        billInput.addTextChangedListener(watcher);
        percentageInput.addTextChangedListener(watcher);
        roundSwitch.setOnCheckedChangeListener((button, checked) -> updateTip());
        updateTip();
    }

    private void updateTip() {
        double tip = TipCalculator.calculate(
                billInput.getText().toString(),
                percentageInput.getText().toString(),
                roundSwitch.isChecked()
        );

        String formatted = NumberFormat.getCurrencyInstance(Locale.US).format(tip);
        tipResult.setText(getString(R.string.tip_amount, formatted));
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        updateTip();
    }
}
