package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class AllDestinationsActivity extends AppCompatActivity {
    private DestinationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_destinations);
        UiUtils.applyInsets(this);

        ImageView btnBack = findViewById(R.id.btnBack);
        RecyclerView recyclerAll = findViewById(R.id.recyclerAllDestinations);
        btnBack.setOnClickListener(v -> finish());

        recyclerAll.setLayoutManager(new LinearLayoutManager(this));
        adapter = new DestinationAdapter(Database.getDestinations(), d ->
                startActivity(new Intent(this, DestinationDetailActivity.class)
                        .putExtra(DestinationDetailActivity.EXTRA_ID, d.getId())));
        recyclerAll.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) adapter.notifyDataSetChanged(); // cập nhật trạng thái yêu thích
    }
}
