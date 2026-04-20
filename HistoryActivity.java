import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        ListView listView = findViewById(R.id.listViewHistory);
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        ArrayList<String> dataList = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_NAME, null);

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "Сховище пусте", Toast.LENGTH_LONG).show(); [cite: 32]
        } else {
            while (cursor.moveToNext()) {
                dataList.add(cursor.getString(1)); // Индекс 1 — это COLUMN_TEXT
            }
        }
        cursor.close();

        ArrayAdapter adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
        listView.setAdapter(adapter);
    }
}