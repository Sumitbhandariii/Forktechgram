package org.telegram.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;

/**
 * Demo mode for app reviewers. Shows static sample data only.
 * No Telegram account, session or network request is involved.
 *
 * Demo number: +91 1000000000 (Indian mobile numbers start with 6-9,
 * so this can never belong to a real user).
 */
public class DemoModeActivity extends BaseFragment {

    public static final String DEMO_NUMBER_DIGITS = "911000000000";

    private static final String ARG_CHAT = "demo_chat";

    private static final String[] NAMES = {"Aarav (Demo)", "Novagram Team (Demo)"};
    private static final String[] TIMES = {"10:42", "Yesterday"};
    private static final String[] LAST = {
            "Welcome to Novagram! This is a sample chat.",
            "This is a demo chat shown for app review."
    };
    private static final String[][] MESSAGES = {
            {"Hi!", "Welcome to Novagram demo mode.", "Everything on this screen is sample content.", "No real account is used here."},
            {"Hello,", "This is a demo conversation shown only for app review purposes.", "Sign in with your own phone number to use the real app."}
    };

    public static boolean isDemoNumber(String digits) {
        return DEMO_NUMBER_DIGITS.equals(digits);
    }

    public DemoModeActivity() {
        super();
    }

    public DemoModeActivity(Bundle args) {
        super(args);
    }

    private static int dp(float value) {
        return AndroidUtilities.dp(value);
    }

    @Override
    public View createView(Context context) {
        final int chat = arguments != null ? arguments.getInt(ARG_CHAT, -1) : -1;
        final boolean validChat = chat >= 0 && chat < NAMES.length;

        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setAllowOverlayTitle(true);
        actionBar.setTitle(validChat ? NAMES[chat] : "Novagram (Demo)");
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                }
            }
        });

        FrameLayout root = new FrameLayout(context);
        root.setBackgroundColor(0xffffffff);
        fragmentView = root;

        LinearLayout content = new LinearLayout(context);
        content.setOrientation(LinearLayout.VERTICAL);

        TextView banner = new TextView(context);
        banner.setText("Demo mode - sample data only. No real account is used.");
        banner.setTextColor(0xff5f4b00);
        banner.setBackgroundColor(0xfffff3c4);
        banner.setTextSize(13);
        banner.setPadding(dp(16), dp(10), dp(16), dp(10));
        content.addView(banner, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        ScrollView scroll = new ScrollView(context);
        LinearLayout list = new LinearLayout(context);
        list.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(list, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT));

        if (validChat) {
            buildChat(context, list, chat);
        } else {
            buildChatList(context, list);
        }

        content.addView(scroll, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        root.addView(content, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        return fragmentView;
    }

    private void buildChatList(Context context, LinearLayout list) {
        for (int i = 0; i < NAMES.length; i++) {
            final int index = i;
            LinearLayout row = new LinearLayout(context);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(dp(16), dp(12), dp(16), dp(12));
            row.setBackgroundColor(0xffffffff);
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Bundle args = new Bundle();
                    args.putInt(ARG_CHAT, index);
                    presentFragment(new DemoModeActivity(args));
                }
            });

            TextView avatar = new TextView(context);
            avatar.setText(NAMES[i].substring(0, 1));
            avatar.setTextColor(0xffffffff);
            avatar.setTextSize(20);
            avatar.setTypeface(Typeface.DEFAULT_BOLD);
            avatar.setGravity(Gravity.CENTER);
            GradientDrawable circle = new GradientDrawable();
            circle.setShape(GradientDrawable.OVAL);
            circle.setColor(i == 0 ? 0xff3e8ed8 : 0xff58a55c);
            avatar.setBackground(circle);
            row.addView(avatar, new LinearLayout.LayoutParams(dp(52), dp(52)));

            LinearLayout texts = new LinearLayout(context);
            texts.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams textsParams = new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            textsParams.leftMargin = dp(12);
            textsParams.rightMargin = dp(8);

            TextView name = new TextView(context);
            name.setText(NAMES[i]);
            name.setTextColor(0xff000000);
            name.setTextSize(16);
            name.setTypeface(Typeface.DEFAULT_BOLD);
            name.setSingleLine(true);
            name.setEllipsize(TextUtils.TruncateAt.END);
            texts.addView(name);

            TextView last = new TextView(context);
            last.setText(LAST[i]);
            last.setTextColor(0xff7d7d7d);
            last.setTextSize(14);
            last.setSingleLine(true);
            last.setEllipsize(TextUtils.TruncateAt.END);
            texts.addView(last);

            row.addView(texts, textsParams);

            TextView time = new TextView(context);
            time.setText(TIMES[i]);
            time.setTextColor(0xff9a9a9a);
            time.setTextSize(12);
            row.addView(time, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));

            list.addView(row, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        }
    }

    private void buildChat(Context context, LinearLayout list, int chat) {
        list.setPadding(dp(12), dp(12), dp(12), dp(12));
        String[] messages = MESSAGES[chat];
        for (int i = 0; i < messages.length; i++) {
            boolean mine = i % 2 == 1;
            TextView bubble = new TextView(context);
            bubble.setText(messages[i]);
            bubble.setTextSize(15);
            bubble.setTextColor(mine ? 0xffffffff : 0xff000000);
            bubble.setPadding(dp(12), dp(8), dp(12), dp(8));
            GradientDrawable bg = new GradientDrawable();
            bg.setCornerRadius(dp(14));
            bg.setColor(mine ? 0xff3e8ed8 : 0xffeceff1);
            bubble.setBackground(bg);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            params.gravity = mine ? Gravity.END : Gravity.START;
            params.bottomMargin = dp(8);
            bubble.setMaxWidth(dp(280));
            list.addView(bubble, params);
        }
    }
}
