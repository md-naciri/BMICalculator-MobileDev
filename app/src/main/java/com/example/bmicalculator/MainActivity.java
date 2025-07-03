package com.example.bmicalculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {
    
    private EditText etWeight, etHeight;
    private Button btnCalculate;
    private TextView tvResult, tvCategory;
    private ImageView ivCategory;
    private DecimalFormat df;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        initializeViews();
        setupClickListener();
        df = new DecimalFormat("#.##");
    }

    private void initializeViews() {
        etWeight = findViewById(R.id.et_weight);
        etHeight = findViewById(R.id.et_height);
        btnCalculate = findViewById(R.id.btn_calculate);
        tvResult = findViewById(R.id.tv_result);
        tvCategory = findViewById(R.id.tv_category);
        ivCategory = findViewById(R.id.iv_category);
    }

    private void setupClickListener() {
        btnCalculate.setOnClickListener(v -> calculateBMI());
    }

    private void calculateBMI() {
        String weightStr = etWeight.getText().toString().trim();
        String heightStr = etHeight.getText().toString().trim();
        
        if (weightStr.isEmpty() || heightStr.isEmpty()) {
            showToast("Veuillez saisir le poids et la taille");
            return;
        }

        try {
            double weight = Double.parseDouble(weightStr);
            double height = Double.parseDouble(heightStr);
            
            if (weight <= 0 || height <= 0) {
                showToast("Le poids et la taille doivent être positifs");
                return;
            }
            
            height = height / 100;
            
            double bmi = weight / (height * height);
            
            displayResults(bmi);
            
        } catch (NumberFormatException e) {
            showToast("Veuillez entrer des nombres valides");
        }
    }

    private void displayResults(double bmi) {
        String bmiText = df.format(bmi);
        tvResult.setText("Votre IMC est : " + bmiText);
        
        if (bmi < 18.5) {
            tvCategory.setText("Maigreur");
            tvCategory.setTextColor(getResources().getColor(R.color.underweight_color, null));
            ivCategory.setImageResource(R.drawable.maigre);
        } else if (bmi < 25.0) {
            tvCategory.setText("Normal");
            tvCategory.setTextColor(getResources().getColor(R.color.normal_color, null));
            ivCategory.setImageResource(R.drawable.normal);
        } else if (bmi < 30.0) {
            tvCategory.setText("Surpoids");
            tvCategory.setTextColor(getResources().getColor(R.color.overweight_color, null));
            ivCategory.setImageResource(R.drawable.surpoids);
        } else if (bmi < 40.0) {
            tvCategory.setText("Obésité modérée");
            tvCategory.setTextColor(getResources().getColor(R.color.obese_color, null));
            ivCategory.setImageResource(R.drawable.obese);
        } else {
            tvCategory.setText("Obésité sévère");
            tvCategory.setTextColor(getResources().getColor(R.color.severely_obese_color, null));
            ivCategory.setImageResource(R.drawable.t_obese);
        }
        
        tvCategory.setVisibility(android.view.View.VISIBLE);
        ivCategory.setVisibility(android.view.View.VISIBLE);
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}