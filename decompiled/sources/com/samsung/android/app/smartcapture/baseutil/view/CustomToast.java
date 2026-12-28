package com.samsung.android.app.smartcapture.baseutil.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import p122ej.RunnableC4269a;

/* JADX INFO: loaded from: classes.dex */
public abstract class CustomToast {
    /* JADX INFO: renamed from: a */
    public static void m6728a(View view, String str, int i11) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
        ViewGroup viewGroup = (ViewGroup) view;
        TextView textView = (TextView) layoutInflaterFrom.inflate(R.layout.custom_toast, viewGroup, false);
        textView.setText(str);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).bottomMargin = i11;
        textView.setAlpha(0.0f);
        viewGroup.addView(textView);
        textView.animate().alpha(1.0f).setDuration(500L).start();
        textView.postDelayed(new RunnableC4269a(textView, viewGroup), 4000L);
    }
}
