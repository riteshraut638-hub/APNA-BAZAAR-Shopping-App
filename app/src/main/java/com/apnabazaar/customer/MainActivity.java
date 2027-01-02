
       package com.apnabazaar.customer;
import android.app.*;import android.graphics.*;import android.os.Bundle;
import android.text.*;import android.view.*;import android.widget.*;import java.util.*;
public class MainActivity extends Activity{
String[][]P={{"🍚","Premium Chawal 5kg","399","499","Chawal"},{"🌾","Gehu Atta 10kg","449","550","Atta"},{"🍬","Cheeni 1kg","45","55","All"},{"🛢️","Sarso Tel 1L","165","199","Tel"},{"🫘","Arhar Daal 1kg","135","160","All"},{"🧼","Sabun 4pc","99","140","Sabun"},{"🥛","Doodh Powder 500g","210","260","Dairy"},{"🍪","Biscuit Pack","79","100","Snacks"}};
String[]C={"All","Chawal","Atta","Tel","Sabun","Snacks","Dairy"};
ArrayList<String[]>cart=new ArrayList<>();LinearLayout grid;EditText search;String cat="All";TextView cartMenu;
protected void onCreate(Bundle b){super.onCreate(b);
LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.parseColor("#F5F5F5"));
LinearLayout h=new LinearLayout(this);h.setOrientation(1);h.setBackgroundColor(Color.WHITE);h.setPadding(30,35,30,25);
TextView t=new TextView(this);t.setText("APNA BAZAAR");t.setTextSize(24);t.setTypeface(null,Typeface.BOLD);t.setTextColor(Color.parseColor("#9F2089"));h.addView(t);
TextView s=new TextView(this);s.setText("📍 Bedauli • Free Delivery");s.setTextColor(Color.GRAY);h.addView(s);
search=new EditText(this);search.setHint("🔍 Search Chawal, Atta, Tel...");search.setSingleLine(true);search.setBackgroundColor(Color.parseColor("#F0F0F0"));search.setPadding(30,25,30,25);h.addView(search);root.addView(h);
search.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence a,int x,int y,int z){}public void onTextChanged(CharSequence a,int x,int y,int z){show();}public void afterTextChanged(Editable e){}});
ScrollView sc=new ScrollView(this);LinearLayout body=new LinearLayout(this);body.setOrientation(1);
HorizontalScrollView hs=new HorizontalScrollView(this);LinearLayout cr=new LinearLayout(this);cr.setPadding(20,25,20,10);
for(String c:C){final String cc=c;TextView tv=new TextView(this);tv.setText(c);tv.setTextSize(16);tv.setPadding(35,20,35,20);tv.setOnClickListener(v->{cat=cc;show();Toast.makeText(this,cc,Toast.LENGTH_SHORT).show();});cr.addView(tv);}
hs.addView(cr);body.addView(hs);
TextView o=new TextView(this);o.setText("  🔥 Aaj ka Offer - 20% tak OFF");o.setTextColor(Color.WHITE);o.setTypeface(null,Typeface.BOLD);o.setBackgroundColor(Color.parseColor("#9F2089"));o.setPadding(20,30,20,30);body.addView(o);
grid=new LinearLayout(this);grid.setOrientation(1);body.addView(grid);sc.addView(body);root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));
LinearLayout bot=new LinearLayout(this);bot.setBackgroundColor(Color.WHITE);bot.setPadding(0,20,0,20);
bot.addView(menu("🏠\nHome",v->{cat="All";search.setText("");show();}));
bot.addView(menu("▦\nCategories",v->Toast.makeText(this,"Upar category dabao",Toast.LENGTH_SHORT).show()));
cartMenu=menu("🛒\nCart (0)",v->showCart());bot.addView(cartMenu);
bot.addView(menu("👤\nAccount",v->new AlertDialog.Builder(this).setTitle("👤 Account").setMessage("APNA BAZAAR\nBedauli").setPositiveButton("OK",null).show()));
root.addView(bot);setContentView(root);show();}
TextView menu(String tx,View.OnClickListener cl){TextView tv=new TextView(this);tv.setText(tx);tv.setGravity(Gravity.CENTER);tv.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));tv.setOnClickListener(cl);return tv;}
void show(){grid.removeAllViews();String q=search.getText().toString().toLowerCase().trim();ArrayList<String[]>l=new ArrayList<>();
for(String[]p:P)if((cat.equals("All")||p[4].equals(cat))&&(q.isEmpty()||p[1].toLowerCase().contains(q)))l.add(p);
if(l.isEmpty()){TextView tv=new TextView(this);tv.setText("\n😔 Saaman nahi mila");tv.setGravity(Gravity.CENTER);tv.setTextSize(17);grid.addView(tv);return;}
for(int i=0;i<l.size();i+=2){LinearLayout r=new LinearLayout(this);r.setPadding(12,12,12,0);r.addView(card(l.get(i)));
if(i+1<l.size())r.addView(card(l.get(i+1)));else{View e=new View(this);e.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));r.addView(e);}grid.addView(r);}}
View card(String[]p){LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setBackgroundColor(Color.WHITE);c.setPadding(25,25,25,25);
LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1);lp.setMargins(8,8,8,8);c.setLayoutParams(lp);
c.setOnClickListener(v->new AlertDialog.Builder(this).setTitle(p[0]+" "+p[1]).setMessage("Price ₹"+p[2]+"\nPurana ₹"+p[3]+"\nFree Delivery").setPositiveButton("ADD TO CART",(d,w)->add(p)).setNegativeButton("Band",null).show());
TextView im=new TextView(this);im.setText(p[0]);im.setTextSize(60);im.setGravity(Gravity.CENTER);im.setBackgroundColor(Color.parseColor("#FFF0F7"));im.setPadding(0,40,0,40);c.addView(im);
TextView n=new TextView(this);n.setText(p[1]);n.setPadding(0,15,0,5);c.addView(n);
TextView pr=new TextView(this);pr.setText("₹"+p[2]+"  ₹"+p[3]);pr.setTypeface(null,Typeface.BOLD);pr.setTextColor(Color.parseColor("#038D63"));c.addView(pr);
Button bt=new Button(this);bt.setText("ADD TO CART");bt.setTextColor(Color.parseColor("#9F2089"));bt.setOnClickListener(v->add(p));c.addView(bt);return c;}
void add(String[]p){cart.add(p);cartMenu.setText("🛒\nCart ("+cart.size()+")");Toast.makeText(this,p[1]+" cart me gaya",Toast.LENGTH_SHORT).show();}
void showCart(){if(cart.isEmpty()){Toast.makeText(this,"Cart khaali hai",Toast.LENGTH_SHORT).show();return;}
StringBuilder sb=new StringBuilder();int total=0;for(String[]p:cart){sb.append(p[0]+" "+p[1]+" ₹"+p[2]+"\n");total+=Integer.parseInt(p[2]);}
sb.append("\nTotal ₹"+total);final int ft=total;
new AlertDialog.Builder(this).setTitle("🛒 Cart").setMessage(sb.toString()).setPositiveButton("ORDER KARO",(d,w)->Toast.makeText(this,"Order ho gaya ✅ ₹"+ft,Toast.LENGTH_LONG).show()).setNegativeButton("Aur Lo",null).show();}
}