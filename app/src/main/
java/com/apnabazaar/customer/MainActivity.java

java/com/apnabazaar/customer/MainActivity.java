package com.apnabazaar.customer;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import java.util.concurrent.TimeUnit;

public class MainActivity extends Activity {
    private FirebaseAuth auth;
    private String verificationId;
    private EditText phoneInput;
    private EditText otpInput;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        auth = FirebaseAuth.getInstance();
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(60, 60, 60, 60);
        TextView title = new TextView(this);
        title.setText("APNA BAZAAR");
        title.setTextSize(32);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);
        TextView sub = new TextView(this);
        sub.setText("Mobile number se login karo");
        sub.setTextSize(16);
        sub.setGravity(Gravity.CENTER);
        layout.addView(sub);
        phoneInput = new EditText(this);
        phoneInput.setHint("10 digit mobile number");
        phoneInput.setInputType(2);
        layout.addView(phoneInput);
        Button sendBtn = new Button(this);
        sendBtn.setText("OTP BHEJO");
        layout.addView(sendBtn);
        otpInput = new EditText(this);
        otpInput.setHint("6 digit OTP");
        otpInput.setInputType(2);
        layout.addView(otpInput);
        Button verifyBtn = new Button(this);
        verifyBtn.setText("LOGIN KARO");
        layout.addView(verifyBtn);
        status = new TextView(this);
        status.setGravity(Gravity.CENTER);
        layout.addView(status);
        setContentView(layout);
        sendBtn.setOnClickListener(v -> sendOtp());
        verifyBtn.setOnClickListener(v -> verifyOtp());
    }
    
    private void sendOtp() {
        String number = phoneInput.getText().toString().trim();
        if (number.length() != 10) {
            Toast.makeText(this, "10 digit number dalo", Toast.LENGTH_SHORT).show();
            return;
        }
        status.setText("OTP bhej raha hai...");
        PhoneAuthOptions options = PhoneAuthOptions.newBuilder(auth)
                .setPhoneNumber("+91" + number)
                .setTimeout(60L, TimeUnit.SECONDS)
                .setActivity(this)
                .setCallbacks(new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                    @Override
                    public void onVerificationCompleted(PhoneAuthCredential credential) {
                        signIn(credential);
                    }
                    @Override
                    public void onVerificationFailed(FirebaseException e) {
                        status.setText("Galti: " + e.getMessage());
                    }
                    @Override
                    public void onCodeSent(String id, PhoneAuthProvider.ForceResendingToken token) {
                        verificationId = id;
                        status.setText("OTP bhej diya, SMS dekho");
                    }
                })
                .build();
        PhoneAuthProvider.verifyPhoneNumber(options);
    }

    private void verifyOtp() {
        String code = otpInput.getText().toString().trim();
        if (verificationId == null) {
            Toast.makeText(this, "Pehle OTP bhejo", Toast.LENGTH_SHORT).show();
            return;
        }
        if (code.length() != 6) {
            Toast.makeText(this, "6 digit OTP dalo", Toast.LENGTH_SHORT).show();
            return;
        }
        PhoneAuthCredential credential =
                PhoneAuthProvider.getCredential(verificationId, code);
        signIn(credential);
    }

    private void signIn(PhoneAuthCredential credential) {
        auth.signInWithCredential(credential)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        status.setText("Login ho gaya! Swagat hai");
                        Toast.makeText(this, "Login ho gaya", Toast.LENGTH_LONG).show();
                    } else {
                        status.setText("OTP galat hai, phir try karo");
                    }
                });
    }
}
