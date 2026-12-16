package com.tvplayer.app;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.KeyEvent;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;
import java.util.*;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(16,21,31);
    private final int PANEL = Color.rgb(29,37,51);
    private final int ACCENT = Color.rgb(57,198,180);
    private LinearLayout root;
    private String activeCategory = "Tümü";

    static class Show {
        String title, category, kind, description, source, url;
        Show(String t, String c, String k, String d, String s, String u) {
            title=t; category=c; kind=k; description=d; source=s; url=u;
        }
    }

    // Catalog entries are discovery records only. Availability and rights must be verified
    // by the official provider in the user's country before viewing.
    private final List<Show> catalog = Arrays.asList(
        // Yerli diziler
        new Show("Kurtlar Vadisi","Yerli","Dizi","Resmî bölüm arşivi ve ücretsiz erişim yayıncıda kontrol edilmelidir.","YouTube resmî yayıncı araması","https://www.youtube.com/results?search_query=Kurtlar+Vadisi+resmi+bolum"),
        new Show("Eşkıya Dünyaya Hükümdar Olmaz","Yerli","Dizi","Resmî bölüm arşivini kontrol edin.","atv resmî sitesi","https://www.atv.com.tr/"),
        new Show("Ben Bu Cihana Sığmazam","Yerli","Dizi","Resmî bölüm arşivini kontrol edin.","atv resmî sitesi","https://www.atv.com.tr/"),
        new Show("Çukur","Yerli","Dizi","Resmî bölüm erişimi yayıncıya bağlıdır.","Show TV resmî sitesi","https://www.showtv.com.tr/"),
        new Show("İçerde","Yerli","Dizi","Resmî bölüm erişimi yayıncıya bağlıdır.","Show TV resmî sitesi","https://www.showtv.com.tr/"),
        // Yabancı diziler - yayın ve ücretsiz erişim Türkiye'de sağlayıcıda kontrol edilir
        new Show("Under the Dome (Kubbenin Altında)","Yabancı","Dizi","3 sezon. Türkiye'de ücretsiz ve resmî erişim durumu kontrol edilmelidir.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Under%20the%20Dome"),
        new Show("Bodyguard","Yabancı","Dizi","1 sezon, 6 bölüm. İkinci sezon yayımlanmadı.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Bodyguard"),
        new Show("Arrow","Yabancı","Dizi","8 sezon. Türkiye'deki resmî izleme seçeneklerini kontrol edin.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Arrow"),
        new Show("The Walking Dead","Yabancı","Dizi","Türkiye'deki resmî izleme seçeneklerini kontrol edin.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=The%20Walking%20Dead"),
        new Show("Prison Break","Yabancı","Dizi","Türkiye'deki resmî izleme seçeneklerini kontrol edin.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Prison%20Break"),
        new Show("Grey's Anatomy","Yabancı","Dizi","Türkiye'deki resmî izleme seçeneklerini kontrol edin.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Grey%27s%20Anatomy"),
        new Show("Iron Fist","Yabancı","Dizi","Dövüş sanatlarında ustalaşarak şehre dönen Danny Rand.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Iron%20Fist"),
        new Show("The Punisher","Yabancı","Dizi","Eski asker Frank Castle'ın suç örgütleriyle mücadelesi.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=The%20Punisher"),
        new Show("Hanna","Yabancı","Dizi","Ormanda yetiştirilmiş, özel eğitimli genç bir savaşçının hikâyesi.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Hanna"),
        new Show("Nikita","Yabancı","Dizi","Gizli bir teşkilat tarafından eğitilen ajanın geri dönüşü.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Nikita"),
        new Show("Daredevil","Yabancı","Dizi","Gündüz avukat, gece suçla mücadele eden dövüş ustası.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Daredevil"),
        new Show("The Blacklist","Yabancı","Dizi","Suç, istihbarat ve büyük komplolar.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=The%20Blacklist"),
        new Show("Strike Back","Yabancı","Dizi","Özel operasyon timlerinin askerî görevleri.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Strike%20Back"),
        new Show("Reacher","Yabancı","Dizi","Eski askerî polis, zekâsı ve savaş yetenekleriyle suçluların karşısında.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Reacher"),
        new Show("Shooter","Yabancı","Dizi","Eski keskin nişancı, bir komplonun hedefi olur.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Shooter"),
        new Show("The Terminal List","Yabancı","Dizi","Özel kuvvetler geçmişi olan bir askerin intikam ve komplo hikâyesi.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=The%20Terminal%20List"),
        new Show("Banshee","Yabancı","Dizi","Gizemli geçmişe sahip, dövüşte usta bir adam küçük kasabada yeni kimlikle yaşar.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Banshee"),
        new Show("Warrior","Yabancı","Dizi","Dövüş sanatlarında usta bir adamın çetelerle mücadelesi.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Warrior"),
        new Show("Person of Interest","Yabancı","Dizi","Eski CIA ajanı, teknoloji ve gizli operasyonlar.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Person%20of%20Interest"),
        // Canlı TV: yayıncıların resmî sayfaları; doğrudan yayın akışı garantisi değildir
        new Show("TRT 1","TV Kanalları","Canlı TV","TRT'nin resmî canlı yayın sayfası. Ücretsiz erişim yayıncı koşullarına bağlıdır.","TRT 1 resmî canlı yayın","https://www.trt1.com.tr/canli-izle"),
        new Show("TRT Haber","TV Kanalları","Canlı TV","TRT Haber'in resmî canlı yayın sayfası.","TRT Haber resmî canlı yayın","https://www.trthaber.com/canli-yayin-izle/trt-haber/"),
        new Show("TRT Belgesel","TV Kanalları","Canlı TV","TRT Belgesel'in resmî sitesi ve canlı yayın alanı.","TRT Belgesel resmî sitesi","https://www.trtbelgesel.com.tr/"),
        // Film ve ücretsiz arşiv
        new Show("Spider-Man","Yabancı","Film","Yalnızca hak sahibinin ücretsiz sunduğu gösterimler kullanılmalıdır.","JustWatch Türkiye araması","https://www.justwatch.com/tr/arama?q=Spider-Man"),
        new Show("Ücretsiz kamu malı filmler","Ücretsiz","Film","Kamu malı veya açık lisanslı filmleri keşfedin; her filmin lisansını ayrıca kontrol edin.","Internet Archive","https://archive.org/details/feature_films")
    );

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN);
        buildHome();
    }

    private GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(radius);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setGravity(Gravity.CENTER_VERTICAL);
        return t;
    }

    private void buildHome() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(28,20,28,20);
        root.setBackgroundColor(BG);
        setContentView(root);

        TextView title = text("TV PLAYER", 28, Color.WHITE, true);
        root.addView(title, new LinearLayout.LayoutParams(-1,52));
        TextView subtitle = text("Canlı TV • film • yerli ve yabancı dizi keşfi", 15, ACCENT, false);
        root.addView(subtitle, new LinearLayout.LayoutParams(-1,32));

        HorizontalScrollView filters = new HorizontalScrollView(this);
        filters.setHorizontalScrollBarEnabled(false);
        LinearLayout filterRow = new LinearLayout(this);
        filterRow.setOrientation(LinearLayout.HORIZONTAL);
        String[] cats = {"Tümü","Canlı TV","Yerli","Yabancı","Ücretsiz","Film","Dizi"};
        for (String c: cats) {
            TextView chip = text(c,15,Color.WHITE,true);
            chip.setGravity(Gravity.CENTER);
            chip.setPadding(18,8,18,8);
            chip.setBackground(bg(c.equals(activeCategory)?ACCENT:PANEL,24));
            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-2,44);
            cp.setMargins(0,8,12,8);
            filterRow.addView(chip,cp);
            chip.setFocusable(true);
            chip.setOnClickListener(v->{ activeCategory=c; buildHome(); });
        }
        filters.addView(filterRow);
        root.addView(filters,new LinearLayout.LayoutParams(-1,60));

        TextView notice = text("Not: Katalog başlıkları keşif içindir. Ücretsiz izleme ve Türkiye yayın hakları her kaynakta ayrıca doğrulanır.",12,Color.LTGRAY,false);
        notice.setPadding(0,4,0,12);
        root.addView(notice);

        ScrollView scroll = new ScrollView(this);
        LinearLayout list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        for (Show s: catalog) {
            if (!activeCategory.equals("Tümü") &&
                !s.category.equals(activeCategory) && !s.kind.equals(activeCategory)) continue;
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(16,12,16,12);
            card.setBackground(bg(PANEL,12));
            TextView name = text(s.title,19,Color.WHITE,true);
            card.addView(name,new LinearLayout.LayoutParams(-1,34));
            TextView meta = text(s.kind+"  •  "+s.category+"  •  "+s.source,12,ACCENT,false);
            card.addView(meta,new LinearLayout.LayoutParams(-1,28));
            TextView desc = text(s.description,13,Color.LTGRAY,false);
            card.addView(desc,new LinearLayout.LayoutParams(-1,-2));
            Button open = new Button(this);
            open.setText(s.kind.equals("Canlı TV") ? "Resmî canlı yayını aç" : "Resmî kaynağı / ücretsiz erişimi kontrol et");
            open.setTextSize(12);
            open.setOnClickListener(v->openSource(s));
            card.addView(open,new LinearLayout.LayoutParams(-1,48));
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2);
            p.setMargins(0,0,0,12);
            list.addView(card,p);
        }
        scroll.addView(list);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        if (list.getChildCount()>0) list.getChildAt(0).requestFocus();
    }

    private void openSource(Show s) {
        try {
            Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(s.url));
            startActivity(i);
        } catch (Exception e) {
            Toast.makeText(this,"Kaynak açılamadı: "+e.getMessage(),Toast.LENGTH_LONG).show();
        }
    }
}
