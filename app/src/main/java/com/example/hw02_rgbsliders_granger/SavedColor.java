package com.example.hw02_rgbsliders_granger;

public class SavedColor
{
    private int red;
    private int green;
    private int blue;
    private String hex;

    public SavedColor(int red, int green, int blue, String hex)
    {
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.hex = hex;
    }

    public int getRed()
    {
        return red;
    }
    public int getGreen()
    {
        return green;
    }
    public int getBlue()
    {
        return blue;
    }
    public String getHex()
    {
        return hex;
    }


}
