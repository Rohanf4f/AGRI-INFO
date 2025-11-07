package it.rit.agriinfo;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class information_page extends AppCompatActivity {
    TextView info_text;
    String response = " ";
    Button back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_information_page);
        info_text = findViewById(R.id.info_text);
        back=findViewById(R.id.back_information);
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.black)));

        Bundle extras = getIntent().getExtras();
        String from = "", from2 = "", from3 = "";

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                information_page.super.onBackPressed();
            }
        });

        if (extras != null) {
            from = extras.getString("from");
            from2 = extras.getString("from2");
            from3 = extras.getString("from3");
            //The key argument here must match that used in the other activity
        }
     //   Toast.makeText(this, " "+from+" "+from2+ " "+from3, Toast.LENGTH_LONG).show();
        if (from.equals("cotton")) {
            if (from2.equals("CropC")) {
                if (from3.equals("planting")) {
                    response = getResources().getString(R.string.cotton_planting_operation);
                }
                if (from3.equals("variety")) {
                    response = getResources().getString(R.string.cotton_variety_details);
                }
                if (from3.equals("fertilizer")) {
                    response = getResources().getString(R.string.cotton_fertilizer_information);
                }
                if (from3.equals("care")) {
                    response = getResources().getString(R.string.cotton_after_care);
                }
            }
        }
        if (from.equals("rice")) {
            if (from2.equals("CropC")) {
                if (from3.equals("planting")) {
                    response = getResources().getString(R.string.rice_planting_operation);
                }
                if (from3.equals("variety")) {
                    response = getResources().getString(R.string.rice_variety_details);
                }
                if (from3.equals("fertilizer")) {
                    response = getResources().getString(R.string.rice_fertilizer_information);
                }
                if (from3.equals("care")) {
                    response = getResources().getString(R.string.rice_after_care);
                }
            }
        }

        if (from.equals("sugarcane")) {
            if (from2.equals("CropC")) {
                if (from3.equals("planting")) {
                    response = getResources().getString(R.string.sugarcane_planting_operation);
                }
                if (from3.equals("variety")) {
                    response = getResources().getString(R.string.sugarcane_variety_details);
                }
                if (from3.equals("fertilizer")) {
                    response = getResources().getString(R.string.sugarcane_fertilizer_information);
                }
                if (from3.equals("care")) {
                    response = getResources().getString(R.string.sugarcane_after_care);
                }
            }
        }
            if (from.equals("tobacco")) {
                if (from2.equals("CropC")) {
                    if (from3.equals("planting")) {
                        response = getResources().getString(R.string.tobacco_planting_operation);
                    }
                    if (from3.equals("variety")) {
                        response = getResources().getString(R.string.tobacco_variety_details);
                    }
                    if (from3.equals("fertilizer")) {
                        response = getResources().getString(R.string.tobacco_fertilizer_information);
                    }
                    if (from3.equals("care")) {
                        response = getResources().getString(R.string.tobacco_after_care);
                    }
                }
            }

                if (from.equals("seasame")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.sesame_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.sesame_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.sesame_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.sesame_after_care);
                        }
                    }
                }
                if (from.equals("groundnut")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.groundnut_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.groundnut_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.groundnut_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.groundnut_after_care);
                        }
                    }
                }
                if (from.equals("tea")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.tea_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.tea_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.tea_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.tea_after_care);
                        }
                    }
                }
                if (from.equals("coconut")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.coconut_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.coconut_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.coconut_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.coconut_after_care);
                        }
                    }
                }
                if (from.equals("rubber")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.rubber_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.rubber_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.rubber_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.rubber_after_care);
                        }
                    }
                }
                if (from.equals("coffee")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.coffee_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.coffee_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.coffee_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.coffee_after_care);
                        }
                    }
                }
                if (from.equals("cashew")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.cashew_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.cashew_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.cashew_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.cashew_after_care);
                        }
                    }
                }
                if (from.equals("mango")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.mango_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.mango_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.mango_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.mango_after_care);
                        }
                    }
                }
                if (from.equals("grapes")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.grapes_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.grapes_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.grapes_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.grapes_after_care);
                        }
                    }
                }
                if (from.equals("banana")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.banana_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.banana_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.banana_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.banana_after_care);
                        }
                    }
                }
                if (from.equals("papaya")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.papaya_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.papaya_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.papaya_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.papaya_after_care);
                        }
                    }
                }
                if (from.equals("oranges")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.oranges_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.oranges_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.oranges_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.oranges_after_care);
                        }
                    }
                }
                if (from.equals("bhindi")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.bhindi_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.bhindi_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.bhindi_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.bhindi_after_care);
                        }
                    }
                }
                if (from.equals("carrot")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.carrot_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.carrot_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.carrot_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.carrot_after_care);
                        }
                    }
                }
                if (from.equals("chilli")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.chilli_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.chilli_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.chilli_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.chilli_after_care);
                        }
                    }
                }
                if (from.equals("potato")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.potato_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.potato_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.potato_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.potato_after_care);
                        }
                    }
                }
                if (from.equals("tomato")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.tomato_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.tomato_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.tomato_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.tomato_after_care);
                        }
                    }
                }
                if (from.equals("watermelon")) {
                    if (from2.equals("CropC")) {
                        if (from3.equals("planting")) {
                            response = getResources().getString(R.string.watermelon_planting_operation);
                        }
                        if (from3.equals("variety")) {
                            response = getResources().getString(R.string.watermelon_variety_details);
                        }
                        if (from3.equals("fertilizer")) {
                            response = getResources().getString(R.string.watermelon_fertilizer_information);
                        }
                        if (from3.equals("care")) {
                            response = getResources().getString(R.string.watermelon_after_care);
                        }
                    }
                }


                info_text.setText(response);
            }
        }



