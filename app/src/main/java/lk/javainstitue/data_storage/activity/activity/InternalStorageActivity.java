package lk.javainstitue.data_storage.activity.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

import lk.javainstitue.data_storage.R;

public class InternalStorageActivity extends AppCompatActivity {

    private Button storeBtn, retrieveBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_internal_storage);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        storeBtn = findViewById(R.id.storeBtn);
        retrieveBtn = findViewById(R.id.retrievebtn);

        storeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                storeData();
            }
        });

        retrieveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

    }

    private void storeData() {
        //getFilesDir(); //Files Directory -> lk.javainstitue.data_storage/files
        //getCacheDir(); //Cache Directory -> lk.javainstitue.data_storage/cache

//        File file = new File(getFilesDir(), "AppData.txt"); //lk.javainstitue.data_storage/files/Appdata.txt
        try {
            FileOutputStream fileOutputStream = openFileOutput("AppData.txt", MODE_PRIVATE);
            String text = "My name is norlan";
            fileOutputStream.write(text.getBytes());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void readData() {
        try {
            FileInputStream fileInputStream = openFileInput("AppData.txt");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                sb.append(line).append(line);
            }
            fileInputStream.close();
            bufferedReader.close();
            Toast.makeText(this, sb.toString(), Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}