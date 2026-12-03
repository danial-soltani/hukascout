package org.hukary.hukascout;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.text.InputType;

public final class MainActivity extends Activity {
    private EditText input;
    private TextView status;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = Math.round(24 * getResources().getDisplayMetrics().density);
        root.setPadding(pad,pad,pad,pad);
        TextView title = new TextView(this);
        title.setText("HukaScout");
        title.setTextSize(32);
        title.setTextColor(Color.rgb(36,75,98));
        root.addView(title);
        TextView desc = new TextView(this);
        desc.setText("Discover. Connect. Grow.\nBy HUKARY Team\n\nOpen the dashboard on your own trusted server. The original Sellbird engine runs on that host, not inside this app.");
        desc.setTextSize(16);
        root.addView(desc);
        input = new EditText(this);
        input.setHint("https://your-dashboard.example");
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        input.setSingleLine(true);
        input.setSaveEnabled(false);
        input.setImportantForAutofill(android.view.View.IMPORTANT_FOR_AUTOFILL_NO);
        root.addView(input, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        Button open = new Button(this);
        open.setText("Open secure dashboard");
        root.addView(open);
        status = new TextView(this);
        root.addView(status);
        open.setOnClickListener(v -> openDashboard());
        setContentView(root);
    }
    private void openDashboard() {
        String value = input.getText().toString().trim();
        Uri uri = Uri.parse(value);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        boolean loopback = "127.0.0.1".equals(host) || "localhost".equalsIgnoreCase(host) || "::1".equals(host) || "[::1]".equals(host);
        if (host == null || host.isEmpty() || uri.getUserInfo() != null ||
                !("https".equalsIgnoreCase(scheme) || ("http".equalsIgnoreCase(scheme) && loopback))) {
            status.setText("Use an HTTPS dashboard URL (HTTP only on device loopback).");
            return;
        }
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            startActivity(intent);
            input.setText("");
            status.setText("Dashboard opened in your browser.");
        } catch (ActivityNotFoundException e) {
            status.setText("No browser is installed.");
        }
    }
}
