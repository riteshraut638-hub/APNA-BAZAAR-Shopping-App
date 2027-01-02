package com.apnabazaar.customer;

import android.app.*;
import android.graphics.*;
import android.os.Bundle;
import android.text.*;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {

    // emoji, naam, price, purana price, off, rating, category
    String[][] products = {
        {"🍚","Premium Chawal 5kg","399","499","20% off","★ 4.3","Chawal"},
        {"🌾","Gehu Atta 10kg","449","550","18% off","★ 4.5","Atta"},
        {"🍬","Cheeni 1kg Pack","45","55","18% off","★ 4.2","All"},
        {"🛢️","Sarso Tel 1 Litre","165","199","17% off","★ 4.4","Tel"},
        {"🫘","Arhar Daal 1kg","135","160","16% off","★ 4.3","All"},
        {"🧼","Nahane ka Sabun 4pc","99","140","29% off","★ 4.6","Sabun"},
        {"🥛","Doodh Powder 500g","210","260","19% off","★ 4.4","Dairy"},
        {"🍪","Biscuit Family Pack","79","100","21% off","★ 4.1","Snacks"}
    };

    String[] categories = {"All","Chawal","Atta","Tel","Sabun","Snacks","Dairy"};
    String[] catIcons = {"🛒","🍚","🌾","🛢️","🧼","🍪","🥛"};

    ArrayList<String[]> cart = new ArrayList<>();
    LinearLayout grid;
    EditText search;
    String selectedCat = "All";
    TextView cartMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#F5F5F5"));

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.VERTICAL);
        header.setBackgroundColor(Color.WHITE);
        header.setPadding(30,35,30,25);

        TextView title = new TextView(this);
        title.setText("APNA BAZAAR");
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(Color.parseColor("#9F2089"));
        header.addView(title);

        TextView sub = new TextView(this);
        sub.setText("📍 Bedauli  •  Free Delivery");
        sub.setTextColor(Color.GRAY);
        header.addView(sub);

        search = new EditText(this);
        search.setHint("🔍 Search Chawal, Atta, Tel...");
        search.setSingleLine(true);
        search.setBackgroundColor(Color.parseColor("#F0F0F0"));
        search.setPadding(30,25,30,25);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1,-2);
        sp.topMargin = 20;
        search.setLayoutParams(sp);
        header.addView(search);
        root.addView(header);

        // Search chalne ke liye
        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s,int a,int b,int c){}
            public void onTextChanged(CharSequence s,int a,int b,int c){ showProducts(); }
            public void afterTextChanged(Editable s){}
        });

        ScrollView scroll = new ScrollView(this);
        LinearLayout body = new LinearLayout(this);
        body.setOrientation(LinearLayout.VERTICAL);

        // Category tap ke liye
        HorizontalScrollView hsv = new HorizontalScrollView(this);
        hsv.setHorizontalScrollBarEnabled(false);
        LinearLayout catRow = new LinearLayout(this);
        catRow.setPadding(20,25,20,10);

        for (int i=0;i<categories.length;i++) {
            final String cat = categories[i];
            TextView tv = new TextView(this);
            tv.setText(catIcons[i]+"\n"+cat);
            tv.setGravity(Gravity.CENTER);
            tv.setTextSize(14);
            tv.setPadding(30,20,30,20);
            tv.setOnClickListener(v -> {
                selectedCat = cat;
                Toast.makeText(this, cat+" dikha raha hu", Toast.LENGTH_SHORT).show();
                showProducts();
            });
            catRow.addView(tv);
        }
        hsv.addView(catRow);
        body.addView(hsv);

        TextView offer = new TextView(this);
        offer.setText("  🔥 Aaj ka Offer - Sab par 20% tak OFF");
        offer.setTextColor(Color.WHITE);
        offer.setTypeface(null, Typeface.BOLD);
        offer.setBackgroundColor(Color.parseColor("#9F2089"));
        offer.setPadding(20,30,20,30);
        offer.setOnClickListener(v ->
            Toast.makeText(this,"Offer sab product par laga hai 🔥",Toast.LENGTH_SHORT).show());
        body.addView(offer);

        grid = new LinearLayout(this);
        grid.setOrientation(LinearLayout.VERTICAL);
        body.addView(grid);

        scroll.addView(body);
        root.addView(scroll, new LinearLayout.LayoutParams(-1,0,1));

        // Bottom menu tap ke liye
        LinearLayout bottom = new LinearLayout(this);
        bottom.setBackgroundColor(Color.WHITE);
        bottom.setPadding(0,20,0,20);

        bottom.addView(makeMenu("🏠\nHome", v -> {
            selectedCat="All"; search.setText(""); showProducts();
        }));
        bottom.addView(makeMenu("▦\nCategories", v ->
            Toast.makeText(this,"Upar category par tap karo",Toast.LENGTH_SHORT).show()));

        cartMenu = makeMenu("🛒\nCart (0)", v -> showCart());
        bottom.addView(cartMenu);

        bottom.addView(makeMenu("👤\nAccount", v ->
            new AlertDialog.Builder(this)
                .setTitle("👤 Mera Account")
                .setMessage("APNA BAZAAR\nBedauli\n\nOrder karne ke liye Cart me saaman jodo.")
                .setPositiveButton("OK",null).show()));

        root.addView(bottom);
        setContentView(root);
        showProducts();
    }

    TextView makeMenu(String text, View.OnClickListener click) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setGravity(Gravity.CENTER);
        tv.setTextSize(13);
        tv.setPadding(0,10,0,10);
        tv.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));
        tv.setOnClickListener(click);
        return tv;
    }

    void showProducts() {
        grid.removeAllViews();
        String q = search.getText().toString().toLowerCase().trim();
        ArrayList<String[]> list = new ArrayList<>();

        for (String[] p : products) {
            boolean catOk = selectedCat.equals("All") || p[6].equals(selectedCat);
            boolean searchOk = q.isEmpty() || p[1].toLowerCase().contains(q);
            if (catOk && searchOk) list.add(p);
        }

        if (list.isEmpty()) {
            TextView tv = new TextView(this);
            tv.setText("\n\n😔 Ye saaman nahi mila\nDusra naam likh ke dekho");
            tv.setGravity(Gravity.CENTER);
            tv.setTextSize(17);
            grid.addView(tv);
            return;
        }

        for (int i=0;i<list.size();i+=2) {
            LinearLayout row = new LinearLayout(this);
            row.setPadding(12,12,12,0);
            row.addView(makeCard(list.get(i)));
            if (i+1<list.size()) row.addView(makeCard(list.get(i+1)));
            else {
                View empty = new View(this);
                empty.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));
                row.addView(empty);
            }
            grid.addView(row);
        }
    }

    View makeCard(String[] p) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundColor(Color.WHITE);
        card.setPadding(25,25,25,25);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0,-2,1);
        lp.setMargins(8,8,8,8);
        card.setLayoutParams(lp);

        // Pure card par tap
        card.setOnClickListener(v ->
            new AlertDialog.Builder(this)
                .setTitle(p[0]+" "+p[1])
                .setMessage("Price: ₹"+p[2]+"\nPurana Price: ₹"+p[3]+"\nDiscount: "+p[4]+"\nRating: "+p[5]+"\nFree Delivery 🚚")
                .setPositiveButton("ADD TO CART",(d,w)->addToCart(p))
                .setNegativeButton("Band Karo",null)
                .show());

        TextView img = new TextView(this);
        img.setText(p[0]); img.setTextSize(65); img.setGravity(Gravity.CENTER);
        img.setBackgroundColor(Color.parseColor("#FFF0F7"));
        img.setPadding(0,40,0,40);
        card.addView(img);

        TextView name = new TextView(this);
        name.setText(p[1]); name.setTextSize(15); name.setPadding(0,15,0,5);
        card.addView(name);

        TextView price = new TextView(this);
        price.setText("₹"+p[2]+"  ₹"+p[3]+"  "+p[4]);
        price.setTypeface(null,Typeface.BOLD);
        price.setTextColor(Color.parseColor("#038D63"));
        card.addView(price);

        TextView rating = new TextView(this);
        rating.setText(p[5]+"  •  Free Delivery");
        rating.setTextColor(Color.GRAY); rating.setTextSize(12);
        card.addView(rating);

        Button add = new Button(this);
        add.setText("ADD TO CART");
        add.setTextColor(Color.parseColor("#9F2089"));
        add.setOnClickListener(v -> addToCart(p));
        card.addView(add);

        return card;
    }

    void addToCart(String[] p) {
        cart.add(p);
        cartMenu.setText("🛒\nCart ("+cart.size()+")");
        Toast.makeText(this,p[1]+" cart me gaya 🛒",Toast.LENGTH_SHORT).show();
    }

    void showCart() {
        if (cart.isEmpty()) {
            Toast.makeText(this,"Cart khaali hai, pehle saaman jodo",Toast.LENGTH_SHORT).show();
            return;
        }
        StringBuilder sb = new StringBuilder();
        int total = 0;
        for (String[] p : cart) {
            sb.append(p[0]).append(" ").append(p[1]).append(" - ₹").append(p[2]).append("\n");
            total += Integer.parseInt(p[2]);
        }
        sb.append("\nTotal: ₹").append(total).append("\nDelivery: FREE");

        new AlertDialog.Builder(this)
            .setTitle("🛒 Mera Cart")
            .setMessage(sb.toString())
            .setPositiveButton("ORDER KARO",(d,w)->
                Toast.makeText(this,"Order ho gaya ✅ ₹"+total,Toast.LENGTH_LONG).show())
            .setNegativeButton("Aur Saaman Lo",null)
            .show();
    }
}