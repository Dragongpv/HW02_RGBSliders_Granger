package com.example.hw02_rgbsliders_granger;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;

import java.util.ArrayList;

public class SavedColorAdapter extends BaseAdapter
{
    Context context;
    ArrayList<SavedColor> colorList;

    private int textColor;

    public SavedColorAdapter(Context c, ArrayList<SavedColor> sc)
    {
        context = c;
        colorList = sc;
    }

    @Override
    public int getCount()
    {
        return colorList.size();
    }

    @Override
    public Object getItem(int position)
    {
        return colorList.get(position);
    }

    @Override
    public long getItemId(int position)
    {
        return position;
    }

    @Override
    public View getView(int position, View view, ViewGroup parent)
    {
        if(view == null)
        {
            LayoutInflater mInflater = (LayoutInflater) context.getSystemService(MainActivity.LAYOUT_INFLATER_SERVICE);
            view = mInflater.inflate(R.layout.color_cell, null);
        }

        //find the GUI elements in our custom cell
        TextView red = view.findViewById(R.id.tv_v_cell_red);
        TextView green = view.findViewById(R.id.tv_v_cell_green);
        TextView blue = view.findViewById(R.id.tv_v_cell_blue);
        TextView hex = view.findViewById(R.id.tv_v_cell_hex);
        View root = view.findViewById(R.id.cell_root);

        //Get data for this color from the colorList
        //we can access different elements based off the
        //position value that is passed to this function
        SavedColor savedColor = colorList.get(position);

        //set the GUI for the custom cell
        red.setText("R: " + Integer.toString(savedColor.getRed()));
        green.setText("G: " + Integer.toString(savedColor.getGreen()));
        blue.setText("B: " + Integer.toString(savedColor.getBlue()));
        hex.setText("Hex: " + savedColor.getHex());

        int bgColor = Color.rgb(savedColor.getRed(),savedColor.getGreen(),savedColor.getBlue());
        root.setBackgroundColor(bgColor);


        if (savedColor.getBlue() < 130 && savedColor.getRed() < 130 && savedColor.getGreen() < 130)
        {
            textColor = Color.WHITE;
        }
        else
        {
            textColor = Color.BLACK;
        }

        red.setTextColor(textColor);
        green.setTextColor(textColor);
        blue.setTextColor(textColor);
        hex.setTextColor(textColor);



        return view;
    }
}
