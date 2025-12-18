import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.os.Bundle;
import android.widget.GridView;
import java.util.ArrayList;
import java.util.List;

public class CreateProfileForActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_profile_for);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // बैक बटन के लिए क्लिक लिसनर जोड़ें
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        GridView gridView = findViewById(R.id.profileOptionsGridView);
        List<ProfileOption> profileOptions = new ArrayList<>();
        profileOptions.add(new ProfileOption(R.drawable.ic_self, "Self"));
        profileOptions.add(new ProfileOption(R.drawable.ic_relative, "Relative"));
        profileOptions.add(new ProfileOption(R.drawable.ic_son, "Son"));
        profileOptions.add(new ProfileOption(R.drawable.ic_daughter, "Daughter"));
        profileOptions.add(new ProfileOption(R.drawable.ic_brother, "Brother"));
        profileOptions.add(new ProfileOption(R.drawable.ic_sister, "Sister"));
        profileOptions.add(new ProfileOption(R.drawable.ic_client, "Client (Marriage bureau)"));
        profileOptions.add(new ProfileOption(R.drawable.ic_friend, "Friend"));

        ProfileOptionAdapter adapter = new ProfileOptionAdapter(this, profileOptions);
        gridView.setAdapter(adapter);
    }
}