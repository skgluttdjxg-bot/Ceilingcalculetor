package com.ceilingcalculator.app;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.text.InputType;
import java.util.Locale;

public class MainActivity extends Activity {
    EditText roomL, roomW, boardL, boardW, mainLen, mainGap, crossLen, angleLen, waste;
    EditText priceBoard, priceMain, priceCross, priceAngle;
    TextView result;
    LinearLayout root;
    int green = Color.rgb(7, 105, 76);

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        showSplash();
        new Handler(Looper.getMainLooper()).postDelayed(() -> showCalculator(), 2600);
    }

    void showSplash() {
        LinearLayout splash = new LinearLayout(this);
        splash.setOrientation(LinearLayout.VERTICAL);
        splash.setGravity(Gravity.CENTER);
        splash.setPadding(dp(24), dp(28), dp(24), dp(28));
        splash.setBackgroundColor(Color.rgb(8, 24, 48));

        ImageView photo = new ImageView(this);
        photo.setImageResource(com.ceilingcalculator.app.R.drawable.splash_photo);
        photo.setScaleType(ImageView.ScaleType.CENTER_CROP);
        GradientDrawable photoBorder = new GradientDrawable();
        photoBorder.setColor(Color.WHITE);
        photoBorder.setCornerRadius(dp(22));
        photo.setBackground(photoBorder);
        photo.setClipToOutline(true);
        LinearLayout.LayoutParams photoParams = new LinearLayout.LayoutParams(dp(245), dp(330));
        photoParams.gravity = Gravity.CENTER;
        splash.addView(photo, photoParams);

        TextView name = new TextView(this);
        name.setText("Ceiling Calculator");
        name.setTextColor(Color.WHITE);
        name.setTextSize(25);
        name.setTypeface(null, Typeface.BOLD);
        name.setGravity(Gravity.CENTER);
        name.setPadding(0, dp(24), 0, dp(5));
        splash.addView(name);

        TextView loading = new TextView(this);
        loading.setText("আপনার হিসাব, এখন আরও সহজ");
        loading.setTextColor(Color.rgb(220,230,235));
        loading.setTextSize(14);
        loading.setGravity(Gravity.CENTER);
        splash.addView(loading);

        ProgressBar bar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        bar.setIndeterminate(true);
        bar.setIndeterminateTintList(android.content.res.ColorStateList.valueOf(Color.WHITE));
        LinearLayout.LayoutParams barParams = new LinearLayout.LayoutParams(dp(150), dp(5));
        barParams.gravity = Gravity.CENTER;
        barParams.topMargin = dp(24);
        splash.addView(bar, barParams);

        setContentView(splash);
    }

    void showCalculator() {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(18), dp(18), dp(28));
        root.setBackgroundColor(Color.rgb(246,248,247));
        scroll.addView(root);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("Ceiling Calculator");
        title.setTextSize(26); title.setTypeface(null, Typeface.BOLD); title.setTextColor(green);
        root.addView(title);
        TextView sub = new TextView(this);
        sub.setText("False Ceiling Material Estimator");
        sub.setTextSize(13); sub.setTextColor(Color.DKGRAY);
        root.addView(sub);
        section("ঘরের মাপ (ফিট)");
        roomL = field("দৈর্ঘ্য", "15"); roomW = field("প্রস্থ", "15");
        section("বোর্ডের মাপ (ফিট)");
        boardL = field("বোর্ডের দৈর্ঘ্য", "2"); boardW = field("বোর্ডের প্রস্থ", "2");
        section("ফ্রেমের মাপ");
        mainLen = field("Main T প্রতি পিস (ফিট)", "12");
        mainGap = field("Main T-এর মধ্যবর্তী দূরত্ব (ফিট)", "2");
        crossLen = field("Cross T প্রতি পিস (ফিট)", "2");
        angleLen = field("Wall Angle প্রতি পিস (ফিট)", "10");
        waste = field("বোর্ড অপচয় (%)", "5");
        section("মালামালের দাম (টাকা/পিস) — ঐচ্ছিক");
        priceBoard = field("প্রতি বোর্ডের দাম", "0");
        priceMain = field("প্রতি Main T-এর দাম", "0");
        priceCross = field("প্রতি Cross T-এর দাম", "0");
        priceAngle = field("প্রতি Wall Angle-এর দাম", "0");

        Button calc = new Button(this);
        calc.setText("হিসাব করুন");
        calc.setTextColor(Color.WHITE); calc.setBackgroundTintList(android.content.res.ColorStateList.valueOf(green));
        root.addView(calc, params());
        result = new TextView(this);
        result.setTextSize(16); result.setTextColor(Color.rgb(30,40,35));
        result.setPadding(dp(14),dp(14),dp(14),dp(14));
        result.setBackgroundColor(Color.WHITE);
        root.addView(result, params());
        Button share = new Button(this);
        share.setText("হিসাব শেয়ার করুন");
        root.addView(share, params());
        calc.setOnClickListener(v -> calculate());
        share.setOnClickListener(v -> {
            if (result.getText().length()==0) calculate();
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType("text/plain"); i.putExtra(Intent.EXTRA_TEXT, result.getText().toString());
            startActivity(Intent.createChooser(i, "হিসাব শেয়ার করুন"));
        });
        calculate();
    }

    void section(String s) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(17);
        t.setTypeface(null, Typeface.BOLD); t.setTextColor(green);
        t.setPadding(0,dp(18),0,dp(6)); root.addView(t);
    }
    EditText field(String label, String val) {
        TextView l = new TextView(this); l.setText(label); l.setTextColor(Color.DKGRAY);
        l.setTextSize(13); l.setPadding(0,dp(7),0,dp(3)); root.addView(l);
        EditText e = new EditText(this); e.setSingleLine(true); e.setText(val);
        e.setTextSize(16); e.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        e.setPadding(dp(12),0,dp(12),0); e.setBackgroundColor(Color.WHITE);
        root.addView(e, new LinearLayout.LayoutParams(-1, dp(48)));
        return e;
    }
    LinearLayout.LayoutParams params() {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.topMargin = dp(12); return p;
    }
    int dp(int v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    double val(EditText e) { return Double.parseDouble(e.getText().toString().trim()); }
    int ceil(double x) { return (int)Math.ceil(x - 1e-9); }

    void calculate() {
        try {
            double l=val(roomL), w=val(roomW), bl=val(boardL), bw=val(boardW);
            double ml=val(mainLen), gap=val(mainGap), cl=val(crossLen), al=val(angleLen), ws=val(waste);
            if (l<=0||w<=0||bl<=0||bw<=0||ml<=0||gap<=0||cl<=0||al<=0||ws<0||ws>=100)
                throw new IllegalArgumentException();
            double area=l*w;
            int boards=ceil(area/(bl*bw)*(1+ws/100.0));
            int runnerLines=ceil(w/gap)+1;
            int mainPieces=runnerLines*ceil(l/ml);
            int crossPieces=Math.max(0,runnerLines-1)*ceil(l/cl);
            double perimeter=2*(l+w);
            int wallPieces=ceil(perimeter/al);
            double total=boards*val(priceBoard)+mainPieces*val(priceMain)+crossPieces*val(priceCross)+wallPieces*val(priceAngle);
            String s=String.format(Locale.US,
                "হিসাবের ফলাফল\\n\\nঘরের আয়তন: %.2f স্কয়ার ফিট\\n\\nবোর্ড: %d টি (%.0f%% অপচয়সহ)\\nMain T: %d টি (%.0f ফিট/পিস)\\nCross T: %d টি (%.0f ফিট/পিস)\\nWall Angle: %d টি (মোট %.2f রানিং ফিট)\\n\\nআনুমানিক মোট মালামালের দাম: %.2f টাকা\\n\\nগুরুত্বপূর্ণ: Main T ও Cross T-এর সংখ্যা প্রাথমিক গ্রিড-অনুমান। বাস্তব কাটিং, প্রান্তের বিন্যাস ও সাপোর্টের নিয়মে পরিমাণ বদলাতে পারে। Hanger ও Screw এখনো অন্তর্ভুক্ত নয়।",
                area, boards, ws, mainPieces, ml, crossPieces, cl, wallPieces, perimeter, total);
            result.setText(s);
        } catch(Exception ex) {
            result.setText("দয়া করে সব ঘর সঠিকভাবে পূরণ করুন। সব মাপ শূন্যের বেশি এবং অপচয় ০–৯৯% হতে হবে।");
        }
    }
}
