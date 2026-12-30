package io.github.ksenhance;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;

public class MainActivity extends Activity {

    private Switch mMaster;
    private Switch mAdBlock;
    private Switch mBlockLive;
    private Switch mSearchLiked;
    private Switch mSearchRelevance;
    private Switch mSearchDedupe;
    private Switch mSearchHitSort;
    private Switch mGestureSeek;
    private Switch mDebug;
    private TextView mState;

    private int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView sv = new ScrollView(this);
        sv.setFillViewport(true);
        sv.setBackgroundColor(Color.parseColor("#F2F3F5"));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(16);
        root.setPadding(pad, pad, pad, pad);
        sv.addView(root, new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView title = new TextView(this);
        title.setText("快手净化");
        title.setTextSize(26);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setTextColor(Color.parseColor("#111111"));
        root.addView(title);

        TextView ver = new TextView(this);
        ver.setText("v1.2.2  ·  LSPosed 模块（作用域：快手 com.smile.gifmaker）");
        ver.setTextSize(13);
        ver.setTextColor(Color.parseColor("#888888"));
        ver.setPadding(0, dp(4), 0, dp(12));
        root.addView(ver);

        LinearLayout intro = card();
        intro.addView(bodyText("功能：\n• 去广告：过滤信息流与搜索结果里的广告视频 / 广告卡\n• 屏蔽直播：信息流 / 搜索结果里的直播卡片自动隐藏\n• 搜索过滤已赞：搜索结果里你点赞过的视频自动隐藏\n• 搜索增强：按搜索词过滤明显不相关的结果、同作者去重、命中词优先\n• 视频手势：双击屏幕左侧快退 5 秒、双击右侧快进 5 秒（中间仍为双击点赞）；在视频上左右拖动可快速快进 / 快退\n\n修改开关后约 1 秒内生效，无需重启快手。"));
        root.addView(intro, cardLp(dp(12)));

        LinearLayout card1 = card();
        mState = new TextView(this);
        mState.setTextSize(13);
        mState.setPadding(dp(4), 0, dp(4), dp(8));
        mMaster = makeSwitch(card1, "启用模块（总开关）", "关闭后下面所有功能都不再生效");
        card1.addView(mState, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(card1, cardLp(dp(12)));

        LinearLayout card2 = card();
        card2.addView(sectionTitle("广告 / 直播 / 已赞"));
        mAdBlock = makeSwitch(card2, "去广告", "移除信息流 / 搜索结果里的广告视频与广告卡片（含 mAdFeeds、AD_* 类型卡片）");
        mBlockLive = makeSwitch(card2, "屏蔽直播", "隐藏信息流 / 搜索结果里的直播卡片（正在直播、直播回放卡、热榜直播等）");
        mSearchLiked = makeSwitch(card2, "搜索过滤已赞", "搜索结果里你已经点赞过的视频自动隐藏；视频卡里部分已赞的只隐藏已赞那条");
        root.addView(card2, cardLp(dp(12)));

        LinearLayout card3 = card();
        card3.addView(sectionTitle("搜索增强"));
        mSearchRelevance = makeSwitch(card3, "关键词相关性过滤", "按搜索词做本地相关性判断：文案与搜索词毫不相干的结果直接隐藏（宽松匹配，拿不准时保留）");
        mSearchDedupe = makeSwitch(card3, "同作者去重", "同一页/后续页里同一作者只保留第一条视频（默认关）");
        mSearchHitSort = makeSwitch(card3, "命中词优先排序", "文案完整包含搜索词的视频排到本页最前面（默认关）");
        root.addView(card3, cardLp(dp(12)));

        LinearLayout cardGesture = card();
        cardGesture.addView(sectionTitle("视频手势"));
        mGestureSeek = makeSwitch(cardGesture, "快进 / 快退手势", "双击屏幕左侧 1/3 快退 5 秒、右侧 1/3 快进 5 秒（中间 1/3 保留双击点赞）；在视频画面上左右拖动可按拖动距离快速快进 / 快退（拖动中暂停、松手恢复）");
        root.addView(cardGesture, cardLp(dp(12)));

        LinearLayout card4 = card();
        mDebug = makeSwitch(card4, "详细日志", "排查问题时打开：记录每次搜索请求的关键词、每个搜索响应的处理结果、识别到的响应类型；平时只在真正过滤时记录");
        root.addView(card4, cardLp(dp(12)));

        Button logBtn = new Button(this);
        logBtn.setText("查看运行日志");
        logBtn.setAllCaps(false);
        logBtn.setTextSize(16);
        logBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, LogActivity.class));
            }
        });
        root.addView(logBtn, cardLp(dp(12)));

        LinearLayout card5 = card();
        card5.addView(bodyText("使用步骤：\n1. 在 LSPosed 管理器中启用本模块，作用域勾选「快手」（极速版 com.kuaishou.nebula 也支持，可选）；\n2. 强行停止快手后重新打开；\n3. 回到这里按需开关各功能即可。\n\n若搜索过滤/去广告没生效或误杀，请打开「详细日志」，复现一次后点「查看运行日志」，把内容发给开发者定位。"));
        root.addView(card5, cardLp(dp(12)));

        mMaster.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_MASTER, true));
        mAdBlock.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_AD_BLOCK, true));
        mBlockLive.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_BLOCK_LIVE, true));
        mSearchLiked.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_SEARCH_LIKED, true));
        mSearchRelevance.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_SEARCH_RELEVANCE, true));
        mSearchDedupe.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_SEARCH_DEDUPE, false));
        mSearchHitSort.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_SEARCH_HIT_SORT, false));
        mGestureSeek.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_GESTURE_SEEK, true));
        mDebug.setChecked(AppPrefs.getBool(this, AppPrefs.KEY_DEBUG, false));

        mMaster.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_MASTER, isChecked);
                refreshState();
            }
        });
        mAdBlock.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_AD_BLOCK, isChecked);
                refreshState();
            }
        });
        mBlockLive.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_BLOCK_LIVE, isChecked);
                refreshState();
            }
        });
        mSearchLiked.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_SEARCH_LIKED, isChecked);
                refreshState();
            }
        });
        mSearchRelevance.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_SEARCH_RELEVANCE, isChecked);
                refreshState();
            }
        });
        mSearchDedupe.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_SEARCH_DEDUPE, isChecked);
                refreshState();
            }
        });
        mSearchHitSort.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_SEARCH_HIT_SORT, isChecked);
                refreshState();
            }
        });
        mGestureSeek.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_GESTURE_SEEK, isChecked);
                refreshState();
            }
        });
        mDebug.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                AppPrefs.setBool(MainActivity.this, AppPrefs.KEY_DEBUG, isChecked);
            }
        });

        refreshState();
        setContentView(sv);
    }

    private void refreshState() {
        boolean on = mMaster.isChecked();
        Switch[] subs = new Switch[]{mAdBlock, mBlockLive, mSearchLiked, mSearchRelevance, mSearchDedupe, mSearchHitSort, mGestureSeek, mDebug};
        for (Switch s : subs) {
            s.setEnabled(on);
            s.setAlpha(on ? 1f : 0.4f);
        }
        if (!on) {
            mState.setText("当前状态：模块已全部关闭");
            mState.setTextColor(Color.parseColor("#999999"));
            return;
        }
        StringBuilder sb = new StringBuilder("当前生效：");
        boolean any = false;
        if (mAdBlock.isChecked()) { sb.append("去广告 "); any = true; }
        if (mBlockLive.isChecked()) { sb.append("屏蔽直播 "); any = true; }
        if (mSearchLiked.isChecked()) { sb.append("过滤已赞 "); any = true; }
        if (mSearchRelevance.isChecked()) { sb.append("相关性过滤 "); any = true; }
        if (mSearchDedupe.isChecked()) { sb.append("同作者去重 "); any = true; }
        if (mSearchHitSort.isChecked()) { sb.append("命中优先 "); any = true; }
        if (mGestureSeek.isChecked()) { sb.append("手势快进 "); any = true; }
        if (!any) {
            sb.setLength(0);
            sb.append("当前状态：已开启总开关，但功能都未勾选");
            mState.setTextColor(Color.parseColor("#CC7A00"));
        } else {
            mState.setTextColor(Color.parseColor("#1A8F3C"));
        }
        mState.setText(sb.toString());
    }

    private LinearLayout card() {
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);
        ll.setBackground(makeBg(Color.WHITE, 14));
        int p = dp(12);
        ll.setPadding(p, p, p, p);
        return ll;
    }

    private LinearLayout.LayoutParams cardLp(int topMargin) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = topMargin;
        return lp;
    }

    private GradientDrawable makeBg(int color, int radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(dp(radiusDp));
        return g;
    }

    private TextView sectionTitle(String s) {
        TextView h = new TextView(this);
        h.setText(s);
        h.setTextSize(15);
        h.setTypeface(Typeface.DEFAULT_BOLD);
        h.setTextColor(Color.parseColor("#333333"));
        h.setPadding(dp(4), 0, dp(4), dp(4));
        return h;
    }

    private TextView bodyText(String s) {
        TextView tv = new TextView(this);
        tv.setText(s);
        tv.setTextSize(14);
        tv.setTextColor(Color.parseColor("#444444"));
        tv.setLineSpacing(dp(3), 1f);
        return tv;
    }

    private Switch makeSwitch(LinearLayout parent, String title, String desc) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(4), dp(8), dp(4), dp(8));

        LinearLayout texts = new LinearLayout(this);
        texts.setOrientation(LinearLayout.VERTICAL);
        TextView t = new TextView(this);
        t.setText(title);
        t.setTextSize(16);
        t.setTextColor(Color.parseColor("#111111"));
        texts.addView(t);
        TextView d = new TextView(this);
        d.setText(desc);
        d.setTextSize(12);
        d.setTextColor(Color.parseColor("#888888"));
        d.setPadding(0, dp(2), 0, 0);
        texts.addView(d);
        row.addView(texts, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        final Switch sw = new Switch(this);
        sw.setShowText(false);
        sw.setPadding(dp(8), 0, 0, 0);
        row.addView(sw, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (sw.isEnabled()) sw.toggle();
            }
        });
        parent.addView(row, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return sw;
    }
}
