package androidx.core.oneui.graphics.drawable;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p209i3.AbstractC5624a;
import p468u3.AbstractC10017a;
import p474u9.AbstractC10177l0;
import p540x3.C11607b;
import p545x9.AbstractC11771j9;
import p545x9.AbstractC11804m6;

/* JADX INFO: loaded from: classes.dex */
public class SeslStrokeDrawable extends DrawableWrapper {

    /* JADX INFO: renamed from: o2 */
    public static final int[] f1483o2 = {R.attr.state_focused, R.attr.state_window_focused};

    /* JADX INFO: renamed from: H */
    public LinearGradient f1484H;

    /* JADX INFO: renamed from: L */
    public LinearGradient f1485L;

    /* JADX INFO: renamed from: M */
    public int f1486M;

    /* JADX INFO: renamed from: Q */
    public int f1487Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f1488V1;

    /* JADX INFO: renamed from: X */
    public int f1489X;

    /* JADX INFO: renamed from: Y */
    public int f1490Y;

    /* JADX INFO: renamed from: Z */
    public C11607b f1491Z;

    /* JADX INFO: renamed from: a */
    public final GradientDrawable f1492a;

    /* JADX INFO: renamed from: b */
    public final GradientDrawable f1493b;

    /* JADX INFO: renamed from: c */
    public final Rect f1494c;

    /* JADX INFO: renamed from: d */
    public final Rect f1495d;

    /* JADX INFO: renamed from: e */
    public Paint f1496e;

    /* JADX INFO: renamed from: f */
    public final RectF f1497f;

    /* JADX INFO: renamed from: h2 */
    public boolean f1498h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f1499i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f1500j2;

    /* JADX INFO: renamed from: k2 */
    public int f1501k2;

    /* JADX INFO: renamed from: l2 */
    public ColorFilter f1502l2;

    /* JADX INFO: renamed from: m2 */
    public ColorStateList f1503m2;

    /* JADX INFO: renamed from: n2 */
    public PorterDuff.Mode f1504n2;

    /* JADX INFO: renamed from: s */
    public Path f1505s;

    /* JADX INFO: renamed from: a */
    public static float m820a(Drawable drawable, int i11) {
        if (drawable != null && i11 <= 5) {
            try {
                if (drawable instanceof GradientDrawable) {
                    float[] cornerRadii = ((GradientDrawable) drawable).getCornerRadii();
                    return (cornerRadii == null || cornerRadii.length <= 0) ? ((GradientDrawable) drawable).getCornerRadius() : cornerRadii[0];
                }
                if (drawable instanceof DrawableWrapper) {
                    return m820a(((DrawableWrapper) drawable).getDrawable(), i11 + 1);
                }
                if (drawable instanceof LayerDrawable) {
                    LayerDrawable layerDrawable = (LayerDrawable) drawable;
                    Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.mask);
                    if (drawableFindDrawableByLayerId != null) {
                        float fM820a = m820a(drawableFindDrawableByLayerId, i11 + 1);
                        if (fM820a >= 0.0f) {
                            return fM820a;
                        }
                    }
                    for (int i12 = 0; i12 < layerDrawable.getNumberOfLayers(); i12++) {
                        Drawable drawable2 = layerDrawable.getDrawable(i12);
                        if (drawable2 != drawableFindDrawableByLayerId) {
                            float fM820a2 = m820a(drawable2, i11 + 1);
                            if (fM820a2 >= 0.0f) {
                                return fM820a2;
                            }
                        }
                    }
                    if (drawable instanceof RippleDrawable) {
                        try {
                            Outline outline = new Outline();
                            drawable.getOutline(outline);
                            return outline.getRadius();
                        } catch (Exception unused) {
                            return -1.0f;
                        }
                    }
                } else if (drawable instanceof ShapeDrawable) {
                    Outline outline2 = new Outline();
                    drawable.getOutline(outline2);
                    return outline2.getRadius();
                }
            } catch (Exception unused2) {
            }
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: c */
    public static SeslStrokeDrawable m821c(Drawable drawable) {
        if (drawable instanceof SeslStrokeDrawable) {
            return (SeslStrokeDrawable) drawable;
        }
        if (drawable instanceof DrawableWrapper) {
            Drawable drawable2 = ((DrawableWrapper) drawable).getDrawable();
            if (drawable2 instanceof SeslStrokeDrawable) {
                return (SeslStrokeDrawable) drawable2;
            }
        }
        if (!(drawable instanceof LayerDrawable)) {
            return null;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        for (int i11 = 0; i11 < layerDrawable.getNumberOfLayers(); i11++) {
            Drawable drawable3 = layerDrawable.getDrawable(i11);
            if (drawable3 instanceof SeslStrokeDrawable) {
                return (SeslStrokeDrawable) drawable3;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static SeslStrokeDrawable m822d(Drawable drawable) {
        if (drawable == null || m821c(drawable) == null) {
            return null;
        }
        drawable.mutate();
        return m821c(drawable);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m823g() {
        return AbstractC10017a.m19285a() || AbstractC11771j9.m21082b("sesl.debug.focus.stroke");
    }

    /* JADX INFO: renamed from: h */
    public static int[] m824h(TypedArray typedArray, int i11, Resources.Theme theme) {
        int resourceId = typedArray.getResourceId(i11, 0);
        if (resourceId == 0) {
            return null;
        }
        TypedArray typedArrayObtainTypedArray = typedArray.getResources().obtainTypedArray(resourceId);
        try {
            int length = typedArrayObtainTypedArray.length();
            int[] iArr = new int[length];
            for (int i12 = 0; i12 < length; i12++) {
                if (typedArrayObtainTypedArray.getType(i12) == 2) {
                    iArr[i12] = m826l(typedArray.getResources(), theme, typedArrayObtainTypedArray, resourceId, i12);
                } else {
                    iArr[i12] = typedArrayObtainTypedArray.getColor(i12, 0);
                }
            }
            return iArr;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: i */
    public static float[] m825i(TypedArray typedArray, int i11, Resources.Theme theme) {
        int resourceId = typedArray.getResourceId(i11, 0);
        if (resourceId == 0) {
            return null;
        }
        TypedArray typedArrayObtainTypedArray = typedArray.getResources().obtainTypedArray(resourceId);
        try {
            int length = typedArrayObtainTypedArray.length();
            float[] fArr = new float[length];
            for (int i12 = 0; i12 < length; i12++) {
                if (typedArrayObtainTypedArray.getType(i12) == 2) {
                    fArr[i12] = m827m(typedArray.getResources(), theme, typedArrayObtainTypedArray, resourceId, i12);
                } else {
                    fArr[i12] = typedArrayObtainTypedArray.getFloat(i12, 0.0f);
                }
            }
            return fArr;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m826l(Resources resources, Resources.Theme theme, TypedArray typedArray, int i11, int i12) {
        int i13;
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i12, typedValue);
        if (theme != null && theme.resolveAttribute(typedValue.data, typedValue, true) && (i13 = typedValue.type) >= 28 && i13 <= 31) {
            return typedValue.data;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i12, "Could not resolve the theme attribute at index ", " of ");
        sbM19444j.append(resources.getResourceName(i11));
        sbM19444j.append(" to a color");
        sbM19444j.append(theme == null ? " (no theme available)" : "");
        throw new IllegalArgumentException(sbM19444j.toString());
    }

    /* JADX INFO: renamed from: m */
    public static float m827m(Resources resources, Resources.Theme theme, TypedArray typedArray, int i11, int i12) {
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i12, typedValue);
        if (theme != null && theme.resolveAttribute(typedValue.data, typedValue, true) && typedValue.type == 4) {
            return typedValue.getFloat();
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i12, "Could not resolve the theme attribute at index ", " of ");
        sbM19444j.append(resources.getResourceName(i11));
        sbM19444j.append(" to a float");
        sbM19444j.append(theme == null ? " (no theme available)" : "");
        throw new IllegalArgumentException(sbM19444j.toString());
    }

    /* JADX INFO: renamed from: q */
    public static float m828q(float f11, float f12) {
        float f13 = f11 / f12;
        if (f13 > 0.6f) {
            return (Math.min(1.0f, (f13 - 0.6f) / 0.3f) * 0.042454004f) + 1.0f;
        }
        return 1.0f;
    }

    /* JADX INFO: renamed from: r */
    public static float m829r(float f11, float f12) {
        float f13 = f11 / f12;
        if (f13 > 0.5f) {
            return 1.0f - (Math.min(1.0f, (f13 - 0.5f) / 0.4f) * 0.13877845f);
        }
        return 1.0f;
    }

    /* JADX INFO: renamed from: y */
    public static void m830y(int[] iArr, float[] fArr) {
        if (iArr != null && iArr.length < 2) {
            throw new IllegalArgumentException("gradient needs at least 2 colors");
        }
        if (fArr != null) {
            if (iArr == null || fArr.length != iArr.length) {
                throw new IllegalArgumentException("gradient stops length must match colors length");
            }
            int i11 = 0;
            float f11 = 0.0f;
            while (i11 < fArr.length) {
                float f12 = fArr[i11];
                if (f12 < 0.0f || f12 > 1.0f) {
                    throw new IllegalArgumentException("gradient stop " + i11 + " must be within [0..1]: " + f12);
                }
                if (f12 < f11) {
                    StringBuilder sb2 = new StringBuilder("gradient stops must be non-decreasing: stop ");
                    sb2.append(i11);
                    sb2.append(" (");
                    sb2.append(f12);
                    sb2.append(") is less than stop ");
                    sb2.append(i11 - 1);
                    sb2.append(" (");
                    sb2.append(f11);
                    sb2.append(")");
                    throw new IllegalArgumentException(sb2.toString());
                }
                i11++;
                f11 = f12;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m831b(Canvas canvas, boolean z9) {
        float fM832e;
        float fMax;
        float f11;
        float fMax2;
        float fMax3;
        float fMax4;
        float fMax5;
        Path path;
        float f12;
        float f13;
        LinearGradient linearGradient;
        C11607b c11607b = this.f1491Z;
        float fMax6 = Math.max(0.0f, z9 ? c11607b.f44959e : c11607b.f44960f);
        if (fMax6 > 0.0f) {
            Rect rect = this.f1494c;
            if (rect.isEmpty()) {
                return;
            }
            C11607b c11607b2 = this.f1491Z;
            int[] iArr = z9 ? c11607b2.f44968n : c11607b2.f44971q;
            C11607b c11607b3 = this.f1491Z;
            int i11 = z9 ? c11607b3.f44957c : c11607b3.f44958d;
            if (iArr == null && Color.alpha(i11) == 0) {
                return;
            }
            if (z9) {
                fM832e = fMax6 / 2.0f;
                fMax = Math.max(0.0f, this.f1491Z.f44961g) + fM832e;
            } else {
                float fMax7 = Math.max(0.0f, this.f1491Z.f44962h);
                float f14 = fMax6 / 2.0f;
                fM832e = m832e() + fMax7 + f14;
                fMax = -(fMax7 + f14);
            }
            RectF rectF = this.f1497f;
            rectF.set(rect);
            rectF.inset(fM832e, fM832e);
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            if (this.f1496e == null) {
                Paint paint = new Paint(1);
                this.f1496e = paint;
                paint.setStyle(Paint.Style.STROKE);
                m843w();
            }
            Paint paint2 = this.f1496e;
            paint2.setStrokeWidth(fMax6);
            if (iArr != null) {
                C11607b c11607b4 = this.f1491Z;
                int[] iArr2 = z9 ? c11607b4.f44968n : c11607b4.f44971q;
                if (iArr2 == null) {
                    linearGradient = null;
                } else {
                    int iWidth = rect.width();
                    int iHeight = rect.height();
                    if (!z9 ? (linearGradient = this.f1485L) == null || this.f1489X != iWidth || this.f1490Y != iHeight : (linearGradient = this.f1484H) == null || this.f1486M != iWidth || this.f1487Q != iHeight) {
                        C11607b c11607b5 = this.f1491Z;
                        float[] fArr = z9 ? c11607b5.f44969o : c11607b5.f44972r;
                        C11607b c11607b6 = this.f1491Z;
                        double radians = Math.toRadians(z9 ? c11607b6.f44970p : c11607b6.f44973s);
                        float fCos = (float) Math.cos(radians);
                        float f15 = (float) (-Math.sin(radians));
                        float fExactCenterX = rect.exactCenterX();
                        float fExactCenterY = rect.exactCenterY();
                        f11 = 2.0f;
                        float fAbs = ((Math.abs(f15) * iHeight) + (Math.abs(fCos) * iWidth)) / 2.0f;
                        float f16 = fCos * fAbs;
                        float f17 = f15 * fAbs;
                        linearGradient = new LinearGradient(fExactCenterX - f16, fExactCenterY - f17, fExactCenterX + f16, fExactCenterY + f17, iArr2, fArr, Shader.TileMode.CLAMP);
                        if (z9) {
                            this.f1484H = linearGradient;
                            this.f1486M = iWidth;
                            this.f1487Q = iHeight;
                        } else {
                            this.f1485L = linearGradient;
                            this.f1489X = iWidth;
                            this.f1490Y = iHeight;
                        }
                    }
                    paint2.setShader(linearGradient);
                    paint2.setColor(-16777216);
                    paint2.setAlpha(this.f1501k2);
                }
                f11 = 2.0f;
                paint2.setShader(linearGradient);
                paint2.setColor(-16777216);
                paint2.setAlpha(this.f1501k2);
            } else {
                f11 = 2.0f;
                paint2.setShader(null);
                paint2.setColor((((Color.alpha(i11) * this.f1501k2) / ScoverState.TYPE_NFC_SMART_COVER) << 24) | (16777215 & i11));
            }
            float[] fArrM834j = m834j();
            if (fArrM834j == null || fArrM834j.length < 8) {
                fMax2 = Math.max(0.0f, m835k() + fMax);
                fMax3 = fMax2;
                fMax4 = fMax3;
                fMax5 = fMax4;
            } else {
                fMax2 = Math.max(0.0f, fArrM834j[0] + fMax);
                fMax4 = Math.max(0.0f, fArrM834j[2] + fMax);
                fMax5 = Math.max(0.0f, fArrM834j[4] + fMax);
                fMax3 = Math.max(0.0f, fArrM834j[6] + fMax);
            }
            if (this.f1505s == null) {
                this.f1505s = new Path();
            }
            if (this.f1491Z.f44974t && this.f1500j2) {
                Path path2 = this.f1505s;
                path2.rewind();
                float f18 = rectF.left;
                float f19 = rectF.top;
                float fWidth = rectF.width();
                float fHeight = rectF.height();
                float f21 = fWidth / f11;
                float f22 = fHeight / f11;
                float fMin = Math.min(f21, f22);
                float fMin2 = Math.min(Math.max(fMax4, 0.0f), fMin);
                float fMin3 = Math.min(Math.max(fMax5, 0.0f), fMin);
                float fMin4 = Math.min(Math.max(fMax3, 0.0f), fMin);
                float fMin5 = Math.min(Math.max(fMax2, 0.0f), fMin);
                path2.moveTo(f18 + f21, f19);
                if (fMin2 > 0.0f) {
                    float fM829r = m829r(fMin2, fMin);
                    float fM828q = m828q(fMin2, fMin);
                    float f23 = fMin2 / 100.0f;
                    float f24 = fM829r * f23 * 128.19f;
                    path2.lineTo(Math.max(f21, fWidth - f24) + f18, f19);
                    float f25 = f18 + fWidth;
                    float f26 = f23 * 83.62f * fM828q;
                    float f27 = f23 * 67.45f;
                    float f28 = f23 * 4.64f;
                    float f29 = f23 * 51.16f;
                    float f31 = f23 * 13.36f;
                    path2.cubicTo(f25 - f26, f19, f25 - f27, f19 + f28, f25 - f29, f19 + f31);
                    f12 = f19;
                    float f32 = f23 * 34.86f;
                    float f33 = f23 * 22.07f;
                    path2.cubicTo(f25 - f32, f12 + f33, f25 - f33, f12 + f32, f25 - f31, f12 + f29);
                    path2.cubicTo(f25 - f28, f12 + f27, f25, f12 + f26, f25, Math.min(f22, f24) + f12);
                    path = path2;
                } else {
                    path = path2;
                    f12 = f19;
                    path.lineTo(f18 + fWidth, f12);
                }
                if (fMin3 > 0.0f) {
                    float fM829r2 = m829r(fMin3, fMin);
                    float fM828q2 = m828q(fMin3, fMin);
                    float f34 = f18 + fWidth;
                    float f35 = fMin3 / 100.0f;
                    float f36 = fM829r2 * f35 * 128.19f;
                    path.lineTo(f34, Math.max(f22, fHeight - f36) + f12);
                    float f37 = f12 + fHeight;
                    float f38 = fM828q2 * f35 * 83.62f;
                    float f39 = f35 * 4.64f;
                    float f41 = f35 * 67.45f;
                    float f42 = f35 * 13.36f;
                    float f43 = f35 * 51.16f;
                    Path path3 = path;
                    path3.cubicTo(f34, f37 - f38, f34 - f39, f37 - f41, f34 - f42, f37 - f43);
                    float f44 = f35 * 22.07f;
                    float f45 = f35 * 34.86f;
                    path3.cubicTo(f34 - f44, f37 - f45, f34 - f45, f37 - f44, f34 - f43, f37 - f42);
                    path3.cubicTo(f34 - f41, f37 - f39, f34 - f38, f37, Math.max(f21, fWidth - f36) + f18, f37);
                    path = path3;
                } else {
                    path.lineTo(fWidth + f18, f12 + fHeight);
                }
                if (fMin4 > 0.0f) {
                    float fM829r3 = m829r(fMin4, fMin);
                    float fM828q3 = m828q(fMin4, fMin);
                    float f46 = fMin4 / 100.0f;
                    float f47 = f46 * 128.19f * fM829r3;
                    float f48 = f12 + fHeight;
                    path.lineTo(Math.min(f21, f47) + f18, f48);
                    float f49 = f46 * 83.62f * fM828q3;
                    float f51 = f46 * 67.45f;
                    float f52 = f46 * 4.64f;
                    float f53 = f46 * 51.16f;
                    float f54 = f46 * 13.36f;
                    Path path4 = path;
                    path4.cubicTo(f18 + f49, f48, f18 + f51, f48 - f52, f18 + f53, f48 - f54);
                    float f55 = f46 * 34.86f;
                    float f56 = f46 * 22.07f;
                    path4.cubicTo(f18 + f55, f48 - f56, f18 + f56, f48 - f55, f18 + f54, f48 - f53);
                    path4.cubicTo(f18 + f52, f48 - f51, f18, f48 - f49, f18, Math.max(f22, fHeight - f47) + f12);
                    path = path4;
                    f13 = f18;
                } else {
                    f13 = f18;
                    path.lineTo(f13, f12 + fHeight);
                }
                if (fMin5 > 0.0f) {
                    float fM829r4 = m829r(fMin5, fMin);
                    float fM828q4 = m828q(fMin5, fMin);
                    float f57 = fMin5 / 100.0f;
                    float f58 = fM829r4 * 128.19f * f57;
                    path.lineTo(f13, Math.min(f22, f58) + f12);
                    float f59 = 83.62f * f57 * fM828q4;
                    float f60 = 4.64f * f57;
                    float f61 = 67.45f * f57;
                    float f62 = 13.36f * f57;
                    float f63 = 51.16f * f57;
                    Path path5 = path;
                    path5.cubicTo(f13, f12 + f59, f13 + f60, f12 + f61, f13 + f62, f12 + f63);
                    float f64 = 22.07f * f57;
                    float f65 = f57 * 34.86f;
                    path5.cubicTo(f13 + f64, f12 + f65, f13 + f65, f12 + f64, f13 + f63, f12 + f62);
                    path5.cubicTo(f13 + f61, f12 + f60, f13 + f59, f12, Math.min(f21, f58) + f13, f12);
                    path = path5;
                } else {
                    path.lineTo(f13, f12);
                }
                path.close();
            } else {
                this.f1505s.rewind();
                this.f1505s.addRoundRect(rectF, new float[]{fMax2, fMax2, fMax4, fMax4, fMax5, fMax5, fMax3, fMax3}, Path.Direction.CW);
            }
            canvas.drawPath(this.f1505s, paint2);
            paint2.setShader(null);
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z9;
        super.draw(canvas);
        int[] iArr = this.f1491Z.f44975u;
        int length = iArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                z9 = this.f1498h2;
                break;
            }
            if (iArr[i11] == 16842908) {
                if (!m823g() || !this.f1498h2) {
                    z9 = false;
                    break;
                } else {
                    z9 = true;
                    break;
                }
            }
            i11++;
        }
        if (z9) {
            boolean z11 = this.f1499i2;
            GradientDrawable gradientDrawable = this.f1492a;
            GradientDrawable gradientDrawable2 = this.f1493b;
            if (z11) {
                this.f1499i2 = false;
                float fM833f = (m833f() / 2.0f) + Math.round(Math.max(0.0f, this.f1491Z.f44961g));
                float fRound = (Math.round(Math.max(0.0f, this.f1491Z.f44960f)) / 2.0f) + Math.round(Math.max(0.0f, this.f1491Z.f44962h));
                float[] fArrM834j = m834j();
                if (fArrM834j == null || fArrM834j.length < 8) {
                    float fM835k = m835k();
                    gradientDrawable.setCornerRadius(fM833f + fM835k);
                    gradientDrawable2.setCornerRadius(Math.max(0.0f, fM835k - fRound));
                } else {
                    float[] fArr = new float[8];
                    float[] fArr2 = new float[8];
                    for (int i12 = 0; i12 < 8; i12++) {
                        fArr[i12] = fArrM834j[i12] + fM833f;
                        fArr2[i12] = Math.max(0.0f, fArrM834j[i12] - fRound);
                    }
                    gradientDrawable.setCornerRadii(fArr);
                    gradientDrawable2.setCornerRadii(fArr2);
                }
            }
            Rect rect = this.f1494c;
            copyBounds(rect);
            if (rect.isEmpty()) {
                return;
            }
            if (m844x(true)) {
                m831b(canvas, true);
            } else if (m833f() > 0 && Color.alpha(this.f1491Z.f44957c) != 0) {
                gradientDrawable.setBounds(rect);
                gradientDrawable.draw(canvas);
            }
            if (m844x(false)) {
                m831b(canvas, false);
                return;
            }
            if (Math.round(Math.max(0.0f, this.f1491Z.f44960f)) <= 0 || Color.alpha(this.f1491Z.f44958d) == 0) {
                return;
            }
            int iRound = Math.round(Math.max(0.0f, this.f1491Z.f44962h)) + m832e();
            Rect rect2 = this.f1495d;
            rect2.set(rect);
            rect2.inset(iRound, iRound);
            if (rect2.width() <= 0 || rect2.height() <= 0) {
                return;
            }
            gradientDrawable2.setBounds(rect2);
            gradientDrawable2.draw(canvas);
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m832e() {
        return Math.round(Math.max(0.0f, this.f1491Z.f44961g)) + m833f();
    }

    /* JADX INFO: renamed from: f */
    public final int m833f() {
        return Math.round(Math.max(0.0f, this.f1491Z.f44959e));
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        C11607b c11607b = this.f1491Z;
        if (c11607b.f44955a == null) {
            return null;
        }
        c11607b.f44956b = getChangingConfigurations();
        return this.f1491Z;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int intrinsicHeight = super.getIntrinsicHeight();
        return intrinsicHeight >= 0 ? (m832e() * 2) + intrinsicHeight : intrinsicHeight;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int intrinsicWidth = super.getIntrinsicWidth();
        return intrinsicWidth >= 0 ? (m832e() * 2) + intrinsicWidth : intrinsicWidth;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (m832e() > 0) {
            return -3;
        }
        return super.getOpacity();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        int iM832e = m832e();
        Rect bounds = getBounds();
        if (iM832e == 0 || bounds.isEmpty()) {
            super.getOutline(outline);
        } else {
            outline.setRoundRect(bounds, m835k() + iM832e);
            outline.setAlpha(this.f1501k2 / 255.0f);
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean hasFocusStateSpecified() {
        boolean z9;
        int[] iArr = this.f1491Z.f44975u;
        int length = iArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                z9 = false;
                break;
            }
            if (iArr[i11] == 16842908) {
                z9 = true;
                break;
            }
            i11++;
        }
        try {
            return super.hasFocusStateSpecified() || z9;
        } catch (NoSuchMethodError unused) {
            return z9;
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        int[] iArr = AbstractC5624a.f25687g;
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, iArr, 0, 0) : resources.obtainAttributes(attributeSet, iArr);
        try {
            m842v(typedArrayObtainStyledAttributes, theme);
            typedArrayObtainStyledAttributes.recycle();
            int depth = xmlPullParser.getDepth();
            Drawable drawableCreateFromXmlInner = null;
            while (true) {
                int next = xmlPullParser.next();
                if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= depth)) {
                    break;
                } else if (next == 2) {
                    drawableCreateFromXmlInner = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                }
            }
            if (drawableCreateFromXmlInner != null) {
                setDrawable(drawableCreateFromXmlInner);
            }
            m839s();
            m840t();
            this.f1498h2 = StateSet.stateSetMatches(this.f1491Z.f44975u, getState());
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (super.isStateful() || this.f1491Z.f44975u.length != 0) {
            return true;
        }
        ColorStateList colorStateList = this.f1503m2;
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: j */
    public final float[] m834j() {
        C11607b c11607b = this.f1491Z;
        if (c11607b.f44964j < 0.0f && c11607b.f44965k < 0.0f && c11607b.f44966l < 0.0f && c11607b.f44967m < 0.0f) {
            if (c11607b.f44963i >= 0.0f) {
                return null;
            }
            Drawable drawable = getDrawable();
            if (!(drawable instanceof GradientDrawable)) {
                return null;
            }
            try {
                return ((GradientDrawable) drawable).getCornerRadii();
            } catch (Exception unused) {
                return null;
            }
        }
        float fM835k = m835k();
        C11607b c11607b2 = this.f1491Z;
        float f11 = c11607b2.f44964j;
        if (f11 < 0.0f) {
            f11 = fM835k;
        }
        float f12 = c11607b2.f44965k;
        if (f12 < 0.0f) {
            f12 = fM835k;
        }
        float f13 = c11607b2.f44967m;
        if (f13 < 0.0f) {
            f13 = fM835k;
        }
        float f14 = c11607b2.f44966l;
        if (f14 >= 0.0f) {
            fM835k = f14;
        }
        return new float[]{f11, f11, f12, f12, f13, f13, fM835k, fM835k};
    }

    /* JADX INFO: renamed from: k */
    public final float m835k() {
        float f11 = this.f1491Z.f44963i;
        return f11 >= 0.0f ? f11 : Math.max(0.0f, m820a(getDrawable(), 0));
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.f1488V1 && super.mutate() == this) {
            this.f1491Z = new C11607b(this.f1491Z);
            Drawable drawable = getDrawable();
            if (drawable != null) {
                this.f1491Z.f44955a = drawable.getConstantState();
            }
            this.f1488V1 = true;
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final void m836n(float f11) {
        C11607b c11607b = this.f1491Z;
        if (c11607b.f44960f != f11) {
            c11607b.f44960f = f11;
            m840t();
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m837o(float f11, float f12, float f13, float f14) {
        C11607b c11607b = this.f1491Z;
        if (c11607b.f44964j == f11 && c11607b.f44965k == f12 && c11607b.f44966l == f13 && c11607b.f44967m == f14) {
            return;
        }
        c11607b.f44964j = f11;
        c11607b.f44965k = f12;
        c11607b.f44966l = f13;
        c11607b.f44967m = f14;
        this.f1499i2 = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        m841u(rect);
        this.f1499i2 = true;
        this.f1484H = null;
        this.f1485L = null;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean zStateSetMatches = StateSet.stateSetMatches(this.f1491Z.f44975u, iArr);
        boolean z9 = zStateSetMatches != this.f1498h2;
        this.f1498h2 = zStateSetMatches;
        ColorStateList colorStateList = this.f1503m2;
        if (colorStateList != null && colorStateList.isStateful()) {
            m843w();
            z9 = true;
        }
        return super.onStateChange(iArr) || z9;
    }

    /* JADX INFO: renamed from: p */
    public final void m838p(float f11) {
        C11607b c11607b = this.f1491Z;
        if (c11607b.f44963i != f11) {
            c11607b.f44963i = f11;
            this.f1499i2 = true;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m839s() {
        Method methodM21105d = AbstractC11804m6.m21105d(GradientDrawable.class, "setSmoothCorner", Boolean.TYPE);
        this.f1500j2 = methodM21105d != null;
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(this.f1492a, methodM21105d, Boolean.valueOf(this.f1491Z.f44974t));
            AbstractC11804m6.m21109h(this.f1493b, methodM21105d, Boolean.valueOf(this.f1491Z.f44974t));
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        super.setAlpha(i11);
        this.f1501k2 = i11;
        this.f1492a.setAlpha(i11);
        this.f1493b.setAlpha(i11);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f1502l2 = colorFilter;
        this.f1492a.setColorFilter(colorFilter);
        this.f1493b.setColorFilter(colorFilter);
        m843w();
    }

    @Override // android.graphics.drawable.DrawableWrapper
    public final void setDrawable(Drawable drawable) {
        if (drawable == null) {
            drawable = new ColorDrawable(0);
        }
        super.setDrawable(drawable);
        if (this.f1491Z != null) {
            Drawable drawable2 = getDrawable();
            this.f1491Z.f44955a = drawable2 != null ? drawable2.getConstantState() : null;
            this.f1499i2 = true;
            Rect bounds = getBounds();
            if (!bounds.isEmpty()) {
                m841u(bounds);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
        this.f1503m2 = colorStateList;
        this.f1492a.setTintList(colorStateList);
        this.f1493b.setTintList(colorStateList);
        m843w();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        super.setTintMode(mode);
        this.f1504n2 = mode;
        this.f1492a.setTintMode(mode);
        this.f1493b.setTintMode(mode);
        m843w();
    }

    /* JADX INFO: renamed from: t */
    public final void m840t() {
        this.f1492a.setStroke(m833f(), this.f1491Z.f44957c);
        this.f1493b.setStroke(Math.round(Math.max(0.0f, this.f1491Z.f44960f)), this.f1491Z.f44958d);
        this.f1499i2 = true;
    }

    /* JADX INFO: renamed from: u */
    public final void m841u(Rect rect) {
        int i11;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        int iM832e = m832e();
        if (iM832e == 0 || rect.width() <= (i11 = iM832e * 2) || rect.height() <= i11) {
            drawable.setBounds(rect);
        } else {
            drawable.setBounds(rect.left + iM832e, rect.top + iM832e, rect.right - iM832e, rect.bottom - iM832e);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m842v(TypedArray typedArray, Resources.Theme theme) {
        Drawable drawable;
        if (typedArray.hasValue(0) && (drawable = typedArray.getDrawable(0)) != null) {
            setDrawable(drawable);
        }
        if (typedArray.hasValue(7)) {
            this.f1491Z.f44957c = typedArray.getColor(7, 0);
        }
        if (typedArray.hasValue(12)) {
            this.f1491Z.f44959e = typedArray.getDimension(12, 0.0f);
        }
        if (typedArray.hasValue(11)) {
            this.f1491Z.f44961g = typedArray.getDimension(11, 0.0f);
        }
        if (typedArray.hasValue(1)) {
            this.f1491Z.f44958d = typedArray.getColor(1, 0);
        }
        if (typedArray.hasValue(6)) {
            this.f1491Z.f44960f = typedArray.getDimension(6, 0.0f);
        }
        if (typedArray.hasValue(5)) {
            this.f1491Z.f44962h = typedArray.getDimension(5, 0.0f);
        }
        if (typedArray.hasValue(15)) {
            this.f1491Z.f44963i = typedArray.getDimension(15, -1.0f);
        }
        if (typedArray.hasValue(18)) {
            this.f1491Z.f44964j = typedArray.getDimension(18, -1.0f);
        }
        if (typedArray.hasValue(19)) {
            this.f1491Z.f44965k = typedArray.getDimension(19, -1.0f);
        }
        if (typedArray.hasValue(16)) {
            this.f1491Z.f44966l = typedArray.getDimension(16, -1.0f);
        }
        if (typedArray.hasValue(17)) {
            this.f1491Z.f44967m = typedArray.getDimension(17, -1.0f);
        }
        if (typedArray.hasValue(13)) {
            this.f1491Z.f44974t = typedArray.getBoolean(13, true);
        }
        if (typedArray.hasValue(14)) {
            int i11 = typedArray.getInt(14, 0);
            this.f1491Z.f44975u = i11 == 1 ? (int[]) f1483o2.clone() : StateSet.WILD_CARD;
        }
        if (typedArray.hasValue(9)) {
            this.f1491Z.f44968n = m824h(typedArray, 9, theme);
            this.f1491Z.f44969o = m825i(typedArray, 10, theme);
            C11607b c11607b = this.f1491Z;
            m830y(c11607b.f44968n, c11607b.f44969o);
            this.f1491Z.f44970p = typedArray.getInt(8, 270);
        } else if (typedArray.hasValue(10)) {
            throw new IllegalArgumentException("seslOuterStrokeGradientStops requires seslOuterStrokeGradientColors");
        }
        if (!typedArray.hasValue(3)) {
            if (typedArray.hasValue(4)) {
                throw new IllegalArgumentException("seslInnerStrokeGradientStops requires seslInnerStrokeGradientColors");
            }
            return;
        }
        this.f1491Z.f44971q = m824h(typedArray, 3, theme);
        this.f1491Z.f44972r = m825i(typedArray, 4, theme);
        C11607b c11607b2 = this.f1491Z;
        m830y(c11607b2.f44971q, c11607b2.f44972r);
        this.f1491Z.f44973s = typedArray.getInt(2, 270);
    }

    /* JADX INFO: renamed from: w */
    public final void m843w() {
        Paint paint = this.f1496e;
        if (paint == null) {
            return;
        }
        ColorFilter colorFilter = this.f1502l2;
        if (colorFilter != null) {
            paint.setColorFilter(colorFilter);
            return;
        }
        ColorStateList colorStateList = this.f1503m2;
        if (colorStateList == null) {
            paint.setColorFilter(null);
            return;
        }
        int colorForState = colorStateList.getColorForState(getState(), this.f1503m2.getDefaultColor());
        Paint paint2 = this.f1496e;
        PorterDuff.Mode mode = this.f1504n2;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        paint2.setColorFilter(new PorterDuffColorFilter(colorForState, mode));
    }

    /* JADX INFO: renamed from: x */
    public final boolean m844x(boolean z9) {
        if (z9) {
            C11607b c11607b = this.f1491Z;
            if (c11607b.f44968n == null) {
                float f11 = c11607b.f44959e;
                return f11 > 0.0f && Math.abs(f11 - ((float) Math.round(f11))) > 0.001f;
            }
        } else {
            C11607b c11607b2 = this.f1491Z;
            if (c11607b2.f44971q == null) {
                float f12 = c11607b2.f44960f;
                return f12 > 0.0f && Math.abs(f12 - ((float) Math.round(f12))) > 0.001f;
            }
        }
        return true;
    }

    public SeslStrokeDrawable() {
        super(null);
        this.f1492a = new GradientDrawable();
        this.f1493b = new GradientDrawable();
        this.f1494c = new Rect();
        this.f1495d = new Rect();
        this.f1497f = new RectF();
        this.f1498h2 = true;
        this.f1499i2 = true;
        this.f1501k2 = ScoverState.TYPE_NFC_SMART_COVER;
        this.f1504n2 = PorterDuff.Mode.SRC_IN;
        this.f1491Z = new C11607b(null);
        setDrawable(null);
        m839s();
        m840t();
        this.f1498h2 = StateSet.stateSetMatches(this.f1491Z.f44975u, getState());
    }

    public SeslStrokeDrawable(Context context, Drawable drawable) {
        super(null);
        this.f1492a = new GradientDrawable();
        this.f1493b = new GradientDrawable();
        this.f1494c = new Rect();
        this.f1495d = new Rect();
        this.f1497f = new RectF();
        this.f1498h2 = true;
        this.f1499i2 = true;
        this.f1501k2 = ScoverState.TYPE_NFC_SMART_COVER;
        this.f1504n2 = PorterDuff.Mode.SRC_IN;
        this.f1491Z = new C11607b(null);
        setDrawable(drawable);
        m839s();
        m840t();
        this.f1498h2 = StateSet.stateSetMatches(this.f1491Z.f44975u, getState());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeslStrokeDrawable(C11607b c11607b, Resources resources) {
        Drawable drawableNewDrawable;
        super(null);
        Drawable drawable = null;
        this.f1492a = new GradientDrawable();
        this.f1493b = new GradientDrawable();
        this.f1494c = new Rect();
        this.f1495d = new Rect();
        this.f1497f = new RectF();
        this.f1498h2 = true;
        this.f1499i2 = true;
        this.f1501k2 = ScoverState.TYPE_NFC_SMART_COVER;
        this.f1504n2 = PorterDuff.Mode.SRC_IN;
        C11607b c11607b2 = new C11607b(c11607b);
        this.f1491Z = c11607b2;
        Drawable.ConstantState constantState = c11607b2.f44955a;
        if (constantState != null) {
            if (resources != null) {
                drawableNewDrawable = constantState.newDrawable(resources);
            } else {
                drawableNewDrawable = constantState.newDrawable();
            }
            drawable = drawableNewDrawable;
        }
        setDrawable(drawable);
        m839s();
        m840t();
        this.f1498h2 = StateSet.stateSetMatches(this.f1491Z.f44975u, getState());
    }
}
