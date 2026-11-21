package com.example.my1app;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    View LL2;
    ImageView iv;
    TextView tn, tb, stat, show;
    Switch col;
    ImageButton moveB;
    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        LL2 = findViewById(R.id.LL2);
        iv = findViewById(R.id.imageView);
        tn = findViewById(R.id.tn);
        tb = findViewById(R.id.tb);
        stat = findViewById(R.id.textView5);
        col = findViewById(R.id.switch2);
        show = findViewById(R.id.textView6);
        moveB = findViewById(R.id.moveB);

        intent = getIntent();
        String name = intent.getStringExtra("name");
        String bio = intent.getStringExtra("bio");
        int pic = intent.getIntExtra("pic", 1);
        String style = intent.getStringExtra("style");
        boolean dark = intent.getBooleanExtra("dark", false);

        tn.setText(name);
        tb.setText(bio);

        if (pic == 1) {
            iv.setImageDrawable(getDrawable(R.drawable.__2026_11_04_212421));
        } else if (pic == 2) {
            iv.setImageDrawable(getDrawable(R.drawable.cat1));
        } else {
            iv.setImageDrawable(getDrawable(R.drawable.cat2));
        }

        if (dark == true) {
            LL2.setBackgroundColor(Color.parseColor("#354A54"));
            tn.setTextColor(Color.WHITE);
            tb.setTextColor(Color.WHITE);
            stat.setTextColor(Color.WHITE);
        } else {
            LL2.setBackgroundColor(Color.WHITE);
            tn.setTextColor(Color.BLACK);
            tb.setTextColor(Color.BLACK);
            stat.setTextColor(Color.BLACK);
        }

        if (style != null) {
            if (style.equals("classic")) {
                tn.setTypeface(null, Typeface.NORMAL);
                tb.setTypeface(null, Typeface.NORMAL);
            } else if (style.equals("modern")) {
                tn.setTypeface(null, Typeface.ITALIC);
                tb.setTypeface(null, Typeface.ITALIC);
            } else {
                tn.setTextColor(Color.parseColor("#E91E63"));
                tb.setTextColor(Color.parseColor("#009688"));
            }
        }
        col.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (col.isChecked()) {
                    col.setText("On ");
                    stat.setText("Available");
                    stat.setTextColor(Color.GREEN);
                } else {
                    col.setText("Off ");
                    stat.setText("Busy");
                    stat.setTextColor(Color.RED);
                }
            }
        });
        moveB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}