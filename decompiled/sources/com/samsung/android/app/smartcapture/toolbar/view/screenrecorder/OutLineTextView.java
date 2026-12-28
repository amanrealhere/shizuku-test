package com.samsung.android.app.smartcapture.toolbar.view.screenrecorder;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.toolbar.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class OutLineTextView extends TextView {

    /* JADX INFO: renamed from: a */
    public boolean f17779a;

    /* JADX INFO: renamed from: b */
    public boolean f17780b;

    /* JADX INFO: renamed from: c */
    public float f17781c;

    /* JADX INFO: renamed from: d */
    public int f17782d;

    public OutLineTextView(Context context) {
        super(context);
        this.f17779a = false;
        this.f17780b = false;
        this.f17781c = 0.0f;
    }

    /* JADX INFO: renamed from: a */
    public final void m8338a(Context context, AttributeSet attributeSet) {
        Log.m6501a("OutLineTextView", "initView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f17686a);
        this.f17779a = typedArrayObtainStyledAttributes.getBoolean(0, false);
        float f11 = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        this.f17781c = f11;
        if (f11 == 0.0f) {
            this.f17781c = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        }
        this.f17782d = typedArrayObtainStyledAttributes.getColor(1, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f17780b) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        this.f17780b = true;
        if (this.f17779a) {
            ColorStateList textColors = getTextColors();
            getPaint().setStyle(Paint.Style.STROKE);
            getPaint().setStrokeWidth(this.f17781c);
            setTextColor(this.f17782d);
            super.onDraw(canvas);
            getPaint().setStyle(Paint.Style.FILL);
            setTextColor(textColors);
        }
        super.onDraw(canvas);
        this.f17780b = false;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension((((int) this.f17781c) * 2) + getMeasuredWidth(), getMeasuredHeight());
    }

    public OutLineTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17779a = false;
        this.f17780b = false;
        this.f17781c = 0.0f;
        m8338a(context, attributeSet);
    }

    public OutLineTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17779a = false;
        this.f17780b = false;
        this.f17781c = 0.0f;
        m8338a(context, attributeSet);
    }
}
