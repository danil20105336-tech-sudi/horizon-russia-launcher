package ru.horizonrussia.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(12, 14, 19);
    private final int panel = Color.rgb(25, 28, 36);
    private final int red = Color.rgb(224,  forty(32), 48);
    private LinearLayout root;

    private int forty(int n) { return n; }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        buildUi();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(radius);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private LinearLayout row() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    private LinearLayout.LayoutParams lp(int w, int h, float weight) {
        return new LinearLayout.LayoutParams(w, h, weight);
    }

    private void buildUi() {
        root = column();
        root.setPadding(22, 14, 22, 14);
        root.setBackgroundColor(bg);
        setContentView(root);

        LinearLayout header = row();
        TextView emblem = text("H", 30, Color.WHITE, true);
        emblem.setGravity(Gravity.CENTER);
        emblem.setBackground(shape(red, 14));
        header.addView(emblem, new LinearLayout.LayoutParams(48, 48));
        LinearLayout brand = column();
        brand.setPadding(12, 0, 0, 0);
        brand.addView(text("HORIZON RUSSIA", 19, Color.WHITE, true));
        brand.addView(text("ROLEPLAY COMMUNITY", 10, 0xFF9CA3AF, true));
        header.addView(brand, lp(0, -2, 1));
        TextView version = text("LAUNCHER  •  v1.0.0", 11, 0xFF9CA3AF, true);
        header.addView(version);
        root.addView(header);

        View gap = new View(this); root.addView(gap, lp(1, 16, 0));

        LinearLayout content = row();
        root.addView(content, lp(-1, 0, 1));

        LinearLayout left = column();
        left.setPadding(18, 18, 18, 18);
        left.setBackground(shape(panel, 18));
        content.addView(left, lp(0, -1, 1.15f));
        left.addView(text("ДОБРО ПОЖАЛОВАТЬ", 11, 0xFFFF626B, true));
        TextView title = text("ТВОЯ ИГРА.\nТВОИ ПРАВИЛА.", 27, Color.WHITE, true);
        title.setPadding(0, 8, 0, 6);
        left.addView(title);
        left.addView(text("HORIZON RUSSIA — мир, в котором начинается твоя история.", 12, 0xFFB8BEC9, false));
        View spacer = new View(this); left.addView(spacer, lp(1, 0, 1));
        Button play = new Button(this);
        play.setText("СКАЧАТЬ ИГРУ");
        play.setTextColor(Color.WHITE);
        play.setTextSize(14);
        play.setAllCaps(false);
        play.setBackground(shape(red, 12));
        left.addView(play, lp(-1, 52, 0));
        play.setOnClickListener(v -> new AlertDialogMessage().show("Игровой клиент пока не подключён. Когда появится проверенная ссылка на CRMP Mobile, добавим безопасную загрузку."));

        LinearLayout right = column();
        right.setPadding(18, 18, 18, 18);
        right.setBackground(shape(0xFF1B202A, 18));
        LinearLayout.LayoutParams rp = lp(0, -1, 0.85f);
        rp.setMargins(12, 0, 0, 0);
        content.addView(right, rp);
        right.addView(text("СОСТОЯНИЕ ПРОЕКТА", 11, 0xFF9CA3AF, true));
        TextView status = text("●  ОЖИДАЕТ ПОДКЛЮЧЕНИЯ", 14, 0xFFFFC45C, true);
        status.setPadding(0, 12, 0, 16);
        right.addView(status);
        right.addView(text("ИГРОВЫЕ СЕРВЕРЫ", 11, 0xFF9CA3AF, true));
        right.addView(text("Серверы появятся после настройки адреса проекта.", 13, Color.WHITE, false));
        View line = new View(this); line.setBackgroundColor(0xFF343A46);
        LinearLayout.LayoutParams lineLp = lp(-1, 1, 0); lineLp.setMargins(0, 16, 0, 14);
        right.addView(line, lineLp);
        right.addView(text("ПОСЛЕДНИЕ НОВОСТИ", 11, 0xFF9CA3AF, true));
        TextView news = text("Добро пожаловать в HORIZON RUSSIA!\nСледи за обновлениями проекта.", 13, Color.WHITE, false);
        news.setPadding(0, 10, 0, 0);
        right.addView(news);

        TextView footer = text("HORIZON RUSSIA  ©  2026                                      СКОРО В ИГРЕ", 10, 0xFF737B89, true);
        footer.setGravity(Gravity.CENTER_VERTICAL);
        footer.setPadding(4, 12, 4, 0);
        root.addView(footer);
    }

    private class AlertDialogMessage {
        void show(String message) {
            new android.app.AlertDialog.Builder(MainActivity.this)
                .setTitle("HORIZON RUSSIA")
                .setMessage(message)
                .setPositiveButton("ПОНЯТНО", null)
                .show();
        }
    }
}
