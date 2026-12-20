package com.example.androidversions2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.androidversions2.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private VersionAdapter adapter;
    private List<AndroidVersion> versions;
    private boolean isSortedByName = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        versions = getAndroidVersions();
        adapter = new VersionAdapter(this, versions);

        binding.rvAndroidVersions.setAdapter(adapter);
        binding.rvAndroidVersions.setHasFixedSize(true);

        binding.btnSort.setOnClickListener(v -> {
            List<AndroidVersion> sortedList = new ArrayList<>(versions);
            if (!isSortedByName) {
                Collections.sort(sortedList, Comparator.comparing(AndroidVersion::getCodeName));
                binding.btnSort.setText("Sort by Version (Desc)");
                isSortedByName = true;
            } else {
                Collections.sort(sortedList, (a, b) -> b.getVersion().compareTo(a.getVersion()));
                binding.btnSort.setText("Sort by Code Name (A-Z)");
                isSortedByName = false;
            }
            adapter.updateList(sortedList);
        });
    }

    private List<AndroidVersion> getAndroidVersions() {
        List<AndroidVersion> list = new ArrayList<>();
        list.add(new AndroidVersion(R.drawable.ic_donut, "Donut", "1.6"));
        list.add(new AndroidVersion(R.drawable.ic_eclair, "Éclair", "2.0 – 2.1"));
        list.add(new AndroidVersion(R.drawable.ic_froyo, "Froyo", "2.2 – 2.2.3"));
        list.add(new AndroidVersion(R.drawable.ic_gingerbread, "Gingerbread", "2.3 – 2.3.7"));
        list.add(new AndroidVersion(R.drawable.ic_honeycomb, "Honeycomb", "3.0 – 3.2.6"));
        list.add(new AndroidVersion(R.drawable.ic_ics, "Ice Cream Sandwich", "4.0 – 4.0.4"));
        list.add(new AndroidVersion(R.drawable.ic_jellybean, "Jelly Bean", "4.1 – 4.3.1"));
        list.add(new AndroidVersion(R.drawable.ic_kitkat, "KitKat", "4.4 – 4.4.4"));
        list.add(new AndroidVersion(R.drawable.ic_lollipop, "Lollipop", "5.0 – 5.1.1"));
        list.add(new AndroidVersion(R.drawable.ic_marshmallow, "Marshmallow", "6.0 – 6.0.1"));
        list.add(new AndroidVersion(R.drawable.ic_nougat, "Nougat", "7.0 – 7.1.2"));
        list.add(new AndroidVersion(R.drawable.ic_launcher_foreground, "Oreo", "8.0 – 8.1"));
        return list;
    }
}