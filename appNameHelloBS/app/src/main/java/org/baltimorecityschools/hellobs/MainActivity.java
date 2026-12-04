package org.baltimorecityschools.hellobs;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // 1. Declare our variables
    String greetingSentence;
    TextView greetingTV;
    EditText inputNameET;
    Button submitNameBTN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Initialize vars and interface our UI (user interface) elements
        greetingSentence = "Hello, world";
        greetingTV = (TextView) findViewById(R.id.greetingTV);
        inputNameET = (EditText) findViewById(R.id.typenameET);
        submitNameBTN = (Button) findViewById(R.id.click);


        // 3. Do whatever needs to be done
        // 3a. When you press the button
        submitNameBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 3b. Get their name out  of the edit text (inputNameET)
                String name = inputNameET.getText().toString();
                // 3c. Change the greetingSentence string
                greetingSentence = "Hello, " + name + " ! ";
                // 3d. Change the grrentingTV text view to show the new sentence
                greetingTV.setText(greetingSentence);
            }
        });










    }
}