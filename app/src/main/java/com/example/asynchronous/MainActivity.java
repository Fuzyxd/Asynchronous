package com.example.asynchronous;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView mTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        mTextView = findViewById(R.id.textView);
    }

    public void startTask(View view) {
        mTextView.setText("Istirahat");
        new SimpleAsyncTask(mTextView).execute();
    }
}
