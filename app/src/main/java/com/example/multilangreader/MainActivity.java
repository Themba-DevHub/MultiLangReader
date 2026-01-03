package com.example.multilangreader;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    private TextView textViewInterface1;
    private Button buttonInterface1;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.onAttach(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set up toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.toolbar_title);
        }

        // Set up views
        textViewInterface1 = findViewById(R.id.textViewInterface1);
        buttonInterface1 = findViewById(R.id.buttonInterface1);

        // Set click listener for button
        buttonInterface1.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);
        });
        
        // Ensure UI elements reflect current locale (redundant if XML is correct, but safe)
        textViewInterface1.setText(R.string.text_interface1);
        buttonInterface1.setText(R.string.button_interface1);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }


    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // Handle menu item clicks
        int id = item.getItemId();
        if (id == R.id.action_english) {
            setLanguage("en");
        } else if (id == R.id.action_zulu) {
            setLanguage("zu");
        } else if (id == R.id.action_afrikaans) {
            setLanguage("af");
        }
        return super.onOptionsItemSelected(item);
    }


    private void setLanguage(String languageCode) {
        LocaleHelper.setLocale(this, languageCode);
        recreate();
    }
}

