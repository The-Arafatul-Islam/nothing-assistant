package com.example.nothing;

import android.app.Activity;
import android.os.Bundle;

public class NoopActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        finish();
    }
}
