package com.mahmoud.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.view.View;
import android.widget.LinearLayout;

public class Main extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 40, 40, 40);

        TextView textView = new TextView(this);
        textView.setText("مرحباً بك من محمود");
        textView.setTextSize(24);

        Button button = new Button(this);
        button.setText("اضغط هنا");
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                textView.setText("تم البناء بنجاح!");
            }
        });

        layout.addView(textView);
        layout.addView(button);

        setContentView(layout);
    }
}