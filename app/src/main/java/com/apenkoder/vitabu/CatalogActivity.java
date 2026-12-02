package com.apenkoder.vitabu;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public final class CatalogActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScrollView scroll = new ScrollView(this);
        LinearLayout catalog = new LinearLayout(this);
        catalog.setOrientation(LinearLayout.VERTICAL);
        catalog.setPadding(dp(24), dp(24), dp(24), dp(24));
        scroll.setOnApplyWindowInsetsListener((view, insets) -> {
            view.setPadding(insets.getSystemWindowInsetLeft(), insets.getSystemWindowInsetTop(),
                    insets.getSystemWindowInsetRight(), insets.getSystemWindowInsetBottom());
            return insets;
        });
        scroll.addView(catalog);

        TextView title = new TextView(this);
        title.setText(R.string.app_name);
        title.setTextSize(32);
        catalog.addView(title);

        TextView section = new TextView(this);
        section.setText(R.string.sample_catalog);
        section.setTextSize(20);
        section.setPadding(0, dp(24), 0, dp(8));
        catalog.addView(section);

        for (String book : getResources().getStringArray(R.array.sample_books)) {
            TextView row = new TextView(this);
            row.setText(book);
            row.setTextSize(18);
            row.setPadding(0, dp(12), 0, dp(12));
            catalog.addView(row);
        }
        setContentView(scroll);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
