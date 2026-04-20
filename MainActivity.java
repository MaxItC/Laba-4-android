import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                .replace(R.id.container_input, new InputFragment())
                .replace(R.id.container_result, new ResultFragment())
                .commit();
        }

        Button btnOpen = findViewById(R.id.btnOpenHistory);
btnOpen.setOnClickListener(v -> {
    Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
    startActivity(intent);
});
    }

    
}