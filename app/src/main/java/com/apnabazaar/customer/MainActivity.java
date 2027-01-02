package com.apnabazaar.customer;

import android.app.*;
import android.graphics.*;
import android.os.Bundle;
import android.text.*;
import android.view.*;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {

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

       