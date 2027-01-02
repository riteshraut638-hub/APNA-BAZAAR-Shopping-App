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
if(n.length()!=10){Toast.makeText(this,"Sahi 10 digit mobile number dalo",Toast.LENGTH_SHORT).show();return;}
pref.edit().putString("mobile",n).apply();sendOtp(n);});
box.addView(cont);
TextView terms=tv("\nBy continuing, you agree to our Terms & Privacy policy",12,"#999999",false);terms.setGravity(Gravity.CENTER);box.addView(terms);
root.addView(box);setContentView(root);}
void sendOtp(String mobile){myOtp=String.valueOf(1000+new Random().nextInt(9000));showOtp(mobile);
new AlertDialog.Builder(this).setTitle("📩 Demo OTP").setMessage("Tumhara OTP hai: "+myOtp).setPositiveButton("OK",null).show();}
void showOtp(String mobile){LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(Color.WHITE);root.setPadding(55,60,55,40);
TextView back=tv("←  Back",17,"#222222",true);back.setOnClickListener(v->showLogin());root.addView(back);
root.addView(tv("\nOTP Verification",26,"#222222",true));
root.addView(tv("\nOTP bheja hai +91 "+mobile+" par",15,"#666666",false));
EditText otp=new EditText(this);otp.setHint("• • • •");otp.setInputType(2);otp.setSingleLine(true);otp.setTextSize(28);otp.setGravity(Gravity.CENTER);
otp.setBackground(bg("#F1F1F1",35));otp.setPadding(40,40,40,40);
LinearLayout.LayoutParams op=new LinearLayout.LayoutParams(-1,-2);op.topMargin=50;otp.setLayoutParams(op);root.addView(otp);
Button verify=btn("Verify OTP");
verify.setOnClickListener(v->{if(otp.getText().toString().trim().equals(myOtp))showLocation();
else Toast.makeText(this,"❌ Galat OTP hai",Toast.LENGTH_LONG).show();});
root.addView(verify);
TextView resend=tv("\nOTP nahi aaya?  Resend OTP",15,"#0C831F",true);resend.setGravity(Gravity.CENTER);
resend.setOnClickListener(v->sendOtp(mobile));root.addView(resend);setContentView(root);}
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
h.addView(tv(pref.getString("