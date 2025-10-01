package com.example.hw02_rgbsliders_granger;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView tv_j_redValue;
    TextView tv_j_blueValue;
    TextView tv_j_greenValue;
    TextView tv_j_hexValue;
    SeekBar sb_j_redBar;
    SeekBar sb_j_blueBar;
    SeekBar sb_j_greenBar;
    Button btn_j_saveColor;
    TextView tv_j_redText;
    TextView tv_j_greenText;
    TextView tv_j_blueText;
    TextView tv_j_hexText;
    private int redval;
    private int blueval;
    private int greenval;
    private String hex;
    private int color;
    private int textColor;
    private ArrayList<SavedColor> savedColors = new ArrayList<>();
    SavedColorAdapter scAdapter;
    ListView lv_j_colorList;
    ConstraintLayout colorCellBG;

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

        //linking java and xml stuff to each other

        tv_j_blueValue = findViewById(R.id.tv_v_bluevalue);
        tv_j_redValue = findViewById(R.id.tv_v_redvalue);
        tv_j_greenValue = findViewById(R.id.tv_v_greenvalue);
        tv_j_hexValue = findViewById(R.id.tv_v_hexvalue);
        sb_j_redBar = findViewById(R.id.sb_v_redBar);
        sb_j_blueBar = findViewById(R.id.sb_v_bluebar);
        sb_j_greenBar = findViewById(R.id.sb_v_greenbar);
        btn_j_saveColor = findViewById(R.id.btn_v_savecolor);
        tv_j_blueText = findViewById(R.id.tv_v_blueText);
        tv_j_redText = findViewById(R.id.tv_v_redText);
        tv_j_greenText = findViewById(R.id.tv_v_greenText);
        tv_j_hexText = findViewById(R.id.tv_v_hexText);
        lv_j_colorList = findViewById(R.id.lv_v_colorList);

        lv_j_colorList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                SavedColor clickedColor = savedColors.get(position);

                tv_j_redValue.setText("" + clickedColor.getRed());
                tv_j_greenValue.setText("" + clickedColor.getGreen());
                tv_j_blueValue.setText("" + clickedColor.getBlue());
                tv_j_hexValue.setText("" + clickedColor.getHex());
                sb_j_redBar.setProgress(clickedColor.getRed());
                sb_j_greenBar.setProgress(clickedColor.getGreen());
                sb_j_blueBar.setProgress(clickedColor.getBlue());

            }
        });



        //seek bar listeners

        sb_j_redBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                redval = progress;
                tv_j_redValue.setText("" + progress);
                hex = String.format("#%02X%02X%02X", redval, greenval, blueval);
                tv_j_hexValue.setText("" + hex);
                color = android.graphics.Color.rgb(redval, greenval, blueval);
                findViewById(R.id.main).setBackgroundColor(color);
                if (redval < 130 && blueval < 130 && greenval < 130)
                {
                    textColor = Color.WHITE;
                }
                else
                {
                    textColor = Color.BLACK;
                }
                tv_j_hexValue.setTextColor(textColor);
                tv_j_greenValue.setTextColor(textColor);
                tv_j_blueValue.setTextColor(textColor);
                tv_j_redValue.setTextColor(textColor);
                tv_j_greenText.setTextColor(textColor);
                tv_j_redText.setTextColor(textColor);
                tv_j_blueText.setTextColor(textColor);
                tv_j_hexText.setTextColor(textColor);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        sb_j_blueBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                blueval = progress;
                tv_j_blueValue.setText("" + progress);
                hex = String.format("#%02X%02X%02X", redval, greenval, blueval);
                tv_j_hexValue.setText("" + hex);
                color = android.graphics.Color.rgb(redval, greenval, blueval);
                findViewById(R.id.main).setBackgroundColor(color);
                if (redval < 130 && blueval < 130 && greenval < 130)
                {
                    textColor = Color.WHITE;
                }
                else
                {
                    textColor = Color.BLACK;
                }
                tv_j_hexValue.setTextColor(textColor);
                tv_j_greenValue.setTextColor(textColor);
                tv_j_blueValue.setTextColor(textColor);
                tv_j_redValue.setTextColor(textColor);
                tv_j_greenText.setTextColor(textColor);
                tv_j_redText.setTextColor(textColor);
                tv_j_blueText.setTextColor(textColor);
                tv_j_hexText.setTextColor(textColor);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        sb_j_greenBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                greenval = progress;
                tv_j_greenValue.setText("" + progress);
                hex = String.format("#%02X%02X%02X", redval, greenval, blueval);
                tv_j_hexValue.setText("" + hex);
                color = android.graphics.Color.rgb(redval, greenval, blueval);
                findViewById(R.id.main).setBackgroundColor(color);

                if (redval < 130 && blueval < 130 && greenval < 130)
                {
                    textColor = Color.WHITE;
                }
                else
                {
                    textColor = Color.BLACK;
                }
                tv_j_hexValue.setTextColor(textColor);
                tv_j_greenValue.setTextColor(textColor);
                tv_j_blueValue.setTextColor(textColor);
                tv_j_redValue.setTextColor(textColor);
                tv_j_greenText.setTextColor(textColor);
                tv_j_redText.setTextColor(textColor);
                tv_j_blueText.setTextColor(textColor);
                tv_j_hexText.setTextColor(textColor);

            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });


        //button listener

        btn_j_saveColor.setOnClickListener(v -> {
            String hex = String.format("#%02X%02X%02X", redval, greenval, blueval);

            SavedColor newColor = new SavedColor(redval, greenval, blueval, hex);

            savedColors.add(newColor);

            fillListView();

        });



    }

    private void fillListView()
    {
        scAdapter = new SavedColorAdapter(this, savedColors);
        lv_j_colorList.setAdapter(scAdapter);
    }



}