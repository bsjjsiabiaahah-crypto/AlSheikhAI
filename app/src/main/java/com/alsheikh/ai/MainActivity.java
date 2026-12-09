package com.alsheikh.ai;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    TextView status;
    VideoView video;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(24, 30, 24, 24);
        root.setBackgroundColor(0xFF101018);

        TextView title = new TextView(this);
        title.setText("AlSheikh AI");
        title.setTextSize(30);
        title.setTextColor(0xFFFFFFFF);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Professional Video Editor");
        subtitle.setTextColor(0xFFAAAAAA);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);

        video = new VideoView(this);
        LinearLayout.LayoutParams vp =
            new LinearLayout.LayoutParams(-1, 400);
        vp.topMargin = 30;
        root.addView(video, vp);

        Button choose = new Button(this);
        choose.setText("اختيار فيديو");
        root.addView(choose);

        Button play = new Button(this);
        play.setText("تشغيل الفيديو");
        root.addView(play);

        status = new TextView(this);
        status.setText("اختر فيديو للبدء بالمونتاج");
        status.setTextColor(0xFFFFFFFF);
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
