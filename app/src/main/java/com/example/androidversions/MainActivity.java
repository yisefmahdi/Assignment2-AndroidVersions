package com.example.androidversions;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Assignment 2: AndroidVersions
// يوسف زياد مهدي (1320235804)
public class MainActivity extends AppCompatActivity {

    private static final String KEY_SORT_BY_NAME = "sort_by_name";

    private RecyclerView mRecyclerView;
    private MaterialButton mButtonSort;
    private AndroidVersionAdapter mAdapter;
    private List<AndroidVersion> mVersionList;

    // اذا true برتب ابجدي، واذا false برتب من احدث اصدار للاقدم
    private boolean mSortByName = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mRecyclerView = findViewById(R.id.recycler_versions);
        mButtonSort = findViewById(R.id.button_sort);

        // عرض عمودي للقائمة
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        mRecyclerView.setHasFixedSize(true);

        mVersionList = loadAndroidVersions();
        mAdapter = new AndroidVersionAdapter(this, mVersionList);
        mRecyclerView.setAdapter(mAdapter);

        // اذا لفت الشاشة نحافظ على طريقة الترتيب
        if (savedInstanceState != null) {
            mSortByName = savedInstanceState.getBoolean(KEY_SORT_BY_NAME, false);
            applySort(true);
        }

        // زر الترتيب ببدل بين ابجدي وتنازلي حسب رقم الاصدار
        mButtonSort.setOnClickListener(v -> {
            mSortByName = !mSortByName;
            applySort(false);
        });
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean(KEY_SORT_BY_NAME, mSortByName);
    }

    private void applySort(boolean skipDefaultSort) {
        if (mSortByName) {
            Collections.sort(mVersionList, (a, b) ->
                    normalizeName(a.getCodeName()).compareToIgnoreCase(normalizeName(b.getCodeName())));
            mButtonSort.setText(R.string.sort_by_version);
        } else {
            if (!skipDefaultSort) {
                Collections.sort(mVersionList, (a, b) ->
                        Double.compare(parseStartVersion(b.getVersion()), parseStartVersion(a.getVersion())));
            }
            mButtonSort.setText(R.string.sort_by_name);
        }
        mAdapter.notifyDataSetChanged();
    }

    // عشان حرف E عليه حركة (Éclair) يترتب صح بين Donut و Froyo
    private String normalizeName(String text) {
        return Normalizer.normalize(text, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
    }

    // بناخذ اول رقم من الاصدار للترتيب التنازلي
    private double parseStartVersion(String versionText) {
        String first = versionText.split("[^0-9.]")[0];
        try {
            return Double.parseDouble(first);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private List<AndroidVersion> loadAndroidVersions() {
        List<AndroidVersion> list = new ArrayList<>();
        list.add(new AndroidVersion(R.drawable.android_donut, "Donut", "1.6"));
        list.add(new AndroidVersion(R.drawable.android_eclair, "Éclair", "2.0 - 2.1"));
        list.add(new AndroidVersion(R.drawable.android_froyo, "Froyo", "2.2 - 2.2.3"));
        list.add(new AndroidVersion(R.drawable.android_gingerbread, "Gingerbread", "2.3 - 2.3.7"));
        list.add(new AndroidVersion(R.drawable.android_honeycomb, "Honeycomb", "3.0 - 3.2.6"));
        list.add(new AndroidVersion(R.drawable.android_ics, "Ice Cream Sandwich", "4.0 - 4.0.4"));
        list.add(new AndroidVersion(R.drawable.android_jelly_bean, "Jelly Bean", "4.1 - 4.3.1"));
        list.add(new AndroidVersion(R.drawable.android_kitkat, "KitKat", "4.4 - 4.4.4"));
        list.add(new AndroidVersion(R.drawable.android_lollipop, "Lollipop", "5.0 - 5.1.1"));
        list.add(new AndroidVersion(R.drawable.android_marshmallow, "Marshmallow", "6.0 - 6.0.1"));
        list.add(new AndroidVersion(R.drawable.android_nougat, "Nougat", "7.0 - 7.1.2"));
        list.add(new AndroidVersion(R.drawable.android_oreo, "Oreo", "8.0 - 8.1"));
        return list;
    }
}
