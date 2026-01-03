package com.example.multilangreader;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    private TextView textViewInterface2;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.onAttach(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        // Set up toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.toolbar_title);
        }

        // Set up views
        textViewInterface2 = findViewById(R.id.textViewInterface2);
        
        // Ensure TextView content is set (optional if XML is correct)
        textViewInterface2.setText(R.string.text_interface2);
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

