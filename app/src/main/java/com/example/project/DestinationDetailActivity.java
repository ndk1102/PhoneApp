package com.example.project;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DestinationDetailActivity extends AppCompatActivity {
    public static final String EXTRA_ID = "destination_id";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_destination_detail);
        UiUtils.applyInsets(this);

        Destination d = Database.findById(getIntent().getStringExtra(EXTRA_ID));
        if (d == null) { finish(); return; }

        ((ImageView) findViewById(R.id.imgDetail)).setImageResource(d.getImageResId());
        ((TextView) findViewById(R.id.txtDetailName)).setText(d.getName());
        ((TextView) findViewById(R.id.txtDetailLocation)).setText(d.getLocation());
        ((TextView) findViewById(R.id.txtDetailDescription)).setText(d.getDescription());

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        ImageView fav = findViewById(R.id.btnFavorite);
        DestinationAdapter.bindHeart(fav, d.isFavorite());
        fav.setOnClickListener(v -> {
            d.setFavorite(!d.isFavorite());
            DestinationAdapter.bindHeart(fav, d.isFavorite());
        });

        String place = d.getName() + ", " + d.getLocation();
        findViewById(R.id.btnOpenMap).setOnClickListener(v -> UiUtils.openMap(this, place));
        findViewById(R.id.btnOpenWeather).setOnClickListener(v -> UiUtils.openWeather(this, place));
    }
}
