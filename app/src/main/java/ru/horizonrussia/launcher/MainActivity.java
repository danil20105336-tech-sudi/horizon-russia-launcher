package ru.horizonrussia.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.graphics.Color;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(9, 10, 12);
    private final int panel = Color.rgb(24, 23, 19);
    private final int gold = Color.rgb(212, 175, 55);
    private final int white = Color.WHITE;
    private final int muted = 0xFFAAA69A;
    private final Handler serverHandler = new Handler(Looper.getMainLooper());
    private boolean serverCheckRunning = false;
    private Runnable serverRefreshTask;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );
        buildUi();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private GradientDrawable goldBorder(int color, int radius) {
        GradientDrawable d = shape(color, radius);
        d.setStroke(1, gold);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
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
        LinearLayout root = column();
        root.setPadding(24, 18, 24, 14);
        root.setBackgroundColor(bg);
        setContentView(root);

        // HEADER
        LinearLayout header = row();

        EmblemView emblem = new EmblemView();
        int emblemSize = (int) (72 * getResources().getDisplayMetrics().density);
        header.addView(emblem, new LinearLayout.LayoutParams(emblemSize, emblemSize));

        LinearLayout brand = column();
        brand.setPadding(13, 0, 0, 0);
        brand.addView(text("HORIZON RUSSIA", 21, white, true));
        brand.addView(text("PREMIUM ROLEPLAY COMMUNITY", 9, gold, true));
        header.addView(brand, lp(0, -2, 1));

        TextView version = text("LAUNCHER  •  v1.1.0", 10, muted, true);
        header.addView(version);
        root.addView(header);

        View gap = new View(this);
        root.addView(gap, lp(1, 18, 0));

        // MAIN CONTENT
        LinearLayout content = row();
        root.addView(content, lp(-1, 0, 1));

        // LEFT PANEL
        LinearLayout left = column();
        left.setPadding(22, 20, 22, 18);
        left.setBackground(goldBorder(panel, 18));
        content.addView(left, lp(0, -1, 1.15f));

        left.addView(text("✦  ОФИЦИАЛЬНЫЙ ЛАУНЧЕР", 11, gold, true));

        TextView title = text("ТВОЯ ИГРА.\nТВОИ ПРАВИЛА.", 29, white, true);
        title.setPadding(0, 12, 0, 8);
        left.addView(title);

        left.addView(text(
            "Добро пожаловать в HORIZON RUSSIA.\nСоздай свою историю в мире RolePlay.",
            13, muted, false
        ));

        View buttonGap = new View(this);
        left.addView(buttonGap, lp(1, 18, 0));

        Button play = new Button(this);
        play.setText("ИГРАТЬ");
        play.setTextColor(Color.BLACK);
        play.setTextSize(15);
        play.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        play.setAllCaps(false);
        play.setBackground(shape(gold, 13));
        left.addView(play, lp(-1, 54, 0));

        play.setOnClickListener(v ->
            new android.app.AlertDialog.Builder(this)
                .setTitle("HORIZON RUSSIA")
                .setMessage("Игровой клиент CRMP Mobile пока не подключён. После получения проверенной ссылки добавим загрузку и запуск игры.")
                .setPositiveButton("ПОНЯТНО", null)
                .show()
        );

        View spacer = new View(this);
        left.addView(spacer, lp(1, 0, 1));

        // RIGHT PANEL
        LinearLayout right = column();
        right.setPadding(20, 18, 20, 18);
        right.setBackground(shape(0xFF171715, 18));

        LinearLayout.LayoutParams rp = lp(0, -1, 0.85f);
        rp.setMargins(14, 0, 0, 0);
        content.addView(right, rp);

        right.addView(text("СТАТУС ПРОЕКТА", 11, gold, true));

        TextView status = text("●  ОЖИДАЕТ ПОДКЛЮЧЕНИЯ", 14, 0xFFE5C66B, true);
        status.setPadding(0, 12, 0, 18);
        right.addView(status);

        right.addView(text("ИГРОВЫЕ СЕРВЕРЫ", 11, gold, true));

        TextView serverInfo = text(
            "HORIZON RUSSIA — СЕРВЕР №1\\n185.207.214.14:3029\\nПроверка сервера...",
            13, white, false
        );
        serverInfo.setPadding(0, 10, 0, 10);
        right.addView(serverInfo);

        TextView refreshButton = text("↻  ОБНОВИТЬ", 11, gold, true);
        refreshButton.setGravity(Gravity.CENTER);
        refreshButton.setPadding(12, 8, 12, 8);
        refreshButton.setBackground(shape(0xFF302817, 10));
        refreshButton.setOnClickListener(v -> checkGameServer(status, serverInfo));
        right.addView(refreshButton, lp(-1, 42, 0));

        checkGameServer(status, serverInfo);

        serverRefreshTask = new Runnable() {
            @Override
            public void run() {
                checkGameServer(status, serverInfo);
                serverHandler.postDelayed(this, 30000);
            }
        };
        serverHandler.postDelayed(serverRefreshTask, 30000);

        View line = new View(this);
        line.setBackgroundColor(0xFF514426);
        LinearLayout.LayoutParams lineLp = lp(-1, 1, 0);
        lineLp.setMargins(0, 17, 0, 15);
        right.addView(line, lineLp);

        right.addView(text("ПОСЛЕДНИЕ НОВОСТИ", 11, gold, true));

        TextView news = text(
            "HORIZON RUSSIA открывает свои двери!\nСледи за новостями и обновлениями проекта.",
            13, white, false
        );
        news.setPadding(0, 10, 0, 0);
        right.addView(news);
        news.setOnClickListener(v ->
            new android.app.AlertDialog.Builder(this)
                .setTitle("Новости HORIZON RUSSIA")
                .setMessage(
                    "Добро пожаловать в HORIZON RUSSIA!\\n\\n" +
                    "НОВОСТЬ 1\\nРазработка проекта продолжается.\\n\\n" +
                    "НОВОСТЬ 2\\nОбновлён дизайн игрового лаунчера."
                )
                .setPositiveButton("ЗАКРЫТЬ", null)
                .show()
        );

        // FOOTER
        TextView footer = text(
            "HORIZON RUSSIA  ©  2026                         PREMIUM ROLEPLAY",
            10, muted, true
        );
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(4, 12, 4, 0);
        root.addView(footer);
    }


    private void checkGameServer(TextView status, TextView details) {
        if (serverCheckRunning) return;
        serverCheckRunning = true;
        status.setText("●  ПРОВЕРКА СЕРВЕРА...");

        new Thread(() -> {
            String resultStatus;
            String resultDetails;

            java.net.DatagramSocket socket = null;

            try {
                byte[] packet = {
                    83, 65, 77, 80,
                    (byte)185, (byte)207, (byte)214, (byte)14,
                    (byte)0xD5, 0x0B, 105
                };

                socket = new java.net.DatagramSocket();
                socket.setSoTimeout(4000);

                java.net.DatagramPacket request =
                    new java.net.DatagramPacket(
                        packet, packet.length,
                        java.net.InetAddress.getByName("185.207.214.14"),
                        3029
                    );

                socket.send(request);

                byte[] buffer = new byte[1500];
                java.net.DatagramPacket response =
                    new java.net.DatagramPacket(buffer, buffer.length);

                socket.receive(response);

                int len = response.getLength();

                if (len < 16 || buffer[0] != 83 ||
                    buffer[1] != 65 || buffer[2] != 77 ||
                    buffer[3] != 80 || buffer[10] != 105) {
                    throw new Exception("Неизвестный ответ сервера");
                }

                int players = (buffer[12] & 255) |
                    ((buffer[13] & 255) << 8);

                int maxPlayers = (buffer[14] & 255) |
                    ((buffer[15] & 255) << 8);
                int slots = maxPlayers > 0 ? maxPlayers : 100;

                resultStatus = "●  СЕРВЕР ДОСТУПЕН";
                resultDetails =
                    "HORIZON RUSSIA — СЕРВЕР №1\\n" +
                    "185.207.214.14:3029\\n" +
                    "Онлайн: " + players + " / " + slots;

            } catch (Exception e) {
                resultStatus = "●  НЕТ ОТВЕТА";
                resultDetails =
                    "HORIZON RUSSIA — СЕРВЕР №1\\n" +
                    "185.207.214.14:3029\\n" +
                    "Не удалось получить ответ.";
            } finally {
                if (socket != null) socket.close();
            }

            final String finalStatus = resultStatus;
            final String finalDetails = resultDetails;

            runOnUiThread(() -> {
                serverCheckRunning = false;
                status.setText(finalStatus);
                details.setText(finalDetails);
            });
        }).start();
    }

@Override
    protected void onDestroy() {
        if (serverRefreshTask != null) {
            serverHandler.removeCallbacks(serverRefreshTask);
        }
        super.onDestroy();
    }

    private class EmblemView extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        EmblemView() {
            super(MainActivity.this);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            canvas.save();
            float scale = Math.min(getWidth(), getHeight()) / 60f;
            canvas.translate((getWidth() - 60 * scale) / 2f, (getHeight() - 60 * scale) / 2f);
            canvas.scale(scale, scale);

            paint.setStyle(Paint.Style.FILL);
            paint.setColor(Color.rgb(24, 23, 19));
            canvas.drawCircle(30, 30, 29, paint);

            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(1.8f);
            paint.setColor(gold);
            canvas.drawCircle(30, 30, 28, paint);

            paint.setColor(gold);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(2.2f);

            Path shield = new Path();
            shield.moveTo(30, 4);
            shield.lineTo(51, 12);
            shield.lineTo(47, 38);
            shield.quadTo(42, 49, 30, 56);
            shield.quadTo(18, 49, 13, 38);
            shield.lineTo(9, 12);
            shield.close();
            canvas.drawPath(shield, paint);

            paint.setStyle(Paint.Style.FILL);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            paint.setTextSize(25);
            canvas.drawText("H", 30, 40, paint);

            paint.setTextSize(10);
            canvas.drawText("✦", 30, 17, paint);

            canvas.restore();
        }
    }
}
