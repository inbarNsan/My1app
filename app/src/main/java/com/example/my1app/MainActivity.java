package com.example.my1app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    View LL;
    ImageButton ib1, ib2;
    Button bb;
    ImageView imV;
    EditText eTn, eTb;
    TextView tv, tvC;
    RadioButton rbc, rbm, rbcolor;
    ToggleButton tgb;
    Intent intent;
    Context context = this;
    int x = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        LL = findViewById(R.id.LL);
        tvC = findViewById(R.id.tvC);
        ib1 = findViewById(R.id.ib1);
        ib2 = findViewById(R.id.ib2);
        bb = findViewById(R.id.button);
        imV = findViewById(R.id.imV);
        eTb = findViewById(R.id.eTb);
        eTn = findViewById(R.id.eTn);
        tv = findViewById(R.id.rgt);
        tgb = findViewById(R.id.toggleButton);
        rbc = findViewById(R.id.rbc);
        rbm = findViewById(R.id.rbm);
        rbcolor = findViewById(R.id.rbcolor);

        ib1.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                if (x == 1) {
                    x = 3;
                    imV.setImageDrawable(getDrawable(R.drawable.cat2));
                } else if (x == 2) {
                    x = 1;
                    imV.setImageDrawable(getDrawable(R.drawable.__2026_11_04_212421));
                } else {
                    x = 2;
                    imV.setImageDrawable(getDrawable(R.drawable.cat1));
                }
            }
        });

        ib2.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                if (x == 1) {
                    x = 2;
                    imV.setImageDrawable(getDrawable(R.drawable.cat1));
                } else if (x == 2) {
                    x = 3;
                    imV.setImageDrawable(getDrawable(R.drawable.cat2));
                } else {
                    x = 1;
                    imV.setImageDrawable(getDrawable(R.drawable.__2026_11_04_212421));
                }
            }
        });

        bb.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                intent = new Intent(context, SecondActivity.class);
                intent.putExtra("name", eTn.getText().toString());
                intent.putExtra("bio", eTb.getText().toString());
                intent.putExtra("pic", x);

                if (rbc.isChecked()) {
                    intent.putExtra("style", "classic");
                } else if (rbm.isChecked()) {
                    intent.putExtra("style", "modern");
                } else {
                    intent.putExtra("style", "colorful");
                }

                intent.putExtra("dark", tgb.isChecked());
                startActivity(intent);
            }
        });
    }
}