package com.streampulse.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

/**
 * StreamPulse native Android home screen.
 * This screen is built with Android Views; it does not embed the website in a WebView.
 */
public class MainActivity extends Activity {
    private final int BG = Color.rgb(8, 6, 18);
    private final int PANEL = Color.rgb(19, 16, 34);
    private final int PANEL_2 = Color.rgb(24, 20, 42);
    private final int WHITE = Color.rgb(246, 241, 255);
    private final int MUTED = Color.rgb(177, 169, 198);
    private final int PURPLE = Color.rgb(170, 65, 255);
    private final int PURPLE_DARK = Color.rgb(91, 20, 178);
    private final int GREEN = Color.rgb(0, 229, 111);
    private final int RED = Color.rgb(255, 57, 75);

    private LinearLayout bottomBar;
    private int selectedTab = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        getWindow().getDecorView().setSystemUiVisibility(0);
        getWindow().setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_NOTHING);
        setContentView(buildApp());
    }

    private View buildApp() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(false);
        scroll.setVerticalScrollBarEnabled(false);
        scroll.setClipToPadding(false);
        LinearLayout.LayoutParams scrollParams = new LinearLayout.LayoutParams(-1, 0, 1f);
        root.addView(scroll, scrollParams);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(12), dp(8), dp(12), dp(16));
        content.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        scroll.addView(content, new ScrollView.LayoutParams(-1, -2));

        content.addView(buildHeader(), new LinearLayout.LayoutParams(-1, dp(76)));
        addGap(content, 10);
        content.addView(buildLiveCard(), new LinearLayout.LayoutParams(-1, dp(154)));
        addGap(content, 16);
        content.addView(buildStats(), new LinearLayout.LayoutParams(-1, dp(76)));
        addGap(content, 20);
        content.addView(buildSectionHeader("استریمرهای برتر  👑", "مشاهده همه"), new LinearLayout.LayoutParams(-1, dp(32)));
        addGap(content, 8);
        content.addView(buildStreamerCards(), new LinearLayout.LayoutParams(-1, dp(148)));
        addGap(content, 18);
        content.addView(buildCommunityBanner(), new LinearLayout.LayoutParams(-1, dp(112)));
        addGap(content, 20);
        content.addView(buildSectionHeader("آخرین اخبار و رویدادها  📣", "مشاهده بیشتر"), new LinearLayout.LayoutParams(-1, dp(32)));
        addGap(content, 8);
        content.addView(buildNewsCard(), new LinearLayout.LayoutParams(-1, dp(96)));
        addGap(content, 12);

        bottomBar = buildBottomBar();
        root.addView(bottomBar, new LinearLayout.LayoutParams(-1, dp(72)));
        return root;
    }

    private View buildHeader() {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);

        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        actions.setGravity(Gravity.CENTER_VERTICAL | Gravity.LEFT);
        TextView bell = iconText("♧", 29, MUTED);
        bell.setOnClickListener(v -> toast("اعلان‌ها"));
        FrameLayout bellWrap = new FrameLayout(this);
        bellWrap.addView(bell, new FrameLayout.LayoutParams(dp(38), dp(44), Gravity.CENTER));
        TextView count = text("3", 10, Color.WHITE, true, Gravity.CENTER);
        count.setBackground(circle(RED));
        FrameLayout.LayoutParams countLp = new FrameLayout.LayoutParams(dp(18), dp(18), Gravity.TOP | Gravity.RIGHT);
        bellWrap.addView(count, countLp);
        actions.addView(bellWrap, new LinearLayout.LayoutParams(dp(40), dp(46)));
        TextView search = iconText("⌕", 35, MUTED);
        search.setGravity(Gravity.CENTER);
        search.setOnClickListener(v -> toast("جستجو"));
        actions.addView(search, new LinearLayout.LayoutParams(dp(38), dp(46)));
        row.addView(actions, new LinearLayout.LayoutParams(0, -1, 1f));

        LinearLayout brand = new LinearLayout(this);
        brand.setOrientation(LinearLayout.VERTICAL);
        brand.setGravity(Gravity.CENTER);
        TextView brandTitle = text("استریم پلاس  ◀", 22, WHITE, true, Gravity.CENTER);
        brandTitle.setTextDirection(View.TEXT_DIRECTION_RTL);
        TextView brandSub = text("بهترین سایت گیمینگ و استریم", 11, MUTED, false, Gravity.CENTER);
        brand.addView(brandTitle);
        brand.addView(brandSub);
        row.addView(brand, new LinearLayout.LayoutParams(0, -1, 2f));

        FrameLayout avatarWrap = new FrameLayout(this);
        avatarWrap.setBackground(oval(PURPLE));
        avatarWrap.setPadding(dp(2), dp(2), dp(2), dp(2));
        ImageView avatar = image("header_avatar", ImageView.ScaleType.CENTER_CROP);
        avatar.setBackground(oval(PANEL));
        avatar.setClipToOutline(true);
        avatarWrap.addView(avatar, new FrameLayout.LayoutParams(-1, -1));
        View online = new View(this);
        online.setBackground(circle(GREEN));
        FrameLayout.LayoutParams onlineLp = new FrameLayout.LayoutParams(dp(12), dp(12), Gravity.BOTTOM | Gravity.RIGHT);
        onlineLp.setMargins(0, 0, -dp(1), -dp(1));
        avatarWrap.addView(online, onlineLp);
        row.addView(avatarWrap, new LinearLayout.LayoutParams(dp(50), dp(50)));
        return row;
    }

    private View buildLiveCard() {
        LinearLayout outer = new LinearLayout(this);
        outer.setOrientation(LinearLayout.HORIZONTAL);
        outer.setGravity(Gravity.CENTER_VERTICAL);
        outer.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        outer.setPadding(dp(8), dp(8), dp(8), dp(8));
        outer.setBackground(rounded(PANEL_2, PURPLE, 22, 1));
        outer.setElevation(dp(4));

        ImageView preview = image("live_preview", ImageView.ScaleType.CENTER_CROP);
        preview.setBackground(rounded(PANEL, 18, 0));
        preview.setClipToOutline(true);
        LinearLayout.LayoutParams previewLp = new LinearLayout.LayoutParams(0, -1, 1.02f);
        previewLp.setMargins(0, 0, dp(10), 0);
        outer.addView(preview, previewLp);
        preview.setOnClickListener(v -> toast("مشاهده استریم AlirezaStream"));

        LinearLayout info = new LinearLayout(this);
        info.setOrientation(LinearLayout.VERTICAL);
        info.setGravity(Gravity.CENTER_VERTICAL | Gravity.RIGHT);
        info.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        outer.addView(info, new LinearLayout.LayoutParams(0, -1, 1.03f));

        TextView status = text("●  استریم در حال پخش است", 13, GREEN, true, Gravity.RIGHT);
        info.addView(status, new LinearLayout.LayoutParams(-1, -2));
        addGap(info, 5);
        TextView streamer = text("AlirezaStream  ✔", 16, WHITE, true, Gravity.RIGHT);
        info.addView(streamer);
        addGap(info, 5);
        info.addView(text("🎮  بازی:  Elden Ring", 12, MUTED, false, Gravity.RIGHT));
        addGap(info, 4);
        info.addView(text("◷  مدت زمان:  01:24:37", 12, MUTED, false, Gravity.RIGHT));
        addGap(info, 8);
        TextView button = text("مشاهده استریم  ▶", 13, Color.WHITE, true, Gravity.CENTER);
        button.setBackground(gradientRounded(new int[]{PURPLE, PURPLE_DARK}, 22));
        button.setPadding(dp(4), dp(9), dp(4), dp(9));
        info.addView(button, new LinearLayout.LayoutParams(-1, -2));
        button.setOnClickListener(v -> toast("اتصال پخش زنده در مرحله بعد اضافه می‌شود"));
        return outer;
    }

    private View buildStats() {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        row.setGravity(Gravity.CENTER);
        row.addView(statCard("🛒", "فروشگاه", "خرید آیتم و سکه"), weight(1, 0, dp(76), 4));
        row.addView(statCard("💎", "امتیاز شما", "12,450"), weight(1, 0, dp(76), 4));
        row.addView(statCard("👥", "آنلاین حاضر", "8,732  🟢"), weight(1, 0, dp(76), 4));
        return row;
    }

    private View statCard(String icon, String title, String value) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setBackground(rounded(PANEL, 18, 1));
        card.addView(text(icon, 20, PURPLE, true, Gravity.CENTER));
        card.addView(text(title, 12, WHITE, true, Gravity.CENTER));
        card.addView(text(value, 12, MUTED, true, Gravity.CENTER));
        card.setOnClickListener(v -> toast(title));
        return card;
    }

    private View buildSectionHeader(String title, String action) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        TextView actionText = text("‹  " + action, 13, PURPLE, true, Gravity.LEFT);
        actionText.setOnClickListener(v -> toast(action));
        TextView titleText = text(title, 17, WHITE, true, Gravity.RIGHT);
        row.addView(actionText, new LinearLayout.LayoutParams(0, -1, 1f));
        row.addView(titleText, new LinearLayout.LayoutParams(0, -1, 2f));
        return row;
    }

    private View buildStreamerCards() {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        row.setGravity(Gravity.CENTER);
        row.addView(streamerCard("avatar_ramin", "RaminGamer", "15.1K", "3"), weight(1, 0, dp(148), 4));
        row.addView(streamerCard("avatar_pink", "GameGirl", "18.3K", "2"), weight(1, 0, dp(148), 4));
        row.addView(streamerCard("avatar_alireza", "AlirezaStream", "24.7K", "1"), weight(1, 0, dp(148), 4));
        return row;
    }

    private View streamerCard(String asset, String name, String views, String rank) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setPadding(dp(3), dp(5), dp(3), dp(5));
        card.setBackground(rounded(PANEL, 18, 1));

        FrameLayout avatarFrame = new FrameLayout(this);
        avatarFrame.setBackground(oval(PURPLE));
        avatarFrame.setPadding(dp(2), dp(2), dp(2), dp(2));
        ImageView avatar = image(asset, ImageView.ScaleType.CENTER_CROP);
        avatar.setBackground(oval(PANEL));
        avatar.setClipToOutline(true);
        avatarFrame.addView(avatar, new FrameLayout.LayoutParams(-1, -1));
        TextView medal = text(rank, 11, Color.WHITE, true, Gravity.CENTER);
        medal.setBackground(circle(rank.equals("1") ? Color.rgb(238, 166, 20) : rank.equals("2") ? Color.rgb(139, 147, 181) : Color.rgb(144, 83, 40)));
        FrameLayout.LayoutParams medalLp = new FrameLayout.LayoutParams(dp(23), dp(23), Gravity.TOP | Gravity.RIGHT);
        avatarFrame.addView(medal, medalLp);
        card.addView(avatarFrame, new LinearLayout.LayoutParams(dp(62), dp(62)));

        TextView username = text(name + "  ✔", 12, WHITE, true, Gravity.CENTER);
        username.setSingleLine(true);
        username.setEllipsize(android.text.TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams nameLp = new LinearLayout.LayoutParams(-1, -2);
        nameLp.topMargin = dp(5);
        card.addView(username, nameLp);
        card.addView(text("●  در حال پخش", 11, MUTED, false, Gravity.CENTER));
        card.addView(text("◉  " + views, 11, MUTED, true, Gravity.CENTER));
        card.setOnClickListener(v -> toast("پروفایل " + name));
        return card;
    }

    private View buildCommunityBanner() {
        FrameLayout banner = new FrameLayout(this);
        banner.setBackground(rounded(PANEL_2, 24, 1));
        banner.setClipToOutline(true);

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        row.setGravity(Gravity.CENTER_VERTICAL);
        banner.addView(row, new FrameLayout.LayoutParams(-1, -1));

        ImageView controller = image("community_controller", ImageView.ScaleType.CENTER_CROP);
        row.addView(controller, new LinearLayout.LayoutParams(0, -1, 1.08f));

        LinearLayout copy = new LinearLayout(this);
        copy.setOrientation(LinearLayout.VERTICAL);
        copy.setGravity(Gravity.CENTER_VERTICAL | Gravity.RIGHT);
        copy.setPadding(dp(4), dp(4), dp(10), dp(4));
        row.addView(copy, new LinearLayout.LayoutParams(0, -1, 1.12f));
        copy.addView(text("به استریم پلاس بپیوندید!", 15, WHITE, true, Gravity.RIGHT));
        copy.addView(text("و به جامعه بزرگ گیمرها ملحق شوید", 10, MUTED, false, Gravity.RIGHT));
        addGap(copy, 7);
        TextView join = text("عضویت در کامیونیتی  ↗", 11, WHITE, true, Gravity.CENTER);
        join.setPadding(dp(8), dp(7), dp(8), dp(7));
        join.setBackground(rounded(Color.TRANSPARENT, PURPLE, 28, 2));
        copy.addView(join, new LinearLayout.LayoutParams(-1, -2));
        join.setOnClickListener(v -> toast("ورود به کامیونیتی"));
        return banner;
    }

    private View buildNewsCard() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        card.setPadding(dp(9), dp(7), dp(7), dp(7));
        card.setBackground(rounded(PANEL, 20, 1));

        LinearLayout copy = new LinearLayout(this);
        copy.setOrientation(LinearLayout.VERTICAL);
        copy.setGravity(Gravity.CENTER_VERTICAL | Gravity.RIGHT);
        copy.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        card.addView(copy, new LinearLayout.LayoutParams(0, -1, 1.35f));
        copy.addView(text("مسابقات استریم پلاس آغاز شد!", 13, WHITE, true, Gravity.RIGHT));
        copy.addView(text("همین حالا در مسابقات بزرگ شرکت کنید و جایزه ببرید.", 10, MUTED, false, Gravity.RIGHT));
        addGap(copy, 4);
        TextView date = text("۱۴ آذر ۱۴۰۴  ▣", 10, PURPLE, true, Gravity.CENTER);
        date.setPadding(dp(8), dp(3), dp(8), dp(3));
        date.setBackground(rounded(Color.rgb(43, 18, 74), 18, 0));
        copy.addView(date, new LinearLayout.LayoutParams(-2, -2));

        ImageView trophy = image("trophy", ImageView.ScaleType.CENTER_CROP);
        trophy.setBackground(rounded(PANEL, 14, 0));
        trophy.setClipToOutline(true);
        LinearLayout.LayoutParams imageLp = new LinearLayout.LayoutParams(0, -1, 0.88f);
        imageLp.setMargins(dp(7), 0, 0, 0);
        card.addView(trophy, imageLp);
        card.setOnClickListener(v -> toast("اخبار و رویدادها"));
        return card;
    }

    private LinearLayout buildBottomBar() {
        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER);
        bar.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        bar.setPadding(dp(4), dp(5), dp(4), dp(4));
        bar.setBackground(roundedTop(PANEL, Color.rgb(53, 39, 78)));
        String[] icons = {"⌂", "▷", "▢", "▣", "♙"};
        String[] labels = {"خانه", "استریمرها", "چت روم", "شاپ", "پنل کاربری"};
        for (int i = 0; i < labels.length; i++) {
            final int index = i;
            LinearLayout item = new LinearLayout(this);
            item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.CENTER);
            int color = i == selectedTab ? PURPLE : MUTED;
            TextView icon = text(icons[i], 27, color, true, Gravity.CENTER);
            TextView label = text(labels[i], 10, color, i == selectedTab, Gravity.CENTER);
            item.addView(icon);
            item.addView(label);
            if (i == selectedTab) {
                item.setBackground(gradientRounded(new int[]{Color.rgb(38, 13, 67), Color.TRANSPARENT}, 16));
            }
            item.setOnClickListener(v -> selectTab(index));
            bar.addView(item, new LinearLayout.LayoutParams(0, -1, 1f));
        }
        return bar;
    }

    private void selectTab(int index) {
        selectedTab = index;
        if (index == 0) {
            setContentView(buildApp());
            return;
        }
        String[] names = {"خانه", "استریمرها", "چت روم", "شاپ", "پنل کاربری"};
        Toast.makeText(this, "بخش «" + names[index] + "» در نسخه Native بعدی تکمیل می‌شود", Toast.LENGTH_SHORT).show();
    }

    private ImageView image(String name, ImageView.ScaleType scaleType) {
        ImageView view = new ImageView(this);
        int res = getResources().getIdentifier(name, "drawable", getPackageName());
        if (res != 0) view.setImageResource(res);
        view.setScaleType(scaleType);
        return view;
    }

    private TextView iconText(String value, int size, int color) {
        TextView view = text(value, size, color, false, Gravity.CENTER);
        return view;
    }

    private TextView text(String value, int size, int color, boolean bold, int gravity) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setGravity(gravity | Gravity.CENTER_VERTICAL);
        view.setIncludeFontPadding(true);
        view.setTypeface(Typeface.create("sans-serif", bold ? Typeface.BOLD : Typeface.NORMAL));
        view.setTextDirection(View.TEXT_DIRECTION_RTL);
        view.setLineSpacing(0, 1.0f);
        return view;
    }

    private LinearLayout.LayoutParams weight(float weight, int width, int height, int margin) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(width, height, weight);
        lp.setMargins(dp(margin), 0, dp(margin), 0);
        return lp;
    }

    private void addGap(LinearLayout parent, int dp) {
        View gap = new View(this);
        parent.addView(gap, new LinearLayout.LayoutParams(-1, this.dp(dp)));
    }

    private GradientDrawable rounded(int color, int radius, int stroke) {
        return rounded(color, Color.rgb(48, 39, 68), radius, stroke);
    }

    private GradientDrawable rounded(int color, int strokeColor, int radius, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        if (stroke > 0) d.setStroke(dp(stroke), strokeColor);
        return d;
    }

    private GradientDrawable oval(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.OVAL);
        d.setColor(color);
        return d;
    }

    private GradientDrawable circle(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.OVAL);
        d.setColor(color);
        return d;
    }

    private GradientDrawable gradientRounded(int[] colors, int radius) {
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, colors);
        d.setCornerRadius(dp(radius));
        return d;
    }

    private GradientDrawable roundedTop(int color, int strokeColor) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadii(new float[]{dp(18), dp(18), dp(18), dp(18), 0, 0, 0, 0});
        d.setStroke(dp(1), strokeColor);
        return d;
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
