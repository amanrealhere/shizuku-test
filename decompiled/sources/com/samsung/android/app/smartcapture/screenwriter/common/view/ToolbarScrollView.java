package com.samsung.android.app.smartcapture.screenwriter.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;

/* JADX INFO: loaded from: classes.dex */
public class ToolbarScrollView extends HorizontalScrollView {

    /* JADX INFO: renamed from: a */
    public boolean f15490a;

    /* JADX INFO: renamed from: b */
    public boolean f15491b;

    public ToolbarScrollView(Context context) {
        super(context);
        this.f15490a = true;
        this.f15491b = false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f15490a) {
            return false;
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        this.f15491b = zOnInterceptTouchEvent;
        return zOnInterceptTouchEvent;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.f15491b = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setScrollable(boolean z9) {
        this.f15490a = z9;
    }

    public ToolbarScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15490a = true;
        this.f15491b = false;
    }
}
