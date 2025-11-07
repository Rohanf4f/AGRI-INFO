package it.rit.agriinfo;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import it.rit.agriinfo.R;

public class AllTypes extends AppCompatActivity {
    Button btn_cultivation, btn_Protection, btn_backcard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_types);
        btn_cultivation = findViewById(R.id.btn_cultivation);
        btn_Protection = findViewById(R.id.btn_Protection);
        btn_backcard = findViewById(R.id.back_card);
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.black)));


        btn_backcard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AllTypes.super.onBackPressed();
            }
        });


        Bundle extras=getIntent().getExtras();
        String value1="";
        if (extras != null) {
            value1 = extras.getString("from");
            //The key argument here must match that used in the other activity
        }
      //  Toast.makeText(this, ""+value1, Toast.LENGTH_SHORT).show();

        String finalValue = value1;
        btn_cultivation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //startActivity(new Intent(AllTypes.this,CropCultivation.class));
                Intent i=new Intent(AllTypes.this,CropCultivation.class);
                i.putExtra("from","CropC");
                i.putExtra("from2", finalValue);
                startActivity(i);
            }
        });
        btn_Protection.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //startActivity(new Intent(AllTypes.this,CropProtection.class));
                Intent i=new Intent(AllTypes.this,CropProtection.class);
                i.putExtra("from", finalValue);
                startActivity(i);
            }
        });
    }
}