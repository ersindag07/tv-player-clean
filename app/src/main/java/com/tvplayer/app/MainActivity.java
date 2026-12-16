
package com.tvplayer.app;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {

    private LinearLayout list;
    private String category = "Tümü";

    private final String[][] titles = {
        {"Kurtlar Vadisi", "Yerli", "Dizi"},
        {"Eşkıya Dünyaya Hükümdar Olmaz", "Yerli", "Dizi"},
        {"Ben Bu Cihana Sığmazam", "Yerli", "Dizi"},
        {"Çukur", "Yerli", "Dizi"},
        {"İçerde", "Yerli", "Dizi"},
        {"Arrow", "Yabancı", "Dizi"},
        {"The Walking Dead", "Yabancı", "Dizi"},
        {"Prison Break", "Yabancı", "Dizi"},
        {"Grey's Anatomy", "Yabancı", "Dizi"},
        {"Spider-Man", "Yabancı", "Film"},
        {"Ücretsiz filmler", "Ücretsiz", "Film"}
    };

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 20, 24, 20);
        root.setBackgroundColor(Color.rgb(15, 20, 32));

        TextView heading = new TextView(this);
        heading.setText("TV PLAYER");
        heading.setTextColor(Color.WHITE);
        heading.setTextSize(30);
        heading.setGravity(Gravity.CENTER);
        heading.setPadding(10, 15, 10, 20);
        root.addView(heading);

        TextView subtitle = new TextView(this);
        subtitle.setText("Film ve dizi keşfet");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(17);
        root.addView(subtitle);

        LinearLayout filters = new LinearLayout(this);
        filters.setOrientation(LinearLayout.HORIZONTAL);

        String[] categories = {"Tümü", "Yerli", "Yabancı", "Film", "Dizi"};

        for (String item : categories) {
            Button button = new Button(this);
            button.setText(item);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    category = item;
                    showTitles();
                }
            });
            filters.addView(button);
        }

        root.addView(filters);

        ScrollView scroll = new ScrollView(this);
        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(list);

        root.addView(scroll, new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1
        ));

        setContentView(root);
        showTitles();
    }

    private void showTitles() {
        list.removeAllViews();

        for (String[] item : titles) {
            final String title = item[0];
            String type = item[1];
            String format = item[2];

            if (!category.equals("Tümü")
                    && !category.equals(type)
                    && !category.equals(format)) {
                continue;
            }

            TextView card = new TextView(this);
            card.setText(title + "\n" + type + " • " + format
                    + "\nResmî ve yasal izleme seçeneklerini ara");
            card.setTextColor(Color.WHITE);
            card.setTextSize(18);
            card.setPadding(20, 22, 20, 22);
            card.setBackgroundColor(Color.rgb(35, 45, 62));

            LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                );
            params.setMargins(0, 8, 0, 8);

            list.addView(card, params);

            card.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openSearch(title);
                }
            });
        }
    }

    private void openSearch(String title) {
        String url = "https://www.justwatch.com/tr/arama?q="
                + Uri.encode(title);

        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
}
