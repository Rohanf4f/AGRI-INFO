package it.rit.agriinfo;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class CropProtection extends AppCompatActivity {
    TextView res;
    Button backprotection;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crop_protection);
        Bundle extras=getIntent().getExtras();
        res=findViewById(R.id.info_text_pro);
        backprotection=findViewById(R.id.back_protection);
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.black)));

        backprotection.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CropProtection.super.onBackPressed();
            }
        });




        String value="",response="";
        if (extras != null) {
            value= extras.getString("from");
            //The key argument here must match that used in the other activity
        }
        if(value.equals("cotton")) {
            response = getResources().getString(R.string.cotton_protection);
        }
        if(value.equals("rice")) {
            response = getResources().getString(R.string.rice_protection);
        }
        if(value.equals("sugarcane")) {
            response = getResources().getString(R.string.sugarcane_protection);
        }
        if(value.equals("tobacco")) {
            response = getResources().getString(R.string.tobacco_protection);
        }
        if(value.equals("sesame")) {
            response = getResources().getString(R.string.sesame_protection);
        }
        if(value.equals("groundnut")) {
            response = getResources().getString(R.string.groundnut_protection);
        }
        if(value.equals("tea")) {
            response = getResources().getString(R.string.tea_protection);
        }
        if(value.equals("coconut")) {
            response = getResources().getString(R.string.coconut_protection);
        }
        if(value.equals("rubber")) {
            response = getResources().getString(R.string.rubber_protection);
        }
        if(value.equals("coffee")) {
            response = getResources().getString(R.string.coffee_protection);
        }
        if(value.equals("cashew")) {
            response = getResources().getString(R.string.cashew_protection);
        }
        if(value.equals("mango")) {
            response = getResources().getString(R.string.mango_protection);
        }
        if(value.equals("grapes")) {
            response = getResources().getString(R.string.grapes_protection);
        }
        if(value.equals("banana")) {
            response = getResources().getString(R.string.banana_protection);
        }
        if(value.equals("papaya")) {
            response = getResources().getString(R.string.papaya_protection);
        }
        if(value.equals("oranges")) {
            response = getResources().getString(R.string.oranges_protection);
        }
        if(value.equals("bhindi")) {
            response = getResources().getString(R.string.bhindi_protection);
        }
        if(value.equals("carrot")) {
            response = getResources().getString(R.string.carrot_protection);
        }
        if(value.equals("chilli")) {
            response = getResources().getString(R.string.chilli_protection);
        }
        if(value.equals("potato")) {
            response = getResources().getString(R.string.potato_protection);
        }
        if(value.equals("tomato")) {
            response = getResources().getString(R.string.tomato_protection);
        }
        if(value.equals("watermelon")) {
            response = getResources().getString(R.string.watermelon_protection);
        }

        res.setText(response);
    }
}