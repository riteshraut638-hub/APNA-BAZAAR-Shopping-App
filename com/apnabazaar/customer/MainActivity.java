

package com.apnabazaar.customer;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.text.TextWatcher;
import android.text.Editable;
import java.util.ArrayList;

public class MainActivity extends Activity {

    LinearLayout layout, productsLayout;
    TextView cartText;
    int total = 0;
    int cartCount = 0;

    String[] names = {"चावल", "आटा", "चीनी", "तेल", "दाल", "साबुन"};
    int[] prices = {50, 40, 45, 150, 100, 30};

    ArrayList<String> cart = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(20,20,20,20);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("अपना बाजार");
        title.setTextSize(30);
        title.setTextColor(Color.rgb(20,120,70));
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        EditText search = new EditText(this);
        search.setHint("सामान खोजें...");
        layout.addView(search);

        cartText = new TextView(this);
        cartText.setText("🛒 Cart: 0 | Total: ₹0");
        cartText.setTextSize(20);
        cartText.setTextColor(Color.BLACK);
        layout.addView(cartText);

        TextView heading = new TextView(this);
        heading.setText("हमारे प्रोडक्ट");
        heading.setTextSize(22);
        heading.setTextColor(Color.BLACK);
        layout.addView(heading);

        productsLayout = new LinearLayout(this);
        productsLayout.setOrientation(1);
        layout.addView(productsLayout);

        showProducts("");

        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s,int st,int c,int a) {}
            public void onTextChanged(CharSequence s,int st,int before,int count) {
                showProducts(s.toString());
            }
            public void afterTextChanged(Editable e) {}
        });

        Button order = new Button(this);
        order.setText("ORDER NOW");
        layout.addView(order);

        order.setOnClickListener(v -> {
            if(cartCount == 0) {
                Toast.makeText(this,"पहले सामान Cart में जोड़ें",Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                    "ऑर्डर सिस्टम अभी जोड़ना बाकी है। Total: ₹"+total,
                    Toast.LENGTH_LONG).show();
            }
        });

        TextView payment = new TextView(this);
        payment.setText("भुगतान: केवल Cash on Delivery");
        payment.setTextSize(17);
        payment.setTextColor(Color.BLACK);
        layout.addView(payment);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(layout);
        setContentView(scroll);
    }

    void showProducts(String query) {
        productsLayout.removeAllViews();

        for(int i=0;i<names.length;i++) {
            final int index = i;

            if(!names[i].contains(query)) continue;

            TextView name = new TextView(this);
            name.setText(names[i]+" - ₹"+prices[i]);
            name.setTextSize(19);
            name.setTextColor(Color.BLACK);
            productsLayout.addView(name);

            Button add = new Button(this);
            add.setText("ADD TO CART");
            productsLayout.addView(add);

            add.setOnClickListener(v -> {
                total += prices[index];
                cartCount++;
                cart.add(names[index]);
                cartText.setText("🛒 Cart: "+cartCount+" | Total: ₹"+total);
                Toast.makeText(this,names[index]+" Cart में जुड़ गया",Toast.LENGTH_SHORT).show();
            });
        }
    }
}
