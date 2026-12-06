package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private static final int DEFAULT_SIZE_INDEX = 3; // US 9

    private int[] qty;
    private String[] sizes;
    private TextView[] txtQty;
    private TextView txtTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        txtTotal = findViewById(R.id.txtTotal);
        Button btnViewOrder = findViewById(R.id.btnViewOrder);
        LinearLayout menuContainer = findViewById(R.id.menuContainer);

        // Receive the username from MainActivity
        String username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        txtWelcome.setText("Welcome, " + username + "!");
        final String customer = username;

        // Build one card for every item in MenuItems
        int count = MenuItems.NAMES.length;
        qty = new int[count];
        sizes = new String[count];
        txtQty = new TextView[count];
        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < count; i++) {
            final int index = i;
            View card = inflater.inflate(R.layout.item_menu, menuContainer, false);

            ((TextView) card.findViewById(R.id.txtName)).setText(MenuItems.NAMES[i]);
            ((TextView) card.findViewById(R.id.txtPrice))
                    .setText("₱" + MenuItems.PRICES[i] + ".00");
            txtQty[i] = card.findViewById(R.id.txtQty);

            // Size dropdown
            sizes[i] = MenuItems.SIZES[DEFAULT_SIZE_INDEX];
            Spinner spinner = card.findViewById(R.id.spinnerSize);
            spinner.setAdapter(createSizeAdapter());
            spinner.setSelection(DEFAULT_SIZE_INDEX);
            spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view,
                                           int position, long id) {
                    sizes[index] = MenuItems.SIZES[position];
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) { }
            });

            card.findViewById(R.id.btnMinus).setOnClickListener(v -> {
                if (qty[index] > 0) {
                    qty[index]--;
                    refresh();
                }
            });

            card.findViewById(R.id.btnPlus).setOnClickListener(v -> {
                if (qty[index] < 99) {
                    qty[index]++;
                    refresh();
                }
            });

            menuContainer.addView(card);
        }

        // Explicit Intent: open the receipt and pass the order data
        btnViewOrder.setOnClickListener(v -> {
            if (getTotal() == 0) {
                Toast.makeText(DashboardActivity.this,
                        "Please add at least one item.",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(DashboardActivity.this, OrderSummaryActivity.class);
            intent.putExtra("username", customer);
            intent.putExtra("quantities", qty);
            intent.putExtra("sizes", sizes);
            startActivity(intent);
        });
    }

    // Spinner adapter with dark text so it stays readable on the white card
    private ArrayAdapter<String> createSizeAdapter() {
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_spinner_item, MenuItems.SIZES) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                ((TextView) view).setTextColor(0xFF111111);
                return view;
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                ((TextView) view).setTextColor(0xFF111111);
                view.setBackgroundColor(0xFFFFFFFF);
                return view;
            }
        };
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return adapter;
    }

    private int getTotal() {
        int total = 0;
        for (int i = 0; i < qty.length; i++) {
            total += qty[i] * MenuItems.PRICES[i];
        }
        return total;
    }

    private void refresh() {
        for (int i = 0; i < qty.length; i++) {
            txtQty[i].setText(String.valueOf(qty[i]));
        }
        txtTotal.setText("Total: ₱" + getTotal() + ".00");
    }
}