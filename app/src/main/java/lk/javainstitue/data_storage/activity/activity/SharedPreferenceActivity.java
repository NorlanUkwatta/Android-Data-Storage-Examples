package lk.javainstitue.data_storage.activity.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import lk.javainstitue.data_storage.R;

public class SharedPreferenceActivity extends AppCompatActivity {

    private static final String APP_DATA = "my_app_data";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_shared_preference);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main),
                (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                    return insets;
                });

        EditText emailInput = findViewById(R.id.emailInput);
        EditText passwordInput = findViewById(R.id.passwordInput);
        Button submitBtn = findViewById(R.id.submitBtn);


        submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = emailInput.getText().toString().trim();
                String password = passwordInput.getText().toString().trim();
                if (email.equals("norlan@gmail.com") && password.equals("1234@")) {
                    Toast.makeText(SharedPreferenceActivity.this,
                            "Login Successful",
                            Toast.LENGTH_SHORT).show();
                    SharedPreferences sharedPreferences = getSharedPreferences(APP_DATA, MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putBoolean("isLoggedIn", true);
//                    editor.commit(); //immediately happen
                    editor.apply(); //asynchronously happen
                } else {
                    Toast.makeText(SharedPreferenceActivity.this,
                            "Please check your email & password",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    private void checksLoggedIn() {
        SharedPreferences sharedPreferences = getSharedPreferences(APP_DATA, MODE_PRIVATE);
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        if (isLoggedIn) {
            Toast.makeText(SharedPreferenceActivity.this,
                    "Already logged",
                    Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(SharedPreferenceActivity.this,
                    "Please Login",
                    Toast.LENGTH_SHORT).show();
        }
    }

}