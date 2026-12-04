package org.baltimorecityschools.scorekeeperappbs;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. Declare our variables

    TextView pattersonScoreTV;
    TextView digitalScoreTV;

    TextView pattersonFlagTV;
    TextView digitalFlagTV;

    TextView pattersonPenaltyTV;
    TextView digitalPenaltyTV;

    TextView periodTV;
    TextView timeTV;

    Button pattersonScoreBTN;
    Button digitalScoreBTN;

    Button pattersonFlagBTN;
    Button digitalFlagBTN;

    Button pattersonPenaltyBTN;
    Button digitalPenaltyBTN;

    Button periodBTN;
    Button timeBTN;
    Button resetMatchBTN;

    int pattersonScore;
    int digitalScore;

    int pattersonFlags;
    int digitalFlags;

    int pattersonPenalty;
    int digitalPenalty;

    int period;
    int time;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        // 2. Initialize variables

        pattersonScore = 0;
        digitalScore = 0;

        pattersonFlags = 0;
        digitalFlags = 0;

        pattersonPenalty = 0;
        digitalPenalty = 0;

        period = 1;
        time = 0;


        // Connect Java variables to XML

        pattersonScoreTV =
                (TextView) findViewById(R.id.pattersonScoreTV);

        digitalScoreTV =
                (TextView) findViewById(R.id.digitalScoreTV);


        pattersonFlagTV =
                (TextView) findViewById(R.id.pattersonFlagTV);

        digitalFlagTV =
                (TextView) findViewById(R.id.digitalFlagTV);


        pattersonPenaltyTV =
                (TextView) findViewById(R.id.pattersonPenaltyTV);

        digitalPenaltyTV =
                (TextView) findViewById(R.id.digitalPenaltyTV);


        periodTV =
                (TextView) findViewById(R.id.periodTV);

        timeTV =
                (TextView) findViewById(R.id.timeTV);


        pattersonScoreBTN =
                (Button) findViewById(R.id.pattersonScoreBTN);

        digitalScoreBTN =
                (Button) findViewById(R.id.digitalScoreBTN);


        pattersonFlagBTN =
                (Button) findViewById(R.id.pattersonFlagBTN);

        digitalFlagBTN =
                (Button) findViewById(R.id.digitalFlagBTN);


        pattersonPenaltyBTN =
                (Button) findViewById(R.id.pattersonPenaltyBTN);

        digitalPenaltyBTN =
                (Button) findViewById(R.id.digitalPenaltyBTN);


        periodBTN =
                (Button) findViewById(R.id.periodBTN);

        timeBTN =
                (Button) findViewById(R.id.timeBTN);

        resetMatchBTN =
                (Button) findViewById(R.id.resetMatchBTN);



        // 3. Do whatever needs to be done


        // Patterson Score Button
        pattersonScoreBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                pattersonScore = pattersonScore + 1;

                pattersonScoreTV.setText("" + pattersonScore);
            }
        });


        // Digital Score Button
        digitalScoreBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                digitalScore = digitalScore + 1;

                digitalScoreTV.setText("" + digitalScore);
            }
        });


        // Patterson Flag Button
        pattersonFlagBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                pattersonFlags = pattersonFlags + 1;

                pattersonFlagTV.setText("" + pattersonFlags);
            }
        });


        // Digital Flag Button
        digitalFlagBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                digitalFlags = digitalFlags + 1;

                digitalFlagTV.setText("" + digitalFlags);
            }
        });


        // Patterson Penalty Button
        pattersonPenaltyBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                pattersonPenalty = pattersonPenalty + 1;

                pattersonPenaltyTV.setText("" + pattersonPenalty);
            }
        });


        // Digital Penalty Button
        digitalPenaltyBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                digitalPenalty = digitalPenalty + 1;

                digitalPenaltyTV.setText("" + digitalPenalty);
            }
        });


        // Quarter Button
        periodBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                period = period + 1;

                periodTV.setText("" + period);
            }
        });


        // Time Button
        timeBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                time = time + 1;

                timeTV.setText("Time: " + time + " Minutes");
            }
        });


        // Reset Match Button
        resetMatchBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                pattersonScore = 0;
                digitalScore = 0;

                pattersonFlags = 0;
                digitalFlags = 0;

                pattersonPenalty = 0;
                digitalPenalty = 0;

                period = 0;
                time = 0;


                pattersonScoreTV.setText("" + pattersonScore);
                digitalScoreTV.setText("" + digitalScore);

                pattersonFlagTV.setText("" + pattersonFlags);
                digitalFlagTV.setText("" + digitalFlags);

                pattersonPenaltyTV.setText("" + pattersonPenalty);
                digitalPenaltyTV.setText("" + digitalPenalty);

                periodTV.setText("" + period);

                timeTV.setText("Time: " + time + " Minutes");
            }
        });

    }
}
