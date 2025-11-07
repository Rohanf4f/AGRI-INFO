package it.rit.agriinfo;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;



public class CropCultivation extends AppCompatActivity {

    Button planting , variety , ferti_info, care, backcultivaton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crop_cultivation);

        planting = findViewById(R.id.planting);
        variety = findViewById(R.id.variety);
        ferti_info = findViewById(R.id.ferti_info);
        care = findViewById(R.id.care);
        backcultivaton= findViewById(R.id.back_cultivation);
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.black)));

            backcultivaton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                   CropCultivation.super.onBackPressed();
                }
            });


        Bundle extras = getIntent().getExtras();
        String from="";
        String from2="";
        if (extras != null) {
            from = extras.getString("from");
            from2 = extras.getString("from2");
            //The key argument here must match that used in the other activity
        }

   //     Toast.makeText(this, ""+from+" "+from2, Toast.LENGTH_SHORT).show();

        String finalFrom = from;
        String finalFrom2 = from2;
        planting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(CropCultivation.this,information_page.class);
                i.putExtra("from", finalFrom2);
                i.putExtra("from2", finalFrom);
                i.putExtra("from3","planting");
                startActivity(i);
            }
        });
        variety.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(CropCultivation.this,information_page.class);
                i.putExtra("from", finalFrom2);
                i.putExtra("from2", finalFrom);
                i.putExtra("from3","variety");
                startActivity(i);
            }
        });

        ferti_info.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(CropCultivation.this,information_page.class);
                i.putExtra("from", finalFrom2);
                i.putExtra("from2", finalFrom);
                i.putExtra("from3","fertilizer");
                startActivity(i);
            }
        });

        care.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(CropCultivation.this,information_page.class);
                i.putExtra("from", finalFrom2);
                i.putExtra("from2", finalFrom);
                i.putExtra("from3","care");
                startActivity(i);
            }
        });

    }
}