package com.samsung.android.app.smartcapture.aiassist.util;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/IconShadowDrawable;", "Landroid/graphics/drawable/DrawableWrapper;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class IconShadowDrawable extends DrawableWrapper {

    /* JADX INFO: renamed from: a */
    public final float f12433a;

    /* JADX INFO: renamed from: b */
    public final int f12434b;

    /* JADX INFO: renamed from: c */
    public Bitmap f12435c;

    /* JADX INFO: renamed from: d */
    public boolean f12436d;

    /* JADX INFO: renamed from: e */
    public final int[] f12437e;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/IconShadowDrawable$Companion;", "", "<init>", "()V", "MIN_BLUR_RADIUS", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public IconShadowDrawable(Drawable drawable, float f11) {
        super(drawable);
        this.f12433a = f11;
        this.f12434b = 128;
        this.f12437e = new int[2];
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmapCreateBitmap;
        AbstractC6405j.m14278f(canvas, "canvas");
        Rect bounds = getBounds();
        AbstractC6405j.m14277e(bounds, "getBounds(...)");
        boolean z9 = this.f12436d;
        int[] iArr = this.f12437e;
        if (!z9 && !bounds.isEmpty()) {
            Drawable drawable = getDrawable();
            if (drawable == null) {
                bitmapCreateBitmap = null;
            } else {
                int iWidth = bounds.width();
                int iHeight = bounds.height();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iWidth, iHeight, config);
                AbstractC6405j.m14277e(bitmapCreateBitmap2, "createBitmap(...)");
                try {
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                    canvas2.translate(-bounds.left, -bounds.top);
                    drawable.draw(canvas2);
                    float f11 = (this.f12433a - 0.5f) / 0.57735f;
                    if (f11 < 0.1f) {
                        f11 = 0.1f;
                    }
                    Paint paint = new Paint();
                    paint.setMaskFilter(new BlurMaskFilter(f11, BlurMaskFilter.Blur.NORMAL));
                    Bitmap bitmapExtractAlpha = bitmapCreateBitmap2.extractAlpha(paint, iArr);
                    AbstractC6405j.m14277e(bitmapExtractAlpha, "extractAlpha(...)");
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapExtractAlpha.getWidth(), bitmapExtractAlpha.getHeight(), config);
                    AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
                    Canvas canvas3 = new Canvas(bitmapCreateBitmap);
                    Paint paint2 = new Paint();
                    paint2.setColor(Color.argb(this.f12434b, 0, 0, 0));
                    canvas3.drawBitmap(bitmapExtractAlpha, 0.0f, 0.0f, paint2);
                    float f12 = -iArr[0];
                    float f13 = -iArr[1];
                    Paint paint3 = new Paint();
                    paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    canvas3.drawBitmap(bitmapCreateBitmap2, f12, f13, paint3);
                    bitmapExtractAlpha.recycle();
                    bitmapCreateBitmap2.recycle();
                } catch (IllegalArgumentException unused) {
                    bitmapCreateBitmap2.recycle();
                    bitmapCreateBitmap = null;
                }
            }
            this.f12435c = bitmapCreateBitmap;
            this.f12436d = true;
        }
        Bitmap bitmap = this.f12435c;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, bounds.left + iArr[0], bounds.top + iArr[1], (Paint) null);
        }
        super.draw(canvas);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return -1;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return -1;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable who) {
        AbstractC6405j.m14278f(who, "who");
        this.f12436d = false;
        super.invalidateDrawable(who);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        AbstractC6405j.m14278f(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.f12436d = false;
    }
}
