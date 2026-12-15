package immo.yamada.samplewidget;

import android.app.BroadcastOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

/**
 * Minimal sender for the Yamada External widget: pushes the white text "Sample"
 * in either the 1x1 or 2x1 mode, with no icon and no other content.
 */
final class SampleWidget {
    static final String YAMADA_PACKAGE = "immo.yamada";
    static final String ACTION = "immo.yamada.action.UPDATE_WIDGET";
    static final String EXTRA_TEXT = "text";
    static final String EXTRA_SOURCE = "source";
    static final String TEXT = "Sample";

    private static final String PREFS = "sample_widget";
    private static final String KEY_SIZE = "size";
    private static final String SIZE_SMALL = "1x1";
    private static final String SIZE_WIDE = "2x1";

    private SampleWidget() {
    }

    static boolean small(Context context) {
        return SIZE_SMALL.equals(preferences(context).getString(KEY_SIZE, SIZE_WIDE));
    }

    static void setSmall(Context context, boolean small) {
        preferences(context).edit().putString(KEY_SIZE, small ? SIZE_SMALL : SIZE_WIDE).apply();
    }

    static void update(Context context) {
        Intent intent = new Intent(ACTION)
                .setComponent(new ComponentName(YAMADA_PACKAGE, YAMADA_PACKAGE + ".WidgetUpdateReceiver"))
                .putExtra(EXTRA_TEXT, TEXT)
                .putExtra(EXTRA_SOURCE, context.getPackageName())
                .addFlags(Intent.FLAG_INCLUDE_STOPPED_PACKAGES | Intent.FLAG_RECEIVER_FOREGROUND);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            // Let Yamada see which app sent this update when bound to a source app.
            context.sendBroadcast(intent, null,
                    BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
        } else {
            context.sendBroadcast(intent);
        }
    }

    private static SharedPreferences preferences(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }
}
