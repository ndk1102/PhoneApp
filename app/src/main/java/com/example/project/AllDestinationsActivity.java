package com.example.project;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class AllDestinationsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_destinations);

        ImageView btnBack = findViewById(R.id.btnBack);
        RecyclerView recyclerAll = findViewById(R.id.recyclerAllDestinations);

        btnBack.setOnClickListener(v -> finish());

        recyclerAll.setLayoutManager(new LinearLayoutManager(this));
        recyclerAll.setAdapter(new DestinationAdapter(Database.getDestinations(), destination ->
                Toast.makeText(this, getString(R.string.toast_selected, destination.getName()),
                        Toast.LENGTH_SHORT).show()));
    }
}
