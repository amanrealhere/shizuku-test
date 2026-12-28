package com.samsung.android.app.smartcapture.aiassist.rewind;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p008a7.C0153r;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindImageView;", "Landroid/widget/ImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isSelected", "", "setSelection", "(Z)V", "Landroid/graphics/Rect;", "H", "Lkotlin/Lazy;", "getBackgroundRect", "()Landroid/graphics/Rect;", "backgroundRect", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RewindImageView extends ImageView {

    /* JADX INFO: renamed from: H */
    public final C6866o f12183H;

    /* JADX INFO: renamed from: L */
    public boolean f12184L;

    /* JADX INFO: renamed from: a */
    public final int[] f12185a;

    /* JADX INFO: renamed from: b */
    public final float f12186b;

    /* JADX INFO: renamed from: c */
    public final float f12187c;

    /* JADX INFO: renamed from: d */
    public final Paint f12188d;

    /* JADX INFO: renamed from: e */
    public final Paint f12189e;

    /* JADX INFO: renamed from: f */
    public final Paint f12190f;

    /* JADX INFO: renamed from: s */
    public Bitmap f12191s;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindImageView$Companion;", "", "<init>", "()V", "PIXEL_CORRECTION", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewindImageView(Context context) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        this.f12185a = new int[]{getContext().getResources().getColor(R.color.ai_select_rewind_background_gradient_top, null), getContext().getResources().getColor(R.color.ai_select_rewind_background_gradient_bottom, null)};
        float fM6136a = DimensionUtilsKt.m6136a(3.0f);
        this.f12186b = fM6136a;
        float fM6136a2 = DimensionUtilsKt.m6136a(1.0f);
        this.f12187c = fM6136a2;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setStrokeWidth(fM6136a2);
        paint.setPathEffect(new CornerPathEffect(fM6136a));
        this.f12188d = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setStrokeWidth(fM6136a2);
        paint2.setPathEffect(new CornerPathEffect(fM6136a));
        paint2.setColor(getContext().getResources().getColor(R.color.ai_select_rewind_background_gradient_normal, null));
        this.f12189e = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(style);
        this.f12190f = paint3;
        this.f12183H = AbstractC11248pe.m20529b(new C0153r(2, this));
        setWillNotDraw(false);
    }

    /* JADX INFO: renamed from: a */
    public static Rect m6024a(RewindImageView rewindImageView) {
        float f11 = rewindImageView.f12187c;
        int i11 = (int) f11;
        int i12 = (int) f11;
        return new Rect(i11, i11, rewindImageView.getMeasuredWidth() - i12, rewindImageView.getMeasuredHeight() - i12);
    }

    private final Rect getBackgroundRect() {
        return (Rect) this.f12183H.getValue();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Bitmap bitmapCreateScaledBitmap;
        AbstractC6405j.m14278f(canvas, "canvas");
        canvas.drawColor(0);
        if (this.f12184L) {
            this.f12188d.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), getHeight(), this.f12185a, (float[]) null, Shader.TileMode.MIRROR));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f12188d);
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f12189e);
        }
        Bitmap bitmap = this.f12191s;
        if (bitmap != null && (bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, getMeasuredWidth(), getMeasuredHeight(), true)) != null) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getBackgroundRect().width(), getBackgroundRect().height(), Bitmap.Config.ARGB_8888);
            Canvas canvas3 = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            canvas3.drawARGB(0, 0, 0, 0);
            RectF rectF = new RectF(getBackgroundRect());
            float f11 = this.f12186b;
            canvas3.drawRoundRect(rectF, f11, f11, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas3.drawBitmap(bitmapCreateScaledBitmap, getBackgroundRect(), getBackgroundRect(), paint);
            canvas2.drawBitmap(bitmapCreateBitmap, 1.0f, 1.0f, this.f12190f);
        }
        super.onDraw(canvas2);
    }

    public final void setSelection(boolean isSelected) {
        this.f12184L = isSelected;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewindImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.f12185a = new int[]{getContext().getResources().getColor(R.color.ai_select_rewind_background_gradient_top, null), getContext().getResources().getColor(R.color.ai_select_rewind_background_gradient_bottom, null)};
        float fM6136a = DimensionUtilsKt.m6136a(3.0f);
        this.f12186b = fM6136a;
        float fM6136a2 = DimensionUtilsKt.m6136a(1.0f);
        this.f12187c = fM6136a2;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setStrokeWidth(fM6136a2);
        paint.setPathEffect(new CornerPathEffect(fM6136a));
        this.f12188d = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setStrokeWidth(fM6136a2);
        paint2.setPathEffect(new CornerPathEffect(fM6136a));
        paint2.setColor(getContext().getResources().getColor(R.color.ai_select_rewind_background_gradient_normal, null));
        this.f12189e = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(style);
        this.f12190f = paint3;
        this.f12183H = AbstractC11248pe.m20529b(new C0153r(2, this));
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewindImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.f12185a = new int[]{getContext().getResources().getColor(R.color.ai_select_rewind_background_gradient_top, null), getContext().getResources().getColor(R.color.ai_select_rewind_background_gradient_bottom, null)};
        float fM6136a = DimensionUtilsKt.m6136a(3.0f);
        this.f12186b = fM6136a;
        float fM6136a2 = DimensionUtilsKt.m6136a(1.0f);
        this.f12187c = fM6136a2;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setStrokeWidth(fM6136a2);
        paint.setPathEffect(new CornerPathEffect(fM6136a));
        this.f12188d = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setStrokeWidth(fM6136a2);
        paint2.setPathEffect(new CornerPathEffect(fM6136a));
        paint2.setColor(getContext().getResources().getColor(R.color.ai_select_rewind_background_gradient_normal, null));
        this.f12189e = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(style);
        this.f12190f = paint3;
        this.f12183H = AbstractC11248pe.m20529b(new C0153r(2, this));
        setWillNotDraw(false);
    }
}
