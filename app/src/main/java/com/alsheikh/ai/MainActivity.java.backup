package com.alsheikh.ai;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends Activity {

    TextView status;
    VideoView video;

    final int GOLD = 0xFFFFD36A;
    final int DARK = 0xFF0B0B0F;
    final int PANEL = 0xFF19191F;
    final int BLUE = 0xFF1688FF;

    int dp(float value) {
        return (int)(value * getResources().getDisplayMetrics().density);
    }

    GradientDrawable shape(int color, int stroke, int radius) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(dp(radius));
        if (stroke != 0) bg.setStroke(dp(1), stroke);
        return bg;
    }

    TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    TextView feature(String emoji, String name, String description) {
        TextView item = text(
            emoji + "\n" + name + "\n" + description,
            17, Color.WHITE, true
        );
        item.setPadding(dp(8), dp(15), dp(8), dp(15));
        item.setBackground(shape(PANEL, 0xFF8A672B, 20));
        item.setElevation(dp(3));
        item.setOnClickListener(v -> {
            if (name.equals("تحرير الفيديو")) {
                chooseVideo();
            } else if (name.equals("تحويل الصور إلى فيديو")) {
                status.setText("ميزة تحويل الصور إلى فيديو قيد التطوير");
            } else if (name.equals("التعليق الصوتي")) {
                status.setText("ميزة التعليق الصوتي قيد التطوير");
            } else {
                status.setText("أدوات الذكاء الاصطناعي قيد التطوير");
            }
        });
        return item;
    }

    void chooseVideo() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("video/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(intent, 100);
    }

    void addGap(LinearLayout parent, int height) {
        View gap = new View(this);
        parent.addView(gap, new LinearLayout.LayoutParams(-1, dp(height)));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(DARK);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(24), dp(16), dp(24));
        root.setBackgroundColor(DARK);
        scroll.addView(root);

        // الرأس: الصورة في أعلى اليسار
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);

        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.alsheikh_logo);
        logo.setScaleType(ImageView.ScaleType.CENTER_CROP);
        logo.setBackground(shape(PANEL, GOLD, 50));
        logo.setClipToOutline(true);

        header.addView(logo, new LinearLayout.LayoutParams(dp(76), dp(76)));

        LinearLayout names = new LinearLayout(this);
        names.setOrientation(LinearLayout.VERTICAL);
        names.setGravity(Gravity.CENTER_VERTICAL);
        names.setPadding(dp(12), 0, 0, 0);

        TextView title = text("الشيخ AI", 25, GOLD, true);
        title.setGravity(Gravity.LEFT);
        names.addView(title);

        LinearLayout devRow = new LinearLayout(this);
        devRow.setOrientation(LinearLayout.HORIZONTAL);
        devRow.setGravity(Gravity.CENTER_VERTICAL);

        TextView dev = text("وليد خالد العامري", 13, Color.WHITE, true);
        devRow.addView(dev);

        TextView tick = text("✓", 12, Color.WHITE, true);
        tick.setBackground(shape(BLUE, 0, 30));
        LinearLayout.LayoutParams tickParams =
            new LinearLayout.LayoutParams(dp(20), dp(20));
        tickParams.leftMargin = dp(6);
        devRow.addView(tick, tickParams);

        names.addView(devRow);
        names.addView(text("صانع الإبداع الرقمي", 11, 0xFFB7A98C, false));

        header.addView(names, new LinearLayout.LayoutParams(
            0, dp(76), 1
        ));
        root.addView(header);

        addGap(root, 25);

        // واجهة الترحيب
        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setGravity(Gravity.CENTER);
        hero.setPadding(dp(18), dp(22), dp(18), dp(22));
        hero.setBackground(shape(0xFF202027, GOLD, 22));

        hero.addView(text("👑  أهلاً بك في الشيخ AI", 20, GOLD, true));
        addGap(hero, 8);
        hero.addView(text("أنشئ فيديوك بإبداع", 25, Color.WHITE, true));
        addGap(hero, 6);
        hero.addView(text(
            "مساحتك لصناعة وتحرير الفيديو",
            14, 0xFFD0D0D0, false
        ));
        addGap(hero, 18);

        TextView newProject = text("＋  إنشاء مشروع جديد", 17, DARK, true);
        newProject.setPadding(dp(22), dp(13), dp(22), dp(13));
        newProject.setBackground(shape(GOLD, 0, 30));
        newProject.setOnClickListener(v -> chooseVideo());
        hero.addView(newProject);

        root.addView(hero);

        addGap(root, 25);
        root.addView(text("استكشف المميزات", 21, GOLD, true));
        addGap(root, 12);

        // صف المميزات الأول
        LinearLayout row1 = new LinearLayout(this);
        row1.setOrientation(LinearLayout.HORIZONTAL);
        row1.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        TextView edit = feature("🎬", "تحرير الفيديو", "قص وتشغيل الفيديو");
        TextView images = feature("🖼️", "تحويل الصور إلى فيديو", "قريباً");

        LinearLayout.LayoutParams cell =
            new LinearLayout.LayoutParams(0, dp(125), 1);
        cell.setMargins(dp(5), 0, dp(5), 0);

        row1.addView(edit, cell);
        row1.addView(images, cell);
        root.addView(row1);

        addGap(root, 12);

        // صف المميزات الثاني
        LinearLayout row2 = new LinearLayout(this);
        row2.setOrientation(LinearLayout.HORIZONTAL);
        row2.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        TextView voice = feature("🎙️", "التعليق الصوتي", "قريباً");
        TextView ai = feature("✨", "أدوات الذكاء الاصطناعي", "قريباً");

        row2.addView(voice, cell);
        row2.addView(ai, cell);
        root.addView(row2);

        addGap(root, 22);

        // مشغل الفيديو
        TextView videoTitle = text("معاينة الفيديو", 20, GOLD, true);
        root.addView(videoTitle);
        addGap(root, 10);

        video = new VideoView(this);
        video.setBackground(shape(0xFF050505, 0xFF6C542C, 18));
        root.addView(video, new LinearLayout.LayoutParams(-1, dp(210)));

        addGap(root, 10);

        TextView choose = text("📁  اختيار فيديو من الجهاز", 16, DARK, true);
        choose.setPadding(dp(12), dp(14), dp(12), dp(14));
        choose.setBackground(shape(GOLD, 0, 30));
        choose.setOnClickListener(v -> chooseVideo());
        root.addView(choose);

        addGap(root, 8);

        TextView play = text("▶  تشغيل الفيديو", 16, GOLD, true);
        play.setPadding(dp(12), dp(13), dp(12), dp(13));
        play.setBackground(shape(PANEL, 0xFF8A672B, 30));
        play.setOnClickListener(v -> {
            if (video.getDuration() > 0) {
                video.start();
            } else {
                status.setText("اختر فيديو أولاً");
            }
        });
        root.addView(play);

        addGap(root, 12);

        status = text("اختر فيديو للبدء", 14, Color.WHITE, false);
        root.addView(status);

        addGap(root, 25);

        TextView footer = text(
            "الشيخ AI  •  وليد خالد العامري",
            13, 0xFFBDA36A, true
        );
        root.addView(footer);

        setContentView(scroll);
    }

    @Override
    protected void onActivityResult(
        int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 100 && resultCode == RESULT_OK
            && data != null && data.getData() != null) {

            Uri uri = data.getData();
            video.setVideoURI(uri);
            status.setText("تم اختيار الفيديو بنجاح");
        }
    }
}
