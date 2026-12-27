package io.github.ksenhance;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class LogActivity extends Activity {

    private TextView mLogView;
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    private int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("运行日志");

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);
        int pad = dp(10);
        root.setPadding(pad, pad, pad, pad);

        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);

        Button refresh = new Button(this);
        refresh.setText("刷新");
        refresh.setAllCaps(false);
        refresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadLogs();
            }
        });
        bar.addView(refresh, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        Button clear = new Button(this);
        clear.setText("清空");
        clear.setAllCaps(false);
        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    getContentResolver().call(ConfigProvider.URI, "clear_logs", null, null);
                } catch (Throwable ignored) {
                }
                loadLogs();
                Toast.makeText(LogActivity.this, "日志已清空", Toast.LENGTH_SHORT).show();
            }
        });
        bar.addView(clear, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        Button close = new Button(this);
        close.setText("返回");
        close.setAllCaps(false);
        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        bar.addView(close, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        root.addView(bar);

        TextView hint = new TextView(this);
        hint.setText("这里显示快手进程内模块的运行记录。遇到问题时：先在模块首页打开「详细日志」，去快手复现一次，再回来点「刷新」，把下面内容发给开发者。");
        hint.setTextSize(12);
        hint.setTextColor(Color.parseColor("#888888"));
        hint.setPadding(dp(4), dp(4), dp(4), dp(8));
        root.addView(hint);

        ScrollView sv = new ScrollView(this);
        sv.setFillViewport(true);
        mLogView = new TextView(this);
        mLogView.setTextSize(11);
        mLogView.setTypeface(Typeface.MONOSPACE);
        mLogView.setTextColor(Color.parseColor("#222222"));
        mLogView.setTextIsSelectable(true);
        mLogView.setPadding(dp(4), dp(4), dp(4), dp(4));
        sv.addView(mLogView, new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(sv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        setContentView(root);
        loadLogs();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadLogs();
    }

    private void loadLogs() {
        final String[] out = new String[]{"(读取失败)"};
        try {
            Bundle b = getContentResolver().call(ConfigProvider.URI, "get_logs", null, null);
            if (b != null) {
                String s = b.getString("logs");
                if (s != null) out[0] = s;
            }
        } catch (Throwable t) {
            out[0] = "(读取日志失败: " + t + ")";
        }
        mHandler.post(new Runnable() {
            @Override
            public void run() {
                if (mLogView != null) {
                    mLogView.setText(out[0]);
                }
            }
        });
    }
}
