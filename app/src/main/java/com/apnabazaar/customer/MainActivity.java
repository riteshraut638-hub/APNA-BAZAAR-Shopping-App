package com.apnabazaar.customer;
import android.app.*;import android.content.*;import android.graphics.*;import android.graphics.drawable.*;
import android.os.Bundle;import android.text.*;import android.view.*;import android.widget.*;import java.util.*;
public class MainActivity extends Activity{
String[][]P={{"🍚","Premium Chawal","5 kg","399","499","20% OFF","4.3","Chawal"},{"🌾","Gehu Atta","10 kg","449","550","18% OFF","4.5","Atta"},{"🍬","Cheeni","1 kg","45","55","18% OFF","4.2","All"},{"🛢️","Sarso Tel","1 Litre","165","199","17% OFF","4.4","Tel"},{"🫘","Arhar Daal","1 kg","135","160","16% OFF","4.3","All"},{"🧼","Sabun Pack","4 pc","99","140","29% OFF","4.6","Sabun"},{"🥛","Doodh Powder","500 g","210","260","19% OFF","4.4","Dairy"},{"🍪","Biscuit Pack","Family","79","100","21% OFF","4.1","Snacks"}};
String[]C={"All","Chawal","Atta","Tel","Sabun","Snacks","Dairy"};
ArrayList<String[]>cart=new ArrayList<>();LinearLayout grid,catRow;EditText search;String cat="All";TextView cartMenu;SharedPreferences pref;
GradientDrawable bg(String col,int r){GradientDrawable g=new GradientDrawable();g.setColor(Color.parseColor(col));g.setCornerRadius(r);return g;}
TextView tv(String s,int size,String col,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(Color.parseColor(col));if(bold)t.setTypeface(null,Typeface.BOLD);return t;}
protected void onCreate(Bundle b){super.onCreate(b);pref=getSharedPreferences("apna",MODE_PRIVATE);
if(pref.getBoolean("login",false))showHome();else showLogin();}
// LOGIN PAGE - Blinkit jaisa
void showLogin(){LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.WHITE);
LinearLayout top=new LinearLayout(this);top.setOrientation(1);top.setBackgroundColor(Color.parseColor("#F8CB46"));top.setPadding(30,30,30,30);
TextView skip=tv("Skip login  ›",14,"#222222",true);skip.setBackground(bg("#FFFFFF",50));skip.setPadding(35,18,35,18);
skip.setLayoutParams(new LinearLayout.LayoutParams(-2,-2));skip.setGravity(Gravity.RIGHT);
LinearLayout sr=new LinearLayout(this);sr.setGravity(Gravity.RIGHT);sr.addView(skip);top.addView(sr);
skip.setOnClickListener(v->showLocation());
String[] em={"🍚","🛢️","🍫","🧼","🍦","🥤","☕","🍪","🥛","🍬","🌾","🫘"};
for(int i=0;i<em.length;i+=4){LinearLayout r=new LinearLayout(this);r.setPadding(0,15,0,0);
for(int j=0;j<4;j++){TextView e=tv(em[i+j],42,"#000000",false);e.setGravity(Gravity.CENTER);e.setBackground(bg("#E6F4F1",35));e.setPadding(0,35,0,35);
LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1);lp.setMargins(10,10,10,10);e.setLayoutParams(lp);r.addView(e);}top.addView(r);}
root.addView(top);
LinearLayout box=new LinearLayout(this);box.setOrientation(1);box.setPadding(55,45,55,40);box.setGravity(Gravity.CENTER_HORIZONTAL);
TextView logo=tv("APNA\nBAZAAR",20,"#0C831F",true);logo.setGravity(Gravity.CENTER);logo.setBackground(bg("#F8CB46",35));logo.setPadding(45,30,45,30);box.addView(logo);
TextView h1=tv("Bedauli ka apna bazaar",24,"#222222",true);h1.setPadding(0,35,0,8);h1.setGravity(Gravity.CENTER);box.addView(h1);
TextView h2=tv("Log In or Sign Up",16,"#666666",false);h2.setGravity(Gravity.CENTER);box.addView(h2);
LinearLayout row=new LinearLayout(this);row.setPadding(0,45,0,0);
TextView flag=tv("🇮🇳",24,"#000000",false);flag.setBackground(bg("#F1F1F1",30));flag.setPadding(35,28,35,28);row.addView(flag);
EditText mob=new EditText(this);mob.setHint("+91  Enter mobile number");mob.setInputType(2);mob.setSingleLine(true);mob.setTextSize(16);
mob.setBackground(bg("#F1F1F1",30));mob.setPadding(40,32,40,32);
LinearLayout.LayoutParams mp=new LinearLayout.LayoutParams(0,-2,1);mp.leftMargin=20;mob.setLayoutParams(mp);row.addView(mob);box.addView(row);
Button cont=new Button(this);cont.setText("Continue");cont.setTextColor(Color.WHITE);cont.setTextSize(17);cont.setTypeface(null,Typeface.BOLD);
cont.setBackground(bg("#0C831F",35));LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,135);cp.topMargin=35;cont.setLayoutParams(cp);
cont.setOnClickListener(v->{String n=mob.getText().toString().trim();
if(n.length()<10){Toast.makeText(this,"Sahi 10 digit mobile number dalo",Toast.LENGTH_SHORT).show();return;}
pref.edit().putString("mobile",n).apply();showLocation();});
box.addView(cont);
TextView terms=tv("\nBy continuing, you agree to our Terms of service & Privacy policy",12,"#999999",false);terms.setGravity(Gravity.CENTER);box.addView(terms);
root.addView(box);setContentView(root);}
// LOCATION PAGE
void showLocation(){LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.parseColor("#F7F7F7"));root.setPadding(45,50,45,45);
TextView ban=tv("🛵  Choose a location\nWe will deliver to your home in 30 minutes",20,"#7A5A00",true);
ban.setBackground(bg("#FFF3C4",35));ban.setPadding(45,55,45,55);root.addView(ban);
TextView t=tv("\nSelect delivery location",19,"#222222",true);root.addView(t);
EditText s=new EditText(this);s.setHint("🔍  Search for area, street name...");s.setSingleLine(true);
s.setBackground(bg("#FFFFFF",35));s.setPadding(40,35,40,35);
LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2);sp.topMargin=25;s.setLayoutParams(sp);root.addView(s);
String[] loc={"📍 Bedauli","📍 Kalaiya","📍 Birgunj Road","📍 Mera Ghar - Current Location"};
for(String l:loc){final String ll=l;TextView v=tv(l,17,"#222222",false);v.setBackground(bg("#FFFFFF",30));v.setPadding(40,40,40,40);
LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.topMargin=25;v.setLayoutParams(lp);
v.setOnClickListener(x->{pref.edit().putBoolean("login",true).putString("loc",ll).apply();
Toast.makeText(this,"Location set: "+ll,Toast.LENGTH_SHORT).show();showHome();});root.addView(v);}
setContentView(root);}
// HOME PAGE
void showHome(){
LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.parseColor("#F7F7F7"));
LinearLayout h=new LinearLayout(this);h.setOrientation(1);h.setBackgroundColor(Color.parseColor("#F8CB46"));h.setPadding(40,45,40,30);h.setElevation(8);
LinearLayout top=new LinearLayout(this);top.addView(tv("APNA ",24,"#222222",true));top.addView(tv("BAZAAR",24,"#0C831F",true));
TextView bell=tv("🔔",20,"#222222",false);bell.setGravity(Gravity.RIGHT);bell.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));top.addView(bell);h.addView(top);
String loc=pref.getString("loc","📍 Bedauli");h.addView(tv(loc+"  •  30 min me Free Delivery",13,"#444444",true));
search=new EditText(this);search.setHint("🔍  Search for Chawal, Atta, Tel...");search.setSingleLine(true);search.setTextSize(15);
search.setBackground(bg("#FFFFFF",40));search.setPadding(40,32,40,32);
LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2);sp.topMargin=28;search.setLayoutParams(sp);h.addView(search);root.addView(h);
search.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence a,int x,int y,int z){}public void onTextChanged(CharSequence a,int x,int y,int z){show();}public void afterTextChanged(Editable e){}});
ScrollView sc=new ScrollView(this);LinearLayout body=new LinearLayout(this);body.setOrientation(1);
HorizontalScrollView hs=new HorizontalScrollView(this);hs.setHorizontalScrollBarEnabled(false);
catRow=new LinearLayout(this);catRow.setPadding(25,30,25,15);hs.addView(catRow);body.addView(hs);makeCats();
TextView o=tv("🔥  GRAND SALE\nSab par 20% tak OFF  •  Free Delivery",17,"#FFFFFF",true);
o.setBackground(bg("#0C831F",35));o.setPadding(40,40,40,40);
LinearLayout.LayoutParams op=new LinearLayout.LayoutParams(-1,-2);op.setMargins(25,10,25,10);o.setLayoutParams(op);body.addView(o);
TextView rec=tv("  Recommended For You",18,"#222222",true);rec.setPadding(25,25,0,5);body.addView(rec);
grid=new LinearLayout(this);grid.setOrientation(1);body.addView(grid);
View gap=new View(this);gap.setLayoutParams(new LinearLayout.LayoutParams(-1,40));body.addView(gap);
sc.addView(body);root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));
LinearLayout bot=new LinearLayout(this);bot.setBackgroundColor(Color.WHITE);bot.setPadding(0,22,0,22);bot.setElevation(12);
bot.addView(menu("🏠\nHome","#0C831F",v->{cat="All";search.setText("");makeCats();show();}));
bot.addView(menu("▦\nCategories","#555555",v->Toast.makeText(this,"Upar category dabao",Toast.LENGTH_SHORT).show()));
cartMenu=menu("🛒\nCart (0)","#555555",v->showCart());bot.addView(cartMenu);
bot.addView(menu("👤\nAccount","#555555",v->new AlertDialog.Builder(this).setTitle("👤 Account").setMessage("Mobile: "+pref.getString("mobile","Guest")+"\n"+pref.getString("loc","")).setPositiveButton("OK",null).setNegativeButton("Logout",(d,w)->{pref.edit().clear().apply();showLogin();}).show()));
root.addView(bot);setContentView(root);show();}
void makeCats(){catRow.removeAllViews();for(String c:C){final String cc=c;boolean sel=c.equals(cat);
TextView t=tv(c,14,sel?"#FFFFFF":"#333333",sel);t.setBackground(bg(sel?"#0C831F":"#FFFFFF",45));t.setPadding(45,22,45,22);
LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-2,-2);lp.rightMargin=18;t.setLayoutParams(lp);t.setElevation(3);
t.setOnClickListener(v->{cat=cc;makeCats();show();});catRow.addView(t);}}
TextView menu(String tx,String col,View.OnClickListener cl){TextView t=tv(tx,13,col,false);t.setGravity(Gravity.CENTER);t.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));t.setOnClickListener(cl);return t;}
void show(){grid.removeAllViews();String q=search.getText().toString().toLowerCase().trim();ArrayList<String[]>l=new ArrayList<>();
for(String[]p:P)if((cat.equals("All")||p[7].equals(cat))&&(q.isEmpty()||p[1].toLowerCase().contains(q)))l.add(p);
if(l.isEmpty()){TextView t=tv("\n😔 Saaman nahi mila",17,"#555555",false);t.setGravity(Gravity.CENTER);grid.addView(t);return;}
for(int i=0;i<l.size();i+=2){LinearLayout r=new LinearLayout(this);r.setPadding(18,8,18,8);r.addView(card(l.get(i)));
if(i+1<l.size())r.addView(card(l.get(i+1)));else{View e=new View(this);e.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));r.addView(e);}grid.addView(r);}}
View card(String[]p){LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setBackground(bg("#FFFFFF",35));c.setPadding(28,28,28,28);c.setElevation(5);
LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1);lp.setMargins(10,10,10,10);c.setLayoutParams(lp);
c.setOnClickListener(v->new AlertDialog.Builder(this).setTitle(p[0]+" "+p[1]).setMessage(p[2]+"\nPrice ₹"+p[3]+"\nFree Delivery").setPositiveButton("ADD TO CART",(d,w)->add(p)).setNegativeButton("Band",null).show());
TextView off=tv(p[5],11,"#FFFFFF",true);off.setBackground(bg("#038D63",20));off.setPadding(18,8,18,8);off.setLayoutParams(new LinearLayout.LayoutParams(-2,-2));c.addView(off);
TextView im=tv(p[0],58,"#000000",false);im.setGravity(Gravity.CENTER);im.setPadding(0,25,0,25);c.addView(im);
c.addView(tv(p[1],16,"#222222",false));c.addView(tv(p[2],13,"#888888",false));
LinearLayout pr=new LinearLayout(this);pr.setPadding(0,12,0,5);pr.addView(tv("₹"+p[3]+"  ",18,"#222222",true));
TextView old=tv("₹"+p[4],14,"#999999",false);old.setPaintFlags(old.getPaintFlags()|Paint.STRIKE_THRU_TEXT_FLAG);pr.addView(old);c.addView(pr);
TextView rt=tv("★ "+p[6],12,"#FFFFFF",true);rt.setBackground(bg("#038D63",18));rt.setPadding(16,7,16,7);rt.setLayoutParams(new LinearLayout.LayoutParams(-2,-2));c.addView(rt);
c.addView(tv("Free Delivery",12,"#777777",false));
Button bt=new Button(this);bt.setText("ADD TO CART");bt.setTextColor(Color.WHITE);bt.setTextSize(13);bt.setTypeface(null,Typeface.BOLD);
bt.setBackground(bg("#0C831F",30));LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,105);bp.topMargin=20;bt.setLayoutParams(bp);
bt.setOnClickListener(v->add(p));c.addView(bt);return c;}
void add(String[]p){cart.add(p);cartMenu.setText("🛒\nCart ("+cart.size()+")");Toast.makeText(this,p[1]+" cart me gaya 🛒",Toast.LENGTH_SHORT).show();}
void showCart(){if(cart.isEmpty()){Toast.makeText(this,"Cart khaali hai",Toast.LENGTH_SHORT).show();return;}
StringBuilder sb=new StringBuilder();int total=0;for(String[]p:cart){sb.append(p[0]+" "+p[1]+" ₹"+p[3]+"\n");total+=Integer.parseInt(p[3]);}
sb.append("\nTotal ₹"+total+"\nDelivery FREE");final int ft=total;
new AlertDialog.Builder(this).setTitle("🛒 Mera Cart").setMessage(sb.toString()).setPositiveButton("ORDER KARO",(d,w)->Toast.makeText(this,"Order ho gaya ✅ ₹"+ft,Toast.LENGTH_LONG).show()).setNegativeButton("Aur Lo",null).show();}
}