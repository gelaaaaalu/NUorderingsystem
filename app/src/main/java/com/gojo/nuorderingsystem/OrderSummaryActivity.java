package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        TextView txtCustomer = findViewById(R.id.txtCustomer);
        TextView txtTotal = findViewById(R.id.txtTotal);
        LinearLayout receiptItems = findViewById(R.id.receiptItems);
        Button btnShare = findViewById(R.id.btnShare);

        // Receive the order data (same keys as the sender)
        String customer = getIntent().getStringExtra("username");
        int[] qty = getIntent().getIntArrayExtra("quantities");
        String[] sizes = getIntent().getStringArrayExtra("sizes");

        int count = MenuItems.NAMES.length;
        if (customer == null || customer.isEmpty()) customer = "Guest";
        if (qty == null || qty.length != count) qty = new int[count];
        if (sizes == null || sizes.length != count) sizes = new String[count];

        txtCustomer.setText("Customer: " + customer);

        StringBuilder shareText = new StringBuilder();
        shareText.append("NU Ordering System\n");
        shareText.append("Customer: ").append(customer).append("\n\n");

        int total = 0;
        for (int i = 0; i < count; i++) {
            if (qty[i] > 0) {
                int subtotal = qty[i] * MenuItems.PRICES[i];
                total += subtotal;

                String size = (sizes[i] == null) ? "" : " (" + sizes[i] + ")";
                String left = MenuItems.NAMES[i] + size + " x" + qty[i];
                String right = "₱" + subtotal + ".00";
                addRow(receiptItems, left, right);

                shareText.append(left).append("  ").append(right).append("\n");
            }
        }

        txtTotal.setText("₱" + total + ".00");
        shareText.append("\nTotal: ₱").append(total).append(".00");

        final String orderText = shareText.toString();

        // Implicit Intent: share the receipt
        btnShare.setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, orderText);
            startActivity(Intent.createChooser(share, "Share Order"));
        });
    }

    // Adds one receipt line: item name on the left, amount on the right
    private void addRow(LinearLayout parent, String left, String right) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        int pad = (int) (6 * getResources().getDisplayMetrics().density);
        row.setPadding(0, pad, 0, pad);

        TextView txtLeft = new TextView(this);
        txtLeft.setLayoutParams(new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        txtLeft.setText(left);
        txtLeft.setTextSize(16);
        txtLeft.setTextColor(0xFF111111);

        TextView txtRight = new TextView(this);
        txtRight.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));
        txtRight.setGravity(Gravity.END);
        txtRight.setText(right);
        txtRight.setTextSize(16);
        txtRight.setTextColor(0xFF111111);

        row.addView(txtLeft);
        row.addView(txtRight);
        parent.addView(row);
    }
}