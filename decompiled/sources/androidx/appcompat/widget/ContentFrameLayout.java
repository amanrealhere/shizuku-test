package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import p083d4.C3909s0;
import p115e8.C4206c;
import p228j.LayoutInflaterFactory2C5937f0;
import p464u.MenuC9947k;
import p491v.C10526g;
import p491v.C10551l;
import p491v.C10625z3;
import p491v.InterfaceC10494a1;
import p491v.InterfaceC10500b1;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: H */
    public InterfaceC10494a1 f1017H;

    /* JADX INFO: renamed from: L */
    public float f1018L;

    /* JADX INFO: renamed from: a */
    public TypedValue f1019a;

    /* JADX INFO: renamed from: b */
    public TypedValue f1020b;

    /* JADX INFO: renamed from: c */
    public TypedValue f1021c;

    /* JADX INFO: renamed from: d */
    public TypedValue f1022d;

    /* JADX INFO: renamed from: e */
    public TypedValue f1023e;

    /* JADX INFO: renamed from: f */
    public TypedValue f1024f;

    /* JADX INFO: renamed from: s */
    public final Rect f1025s;

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m666a() {
        Resources resources = getResources();
        this.f1018L = TypedValue.applyDimension(1, resources.getConfiguration().screenWidthDp, resources.getDisplayMetrics());
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1023e == null) {
            this.f1023e = new TypedValue();
        }
        return this.f1023e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1024f == null) {
            this.f1024f = new TypedValue();
        }
        return this.f1024f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1021c == null) {
            this.f1021c = new TypedValue();
        }
        return this.f1021c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f1022d == null) {
            this.f1022d = new TypedValue();
        }
        return this.f1022d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f1019a == null) {
            this.f1019a = new TypedValue();
        }
        return this.f1019a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f1020b == null) {
            this.f1020b = new TypedValue();
        }
        return this.f1020b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC10494a1 interfaceC10494a1 = this.f1017H;
        if (interfaceC10494a1 != null) {
            interfaceC10494a1.getClass();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f1020b == null) {
            this.f1020b = new TypedValue();
        }
        getContext().getTheme().resolveAttribute(R.attr.windowMinWidthMinor, this.f1020b, true);
        if (this.f1019a == null) {
            this.f1019a = new TypedValue();
        }
        getContext().getTheme().resolveAttribute(R.attr.windowMinWidthMajor, this.f1019a, true);
        m666a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C10551l c10551l;
        super.onDetachedFromWindow();
        InterfaceC10494a1 interfaceC10494a1 = this.f1017H;
        if (interfaceC10494a1 != null) {
            LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) ((C4206c) interfaceC10494a1).f21320b;
            InterfaceC10500b1 interfaceC10500b1 = layoutInflaterFactory2C5937f0.f26653h2;
            if (interfaceC10500b1 != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC10500b1;
                actionBarOverlayLayout.m648d();
                ActionMenuView actionMenuView = ((C10625z3) actionBarOverlayLayout.f956e).f42434a.f1197a;
                if (actionMenuView != null && (c10551l = actionMenuView.f987o2) != null) {
                    c10551l.m19826j();
                    C10526g c10526g = c10551l.f42134l2;
                    if (c10526g != null && c10526g.m19246b()) {
                        c10526g.f40808i.dismiss();
                    }
                }
            }
            if (layoutInflaterFactory2C5937f0.f26658m2 != null) {
                layoutInflaterFactory2C5937f0.f26635M.getDecorView().removeCallbacks(layoutInflaterFactory2C5937f0.f26659n2);
                if (layoutInflaterFactory2C5937f0.f26658m2.isShowing()) {
                    try {
                        layoutInflaterFactory2C5937f0.f26658m2.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                layoutInflaterFactory2C5937f0.f26658m2 = null;
            }
            C3909s0 c3909s0 = layoutInflaterFactory2C5937f0.f26660o2;
            if (c3909s0 != null) {
                c3909s0.m11331b();
            }
            MenuC9947k menuC9947k = layoutInflaterFactory2C5937f0.m13609z(0).f26585h;
            if (menuC9947k != null) {
                menuC9947k.m19226c(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        int iMakeMeasureSpec;
        boolean z9;
        int iMakeMeasureSpec2;
        int i13;
        float fraction;
        int i14;
        int i15;
        float fraction2;
        int i16;
        int i17;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z11 = true;
        int i18 = 0;
        boolean z12 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        Rect rect = this.f1025s;
        if (mode != Integer.MIN_VALUE) {
            iMakeMeasureSpec = i11;
            z9 = false;
        } else {
            TypedValue typedValue = z12 ? this.f1022d : this.f1021c;
            if (typedValue == null || (i16 = typedValue.type) == 0) {
                iMakeMeasureSpec = i11;
                z9 = false;
            } else {
                if (i16 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i16 == 6) {
                        int i19 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i19, i19);
                    } else {
                        i17 = 0;
                    }
                    if (i17 > 0) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i17 - (rect.left + rect.right), View.MeasureSpec.getSize(i11)), 1073741824);
                        z9 = true;
                    } else {
                        iMakeMeasureSpec = i11;
                        z9 = false;
                    }
                }
                i17 = (int) fraction3;
                if (i17 > 0) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i17 - (rect.left + rect.right), View.MeasureSpec.getSize(i11)), 1073741824);
                    z9 = true;
                } else {
                    iMakeMeasureSpec = i11;
                    z9 = false;
                }
            }
        }
        if (mode2 != Integer.MIN_VALUE) {
            iMakeMeasureSpec2 = i12;
        } else {
            TypedValue typedValue2 = z12 ? this.f1023e : this.f1024f;
            if (typedValue2 == null || (i14 = typedValue2.type) == 0) {
                iMakeMeasureSpec2 = i12;
            } else {
                if (i14 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i14 == 6) {
                        int i21 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i21, i21);
                    } else {
                        i15 = 0;
                    }
                    if (i15 > 0) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i15 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i12)), 1073741824);
                    } else {
                        iMakeMeasureSpec2 = i12;
                    }
                }
                i15 = (int) fraction2;
                if (i15 > 0) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i15 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i12)), 1073741824);
                } else {
                    iMakeMeasureSpec2 = i12;
                }
            }
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        if (z9 || mode != Integer.MIN_VALUE) {
            z11 = false;
        } else {
            TypedValue typedValue3 = z12 ? this.f1020b : this.f1019a;
            if (typedValue3 == null || (i13 = typedValue3.type) == 0) {
                z11 = false;
            } else {
                if (i13 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i13 == 6) {
                        m666a();
                        float f11 = this.f1018L;
                        fraction = typedValue3.getFraction(f11, f11);
                    }
                    if (i18 > 0) {
                        i18 -= rect.left + rect.right;
                    }
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
                }
                i18 = (int) fraction;
                if (i18 > 0) {
                    i18 -= rect.left + rect.right;
                }
                iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
            }
        }
        if (z11) {
            super.onMeasure(iMakeMeasureSpec3, iMakeMeasureSpec2);
        }
    }

    public void setAttachListener(InterfaceC10494a1 interfaceC10494a1) {
        this.f1017H = interfaceC10494a1;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f1025s = new Rect();
        m666a();
    }
}
