package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerPopular;
    private DestinationAdapter adapter;
    private List<Destination> allDestinations;
    private EditText searchBar;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        searchBar = findViewById(R.id.searchBar);
        recyclerPopular = findViewById(R.id.recyclerPopular);
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        ImageView btnMenu = findViewById(R.id.btnMenu);
        ImageView userIcon = findViewById(R.id.userIcon);

        getOnBackPressedDispatcher().addCallback(this, new androidx.activity.OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });

        btnMenu.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        userIcon.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, LoginActivity.class)));

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_destinations) {
                Toast.makeText(this, "Tất cả địa danh", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_flight) {
                Toast.makeText(this, "Vé máy bay", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_weather) {
                Toast.makeText(this, "Thời tiết", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_stock) {
                Toast.makeText(this, "Chứng khoán", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_login) {
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        allDestinations = new ArrayList<>();
        allDestinations.add(new Destination("Vịnh Hạ Long", "Quảng Ninh", "Kỳ quan thiên nhiên thế giới","top1", R.drawable.vhl));
        allDestinations.add(new Destination("Phố cổ Hội An", "Quảng Nam", "Di sản văn hóa thế giới","top2", R.drawable.pcha));
        allDestinations.add(new Destination("Đà Lạt", "Lâm Đồng", "Thành phố ngàn hoa","top3", R.drawable.dpq));

        recyclerPopular.setLayoutManager(new LinearLayoutManager(this));
        recyclerPopular.setHasFixedSize(true);
        recyclerPopular.setNestedScrollingEnabled(false);
        List<Destination> top3 = new ArrayList<>(allDestinations.subList(0, Math.min(3, allDestinations.size())));
        adapter = new DestinationAdapter(top3, destination ->
                Toast.makeText(this, "Bạn chọn: " + destination.getName(), Toast.LENGTH_SHORT).show());
        recyclerPopular.setAdapter(adapter);

        findViewById(R.id.btnFlight).setOnClickListener(v -> Toast.makeText(this, "Vé máy bay đang phát triển", Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnWeather).setOnClickListener(v -> Toast.makeText(this, "Thời tiết đang phát triển", Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnStock).setOnClickListener(v -> Toast.makeText(this, "Chứng khoán đang phát triển", Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnMap).setOnClickListener(v -> Toast.makeText(this, "Bản đồ đang phát triển", Toast.LENGTH_SHORT).show());

        findViewById(R.id.txtSeeAll).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AllDestinationsActivity.class);
            startActivity(intent);
        });

        searchBar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { filter(s.toString()); }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void filter(String text) {
        List<Destination> filtered = new ArrayList<>();
        for (Destination d : allDestinations) {
            if (d.getName().toLowerCase().contains(text.toLowerCase()) ||
                    d.getLocation().toLowerCase().contains(text.toLowerCase())) {
                filtered.add(d);
            }
        }
        adapter.updateList(filtered);
    }

}