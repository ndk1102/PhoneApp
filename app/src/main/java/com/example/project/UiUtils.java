package com.example.project;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Toast;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public final class UiUtils {
    private UiUtils() {}

    /** Chừa chỗ cho status bar / nav bar / bàn phím (edge-to-edge bắt buộc từ targetSdk 35). */
    public static void applyInsets(Activity activity) {
        View content = activity.findViewById(android.R.id.content);
        final int l = content.getPaddingLeft(), t = content.getPaddingTop(),
                r = content.getPaddingRight(), b = content.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(content, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.ime());
            v.setPadding(l + bars.left, t + bars.top, r + bars.right, b + bars.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
    }

    public static void openUrl(Context ctx, String url) {
        open(ctx, new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
    }

    public static void openMap(Context ctx, String query) {
        open(ctx, new Intent(Intent.ACTION_VIEW,
                Uri.parse("geo:0,0?q=" + Uri.encode(query))));
    }

    private static void open(Context ctx, Intent intent) {
        try {
            ctx.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(ctx, R.string.err_no_app, Toast.LENGTH_SHORT).show();
        }
    }

    public static void openFlights(Context c) { openUrl(c, "https://www.google.com/travel/flights"); }
    public static void openStocks(Context c) { openUrl(c, "https://www.google.com/finance"); }
    public static void openWeather(Context c, String place) {
        openUrl(c, "https://www.google.com/search?q=" + Uri.encode("thời tiết " + place));
    }
}
