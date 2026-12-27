
package com.apnabazaar.customer;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("अपना बाजार");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(20, 120, 70));
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        EditText search = new EditText(this);
        search.setHint("सामान खोजें...");
        layout.addView(search);

        TextView welcome = new TextView(this);
        welcome.setText("आपका स्वागत है!");
        welcome.setTextSize(22);
        welcome.setTextColor(Color.BLACK);
        layout.addView(welcome);

        String[] products = {
            "चावल", "आटा", "चीनी",
            "तेल", "दाल", "साबुन"
        };

        for (String product : products) {
            Button button = new Button(this);
            button.setText(product);
            layout.addView(button);
        }

        TextView payment = new TextView(this);
        payment.setText("भुगतान: केवल Cash on Delivery");
        payment.setTextSize(16);
        layout.addView(payment);

        setContentView(layout);
    }
}
