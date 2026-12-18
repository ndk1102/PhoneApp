package com.example.project;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class AllDestinationsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_destinations);

        ImageView btnBack = findViewById(R.id.btnBack);
        RecyclerView recyclerAll = findViewById(R.id.recyclerAllDestinations);

        btnBack.setOnClickListener(v -> finish());

        List<Destination> list = new ArrayList<>();
        list.add(new Destination("Vịnh Hạ Long", "Quảng Ninh", "Di sản thiên nhiên thế giới","", R.drawable.vhl));
        list.add(new Destination("Phố cổ Hội An", "Quảng Nam", "Nét đẹp cổ kính bên sông Hoài","", R.drawable.pcha));
        list.add(new Destination("Đà Lạt", "Lâm Đồng", "Thành phố sương mù mộng mơ","", R.drawable.dpq));
        list.add(new Destination("Đảo Phú Quốc", "Kiên Giang", "Thiên đường đảo ngọc","", R.drawable.vhl));

        recyclerAll.setLayoutManager(new LinearLayoutManager(this));
        DestinationAdapter adapter = new DestinationAdapter(list, destination -> {
        });
        recyclerAll.setAdapter(adapter);
    }
}