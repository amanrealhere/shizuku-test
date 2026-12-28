package androidx.appcompat.graphics.drawable;

import android.R;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import androidx.core.widget.C0332s;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p115e8.C4206c;
import p179h.AbstractC5200a;
import p20.C8114d;
import p301m3.AbstractC7140c;
import p573y3.C12263a;

/* JADX INFO: loaded from: classes.dex */
public class SeslRecoilDrawable extends LayerDrawable {

    /* JADX INFO: renamed from: Q */
    public static final LinearInterpolator f856Q = new LinearInterpolator();

    /* JADX INFO: renamed from: X */
    public static final PathInterpolator f857X = new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);

    /* JADX INFO: renamed from: H */
    public float f858H;

    /* JADX INFO: renamed from: L */
    public float f859L;

    /* JADX INFO: renamed from: M */
    public C8114d f860M;

    /* JADX INFO: renamed from: a */
    public boolean f861a;

    /* JADX INFO: renamed from: b */
    public boolean f862b;

    /* JADX INFO: renamed from: c */
    public final ValueAnimator f863c;

    /* JADX INFO: renamed from: d */
    public long f864d;

    /* JADX INFO: renamed from: e */
    public long f865e;

    /* JADX INFO: renamed from: f */
    public int f866f;

    /* JADX INFO: renamed from: s */
    public int f867s;

    public SeslRecoilDrawable() {
        super(new Drawable[0]);
        this.f861a = false;
        this.f862b = false;
        this.f863c = ValueAnimator.ofFloat(0.0f);
        this.f860M = null;
        m618b();
    }

    /* JADX INFO: renamed from: a */
    public final int m617a() {
        return AbstractC7140c.m15475i(this.f866f, (int) (((Float) this.f863c.getAnimatedValue()).floatValue() * Color.valueOf(this.f866f).alpha() * 255.0f));
    }

    /* JADX INFO: renamed from: b */
    public final void m618b() {
        this.f864d = 100L;
        this.f865e = 350L;
        this.f863c.addUpdateListener(new C0332s(12, this));
        setPaddingMode(1);
    }

    /* JADX INFO: renamed from: c */
    public final void m619c(float f11) {
        ValueAnimator valueAnimator = this.f863c;
        if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), f11);
        valueAnimator.setInterpolator(f856Q);
        valueAnimator.setDuration(this.f864d);
        valueAnimator.start();
    }

    /* JADX INFO: renamed from: d */
    public final void m620d(TypedArray typedArray) {
        Drawable drawable;
        for (int i11 = 0; i11 < typedArray.getIndexCount(); i11++) {
            int index = typedArray.getIndex(i11);
            if (index == 0) {
                this.f866f = typedArray.getColor(index, 419430400);
            } else if (index == 2) {
                this.f867s = typedArray.getDimensionPixelSize(index, -1);
            } else if (index == 1 && (drawable = typedArray.getDrawable(index)) != null) {
                setId(addLayer(drawable), R.id.mask);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0039 A[PHI: r4
      0x0039: PHI (r4v7 int) = (r4v2 int), (r4v5 int) binds: [B:8:0x0037, B:11:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float fHeight;
        int saveCount = canvas.getSaveCount();
        if (getNumberOfLayers() <= 0) {
            float fCenterX = this.f858H;
            float fCenterY = this.f859L;
            Rect rect = new Rect();
            getHotspotBounds(rect);
            if (rect.height() > 0) {
                fCenterX = rect.centerX();
                fCenterY = rect.centerY();
            }
            canvas.translate(fCenterX, fCenterY);
            Paint paint = new Paint();
            paint.setColor(m617a());
            int iHeight = this.f867s;
            if (iHeight > 0) {
                fHeight = iHeight;
            } else {
                Rect rect2 = new Rect();
                getHotspotBounds(rect2);
                iHeight = rect2.height() / 2;
                if (iHeight > 0) {
                    fHeight = iHeight;
                } else {
                    fHeight = getBounds().height() / 2;
                }
            }
            canvas.drawCircle(0.0f, 0.0f, fHeight, paint);
            canvas.translate(-fCenterX, -fCenterY);
        } else {
            super.draw(canvas);
        }
        canvas.restoreToCount(saveCount);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return null;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean hasFocusStateSpecified() {
        return true;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AbstractC5200a.f24279w);
        try {
            try {
                m620d(typedArrayObtainAttributes);
            } catch (XmlPullParserException e2) {
                Log.e("SeslRecoilDrawable", "Failed to parse!!", e2);
            }
            typedArrayObtainAttributes.recycle();
            super.inflate(resources, xmlPullParser, attributeSet, theme);
            Drawable drawableFindDrawableByLayerId = findDrawableByLayerId(R.id.mask);
            if (drawableFindDrawableByLayerId != null) {
                drawableFindDrawableByLayerId.setTint(0);
                drawableFindDrawableByLayerId.setTintBlendMode(BlendMode.SRC_IN);
            }
        } catch (Throwable th2) {
            typedArrayObtainAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return getNumberOfLayers() <= 0;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        ValueAnimator valueAnimator = this.f863c;
        if (valueAnimator.isRunning()) {
            valueAnimator.end();
        }
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z9;
        SeslStrokeDrawable seslStrokeDrawableM21798d;
        boolean z11;
        boolean z12;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        for (int i11 : iArr) {
            if (i11 == 16842908) {
                z13 = true;
            } else if (i11 == 16842919) {
                z15 = true;
            } else if (i11 == 16843623) {
                z14 = true;
            }
        }
        if (z13 && SeslStrokeDrawable.m823g()) {
            int i12 = 0;
            while (true) {
                if (i12 < getNumberOfLayers()) {
                    Drawable drawable = getDrawable(i12);
                    if (drawable instanceof SeslStrokeDrawable) {
                        int[] iArr2 = (int[]) ((SeslStrokeDrawable) drawable).f1491Z.f44975u.clone();
                        int length = iArr2.length;
                        int i13 = 0;
                        while (true) {
                            if (i13 < length) {
                                if (iArr2[i13] == 16842908) {
                                    if (StateSet.stateSetMatches(iArr2, iArr)) {
                                        z12 = true;
                                        break;
                                    }
                                } else {
                                    i13++;
                                }
                            }
                            z12 = false;
                            break;
                        }
                        if (z12) {
                        }
                    }
                    i12++;
                } else {
                    Object callback = getCallback();
                    for (int i14 = 0; (callback instanceof Drawable) && i14 < 4; i14++) {
                        callback = ((Drawable) callback).getCallback();
                    }
                    if ((callback instanceof View) && (seslStrokeDrawableM21798d = C12263a.m21798d((View) callback)) != null) {
                        int[] iArr3 = (int[]) seslStrokeDrawableM21798d.f1491Z.f44975u.clone();
                        int length2 = iArr3.length;
                        int i15 = 0;
                        while (true) {
                            if (i15 < length2) {
                                if (iArr3[i15] == 16842908) {
                                    if (StateSet.stateSetMatches(iArr3, iArr)) {
                                        z11 = true;
                                        break;
                                    }
                                } else {
                                    i15++;
                                }
                            }
                            z11 = false;
                            break;
                        }
                        if (z11) {
                        }
                    }
                    z9 = false;
                }
                z9 = true;
            }
        } else {
            z9 = false;
        }
        boolean z16 = z13 && !z9;
        boolean z17 = z16 || z14 || z15;
        if (z15) {
            this.f862b = true;
            m619c(1.0f);
        } else if (z14) {
            m619c(0.6f);
        } else if (z16) {
            m619c(0.8f);
        } else if (this.f861a && !z17) {
            ValueAnimator valueAnimator = this.f863c;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            valueAnimator.setFloatValues(this.f862b ? 1.0f : ((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            valueAnimator.setInterpolator(f857X);
            valueAnimator.setDuration(this.f865e);
            valueAnimator.start();
            C8114d c8114d = this.f860M;
            if (c8114d != null) {
                C4206c c4206c = (C4206c) c8114d.f34309b;
                SeslRecoilDrawable seslRecoilDrawable = (SeslRecoilDrawable) c4206c.f21320b;
                if (seslRecoilDrawable.f860M != null) {
                    seslRecoilDrawable.f860M = null;
                }
                c4206c.f21320b = null;
            }
        }
        this.f861a = z17;
        this.f862b = z15;
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void setHotspot(float f11, float f12) {
        super.setHotspot(f11, f12);
        this.f858H = f11;
        this.f859L = f12;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void setTintBlendMode(BlendMode blendMode) {
        super.setTintBlendMode(blendMode);
        Drawable drawableFindDrawableByLayerId = findDrawableByLayerId(R.id.mask);
        if (drawableFindDrawableByLayerId != null) {
            drawableFindDrawableByLayerId.setTintBlendMode(BlendMode.SRC_IN);
        }
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
        Drawable drawableFindDrawableByLayerId = findDrawableByLayerId(R.id.mask);
        if (drawableFindDrawableByLayerId != null) {
            drawableFindDrawableByLayerId.setTint(m617a());
        }
    }

    public SeslRecoilDrawable(Drawable[] drawableArr) {
        super(drawableArr);
        this.f861a = false;
        this.f862b = false;
        this.f863c = ValueAnimator.ofFloat(0.0f);
        this.f860M = null;
        m618b();
    }

    public SeslRecoilDrawable(int i11, Drawable[] drawableArr, Drawable drawable) {
        this(drawableArr);
        m618b();
        this.f866f = i11;
        if (drawable != null) {
            setId(addLayer(drawable), R.id.mask);
        }
    }
}
