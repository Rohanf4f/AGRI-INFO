package it.rit.agriinfo;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.QuickContactBadge;

import com.google.android.material.navigation.NavigationView;

public class CardSample extends AppCompatActivity {

    ImageView img_cotton;
    ImageView img_rice;
    ImageView img_sugarcane;
    ImageView img_tobacco;
    ImageView img_seasame;
    ImageView img_groundnut;
    ImageView img_tea;
    ImageView img_coconut;
    ImageView img_rubber;
    ImageView img_coffee;
    ImageView img_cashew;
    ImageView img_mango;
    ImageView img_grapes;
    ImageView img_banana;
    ImageView img_papaya;
    ImageView img_oranges;
    ImageView img_bhindi;
    ImageView img_carrot;
    ImageView img_chilli;
    ImageView img_potato;
    ImageView img_tomato;
    ImageView img_watermelon;
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    Toolbar toolbar;
    ActionBarDrawerToggle actionBarDrawerToggle;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_card_sample);
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.black)));

        img_cotton = findViewById(R.id.cotton);
        img_rice = findViewById(R.id.rice);
        img_sugarcane = findViewById(R.id.sugarcane);
        img_tobacco = findViewById(R.id.tobacco);
        img_seasame = findViewById(R.id.seasame);
        img_groundnut = findViewById(R.id.groundnut);
        img_tea = findViewById(R.id.tea);
        img_coconut = findViewById(R.id.coconut);
        img_rubber = findViewById(R.id.rubber);
        img_coffee = findViewById(R.id.coffee);
        img_cashew = findViewById(R.id.cashew);
        img_mango = findViewById(R.id.mango);
        img_grapes = findViewById(R.id.grapes);
        img_banana = findViewById(R.id.banana);
        img_papaya = findViewById(R.id.papaya);
        img_oranges = findViewById(R.id.oranges);
        img_bhindi = findViewById(R.id.bhindi);
        img_carrot = findViewById(R.id.carrot);
        img_chilli = findViewById(R.id.chilli);
        img_potato = findViewById(R.id.potato);
        img_tomato = findViewById(R.id.tomato);
        img_watermelon = findViewById(R.id.watermelon);


        img_cotton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //startActivity(new Intent(getApplicationContext(),AllTypes.class));
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "cotton");
                startActivity(i);
            }
        });


        img_rice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "rice");
                startActivity(i);
            }
        });

        img_sugarcane.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "sugarcane");
                startActivity(i);
            }
        });

        img_tobacco.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "tobacco");
                startActivity(i);
            }
        });

        img_seasame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "seasame");
                startActivity(i);
            }
        });

        img_groundnut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "groundnut");
                startActivity(i);
            }
        });

        img_tea.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "tea");
                startActivity(i);
            }
        });

        img_coconut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "coconut");
                startActivity(i);
            }
        });
        img_rubber.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "rubber");
                startActivity(i);
            }
        });

        img_coffee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "coffee");
                startActivity(i);
            }
        });

        img_cashew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "cashew");
                startActivity(i);
            }
        });

        img_mango.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "mango");
                startActivity(i);
            }
        });

        img_grapes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "grapes");
                startActivity(i);
            }
        });

        img_banana.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "banana");
                startActivity(i);
            }
        });
        img_papaya.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "papaya");
                startActivity(i);
            }
        });
        img_oranges.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "oranges");
                startActivity(i);
            }
        });
        img_bhindi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "bhindi");
                startActivity(i);
            }
        });
        img_carrot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "carrot");
                startActivity(i);
            }
        });

        img_chilli.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "chilli");
                startActivity(i);
            }
        });
        img_potato.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "potato");
                startActivity(i);
            }
        });
        img_tomato.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "tomato");
                startActivity(i);
            }
        });
        img_watermelon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(CardSample.this, AllTypes.class);
                i.putExtra("from", "watermelon");
                startActivity(i);
            }
        });

        drawerLayout = findViewById(R.id.drawarlayout);
        navigationView = findViewById(R.id.Navview);
        actionBarDrawerToggle = new ActionBarDrawerToggle(this, drawerLayout, R.string.menu_Open, R.string.close_menu);
        drawerLayout.addDrawerListener(actionBarDrawerToggle);
        actionBarDrawerToggle.syncState();
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                switch (item.getItemId()) {
                    case R.id.Nav_home:
                        Log.i("MENU_DRAWER_TAG", "HOME IS CLICKED");
                        startActivity(new Intent(getApplicationContext(), CardSample.class));
                        drawerLayout.closeDrawer(GravityCompat.START);
                        break;


                    case R.id.Nav_setting:
                        Log.i("SETTING_DRAWER_TAG", "About us IS CLICKED");
                        startActivity(new Intent(getApplicationContext(), About_us.class));
                        drawerLayout.closeDrawer(GravityCompat.START);
                        break;

                }

                return false;
            }
        });
      /*  toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });*/
    }
}

    /*    @Override
        public boolean onOptionsItemSelected(@NonNull MenuItem item) {

            if (actionBarDrawerToggle.onOptionsItemSelected(item)) {
                return true;
            }
            return super.onOptionsItemSelected(item);
        }*/
