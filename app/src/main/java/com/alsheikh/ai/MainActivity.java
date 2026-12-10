package com.alsheikh.ai;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.graphics.Color;
import android.graphics.Typeface;

public class MainActivity extends Activity {

    TextView status;
    VideoView video;

    int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(20), dp(16), dp(20));
        root.setBackgroundColor(0xFF101018);

        // رأس التطبيق
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.alsheikh_logo);
        logo.setScaleType(ImageView.ScaleType.CENTER_CROP);

        LinearLayout.LayoutParams logoParams =
            new LinearLayout.LayoutParams(dp(58), dp(58));
        logoParams.setMargins(0, 0, dp(10), 0);
        header.addView(logo, logoParams);

        TextView title = new TextView(this);
        title.setText("الشيخ AI");
        title.setTextSize(27);
        title.setTextColor(Color.WHITE);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        header.addView(title,
            new LinearLayout.LayoutParams(0, dp(65), 1));

        root.addView(header);

        // اسم المبرمج والتوثيق
        LinearLayout developer = new LinearLayout(this);
        developer.setGravity(Gravity.CENTER);
        developer.setOrientation(LinearLayout.HORIZONTAL);
        developer.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        TextView verified = new TextView(this);
        verified.setText("✓");
        verified.setTextColor(Color.WHITE);
        verified.setTextSize(14);
        verified.setTypeface(null, Typeface.BOLD);
        verified.setGravity(Gravity.CENTER);
        verified.setBackgroundColor(0xFF1688FF);

        developer.addView(verified,
            new LinearLayout.LayoutParams(dp(22), dp(22)));

        TextView developerName = new TextView(this);
        developerName.setText("وليد خالد العامري");
        developerName.setTextColor(0xFFFFD700);
        developerName.setTextSize(15);
        developerName.setPadding(dp(8), 0, 0, 0);

        developer.addView(developerName);
        root.addView(developer);

        TextView subtitle = new TextView(this);
        subtitle.setText("Professional Video Editor");
        subtitle.setTextColor(0xFFAAAAAA);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, dp(8), 0, 0);
        root.addView(subtitle);

        video = new VideoView(this);
        LinearLayout.LayoutParams vp =
            new LinearLayout.LayoutParams(-1, dp(400));
        vp.topMargin = dp(25);
        root.addView(video, vp);

        Button choose = new Button(this);
        choose.setText("اختيار فيديو");
        root.addView(choose);

        Button play = new Button(this);
        play.setText("تشغيل الفيديو");
        root.addView(play);

        status = new TextView(this);
        status.setText("اختر فيديو للبدء بالمونتاج");
        status.setTextColor(Color.WHITE);
        status.setGravity(Gravity.CENTER);
        root.addView(status);

        choose.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.setType("video/*");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(intent, 100);
        });

        play.setOnClickListener(v -> video.start());

        setContentView(root);
    }

    @Override
    protected void onActivityResult(
        int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 100 && resultCode == RESULT_OK
            && data != null) {

            video.setVideoURI(data.getData());
            status.setText("تم اختيار الفيديو بنجاح");
        }
    }
}
