package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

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
        UiUtils.applyInsets(this);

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

        userIcon.setOnClickListener(v -> {
            if (AuthStore.isLoggedIn(this)) {
                drawerLayout.openDrawer(GravityCompat.START);
            } else {
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
            }
        });

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_destinations) {
                startActivity(new Intent(MainActivity.this, AllDestinationsActivity.class));
            } else if (id == R.id.nav_flight) {
                UiUtils.openFlights(this);
            } else if (id == R.id.nav_weather) {
                UiUtils.openWeather(this, "Việt Nam");
            } else if (id == R.id.nav_stock) {
                UiUtils.openStocks(this);
            } else if (id == R.id.nav_login) {
                if (AuthStore.isLoggedIn(this)) {
                    AuthStore.logout(this);
                    refreshAccount();
                    Toast.makeText(this, R.string.logged_out, Toast.LENGTH_SHORT).show();
                } else {
                    startActivity(new Intent(MainActivity.this, LoginActivity.class));
                }
            } else if (id == R.id.nav_about) {
                new AlertDialog.Builder(this)
                        .setTitle(R.string.app_name)
                        .setMessage(R.string.about_message)
                        .setPositiveButton(android.R.string.ok, null).show();
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        allDestinations = Database.getPopular(3);

        recyclerPopular.setLayoutManager(new LinearLayoutManager(this));
        recyclerPopular.setHasFixedSize(true);
        recyclerPopular.setNestedScrollingEnabled(false);
        adapter = new DestinationAdapter(new ArrayList<>(allDestinations), destination ->
                startActivity(new Intent(this, DestinationDetailActivity.class)
                        .putExtra(DestinationDetailActivity.EXTRA_ID, destination.getId())));
        recyclerPopular.setAdapter(adapter);

        findViewById(R.id.btnFlight).setOnClickListener(v -> UiUtils.openFlights(this));
        findViewById(R.id.btnWeather).setOnClickListener(v -> UiUtils.openWeather(this, "Việt Nam"));
        findViewById(R.id.btnStock).setOnClickListener(v -> UiUtils.openStocks(this));
        findViewById(R.id.btnMap).setOnClickListener(v -> UiUtils.openMap(this, "Địa danh du lịch Việt Nam"));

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

    @Override
    protected void onResume() {
        super.onResume();
        refreshAccount();
        if (adapter != null) adapter.notifyDataSetChanged(); // cập nhật trạng thái yêu thích
    }

    private void refreshAccount() {
        View header = navigationView.getHeaderView(0);
        boolean in = AuthStore.isLoggedIn(this);
        ((TextView) header.findViewById(R.id.navName))
                .setText(in ? AuthStore.currentName(this) : getString(R.string.guest));
        ((TextView) header.findViewById(R.id.navEmail))
                .setText(in ? AuthStore.currentEmail(this) : getString(R.string.not_logged_in));
        navigationView.getMenu().findItem(R.id.nav_login)
                .setTitle(in ? R.string.logout : R.string.login);
    }

    private void filter(String text) {
        adapter.updateList(DestinationFilter.filter(allDestinations, text));
    }
}
