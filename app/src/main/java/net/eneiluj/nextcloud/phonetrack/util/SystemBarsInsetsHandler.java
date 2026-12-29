package net.eneiluj.nextcloud.phonetrack.util;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import net.eneiluj.nextcloud.phonetrack.R;

/**
 * Keeps the content of every activity out of the system bars.
 *
 * Since Android 15, apps are always drawn edge-to-edge: without this, toolbars are displayed
 * under the status bar and the bottom of the pages under the navigation bar.
 */
public class SystemBarsInsetsHandler implements Application.ActivityLifecycleCallbacks {

    @Override
    public void onActivityStarted(@NonNull Activity activity) {
        // this container stays the same even if the activity changes its content view
        View content = activity.findViewById(android.R.id.content);
        if (content == null) {
            return;
        }
        // color visible behind the system bars, same as the toolbars
        content.setBackgroundColor(ContextCompat.getColor(activity, R.color.bg_normal));

        ViewCompat.setOnApplyWindowInsetsListener(content, (view, windowInsets) -> {
            // the keyboard is included to keep the focused field visible
            Insets insets = windowInsets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
                            | WindowInsetsCompat.Type.displayCutout()
                            | WindowInsetsCompat.Type.ime()
            );
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
        ViewCompat.requestApplyInsets(content);
    }

    @Override
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) { }

    @Override
    public void onActivityResumed(@NonNull Activity activity) { }

    @Override
    public void onActivityPaused(@NonNull Activity activity) { }

    @Override
    public void onActivityStopped(@NonNull Activity activity) { }

    @Override
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) { }

    @Override
    public void onActivityDestroyed(@NonNull Activity activity) { }
}
