package com.example.lab;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        Note Note1 = new Note();
        Note1.title = "OOP";
        Note1.content = "Class and Object";
        Note1.createdDate = "03/07/2026";

        Note1.getSummary();

        User user = new User();
        user.userId = "U001";
        user.username = "admin";
        user.password = "1234";
        user.fullName = "สมชาย";
        user.email = "admin@gmail.com";


        user.login();
        user.editProfile();
        user.logout();
    }
}