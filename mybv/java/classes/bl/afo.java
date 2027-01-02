package bl;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bilibili.tv.R;
import com.bilibili.tv.widget.DrawFrameLayout;

import java.util.*;
import android.app.Dialog;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.bilibili.tv.MainApplication;
import com.bilibili.tv.widget.ShadowTextView;

/* compiled from: BL */
/* loaded from: classes.dex */
public final class afo extends adw implements View.OnFocusChangeListener, View.OnClickListener {
    public static final a Companion = new a(null);
    public static String prefect_codec = null;
    public static String prefect_decoder = null;
    public List<String> supported_codecs = new ArrayList<>(Arrays.asList("video/avc","video/hevc","video/av01"));
    private DrawFrameLayout b;
    private DrawFrameLayout c;
    private DrawFrameLayout d;
    private DrawFrameLayout codec_button;

    @Override // bl.adw
    public boolean c() {
        return true;
    }

    @Override // bl.aea
    public void d_() {
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        bbi.b(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_setting_play_type, viewGroup, false);
        bbi.a((Object) inflate, "view");
        this.b = (DrawFrameLayout) a(inflate, R.id.low_quality);
        this.c = (DrawFrameLayout) a(inflate, R.id.high_quality);
        this.d = (DrawFrameLayout) a(inflate, R.id.super_quality);
        this.codec_button = (DrawFrameLayout) a(inflate, R.id.codec_button);
        this.b.setUpDrawable(R.drawable.shadow_white_rect);
        this.c.setUpDrawable(R.drawable.shadow_white_rect);
        this.d.setUpDrawable(R.drawable.shadow_white_rect);
        this.codec_button.setUpDrawable(R.drawable.shadow_white_rect);
        this.b.setOnFocusChangeListener(this);
        this.c.setOnFocusChangeListener(this);
        this.d.setOnFocusChangeListener(this);
        this.codec_button.setOnFocusChangeListener(this);
        switch (abd.h(getActivity())) {
            case 1:
                this.b.setBackgroundResource(R.drawable.shape_rectangle_trans_with_12corner_white_50);
                break;
            case 2:
                this.c.setBackgroundResource(R.drawable.shape_rectangle_trans_with_12corner_white_50);
                break;
            case 3:
                this.d.setBackgroundResource(R.drawable.shape_rectangle_trans_with_12corner_white_50);
                break;
        }
        if(afo.prefect_decoder!=null)((ShadowTextView)((ViewGroup)this.codec_button).getChildAt(0)).setText(afo.prefect_decoder);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.codec_button.setOnClickListener(this);
        return inflate;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if(view == this.b){
            abd.b((Context) afo.this.getActivity(), 1);
            afo.this.b.setBackgroundResource(R.drawable.shape_rectangle_trans_with_12corner_white_50);
            afo.this.c.setBackgroundResource(R.drawable.shape_rectangle_trans_with_12corner_white_10);
            afo.this.d.setBackgroundResource(R.drawable.shape_rectangle_trans_with_12corner_white_10);
        }
        if(view == this.c){
            abd.b((Context) afo.this.getActivity(), 2);
            afo.this.b.setBackgroundResource(R.drawable.shape_rectangle_trans_with_12corner_white_10);
            afo.this.c.setBackgroundResource(R.drawable.shape_rectangle_trans_with_12corner_white_50);
            afo.this.d.setBackgroundResource(R.drawable.shape_rectangle_trans_with_12corner_white_10);
        }
        if(view == this.d){
            abd.b((Context) afo.this.getActivity(), 3);
            afo.this.b.setBackgroundResource(R.drawable.shape_rectangle_trans_with_12corner_white_10);
            afo.this.c.setBackgroundResource(R.drawable.shape_rectangle_trans_with_12corner_white_10);
            afo.this.d.setBackgroundResource(R.drawable.shape_rectangle_trans_with_12corner_white_50);
        }
        if (view == codec_button && getActivity() != null) {
            showDecoderPicker(getActivity());
        }
    }

    // Some TV framework dialogs display an empty ListView even with a populated adapter.
    private void showDecoderPicker(Context context) {
        final Map<String, String> options = new LinkedHashMap<>();
        options.put("自动", null);
        if (android.os.Build.VERSION.SDK_INT >= 16) {
            int count = 0;
            try {
                count = MediaCodecList.getCodecCount();
            } catch (RuntimeException ignored) {
                // Keep the reset option available if the codec service is down.
            }
            for (int i = 0; i < count; i++) {
                try {
                    MediaCodecInfo info = MediaCodecList.getCodecInfoAt(i);
                    String name = info.getName();
                    if (info.isEncoder() || name.endsWith(".secure")) continue;
                    for (String type : info.getSupportedTypes()) {
                        if (supported_codecs.contains(type)) {
                            options.put(name, type);
                            break;
                        }
                    }
                } catch (RuntimeException ignored) {
                    // A broken vendor entry should not hide the other decoders.
                }
            }
        }

        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(android.view.Window.FEATURE_NO_TITLE);
        ScrollView scroll = new ScrollView(context);
        LinearLayout rows = new LinearLayout(context);
        rows.setOrientation(LinearLayout.VERTICAL);
        rows.setBackgroundColor(0xff212732);
        int pad = Math.round(14 * context.getResources().getDisplayMetrics().density);
        rows.setPadding(pad, pad, pad, pad);
        scroll.addView(rows);
        dialog.setContentView(scroll);
        TextView title = new TextView(context);
        title.setText("偏好视频解码器 · IJK 硬解");
        title.setTextColor(0xffcbd5ee);
        title.setTextSize(17);
        title.setPadding(pad, pad, pad, pad);
        rows.addView(title);
        String current = options.containsKey(prefect_decoder) ? prefect_decoder : "自动";
        View selected = null;
        for (final String name : options.keySet()) {
            TextView row = new TextView(context);
            row.setText((name.equals(current) ? "●   " : "○   ") + name);
            row.setTextColor(0xffffffff);
            row.setTextSize(17);
            row.setPadding(pad, pad, pad, pad);
            row.setFocusable(true);
            row.setFocusableInTouchMode(true);
            row.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override public void onFocusChange(View v, boolean focused) {
                    v.setBackgroundColor(focused ? 0xffd53664 : 0xff212732);
                }
            });
            row.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    prefect_codec = options.get(name);
                    prefect_decoder = prefect_codec == null ? null : name;
                    abd.set_personal_config(MainApplication.a(), "prefect_codec", prefect_codec);
                    abd.set_personal_config(MainApplication.a(), "prefect_decoder", prefect_decoder);
                    ((ShadowTextView) codec_button.getChildAt(0)).setText(name);
                    dialog.dismiss();
                }
            });
            rows.addView(row, ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            if (name.equals(current)) selected = row;
        }
        dialog.show();
        dialog.getWindow().setLayout(context.getResources().getDisplayMetrics().widthPixels * 3 / 5,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        if (selected != null) selected.requestFocus();
    }

    public final boolean a() {
        if (this.b == null) {
            return false;
        }
        if (!this.b.hasFocus() && !this.c.hasFocus() && !this.d.hasFocus() && !this.codec_button.hasFocus()) {
            this.b.requestFocus();
            return true;
        }
        return false;
    }

    public final boolean b() {
        if (this.b == null) {
            return false;
        }
        return !this.b.hasFocus();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        bbi.b(view, "v");
        if (view instanceof DrawFrameLayout) {
            ((DrawFrameLayout) view).setUpEnabled(z);
        }
    }

    /* compiled from: BL */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(bbg bbgVar) {
            this();
        }

        public final afo a() {
            return new afo();
        }
    }
}
