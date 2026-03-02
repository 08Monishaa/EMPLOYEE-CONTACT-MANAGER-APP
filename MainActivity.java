package com.example.employeecontactmanager;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Employee Manager - REG NO: 23ITXXX");
        setContentView(R.layout.activity_main);

        Spinner sp = findViewById(R.id.spDept);
        String[] dept = {"HR","IT","Finance","Sales"};
        sp.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, dept));
    }
}
