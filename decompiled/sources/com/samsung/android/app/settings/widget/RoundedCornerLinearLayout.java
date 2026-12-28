package com.samsung.android.app.settings.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import p436s.C9360c;

/* JADX INFO: loaded from: classes.dex */
public class RoundedCornerLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final C9360c f10117a;

    public RoundedCornerLinearLayout(Context context) {
        super(context);
        if (this.f10117a == null) {
            this.f10117a = new C9360c(context, 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        C9360c c9360c = this.f10117a;
        canvas.getClipBounds(c9360c.f38404k);
        c9360c.m18525a(canvas);
    }

    public int getRoundedCornerRadius() {
        return this.f10117a.f38394a;
    }

    public int getRoundedCorners() {
        return this.f10117a.f38403j;
    }

    public void setRoundedCorners(int corners) {
        this.f10117a.m18527c(corners);
    }

    public RoundedCornerLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (this.f10117a == null) {
            this.f10117a = new C9360c(context, 0);
        }
    }

    public RoundedCornerLinearLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        if (this.f10117a == null) {
            this.f10117a = new C9360c(context, 0);
        }
    }

    public RoundedCornerLinearLayout(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        if (this.f10117a == null) {
            this.f10117a = new C9360c(context, 0);
        }
    }
}
