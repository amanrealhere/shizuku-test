package com.samsung.android.app.smartcapture.toolbar.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/toolbar/view/SystemBarsPaddingLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", WiggleAnimationConfig.KEY_COLORINT, "", "setSystemBarColor", "(I)V", "toolbar_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SystemBarsPaddingLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final Paint f17720a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemBarsPaddingLayout(Context context) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        setWillNotDraw(false);
        Paint paint = new Paint();
        paint.setColor(getContext().getColor(R.color.settings_default_bg_color));
        this.f17720a = paint;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getPaddingTop(), this.f17720a);
        canvas.drawRect(0.0f, 0.0f, getPaddingStart(), getHeight(), this.f17720a);
        canvas.drawRect(getWidth() - getPaddingEnd(), 0.0f, getWidth(), getHeight(), this.f17720a);
        canvas.drawRect(0.0f, getHeight() - getPaddingBottom(), getWidth(), getHeight(), this.f17720a);
    }

    public final void setSystemBarColor(int color) {
        Paint paint = this.f17720a;
        paint.setColor(color);
        setBackground(new ColorDrawable(paint.getColor()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemBarsPaddingLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        setWillNotDraw(false);
        Paint paint = new Paint();
        paint.setColor(getContext().getColor(R.color.settings_default_bg_color));
        this.f17720a = paint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemBarsPaddingLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        setWillNotDraw(false);
        Paint paint = new Paint();
        paint.setColor(getContext().getColor(R.color.settings_default_bg_color));
        this.f17720a = paint;
    }
}
