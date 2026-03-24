package com.example.calci_app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.OnTextChanged;


public class MainActivity extends AppCompatActivity {

    @BindView(R.id.result)
    TextView Result;

    @BindView(R.id.value1ED)
    EditText value1ED;

    @BindView(R.id.value2ED)
    EditText value2ED;

    @BindView(R.id.AddBtn)
    Button AddBtn;

    @BindView(R.id.MulBtn)
    Button MulBtn;

    @BindView(R.id.SubBtn)
    Button SubBtn;

    @BindView(R.id.DivBtn)
    Button DivBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ButterKnife.bind(this);
    }

    @OnClick({R.id.AddBtn, R.id.DivBtn, R.id.SubBtn, R.id.MulBtn})
    public void clickResult(View view) {

        String n1 = value1ED.getText().toString().trim();
        String n2 = value2ED.getText().toString().trim();

        if (n1.isEmpty() || n2.isEmpty()) {
            Result.setText(getString(R.string.empty));
            return;
        }

        Log.d("values", "========>" + n1 + "\n" + n2);

        int num1 = Integer.parseInt(n1);
        int num2 = Integer.parseInt(n2);
        int result = 0;
        switch (view.getId()) {

            case R.id.AddBtn:
                result = num1 + num2;
                break;

            case R.id.SubBtn:
                result = num1 - num2;
                break;

            case R.id.MulBtn:
                result = num1 * num2;
                break;

            case R.id.DivBtn:
                if (num2 == 0) {
                    Result.setText(getString(R.string.divide));
                    return;
                }
                result = num1 / num2;
                break;
        }
        Result.setText(String.valueOf(result));
    }
}