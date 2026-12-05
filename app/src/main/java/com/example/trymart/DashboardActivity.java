package com.example.trymart;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private TabLayout tabs;
    private ListView productList;
    private ProductAdapter adapter;
    private final ArrayList<Product> allProducts = new ArrayList<>();
    private String selectedCategory = "All";
    private String userEmail = "";

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        userEmail = getIntent().getStringExtra("USER_EMAIL");
        if (userEmail == null) userEmail = "guest@trymart.com";

        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        tabs = findViewById(R.id.categoryTabs);
        productList = findViewById(R.id.productList);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> drawerLayout.openDrawer(navigationView));

        TextView welcome = findViewById(R.id.tvWelcomeUser);
        welcome.setText("Welcome, " + userEmail.split("@")[0] + "!");

        loadLocalProducts();
        adapter = new ProductAdapter(this, allProducts, this::showProductPopup);
        productList.setAdapter(adapter);
        registerForContextMenu(productList);
        productList.setOnItemClickListener((parent, view, position, id) -> {
            Product product = adapter.getItem(position);
            Toast.makeText(this, product.getName() + " selected", Toast.LENGTH_SHORT).show();
        });

        setupTabs();
        setupDrawer();
    }

    // Assignment 3: local internal data source (ArrayList) supplies the catalog.
    private void loadLocalProducts() {
        allProducts.clear();
        allProducts.add(new Product("Ray-Ban Aviator Glasses", "Eyewear", "Rs. 4,999", "Classic gold-frame sunglasses"));
        allProducts.add(new Product("Luxury Chronograph Watch", "Watches", "Rs. 12,500", "Elegant everyday timepiece"));
        allProducts.add(new Product("Velvet Matte Lipstick", "Beauty", "Rs. 1,250", "Smooth long-wear finish"));
        allProducts.add(new Product("Classic Denim Jacket", "Clothing", "Rs. 3,800", "Smart casual wardrobe essential"));
        allProducts.add(new Product("Round Frame Glasses", "Eyewear", "Rs. 2,999", "Lightweight modern frames"));
        allProducts.add(new Product("Leather Strap Watch", "Watches", "Rs. 7,200", "Minimal design with leather strap"));
    }

    private void setupTabs() {
        String[] names = {"All", "Eyewear", "Watches", "Beauty", "Clothing"};
        for (String name : names) tabs.addTab(tabs.newTab().setText(name));
        tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override public void onTabSelected(TabLayout.Tab tab) {
                selectedCategory = tab.getText().toString();
                adapter.filter(selectedCategory);
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) { }
            @Override public void onTabReselected(TabLayout.Tab tab) { }
        });
    }

    private void setupDrawer() {
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_catalog) {
                tabs.getTabAt(0).select();
                Toast.makeText(this, "Product catalog", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_orders) {
                Toast.makeText(this, "Your orders will appear here", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_profile) {
                Intent intent = new Intent(this, ProfileActivity.class);
                intent.putExtra("USER_EMAIL", userEmail);
                startActivity(intent);
            }
            drawerLayout.closeDrawer(navigationView);
            return true;
        });
    }

    // Assignment 3: context menu for actions on a selected product row.
    @Override public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo info) {
        super.onCreateContextMenu(menu, v, info);
        menu.setHeaderTitle("Product actions");
        menu.add(0, 1, 0, "Edit product");
        menu.add(0, 2, 1, "Delete product");
    }

    @Override public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        if (info == null) return super.onContextItemSelected(item);
        Product product = adapter.getItem(info.position);
        if (item.getItemId() == 1) {
            final android.widget.EditText input = new android.widget.EditText(this);
            input.setText(product.getName());
            new AlertDialog.Builder(this).setTitle("Edit product name").setView(input)
                    .setPositiveButton("Save", (dialog, which) -> {
                        String value = input.getText().toString().trim();
                        if (!value.isEmpty()) { product.setName(value); adapter.notifyDataSetChanged(); }
                    }).setNegativeButton("Cancel", null).show();
            return true;
        } else if (item.getItemId() == 2) {
            new AlertDialog.Builder(this).setTitle("Delete product?")
                    .setMessage("Remove " + product.getName() + " from this list?")
                    .setPositiveButton("Delete", (dialog, which) -> { adapter.removeProduct(product); allProducts.remove(product); })
                    .setNegativeButton("Cancel", null).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    // Assignment 3: popup menu attached to each product row.
    private void showProductPopup(View anchor, Product product) {
        android.widget.PopupMenu popup = new android.widget.PopupMenu(this, anchor);
        popup.getMenu().add("View details");
        popup.getMenu().add("Add to cart");
        popup.setOnMenuItemClickListener(item -> {
            if (item.getTitle().toString().equals("View details")) {
                new AlertDialog.Builder(this).setTitle(product.getName())
                        .setMessage(product.getDescription() + "\nCategory: " + product.getCategory() + "\nPrice: " + product.getPrice())
                        .setPositiveButton("Close", null).show();
            } else {
                Toast.makeText(this, product.getName() + " added to cart", Toast.LENGTH_SHORT).show();
            }
            return true;
        });
        popup.show();
    }

    // Assignment 3: application-level options menu.
    @Override public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.dashboard_options, menu);
        return true;
    }
    @Override public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_profile) {
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.putExtra("USER_EMAIL", userEmail);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == R.id.action_refresh) {
            adapter.filter(selectedCategory);
            Toast.makeText(this, "Product list refreshed", Toast.LENGTH_SHORT).show();
            return true;
        } else if (item.getItemId() == R.id.action_logout) {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
