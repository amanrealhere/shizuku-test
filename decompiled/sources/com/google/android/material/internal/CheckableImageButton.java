package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p050cb.C1617b;
import p083d4.AbstractC3898n0;
import p420ra.C8929a;
import p491v.C10616y;

/* JADX INFO: loaded from: classes.dex */
public class CheckableImageButton extends C10616y implements Checkable {

    /* JADX INFO: renamed from: H */
    public static final int[] f7089H = {R.attr.state_checked};

    /* JADX INFO: renamed from: e */
    public boolean f7090e;

    /* JADX INFO: renamed from: f */
    public boolean f7091f;

    /* JADX INFO: renamed from: s */
    public boolean f7092s;

    public CheckableImageButton(Context context) {
        this(context, null);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f7090e;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i11) {
        return this.f7090e ? View.mergeDrawableStates(super.onCreateDrawableState(i11 + 1), f7089H) : super.onCreateDrawableState(i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C8929a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C8929a c8929a = (C8929a) parcelable;
        super.onRestoreInstanceState(c8929a.f23778a);
        setChecked(c8929a.f37133c);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C8929a c8929a = new C8929a(super.onSaveInstanceState());
        c8929a.f37133c = this.f7090e;
        return c8929a;
    }

    public void setCheckable(boolean z9) {
        if (this.f7091f != z9) {
            this.f7091f = z9;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z9) {
        if (!this.f7091f || this.f7090e == z9) {
            return;
        }
        this.f7090e = z9;
        refreshDrawableState();
        sendAccessibilityEvent(SpenSettingSelectionInfo.FIND_TYPE_TABLE);
    }

    public void setPressable(boolean z9) {
        this.f7092s = z9;
    }

    @Override // android.view.View
    public void setPressed(boolean z9) {
        if (this.f7092s) {
            super.setPressed(z9);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f7090e);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.samsung.android.app.smartcapture.R.attr.imageButtonStyle);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f7091f = true;
        this.f7092s = true;
        AbstractC3898n0.m11322h(this, new C1617b(2, this));
    }
}
