package p491v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p036bq.C1194e;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;
import p276l3.AbstractC6559k;
import p306m8.C7238b;
import p367p5.C8164u0;

/* JADX INFO: renamed from: v.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10587s0 {

    /* JADX INFO: renamed from: a */
    public final TextView f42311a;

    /* JADX INFO: renamed from: b */
    public C1194e f42312b;

    /* JADX INFO: renamed from: c */
    public C1194e f42313c;

    /* JADX INFO: renamed from: d */
    public C1194e f42314d;

    /* JADX INFO: renamed from: e */
    public C1194e f42315e;

    /* JADX INFO: renamed from: f */
    public C1194e f42316f;

    /* JADX INFO: renamed from: g */
    public C1194e f42317g;

    /* JADX INFO: renamed from: h */
    public C1194e f42318h;

    /* JADX INFO: renamed from: i */
    public final C10617y0 f42319i;

    /* JADX INFO: renamed from: l */
    public Typeface f42322l;

    /* JADX INFO: renamed from: n */
    public boolean f42324n;

    /* JADX INFO: renamed from: j */
    public int f42320j = 0;

    /* JADX INFO: renamed from: k */
    public int f42321k = -1;

    /* JADX INFO: renamed from: m */
    public String f42323m = null;

    public C10587s0(TextView textView) {
        this.f42311a = textView;
        this.f42319i = new C10617y0(textView);
    }

    /* JADX INFO: renamed from: d */
    public static C1194e m19880d(Context context, C10596u c10596u, int i11) {
        synchronized (c10596u) {
            synchronized (c10596u.f42337a) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m19881a(Drawable drawable, C1194e c1194e) {
        if (drawable == null || c1194e == null) {
            return;
        }
        C10596u.m19904d(drawable, c1194e, this.f42311a.getDrawableState());
    }

    /* JADX INFO: renamed from: b */
    public final void m19882b() {
        C1194e c1194e = this.f42312b;
        TextView textView = this.f42311a;
        if (c1194e != null || this.f42313c != null || this.f42314d != null || this.f42315e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            m19881a(compoundDrawables[0], this.f42312b);
            m19881a(compoundDrawables[1], this.f42313c);
            m19881a(compoundDrawables[2], this.f42314d);
            m19881a(compoundDrawables[3], this.f42315e);
        }
        if (this.f42316f == null && this.f42317g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        m19881a(compoundDrawablesRelative[0], this.f42316f);
        m19881a(compoundDrawablesRelative[2], this.f42317g);
    }

    /* JADX INFO: renamed from: c */
    public final void m19883c(boolean z9) {
        Typeface typeface = this.f42322l;
        TextView textView = this.f42311a;
        if (typeface != null) {
            if (this.f42321k == -1) {
                textView.setTypeface(typeface, this.f42320j);
            } else {
                textView.setTypeface(typeface);
            }
        } else if (z9) {
            textView.setTypeface(null);
        }
        String str = this.f42323m;
        if (str != null) {
            AbstractC10577q0.m19870c(textView, str);
        }
    }

    /* JADX INFO: renamed from: e */
    public final ColorStateList m19884e() {
        C1194e c1194e = this.f42318h;
        if (c1194e != null) {
            return (ColorStateList) c1194e.f5080c;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final PorterDuff.Mode m19885f() {
        C1194e c1194e = this.f42318h;
        if (c1194e != null) {
            return (PorterDuff.Mode) c1194e.f5081d;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final void m19886g(AttributeSet attributeSet, int i11) {
        boolean z9;
        boolean z11;
        String string;
        int i12;
        int i13;
        int i14;
        int i15;
        float dimensionPixelSize;
        ColorStateList colorStateList;
        int resourceId;
        int i16;
        int resourceId2;
        TextView textView = this.f42311a;
        Context context = textView.getContext();
        C10596u c10596uM19902a = C10596u.m19902a();
        int[] iArr = AbstractC5200a.f24264h;
        C7238b c7238bM15540C = C7238b.m15540C(context, attributeSet, iArr, i11);
        Context context2 = textView.getContext();
        TypedArray typedArray = (TypedArray) c7238bM15540C.f30698c;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3892l0.m11302b(textView, context2, iArr, attributeSet, typedArray, i11, 0);
        TypedArray typedArray2 = (TypedArray) c7238bM15540C.f30698c;
        int resourceId3 = typedArray2.getResourceId(0, -1);
        if (typedArray2.hasValue(3)) {
            m19880d(context, c10596uM19902a, typedArray2.getResourceId(3, 0));
            this.f42312b = null;
        }
        if (typedArray2.hasValue(1)) {
            m19880d(context, c10596uM19902a, typedArray2.getResourceId(1, 0));
            this.f42313c = null;
        }
        if (typedArray2.hasValue(4)) {
            m19880d(context, c10596uM19902a, typedArray2.getResourceId(4, 0));
            this.f42314d = null;
        }
        if (typedArray2.hasValue(2)) {
            m19880d(context, c10596uM19902a, typedArray2.getResourceId(2, 0));
            this.f42315e = null;
        }
        if (typedArray2.hasValue(5)) {
            m19880d(context, c10596uM19902a, typedArray2.getResourceId(5, 0));
            this.f42316f = null;
        }
        if (typedArray2.hasValue(6)) {
            m19880d(context, c10596uM19902a, typedArray2.getResourceId(6, 0));
            this.f42317g = null;
        }
        c7238bM15540C.m15545F();
        boolean z12 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = AbstractC5200a.f24252A;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            C7238b c7238b = new C7238b(context, typedArrayObtainStyledAttributes);
            if (z12 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z9 = false;
                z11 = false;
            } else {
                z9 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z11 = true;
            }
            m19890k(context, c7238b);
            string = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            c7238b.m15545F();
        } else {
            z9 = false;
            z11 = false;
            string = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i11, 0);
        C7238b c7238b2 = new C7238b(context, typedArrayObtainStyledAttributes2);
        if (!z12 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z9 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z11 = true;
        }
        boolean z13 = z9;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m19890k(context, c7238b2);
        c7238b2.m15545F();
        if (!z12 && z11) {
            textView.setAllCaps(z13);
        }
        m19883c(false);
        if (string != null) {
            AbstractC10572p0.m19857b(textView, AbstractC10572p0.m19856a(string));
        }
        C10617y0 c10617y0 = this.f42319i;
        Context context3 = c10617y0.f42380h;
        int[] iArr3 = AbstractC5200a.f24265i;
        TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, iArr3, i11, 0);
        TextView textView2 = c10617y0.f42379g;
        AbstractC3892l0.m11302b(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i11, 0);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            c10617y0.f42373a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (!typedArrayObtainStyledAttributes3.hasValue(3) || (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) <= 0) {
            i12 = 0;
        } else {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            i12 = 0;
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i17 = 0; i17 < length; i17++) {
                    iArr4[i17] = typedArrayObtainTypedArray.getDimensionPixelSize(i17, -1);
                }
                int[] iArrM19913a = C10617y0.m19913a(iArr4);
                c10617y0.f42377e = iArrM19913a;
                int length2 = iArrM19913a.length;
                boolean z14 = length2 > 0;
                c10617y0.f42378f = z14;
                if (z14) {
                    c10617y0.f42373a = 1;
                    c10617y0.f42375c = iArrM19913a[0];
                    c10617y0.f42376d = iArrM19913a[length2 - 1];
                    c10617y0.f42374b = -1.0f;
                }
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!c10617y0.m19914b()) {
            c10617y0.f42373a = i12;
        } else if (c10617y0.f42373a == 1) {
            if (!c10617y0.f42378f) {
                DisplayMetrics displayMetrics = context3.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i16 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i16 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i16, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                if (dimension2 <= 0.0f) {
                    throw new IllegalArgumentException("Minimum auto-size text size (" + dimension2 + "px) is less or equal to (0px)");
                }
                if (dimension3 <= dimension2) {
                    throw new IllegalArgumentException("Maximum auto-size text size (" + dimension3 + "px) is less or equal to minimum auto-size text size (" + dimension2 + "px)");
                }
                if (dimension <= 0.0f) {
                    throw new IllegalArgumentException("The auto-size step granularity (" + dimension + "px) is less or equal to (0px)");
                }
                c10617y0.f42373a = 1;
                c10617y0.f42375c = dimension2;
                c10617y0.f42376d = dimension3;
                c10617y0.f42374b = dimension;
                c10617y0.f42378f = i12;
            }
            if (c10617y0.m19914b() && c10617y0.f42373a == 1 && (!c10617y0.f42378f || c10617y0.f42377e.length == 0)) {
                int iFloor = ((int) Math.floor((c10617y0.f42376d - c10617y0.f42375c) / c10617y0.f42374b)) + 1;
                int[] iArr5 = new int[iFloor];
                for (int i18 = 0; i18 < iFloor; i18++) {
                    iArr5[i18] = Math.round((i18 * c10617y0.f42374b) + c10617y0.f42375c);
                }
                c10617y0.f42377e = C10617y0.m19913a(iArr5);
            }
        }
        if (c10617y0.f42373a != 0) {
            int[] iArr6 = c10617y0.f42377e;
            if (iArr6.length > 0) {
                C8164u0 c8164u0 = AbstractC10577q0.f42268a;
                if (textView.getAutoSizeStepGranularity() != -1.0f) {
                    AbstractC10577q0.m19868a(textView, Math.round(c10617y0.f42375c), Math.round(c10617y0.f42376d), Math.round(c10617y0.f42374b), 0);
                } else {
                    AbstractC10577q0.m19869b(textView, iArr6, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableM19905b = resourceId4 != -1 ? c10596uM19902a.m19905b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableM19905b2 = resourceId5 != -1 ? c10596uM19902a.m19905b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableM19905b3 = resourceId6 != -1 ? c10596uM19902a.m19905b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableM19905b4 = resourceId7 != -1 ? c10596uM19902a.m19905b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableM19905b5 = resourceId8 != -1 ? c10596uM19902a.m19905b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableM19905b6 = resourceId9 != -1 ? c10596uM19902a.m19905b(context, resourceId9) : null;
        if (drawableM19905b5 != null || drawableM19905b6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableM19905b5 == null) {
                drawableM19905b5 = compoundDrawablesRelative[0];
            }
            if (drawableM19905b2 == null) {
                drawableM19905b2 = compoundDrawablesRelative[1];
            }
            if (drawableM19905b6 == null) {
                drawableM19905b6 = compoundDrawablesRelative[2];
            }
            if (drawableM19905b4 == null) {
                drawableM19905b4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableM19905b5, drawableM19905b2, drawableM19905b6, drawableM19905b4);
        } else if (drawableM19905b != null || drawableM19905b2 != null || drawableM19905b3 != null || drawableM19905b4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableM19905b == null) {
                    drawableM19905b = compoundDrawables[0];
                }
                if (drawableM19905b2 == null) {
                    drawableM19905b2 = compoundDrawables[1];
                }
                if (drawableM19905b3 == null) {
                    drawableM19905b3 = compoundDrawables[2];
                }
                if (drawableM19905b4 == null) {
                    drawableM19905b4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableM19905b, drawableM19905b2, drawableM19905b3, drawableM19905b4);
            } else {
                if (drawableM19905b2 == null) {
                    drawableM19905b2 = compoundDrawablesRelative2[1];
                }
                if (drawableM19905b4 == null) {
                    drawableM19905b4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableM19905b2, compoundDrawablesRelative2[2], drawableM19905b4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = AbstractC6559k.m14612a(context.getResources(), resourceId, context.getTheme())) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            i13 = -1;
            textView.setCompoundDrawableTintMode(AbstractC10518e1.m19806b(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        } else {
            i13 = -1;
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, i13);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, i13);
        if (typedArrayObtainStyledAttributes4.hasValue(19)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                i14 = -1;
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
                i15 = -1;
            } else {
                int i19 = typedValuePeekValue.data;
                int i21 = i19 & 15;
                dimensionPixelSize = TypedValue.complexToFloat(i19);
                i15 = i21;
                i14 = -1;
            }
        } else {
            i14 = -1;
            i15 = -1;
            dimensionPixelSize = -1.0f;
        }
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != i14) {
            if (dimensionPixelSize2 < 0) {
                throw new IllegalArgumentException();
            }
            textView.setFirstBaselineToTopHeight(dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i14) {
            if (dimensionPixelSize3 < 0) {
                throw new IllegalArgumentException();
            }
            Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
            int i22 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
            if (dimensionPixelSize3 > Math.abs(i22)) {
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize3 - i22);
            }
        }
        if (dimensionPixelSize != -1.0f) {
            if (i15 != -1) {
                textView.setLineHeight(i15, dimensionPixelSize);
                return;
            }
            int i23 = (int) dimensionPixelSize;
            if (i23 < 0) {
                throw new IllegalArgumentException();
            }
            int fontMetricsInt2 = textView.getPaint().getFontMetricsInt(null);
            if (i23 != fontMetricsInt2) {
                textView.setLineSpacing(i23 - fontMetricsInt2, 1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m19887h(Context context, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, AbstractC5200a.f24252A);
        C7238b c7238b = new C7238b(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f42311a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        boolean zM19890k = m19890k(context, c7238b);
        c7238b.m15545F();
        m19883c(zM19890k);
    }

    /* JADX INFO: renamed from: i */
    public final void m19888i(ColorStateList colorStateList) {
        if (this.f42318h == null) {
            this.f42318h = new C1194e();
        }
        C1194e c1194e = this.f42318h;
        c1194e.f5080c = colorStateList;
        c1194e.f5079b = colorStateList != null;
        this.f42312b = c1194e;
        this.f42313c = c1194e;
        this.f42314d = c1194e;
        this.f42315e = c1194e;
        this.f42316f = c1194e;
        this.f42317g = c1194e;
    }

    /* JADX INFO: renamed from: j */
    public final void m19889j(PorterDuff.Mode mode) {
        if (this.f42318h == null) {
            this.f42318h = new C1194e();
        }
        C1194e c1194e = this.f42318h;
        c1194e.f5081d = mode;
        c1194e.f5078a = mode != null;
        this.f42312b = c1194e;
        this.f42313c = c1194e;
        this.f42314d = c1194e;
        this.f42315e = c1194e;
        this.f42316f = c1194e;
        this.f42317g = c1194e;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m19890k(Context context, C7238b c7238b) {
        String string;
        Typeface typeface;
        int i11 = this.f42320j;
        TypedArray typedArray = (TypedArray) c7238b.f30698c;
        this.f42320j = typedArray.getInt(2, i11);
        int i12 = typedArray.getInt(11, -1);
        this.f42321k = i12;
        if (i12 != -1) {
            this.f42320j &= 2;
        }
        if (typedArray.hasValue(13)) {
            this.f42323m = typedArray.getString(13);
        }
        if (typedArray.hasValue(10) || typedArray.hasValue(12)) {
            this.f42322l = null;
            int i13 = typedArray.hasValue(12) ? 12 : 10;
            int i14 = this.f42321k;
            int i15 = this.f42320j;
            if (!context.isRestricted()) {
                try {
                    Typeface typefaceM15568u = c7238b.m15568u(i13, this.f42320j, new C10567o0(this, i14, i15, new WeakReference(this.f42311a)));
                    if (typefaceM15568u != null) {
                        if (this.f42321k != -1) {
                            this.f42322l = AbstractC10582r0.m19879a(Typeface.create(typefaceM15568u, 0), this.f42321k, (this.f42320j & 2) != 0);
                        } else {
                            this.f42322l = typefaceM15568u;
                        }
                    }
                    this.f42324n = this.f42322l == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f42322l == null && (string = typedArray.getString(i13)) != null) {
                if (this.f42321k != -1) {
                    this.f42322l = AbstractC10582r0.m19879a(Typeface.create(string, 0), this.f42321k, (this.f42320j & 2) != 0);
                } else {
                    this.f42322l = Typeface.create(string, this.f42320j);
                }
            }
        } else {
            if (!typedArray.hasValue(1)) {
                int i16 = this.f42321k;
                if (i16 == -1 || (typeface = this.f42322l) == null) {
                    return false;
                }
                this.f42322l = AbstractC10582r0.m19879a(typeface, i16, (this.f42320j & 2) != 0);
                return true;
            }
            this.f42324n = false;
            int i17 = typedArray.getInt(1, 1);
            if (i17 == 1) {
                this.f42322l = Typeface.SANS_SERIF;
                return true;
            }
            if (i17 == 2) {
                this.f42322l = Typeface.SERIF;
                return true;
            }
            if (i17 == 3) {
                this.f42322l = Typeface.MONOSPACE;
                return true;
            }
        }
        return true;
    }
}
