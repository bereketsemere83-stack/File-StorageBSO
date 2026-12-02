package org.baltimorecityschools.filestoragebso;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    }

    protected void createFile() throws IOException {
        //create an empty file in the phone file storage system
        // named myFile.txt
        FileOutputStream fOut = openFileOutput("myFile.txt", Context.MODE_APPEND);

        //create a string that will later become the contexts of our file
        String contentsOffile = "This is a test of file storage";

        // get the bytes of that string and tell our f-0-s to write into the file
        fOut.write(contentsOffile.getBytes());

        // end your connection to the file
        fOut.close();
    }

    protected void readFile() throws IOException {
        // open the file for input
        FileInputStream fIn = openFileInput("myFile.txt");


        // create an empty string to read in and store the contents of that file
        String fileBody = "";

        // loop to read each byte of the file, convert to a chart, and add to string
        int ch;
        while ((ch = fIn.read()) != -1) {
            fileBody += Character.toString((char)ch);
        }
        Log.d("AAAAAAAAAAAAA", "Your file contents were:");
        Log.d("AAAAAAAAAAAAA", fileBody);

        // AlWAYS CLOSE YOUR CONNECTION
        fIn.close();
    }
}