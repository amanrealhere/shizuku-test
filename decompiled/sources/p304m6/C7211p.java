package p304m6;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p276l3.AbstractC6550b;
import p276l3.AbstractC6551c;
import p522w9.AbstractC11023dg;
import p522w9.AbstractC11041ef;
import p600z.C12935e;

/* JADX INFO: renamed from: m6.p */
/* JADX INFO: loaded from: classes.dex */
public final class C7211p extends AbstractC7202g {

    /* JADX INFO: renamed from: M */
    public static final PorterDuff.Mode f30624M = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: H */
    public final Matrix f30625H;

    /* JADX INFO: renamed from: L */
    public final Rect f30626L;

    /* JADX INFO: renamed from: b */
    public C7209n f30627b;

    /* JADX INFO: renamed from: c */
    public PorterDuffColorFilter f30628c;

    /* JADX INFO: renamed from: d */
    public ColorFilter f30629d;

    /* JADX INFO: renamed from: e */
    public boolean f30630e;

    /* JADX INFO: renamed from: f */
    public boolean f30631f;

    /* JADX INFO: renamed from: s */
    public final float[] f30632s;

    public C7211p() {
        this.f30631f = true;
        this.f30632s = new float[9];
        this.f30625H = new Matrix();
        this.f30626L = new Rect();
        C7209n c7209n = new C7209n();
        c7209n.f30613c = null;
        c7209n.f30614d = f30624M;
        c7209n.f30612b = new C7208m();
        this.f30627b = c7209n;
    }

    /* JADX INFO: renamed from: a */
    public final PorterDuffColorFilter m15522a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f30569a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f30626L;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f30629d;
        if (colorFilter == null) {
            colorFilter = this.f30628c;
        }
        Matrix matrix = this.f30625H;
        canvas.getMatrix(matrix);
        float[] fArr = this.f30632s;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(SpenSettingSelectionInfo.FIND_TYPE_TABLE, iWidth);
        int iMin2 = Math.min(SpenSettingSelectionInfo.FIND_TYPE_TABLE, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        C7209n c7209n = this.f30627b;
        Bitmap bitmap = c7209n.f30616f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != c7209n.f30616f.getHeight()) {
            c7209n.f30616f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            c7209n.f30621k = true;
        }
        if (this.f30631f) {
            C7209n c7209n2 = this.f30627b;
            if (c7209n2.f30621k || c7209n2.f30617g != c7209n2.f30613c || c7209n2.f30618h != c7209n2.f30614d || c7209n2.f30620j != c7209n2.f30615e || c7209n2.f30619i != c7209n2.f30612b.getRootAlpha()) {
                C7209n c7209n3 = this.f30627b;
                c7209n3.f30616f.eraseColor(0);
                Canvas canvas2 = new Canvas(c7209n3.f30616f);
                C7208m c7208m = c7209n3.f30612b;
                c7208m.m15521a(c7208m.f30602g, C7208m.f30595p, canvas2, iMin, iMin2);
                C7209n c7209n4 = this.f30627b;
                c7209n4.f30617g = c7209n4.f30613c;
                c7209n4.f30618h = c7209n4.f30614d;
                c7209n4.f30619i = c7209n4.f30612b.getRootAlpha();
                c7209n4.f30620j = c7209n4.f30615e;
                c7209n4.f30621k = false;
            }
        } else {
            C7209n c7209n5 = this.f30627b;
            c7209n5.f30616f.eraseColor(0);
            Canvas canvas3 = new Canvas(c7209n5.f30616f);
            C7208m c7208m2 = c7209n5.f30612b;
            c7208m2.m15521a(c7208m2.f30602g, C7208m.f30595p, canvas3, iMin, iMin2);
        }
        C7209n c7209n6 = this.f30627b;
        if (c7209n6.f30612b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (c7209n6.f30622l == null) {
                Paint paint2 = new Paint();
                c7209n6.f30622l = paint2;
                paint2.setFilterBitmap(true);
            }
            c7209n6.f30622l.setAlpha(c7209n6.f30612b.getRootAlpha());
            c7209n6.f30622l.setColorFilter(colorFilter);
            paint = c7209n6.f30622l;
        }
        canvas.drawBitmap(c7209n6.f30616f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.getAlpha() : this.f30627b.f30612b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.f30627b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.getColorFilter() : this.f30629d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f30569a != null) {
            return new C7210o(this.f30569a.getConstantState());
        }
        this.f30627b.f30611a = getChangingConfigurations();
        return this.f30627b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f30627b.f30612b.f30604i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f30627b.f30612b.f30603h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.isAutoMirrored() : this.f30627b.f30615e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        C7209n c7209n = this.f30627b;
        if (c7209n == null) {
            return false;
        }
        C7208m c7208m = c7209n.f30612b;
        if (c7208m.f30609n == null) {
            c7208m.f30609n = Boolean.valueOf(c7208m.f30602g.mo15518a());
        }
        if (c7208m.f30609n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f30627b.f30613c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f30630e && super.mutate() == this) {
            C7209n c7209n = this.f30627b;
            C7209n c7209n2 = new C7209n();
            c7209n2.f30613c = null;
            c7209n2.f30614d = f30624M;
            if (c7209n != null) {
                c7209n2.f30611a = c7209n.f30611a;
                C7208m c7208m = new C7208m(c7209n.f30612b);
                c7209n2.f30612b = c7208m;
                if (c7209n.f30612b.f30600e != null) {
                    c7208m.f30600e = new Paint(c7209n.f30612b.f30600e);
                }
                if (c7209n.f30612b.f30599d != null) {
                    c7209n2.f30612b.f30599d = new Paint(c7209n.f30612b.f30599d);
                }
                c7209n2.f30613c = c7209n.f30613c;
                c7209n2.f30614d = c7209n.f30614d;
                c7209n2.f30615e = c7209n.f30615e;
            }
            this.f30627b = c7209n2;
            this.f30630e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z9;
        PorterDuff.Mode mode;
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C7209n c7209n = this.f30627b;
        ColorStateList colorStateList = c7209n.f30613c;
        if (colorStateList == null || (mode = c7209n.f30614d) == null) {
            z9 = false;
        } else {
            this.f30628c = m15522a(colorStateList, mode);
            invalidateSelf();
            z9 = true;
        }
        C7208m c7208m = c7209n.f30612b;
        if (c7208m.f30609n == null) {
            c7208m.f30609n = Boolean.valueOf(c7208m.f30602g.mo15518a());
        }
        if (c7208m.f30609n.booleanValue()) {
            boolean zMo15519b = c7209n.f30612b.f30602g.mo15519b(iArr);
            c7209n.f30621k |= zMo15519b;
            if (zMo15519b) {
                invalidateSelf();
                return true;
            }
        }
        return z9;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j11) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j11);
        } else {
            super.scheduleSelf(runnable, j11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.setAlpha(i11);
        } else if (this.f30627b.f30612b.getRootAlpha() != i11) {
            this.f30627b.f30612b.setRootAlpha(i11);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z9) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.setAutoMirrored(z9);
        } else {
            this.f30627b.f30615e = z9;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f30629d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i11) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            AbstractC11023dg.m20364a(drawable, i11);
        } else {
            setTintList(ColorStateList.valueOf(i11));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        C7209n c7209n = this.f30627b;
        if (c7209n.f30613c != colorStateList) {
            c7209n.f30613c = colorStateList;
            this.f30628c = m15522a(colorStateList, c7209n.f30614d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        C7209n c7209n = this.f30627b;
        if (c7209n.f30614d != mode) {
            c7209n.f30614d = mode;
            this.f30628c = m15522a(c7209n.f30613c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z9, boolean z11) {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.setVisible(z9, z11) : super.setVisible(z9, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i11;
        char c11;
        int i12;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C7209n c7209n = this.f30627b;
        c7209n.f30612b = new C7208m();
        TypedArray typedArrayM14604g = AbstractC6550b.m14604g(resources, theme, attributeSet, AbstractC7196a.f30550a);
        C7209n c7209n2 = this.f30627b;
        C7208m c7208m = c7209n2.f30612b;
        int i13 = !AbstractC6550b.m14601d(xmlPullParser, "tintMode") ? -1 : typedArrayM14604g.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i13 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i13 != 5) {
            if (i13 != 9) {
                switch (i13) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        c7209n2.f30614d = mode;
        ColorStateList colorStateListM14610a = null;
        int i14 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayM14604g.getValue(1, typedValue);
            int i15 = typedValue.type;
            if (i15 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i15 >= 28 && i15 <= 31) {
                colorStateListM14610a = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = typedArrayM14604g.getResources();
                int resourceId = typedArrayM14604g.getResourceId(1, 0);
                ThreadLocal threadLocal = AbstractC6551c.f28687a;
                try {
                    colorStateListM14610a = AbstractC6551c.m14610a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e2) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
                }
            }
        }
        ColorStateList colorStateList = colorStateListM14610a;
        if (colorStateList != null) {
            c7209n2.f30613c = colorStateList;
        }
        boolean z9 = c7209n2.f30615e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z9 = typedArrayM14604g.getBoolean(5, z9);
        }
        c7209n2.f30615e = z9;
        float f11 = c7208m.f30605j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f11 = typedArrayM14604g.getFloat(7, f11);
        }
        c7208m.f30605j = f11;
        float f12 = c7208m.f30606k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f12 = typedArrayM14604g.getFloat(8, f12);
        }
        c7208m.f30606k = f12;
        if (c7208m.f30605j <= 0.0f) {
            throw new XmlPullParserException(typedArrayM14604g.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f12 > 0.0f) {
            c7208m.f30603h = typedArrayM14604g.getDimension(3, c7208m.f30603h);
            float dimension = typedArrayM14604g.getDimension(2, c7208m.f30604i);
            c7208m.f30604i = dimension;
            if (c7208m.f30603h <= 0.0f) {
                throw new XmlPullParserException(typedArrayM14604g.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = c7208m.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = typedArrayM14604g.getFloat(4, alpha);
                }
                c7208m.setAlpha(alpha);
                String string = typedArrayM14604g.getString(0);
                if (string != null) {
                    c7208m.f30608m = string;
                    c7208m.f30610o.put(string, c7208m);
                }
                typedArrayM14604g.recycle();
                c7209n.f30611a = getChangingConfigurations();
                c7209n.f30621k = true;
                C7209n c7209n3 = this.f30627b;
                C7208m c7208m2 = c7209n3.f30612b;
                ArrayDeque arrayDeque = new ArrayDeque();
                C7205j c7205j = c7208m2.f30602g;
                C12935e c12935e = c7208m2.f30610o;
                arrayDeque.push(c7205j);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z11 = true;
                while (eventType != i14 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        C7205j c7205j2 = (C7205j) arrayDeque.peek();
                        i11 = depth;
                        if ("path".equals(name)) {
                            C7204i c7204i = new C7204i();
                            c7204i.f30571e = 0.0f;
                            c7204i.f30573g = 1.0f;
                            c7204i.f30574h = 1.0f;
                            c7204i.f30575i = 0.0f;
                            c7204i.f30576j = 1.0f;
                            c7204i.f30577k = 0.0f;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            c7204i.f30578l = cap2;
                            Paint.Join join2 = Paint.Join.MITER;
                            c7204i.f30579m = join2;
                            c7204i.f30580n = 4.0f;
                            TypedArray typedArrayM14604g2 = AbstractC6550b.m14604g(resources, theme, attributeSet, AbstractC7196a.f30552c);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = typedArrayM14604g2.getString(0);
                                if (string2 != null) {
                                    c7204i.f30593b = string2;
                                }
                                String string3 = typedArrayM14604g2.getString(2);
                                if (string3 != null) {
                                    c7204i.f30592a = AbstractC11041ef.m20372b(string3);
                                }
                                c7204i.f30572f = AbstractC6550b.m14600c(typedArrayM14604g2, xmlPullParser, theme, "fillColor", 1);
                                float f13 = c7204i.f30574h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f13 = typedArrayM14604g2.getFloat(12, f13);
                                }
                                c7204i.f30574h = f13;
                                int i16 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayM14604g2.getInt(8, -1) : -1;
                                Paint.Cap cap3 = c7204i.f30578l;
                                if (i16 == 0) {
                                    cap = cap2;
                                } else if (i16 != 1) {
                                    cap = i16 != 2 ? cap3 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                c7204i.f30578l = cap;
                                int i17 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayM14604g2.getInt(9, -1) : -1;
                                Paint.Join join3 = c7204i.f30579m;
                                if (i17 == 0) {
                                    join = join2;
                                } else if (i17 != 1) {
                                    join = i17 != 2 ? join3 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                c7204i.f30579m = join;
                                float f14 = c7204i.f30580n;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f14 = typedArrayM14604g2.getFloat(10, f14);
                                }
                                c7204i.f30580n = f14;
                                c7204i.f30570d = AbstractC6550b.m14600c(typedArrayM14604g2, xmlPullParser, theme, "strokeColor", 3);
                                float f15 = c7204i.f30573g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f15 = typedArrayM14604g2.getFloat(11, f15);
                                }
                                c7204i.f30573g = f15;
                                float f16 = c7204i.f30571e;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                    f16 = typedArrayM14604g2.getFloat(4, f16);
                                }
                                c7204i.f30571e = f16;
                                float f17 = c7204i.f30576j;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f17 = typedArrayM14604g2.getFloat(6, f17);
                                }
                                c7204i.f30576j = f17;
                                float f18 = c7204i.f30577k;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f18 = typedArrayM14604g2.getFloat(7, f18);
                                }
                                c7204i.f30577k = f18;
                                float f19 = c7204i.f30575i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f19 = typedArrayM14604g2.getFloat(5, f19);
                                }
                                c7204i.f30575i = f19;
                                int i18 = c7204i.f30594c;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i18 = typedArrayM14604g2.getInt(13, i18);
                                }
                                c7204i.f30594c = i18;
                            }
                            typedArrayM14604g2.recycle();
                            c7205j2.f30582b.add(c7204i);
                            if (c7204i.getPathName() != null) {
                                c12935e.put(c7204i.getPathName(), c7204i);
                            }
                            c7209n3.f30611a = c7209n3.f30611a;
                            z11 = false;
                            c11 = '\b';
                        } else {
                            c11 = '\b';
                            if ("clip-path".equals(name)) {
                                C7203h c7203h = new C7203h();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray typedArrayM14604g3 = AbstractC6550b.m14604g(resources, theme, attributeSet, AbstractC7196a.f30553d);
                                    String string4 = typedArrayM14604g3.getString(0);
                                    if (string4 != null) {
                                        c7203h.f30593b = string4;
                                    }
                                    String string5 = typedArrayM14604g3.getString(1);
                                    if (string5 != null) {
                                        c7203h.f30592a = AbstractC11041ef.m20372b(string5);
                                    }
                                    c7203h.f30594c = !AbstractC6550b.m14601d(xmlPullParser, "fillType") ? 0 : typedArrayM14604g3.getInt(2, 0);
                                    typedArrayM14604g3.recycle();
                                }
                                c7205j2.f30582b.add(c7203h);
                                if (c7203h.getPathName() != null) {
                                    c12935e.put(c7203h.getPathName(), c7203h);
                                }
                                c7209n3.f30611a = c7209n3.f30611a;
                            } else if ("group".equals(name)) {
                                C7205j c7205j3 = new C7205j();
                                TypedArray typedArrayM14604g4 = AbstractC6550b.m14604g(resources, theme, attributeSet, AbstractC7196a.f30551b);
                                float f21 = c7205j3.f30583c;
                                if (AbstractC6550b.m14601d(xmlPullParser, "rotation")) {
                                    f21 = typedArrayM14604g4.getFloat(5, f21);
                                }
                                c7205j3.f30583c = f21;
                                c7205j3.f30584d = typedArrayM14604g4.getFloat(1, c7205j3.f30584d);
                                c7205j3.f30585e = typedArrayM14604g4.getFloat(2, c7205j3.f30585e);
                                float f22 = c7205j3.f30586f;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f22 = typedArrayM14604g4.getFloat(3, f22);
                                }
                                c7205j3.f30586f = f22;
                                float f23 = c7205j3.f30587g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f23 = typedArrayM14604g4.getFloat(4, f23);
                                }
                                c7205j3.f30587g = f23;
                                float f24 = c7205j3.f30588h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f24 = typedArrayM14604g4.getFloat(6, f24);
                                }
                                c7205j3.f30588h = f24;
                                float f25 = c7205j3.f30589i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f25 = typedArrayM14604g4.getFloat(7, f25);
                                }
                                c7205j3.f30589i = f25;
                                String string6 = typedArrayM14604g4.getString(0);
                                if (string6 != null) {
                                    c7205j3.f30591k = string6;
                                }
                                c7205j3.m15520c();
                                typedArrayM14604g4.recycle();
                                c7205j2.f30582b.add(c7205j3);
                                arrayDeque.push(c7205j3);
                                if (c7205j3.getGroupName() != null) {
                                    c12935e.put(c7205j3.getGroupName(), c7205j3);
                                }
                                c7209n3.f30611a = c7209n3.f30611a;
                            }
                        }
                        i12 = 1;
                    } else {
                        i11 = depth;
                        c11 = '\b';
                        i12 = 1;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i14 = i12;
                    depth = i11;
                }
                if (!z11) {
                    this.f30628c = m15522a(c7209n.f30613c, c7209n.f30614d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayM14604g.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayM14604g.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public C7211p(C7209n c7209n) {
        this.f30631f = true;
        this.f30632s = new float[9];
        this.f30625H = new Matrix();
        this.f30626L = new Rect();
        this.f30627b = c7209n;
        this.f30628c = m15522a(c7209n.f30613c, c7209n.f30614d);
    }
}
