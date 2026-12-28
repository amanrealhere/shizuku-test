package com.samsung.android.app.smartcapture.screenshot.toolbar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/toolbar/VisionTextBackgroundView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class VisionTextBackgroundView extends FrameLayout {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ int f15221H = 0;

    /* JADX INFO: renamed from: a */
    public final int f15222a;

    /* JADX INFO: renamed from: b */
    public final Paint f15223b;

    /* JADX INFO: renamed from: c */
    public final Paint f15224c;

    /* JADX INFO: renamed from: d */
    public final Paint f15225d;

    /* JADX INFO: renamed from: e */
    public final Paint f15226e;

    /* JADX INFO: renamed from: f */
    public final int f15227f;

    /* JADX INFO: renamed from: s */
    public final int f15228s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VisionTextBackgroundView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX INFO: renamed from: a */
    public static int m7449a(float f11) {
        return (int) (f11 * ScoverState.TYPE_NFC_SMART_COVER);
    }

    /* JADX INFO: renamed from: b */
    public static float m7450b(float f11) {
        return f11 * Resources.getSystem().getDisplayMetrics().density;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        int width = getWidth();
        int height = getHeight();
        double radians = Math.toRadians(45.0d);
        float f11 = height;
        LinearGradient linearGradient = new LinearGradient(width / 2, height / 2, ((float) Math.cos(radians)) * f11, ((float) Math.sin(radians)) * f11, new int[]{this.f15227f, this.f15228s}, (float[]) null, Shader.TileMode.CLAMP);
        Paint paint = this.f15224c;
        paint.setShader(linearGradient);
        Paint paint2 = this.f15225d;
        paint2.setShader(linearGradient);
        canvas.drawRoundRect(m7450b(5.0f), m7450b(5.0f), getWidth() - m7450b(5.0f), getHeight() - m7450b(5.0f), m7450b(18.0f), m7450b(18.0f), this.f15223b);
        canvas.drawRoundRect(m7450b(5.0f), m7450b(5.0f), getWidth() - m7450b(5.0f), getHeight() - m7450b(5.0f), m7450b(18.0f), m7450b(18.0f), paint);
        canvas.drawRoundRect(m7450b(5.0f), m7450b(5.0f), getWidth() - m7450b(5.0f), getHeight() - m7450b(5.0f), m7450b(18.0f), m7450b(18.0f), paint2);
        canvas.drawRoundRect(m7450b(5.0f), m7450b(5.0f), getWidth() - m7450b(5.0f), getHeight() - m7450b(5.0f), m7450b(18.0f), m7450b(18.0f), this.f15226e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisionTextBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        int color = context.getResources().getColor(R.color.outline_default_color, null);
        this.f15222a = color;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(1.5f);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setColor(color);
        this.f15223b = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        this.f15224c = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStrokeWidth(1.5f);
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        this.f15225d = paint3;
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(context.getResources().getColor(R.color.capture_standalone_background, null));
        this.f15226e = paint4;
        setWillNotDraw(false);
        int iM7449a = m7449a(0.0f);
        paint.setAlpha(iM7449a);
        paint2.setAlpha(iM7449a);
        paint3.setAlpha(iM7449a);
        paint4.setAlpha(iM7449a);
        setAlpha(0.0f);
        setScaleX(0.0f);
        setScaleY(0.0f);
        this.f15227f = context.getResources().getColor(R.color.thumbnail_end_gradient_color, null);
        this.f15228s = context.getResources().getColor(R.color.thumbnail_start_gradient_color, null);
    }

    public /* synthetic */ VisionTextBackgroundView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
