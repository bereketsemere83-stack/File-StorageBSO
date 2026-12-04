package org.baltimorecityschools.restaurantapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;



public class WelcomeActivity extends AppCompatActivity {
    // 1 Declare all variable
    Button welcomeBTN, menuBTN;
    TextView  welcomeTV;
    EditText nameET;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        // 2. Initialize variables & inflate UI elements
        welcomeBTN = (Button) findViewById(R.id.welcomeBTN);
        menuBTN = (Button) findViewById(R.id.menuBTN);
        welcomeTV =(TextView) findViewById(R.id.welcomeTV);
        nameET =(EditText) findViewById(R.id.nameET);




        // 3. Do stuff

        welcomeBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = nameET.getText().toString();

                welcomeTV.setText("Welcome to Habeshan Food, " + name + "!");
            }
        });

        menuBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent menuIntent = new Intent(WelcomeActivity.this, MenuActivity.class);

                startActivity(menuIntent);
            }
        });
    }
}

