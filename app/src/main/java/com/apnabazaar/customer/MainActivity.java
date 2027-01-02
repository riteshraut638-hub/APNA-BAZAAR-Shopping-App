package com.apnabazaar.customer;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    String[][] products = {
        {"🍚", "Premium Chawal 5kg", "₹399", "₹499", "20% off", "★ 4.3"},
        {"🌾", "Gehu Atta 10kg", "₹449", "₹550", "18% off", "★ 4.5"},
        {"🍬", "Cheeni 1kg Pack", "₹45", "₹55", "18% off", "★ 4.2"},
        {"🛢️", "Sarso Tel 1 Litre", "₹165", "₹199", "17% off", "★ 4.4"},
        {"🫘", "Arhar Daal 1kg", "₹135", "₹160", "16% off", "★ 4.3"},
        {"🧼", "Nahane ka Sabun 4pc", "₹99", "₹140", "29% off", "★ 4.6"},
        {"🥛", "Doodh Powder 500g", "₹210", "₹260", "19% off", "★ 4.4"},
        {"🍪", "Biscuit Family Pack", "₹79", "₹100", "21% off", "★ 4.1"}
    };

    String[] categories = {"🛒\nAll", "🍚\nChawal", "🌾\nAtta", "🛢️\nTel", "🧼\nSabun", "🍪\nSnacks", "🥛\nDairy"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#F5F5F5"));

        // Header - Meesho style
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.VERTICAL);
        header.setBackgroundColor(Color.WHITE);
        header.setPadding(30, 35, 30, 25);

        TextView title = new TextView(this);
        title.setText("APNA BAZAAR");
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(Color.parseColor("#9F2089"));
        header.addView(title);

        TextView sub = new TextView(this);
        sub.setText("📍 Bedauli  •  Free Delivery");
        sub.setTextSize(13);
        sub.setTextColor(Color.GRAY);
        header.addView(sub);

        EditText search = new EditText(this);
        search.setHint("🔍  Search Chawal, Atta, Tel...");
        search.setBackgroundColor(Color.parseColor("#F0F0F0"));
        search.setPadding(30, 25, 30, 25);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = 20;
        search.setLayoutParams(sp);
        header.addView(search);
        root.addView(header);

        ScrollView scroll = new ScrollView(this);
        LinearLayout body = new LinearLayout(this);
        body.setOrientation(LinearLayout.VERTICAL);

        // Categories
        HorizontalScrollView hsv = new HorizontalScrollView(this);
        hsv.setHorizontalScrollBarEnabled(false);
        LinearLayout catRow = new LinearLayout(this);
        catRow.setPadding(20, 25, 20, 10);
        for (String c : categories) {
            TextView tv = new TextView(this);
            tv.setText(c);
            tv.setGravity(Gravity.CENTER);
            tv.setTextSize(14);
            tv.setPadding(25, 20, 25, 20);
            catRow.addView(tv);
        }
        hsv.addView(catRow);
        body.addView(hsv);

        TextView offer = new TextView(this);
        offer.setText("  🔥 Aaj ka Offer - Sab par 20% tak OFF");
        offer.setTextColor(Color.WHITE);
        offer.setTypeface(null, Typeface.BOLD);
        offer.setBackgroundColor(Color.parseColor("#9F2089"));
        offer.setPadding(20, 30, 20, 30);
        body.addView(offer);

        // Product Grid 2 column
        for (int i = 0; i < products.length; i += 2) {
            LinearLayout row = new LinearLayout(this);
            row.setPadding(12, 12, 12, 0);
            row.addView(makeCard(products[i]));
            if (i + 1 < products.length) row.addView(makeCard(products[i + 1]));
            body.addView(row);
        }

        scroll.addView(body);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        // Bottom Navigation
        LinearLayout bottom = new LinearLayout(this);
        bottom.setBackgroundColor(Color.WHITE);
        bottom.setPadding(0, 20, 0, 20);
        String[] menus = {"🏠\nHome", "▦\nCategories", "🛒\nCart", "👤\nAccount"};
        for (String m : menus) {
            TextView tv = new TextView(this);
            tv.setText(m);
            tv.setGravity(Gravity.CENTER);
            tv.setTextSize(13);
            tv.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1));
            bottom.addView(tv);
        }
        root.addView(bottom);

        setContentView(root);
    }

    View makeCard(String[] p) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundColor(Color.WHITE);
        card.setPadding(25, 25, 25, 25);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -2, 1);
        lp.setMargins(8, 8, 8, 8);
        card.setLayoutParams(lp);

        TextView img = new TextView(this);
        img.setText(p[0]);
        img.setTextSize(65);
        img.setGravity(Gravity.CENTER);
        img.setBackgroundColor(Color.parseColor("#FFF0F7"));
        img.setPadding(0, 40, 0, 40);
        card.addView(img);

        TextView name = new TextView(this);
        name.setText(p[1]);
        name.setTextSize(15);
        name.setPadding(0, 15, 0, 5);
        card.addView(name);

        TextView price = new TextView(this);
        price.setText(p[2] + "  " + p[3] + "  " + p[4]);
        price.setTextSize(15);
        price.setTypeface(null, Typeface.BOLD);
        price.setTextColor(Color.parseColor("#038D63"));
        card.addView(price);

        TextView rating = new TextView(this);
        rating.setText(p[5] + "  •  Free Delivery");
        rating.setTextSize(12);
        rating.setTextColor(Color.GRAY);
        card.addView(rating);

        Button add = new Button(this);
        add.setText("ADD TO CART");
        add.setTextColor(Color.parseColor("#9F2089"));
        add.setOnClickListener(v ->
            Toast.makeText(this, p[1] + " cart me gaya 🛒", Toast.LENGTH_SHORT).show()
        );
        card.addView(add);

        return card;
    }
}