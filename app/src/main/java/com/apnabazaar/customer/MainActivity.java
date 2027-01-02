package com.apnabazaar.customer;
import android.app.*;import android.content.*;import android.graphics.*;import android.graphics.drawable.*;
import android.os.Bundle;import android.text.*;import android.view.*;import android.widget.*;import java.util.*;
public class MainActivity extends Activity{
String[][]P={{"🍚","Chawal","5 kg","399","499","20% OFF","4.3","Rashan"},{"🌾","Gehu","10 kg","449","550","18% OFF","4.5","Rashan"},{"🥔","Aloo","1 kg","35","45","22% OFF","4.4","Sabzi"},{"🧅","Pyaz","1 kg","40","55","27% OFF","4.3","Sabzi"},{"🍅","Tamatar","500 g","30","40","25% OFF","4.2","Sabzi"},{"🛢️","Tel","1 Litre","165","199","17% OFF","4.4","Tel"},{"🍬","Cheeni","1 kg","45","55","18% OFF","4.2","Rashan"},{"🫘","Daal","1 kg","135","160","16% OFF","4.3","Rashan"},{"🌶️","Mirchi","250 g","25","35","28% OFF","4.1","Sabzi"},{"🧂","Namak","1 kg","28","35","20% OFF","4.6","Rashan"},{"🥛","Doodh","500 ml","32","35","9% OFF","4.5","Dairy"},{"🧼","Sabun","4 pc","99","140","29% OFF","4.6","Ghar"}};
String[]C={"All","Sabzi","Rashan","Tel","Dairy","Ghar"};
ArrayList<String[]>cart=new ArrayList<>();LinearLayout grid,catRow;EditText search;String cat="All",myOtp="";TextView cartMenu;SharedPreferences pref;
GradientDrawable bg(String col,int r){GradientDrawable g=new GradientDrawable();g.setColor(Color.parseColor(col));g.setCornerRadius(r);return g;}
TextView tv(String s,int size,String col,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(Color.parseColor(col));if(bold)t.setTypeface(null,Typeface.BOLD);return t;}
Button btn(String s){Button b=new Button(this);b.setText(s);b.setTextColor(Color.WHITE);b.setTextSize(17);b.setTypeface(null,Typeface.BOLD);b.setBackground(bg("#0C831F",35));
LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,135);lp.topMargin=35;b.setLayoutParams(lp);return b;}
protected void onCreate(Bundle b){super.onCreate(b);pref=getSharedPreferences("apna",MODE_PRIVATE);
if(pref.getBoolean("login",false))showHome();else showLogin();}
void showLogin(){LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.WHITE);
LinearLayout top=new LinearLayout(this);top.setOrientation(1);top.setBackgroundColor(Color.parseColor("#F8CB46"));top.setPadding(30,35,30,30);
String[] em={"🍚","🥔","🍅","🧅","🥛","🛢️","🌾","🍬","🫘","🧼","🌶️","🧂"};
for(int i=0;i<em.length;i+=4){LinearLayout r=new LinearLayout(this);
for(int j=0;j<4;j++){TextView e=tv(em[i+j],42,"#000000",false);e.setGravity(Gravity.CENTER);e.setBackground(bg("#E6F4F1",35));e.setPadding(0,35,0,35);
LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1);lp.setMargins(10,10,10,10);e.setLayoutParams(lp);r.addView(e);}top.addView(r);}
root.addView(top);
LinearLayout box=new LinearLayout(this);box.setOrientation(1);box.setPadding(55,45,55,40);box.setGravity(Gravity.CENTER_HORIZONTAL);
TextView logo=tv("APNA\nBAZAAR",20,"#0C831F",true);logo.setGravity(Gravity.CENTER);logo.setBackground(bg("#F8CB46",35));logo.setPadding(45,30,45,30);box.addView(logo);
TextView h1=tv("Bedauli ka apna bazaar",24,"#222222",true);h1.setPadding(0,35,0,8);h1.setGravity(Gravity.CENTER);box.addView(h1);
box.addView(tv("Log In or Sign Up",16,"#666666",false));
LinearLayout row=new LinearLayout(this);row.setPadding(0,45,0,0);
TextView flag=tv("🇮🇳 +91",17,"#222222",true);flag.setBackground(bg("#F1F1F1",30));flag.setPadding(30,32,30,32);row.addView(flag);
EditText mob=new EditText(this);mob.setHint("Enter mobile number");mob.setInputType(2);mob.setSingleLine(true);mob.setTextSize(16);
mob.setBackground(bg("#F1F1F1",30));mob.setPadding(40,32,40,32);
LinearLayout.LayoutParams mp=new LinearLayout.LayoutParams(0,-2,1);mp.leftMargin=20;mob.setLayoutParams(mp);row.addView(mob);box.addView(row);
Button cont=btn("Continue");
cont.setOnClickListener(v->{String n=mob.getText().toString().trim();
if(n.length()!=10){Toast.makeText(this,"Sahi 10 digit number dalo",Toast.LENGTH_SHORT).show();return;}
pref.edit().putString("mobile",n).apply();sendOtp(n);});
box.addView(cont);root.addView(box);setContentView(root);}
void sendOtp(String m){myOtp=String.valueOf(1000+new Random().nextInt(9000));showOtp(m);
new AlertDialog.Builder(this).setTitle("📩 Demo OTP").setMessage("Tumhara OTP hai: "+myOtp).setPositiveButton("OK",null).show();}
void showOtp(String m){LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.WHITE);root.setPadding(55,60,55,40);
TextView back=tv("←  Back",17,"#222222",true);back.setOnClickListener(v->showLogin());root.addView(back);
root.addView(tv("\nOTP Verification",26,"#222222",true));
root.addView(tv("\nOTP bheja hai +91 "+m+" par",15,"#666666",false));
EditText otp=new EditText(this);otp.setHint("• • • •");otp.setInputType(2);otp.setSingleLine(true);otp.setTextSize(28);otp.setGravity(Gravity.CENTER);
otp.setBackground(bg("#F1F1F1",35));otp.setPadding(40,40,40,40);
LinearLayout.LayoutParams op=new LinearLayout.LayoutParams(-1,-2);op.topMargin=50;otp.setLayoutParams(op);root.addView(otp);
Button verify=btn("Verify OTP");
verify.setOnClickListener(v->{if(otp.getText().toString().trim().equals(myOtp))showLocation();
else Toast.makeText(this,"❌ Galat OTP hai",Toast.LENGTH_LONG).show();});
root.addView(verify);
TextView resend=tv("\nOTP nahi aaya?  Resend OTP",15,"#0C831F",true);resend.setGravity(Gravity.CENTER);
resend.setOnClickListener(v->sendOtp(m));root.addView(resend);setContentView(root);}
void showLocation(){LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.parseColor("#F7F7F7"));root.setPadding(45,50,45,45);
TextView ban=tv("🛵  Choose a location\n30 minutes me delivery",20,"#7A5A00",true);
ban.setBackground(bg("#FFF3C4",35));ban.setPadding(45,55,45,55);root.addView(ban);
root.addView(tv("\nSelect delivery location",19,"#222222",true));
String[] loc={"📍 Bedauli","📍 Kalaiya","📍 Birgunj Road","📍 Mera Ghar"};
for(String l:loc){final String ll=l;TextView v=tv(l,17,"#222222",false);v.setBackground(bg("#FFFFFF",30));v.setPadding(40,40,40,40);
LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.topMargin=25;v.setLayoutParams(lp);
v.setOnClickListener(x->{pref.edit().putBoolean("login",true).putString("loc",ll).apply();showHome();});root.addView(v);}
setContentView(root);}
void showHome(){
LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.parseColor("#F7F7F7"));
LinearLayout h=new LinearLayout(this);h.setOrientation(1);h.setBackgroundColor(Color.parseColor("#F8CB46"));h.setPadding(40,45,40,30);h.setElevation(8);
LinearLayout top=new LinearLayout(this);top.addView(tv("APNA ",24,"#222222",true));top.addView(tv("BAZAAR",24,"#0C831F",true));
TextView bell=tv("🔔",20,"#222222",false);bell.setGravity(Gravity.RIGHT);bell.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));top.addView(bell);h.addView(top);
h.addView(tv(pref.getString("loc","Bedauli")+"  •  30 min Free Delivery",13,"#444444",true));
search=new EditText(this);search.setHint("🔍  Search Aloo, Pyaz, Tamatar...");search.setSingleLine(true);search.setTextSize(15);
search.setBackground(bg("#FFFFFF",40));search.setPadding(40,32,40,32);
LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2);sp.topMargin=28;search.setLayoutParams(sp);h.addView(search);root.addView(h);
search.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence a,int x,int y,int z){}public void onTextChanged(CharSequence a,int x,int y,int z){show();}public void afterTextChanged(Editable e){}});
ScrollView sc=new ScrollView(this);LinearLayout body=new LinearLayout(this);body.setOrientation(1);
HorizontalScrollView hs=new HorizontalScrollView(this);hs.setHorizontalScrollBarEnabled(false);
catRow=new LinearLayout(this);catRow.setPadding(25,30,25,15);hs.addView(catRow);body.addView(hs);makeCats();
TextView o=tv("🔥  GRAND SALE\nSab par 20% tak OFF",17,"#FFFFFF",true);
o.setBackground(bg("#0C831F",35));o.setPadding(40,40,40,40);
LinearLayout.LayoutParams op=new LinearLayout.LayoutParams(-1,-2);op.setMargins(25,10,25,10);o.setLayoutParams(op);body.addView(o);
TextView rec=tv("  Fresh Sabzi aur Rashan",18,"#222222",true);rec.setPadding(25,25,0,5);body.addView(rec);
grid=new LinearLayout(this);grid.setOrientation(1);body.addView(grid);sc.addView(body);
root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));
LinearLayout bot=new LinearLayout(this);bot.setBackgroundColor(Color.WHITE);bot.setPadding(0,22,0,22);bot.setElevation(12);
bot.addView(menu("🏠\nHome","#0C831F",v->{cat="All";search.setText("");makeCats();show();}));
bot.addView(menu("▦\nCategories","#555555",v->Toast.makeText(this,"Upar category dabao",Toast.LENGTH_SHORT).show()));
cartMenu=menu("🛒\nCart ("+cart.size()+")","#555555",v->showCart());bot.addView(cartMenu);
bot.addView(menu("👤\nAccount","#555555",v->new AlertDialog.Builder(this).setTitle("Account").setMessage("Mobile: +91 "+pref.getString("mobile","")).setPositiveButton("OK",null).setNegativeButton("Logout",(d,w)->{pref.edit().clear().apply();showLogin();}).show()));
root.addView(bot);setContentView(root);show();}
void makeCats(){catRow.removeAllViews();for(String c:C){final String cc=c;boolean sel=c.equals(cat);
TextView t=tv(c,14,sel?"#FFFFFF":"#333333",sel);t.setBackground(bg(sel?"#0C831F":"#FFFFFF",45));t.setPadding(45,22,45,22);
LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-2,-2);lp.rightMargin=18;t.setLayoutParams(lp);
t.setOnClickListener(v->{cat=cc;makeCats();show();});catRow.addView(t);}}
TextView menu(String tx,String col,View.OnClickListener cl){TextView t=tv(tx,13,col,false);t.setGravity(Gravity.CENTER);t.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));t.setOnClickListener(cl);return t;}
void show(){grid.removeAllViews();String q=search.getText().toString().toLowerCase().trim();ArrayList<String[]>l=new ArrayList<>();
for(String[]p:P)if((cat.equals("All")||p[7].equals(cat))&&(q.isEmpty()||p[1].toLowerCase().contains(q)))l.add(p);
for(int i=0;i<l.size();i+=2){LinearLayout r=new LinearLayout(this);r.setPadding(18,8,18,8);r.addView(card(l.get(i)));
if(i+1<l.size())r.addView(card(l.get(i+1)));else{View e=new View(this);e.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));r.addView(e);}grid.addView(r);}}
View card(String[]p){LinearLayout c=new LinearLayout(this);c.setOrientation(1);c.setBackground(bg("#FFFFFF",35));c.setPadding(28,28,28,28);c.setElevation(5);
LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1);lp.setMargins(10,10,10,10);c.setLayoutParams(lp);
TextView off=tv(p[5],11,"#FFFFFF",true);off.setBackground(bg("#038D63",20));off.setPadding(18,8,18,8);off.setLayoutParams(new LinearLayout.LayoutParams(-2,-2));c.addView(off);
TextView im=tv(p[0],58,"#000000",false);im.setGravity(Gravity.CENTER);im.setBackground(bg("#F2F8F2",30));im.setPadding(0,30,0,30);
LinearLayout.LayoutParams ip=new LinearLayout.LayoutParams(-1,-2);ip.topMargin=15;im.setLayoutParams(ip);c.addView(im);
c.addView(tv(p[1],17,"#222222",true));c.addView(tv(p[2],13,"#888888",false));
LinearLayout pr=new LinearLayout(this);pr.setPadding(0,12,0,5);pr.addView(tv("Rs "+p[3]+"  ",18,"#222222",true));
TextView old=tv("Rs "+p[4],14,"#999999",false);old.setPaintFlags(old.getPaintFlags()|Paint.STRIKE_THRU_TEXT_FLAG);pr.addView(old);c.addView(pr);
TextView rt=tv("★ "+p[6],12,"#FFFFFF",true);rt.setBackground(bg("#038D63",18));rt.setPadding(16,7,16,7);rt.setLayoutParams(new LinearLayout.LayoutParams(-2,-2));c.addView(rt);
Button bt=new Button(this);bt.setText("ADD");bt.setTextColor(Color.WHITE);bt.setTypeface(null,Typeface.BOLD);
bt.setBackground(bg("#0C831F",30));LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,105);bp.topMargin=20;bt.setLayoutParams(bp);
bt.setOnClickListener(v->add(p));c.addView(bt);return c;}
void add(String[]p){cart.add(p);if(cartMenu!=null)cartMenu.setText("🛒\nCart ("+cart.size()+")");Toast.makeText(this,p[1]+" cart me gaya",Toast.LENGTH_SHORT).show();}
void showCart(){LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.parseColor("#F7F7F7"));
LinearLayout head=new LinearLayout(this);head.setBackgroundColor(Color.WHITE);head.setPadding(40,45,40,35);head.setElevation(6);
TextView back=tv("←  ",22,"#222222",true);back.setOnClickListener(v->showHome());head.addView(back);
head.addView(tv("My Cart",21,"#222222",true));root.addView(head);
ScrollView sc=new ScrollView(this);LinearLayout body=new LinearLayout(this);body.setOrientation(1);body.setPadding(30,30,30,30);
if(cart.isEmpty()){TextView e=tv("\n\n🛒\n\nCart khaali hai",19,"#666666",false);e.setGravity(Gravity.CENTER);body.addView(e);}
else{
TextView del=tv("🛵  Delivery in 30 minutes",15,"#0C831F",true);
del.setBackground(bg("#E8F5E9",30));del.setPadding(35,35,35,35);body.addView(del);
LinkedHashMap<String,Integer> qty=new LinkedHashMap<>();LinkedHashMap<String,String[]> item=new LinkedHashMap<>();
for(String[]p:cart){int old=qty.containsKey(p[1])?qty.get(p[1]):0;qty.put(p[1],old+1);item.put(p[1],p);}
int total=0,mrp=0;
for(String name:qty.keySet()){String[]p=item.get(name);int q=qty.get(name);int price=Integer.parseInt(p[3])*q;total+=price;mrp+=Integer.parseInt(p[4])*q;
LinearLayout row=new LinearLayout(this);row.setBackground(bg("#FFFFFF",30));row.setPadding(28,28,28,28);row.setElevation(4);
LinearLayout.LayoutParams rp=new LinearLayout.LayoutParams(-1,-2);rp.topMargin=22;row.setLayoutParams(rp);
TextView logo=tv(p[0],38,"#000000",false);logo.setGravity(Gravity.CENTER);logo.setBackground(bg("#F2F8F2",25));logo.setPadding(25,25,25,25);row.addView(logo);
LinearLayout mid=new LinearLayout(this);mid.setOrientation(1);mid.setPadding(30,0,20,0);mid.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));
mid.addView(tv(p[1],17,"#222222",true));mid.addView(tv(p[2],13,"#888888",false));mid.addView(tv("Rs "+price,16,"#222222",true));row.addView(mid);
LinearLayout pm=new LinearLayout(this);pm.setBackground(bg("#0C831F",25));pm.setPadding(10,8,10,8);
TextView minus=tv("  -  ",19,"#FFFFFF",true);TextView num=tv(" "+q+" ",16,"#FFFFFF",true);TextView plus=tv("  +  ",19,"#FFFFFF",true);
minus.setOnClickListener(v->{cart.remove(p);showCart();});plus.setOnClickListener(v->{cart.add(p);showCart();});
pm.addView(minus);pm.addView(num);pm.addView(plus);row.addView(pm);body.addView(row);}
LinearLayout bill=new LinearLayout(this);bill.setOrientation(1);bill.setBackground(bg("#FFFFFF",30));bill.setPadding(40,40,40,40);
LinearLayout.LayoutParams blp=new LinearLayout.LayoutParams(-1,-2);blp.topMargin=35;bill.setLayoutParams(blp);
bill.addView(tv("Bill Details",18,"#222222",true));
bill.addView(tv("\nItem total   Rs "+mrp,15,"#555555",false));
bill.addView(tv("Discount     - Rs "+(mrp-total),15,"#038D63",true));
bill.addView(tv("Delivery     FREE",15,"#038D63",true));
bill.addView(tv("\nGrand Total  Rs "+total,19,"#222222",true));body.addView(bill);
final int ft=total;Button order=btn("Place Order  Rs "+total);
order.setOnClickListener(v->{cart.clear();new AlertDialog.Builder(this).setTitle("Order ho gaya!")
.setMessage("Total Rs "+ft).setPositiveButton("OK",(d,w)->showHome()).show();});
body.addView(order);}
sc.addView(body);root.addView(sc);setContentView(root);}
}