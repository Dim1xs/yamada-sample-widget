package immo.yamada.samplewidget;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private TextView status;
    private Button shape;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        float density = getResources().getDisplayMetrics().density;
        int padding = (int) (24 * density);
        int gap = (int) (12 * density);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(padding, padding, padding, padding);

        status = new TextView(this);
        status.setTextSize(18f);
        root.addView(status, matchWrap());

        shape = new Button(this);
        shape.setOnClickListener(view -> {
            SampleWidget.setSmall(this, !SampleWidget.small(this));
            SampleWidget.update(this);
            refresh();
        });
        root.addView(shape, matchWrap(gap));

        Button update = new Button(this);
        update.setText("Update widget now");
        update.setOnClickListener(view -> {
            SampleWidget.update(this);
            refresh();
        });
        root.addView(update, matchWrap(gap));

        setContentView(root);
        SampleWidget.update(this);
        refresh();
    }

    private LinearLayout.LayoutParams matchWrap() {
        return matchWrap(0);
    }

    private LinearLayout.LayoutParams matchWrap(int topMargin) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = topMargin;
        return params;
    }

    private void refresh() {
        boolean small = SampleWidget.small(this);
        shape.setText("Mode: " + (small ? "1x1" : "2x1") + " (tap to switch)");
        status.setText(
                "Sends the white text \"" + SampleWidget.TEXT + "\".\n\n"
                        + "In Yamada: Lock screen widgets > Add widget > "
                        + (small ? "External compact (1x1)" : "External (2x1)")
                        + ", then choose Sample Widget as the source app."
        );
    }
}
