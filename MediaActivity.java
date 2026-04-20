import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.MediaController;
import android.widget.VideoView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MediaActivity extends AppCompatActivity {

    private VideoView videoView;
    private EditText etUrl;
    private static final int PICK_FILE_REQUEST = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_media);

        videoView = findViewById(R.id.videoView);
        etUrl = findViewById(R.id.etUrl);
        
        // Настройка контроллеров для видео
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        findViewById(R.id.btnPickFile).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("*/*"); // Выбор любого медиа-файла
            startActivityForResult(intent, PICK_FILE_REQUEST);
        });

        findViewById(R.id.btnPlayUrl).setOnClickListener(v -> {
            String url = etUrl.getText().toString();
            if (!url.isEmpty()) {
                playMedia(Uri.parse(url));
            }
        });

        findViewById(R.id.btnPlay).setOnClickListener(v -> videoView.start());
        findViewById(R.id.btnPause).setOnClickListener(v -> videoView.pause());
        findViewById(R.id.btnStop).setOnClickListener(v -> {
            videoView.stopPlayback();
            videoView.resume(); // Сброс к началу
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_FILE_REQUEST && resultCode == RESULT_OK && data != null) {
            playMedia(data.getData());
        }
    }

    private void playMedia(Uri uri) {
        videoView.setVideoURI(uri);
        videoView.start();
    }
}