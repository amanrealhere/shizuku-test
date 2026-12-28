package com.google.android.material.sidesheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3889k0;
import p083d4.AbstractC3898n0;
import p089da.AbstractC3985a;
import p111e4.C4176b;
import p139f5.C4583h0;
import p143f9.C4678k;
import p183h3.AbstractC5299c;
import p183h3.C5302f;
import p184h4.C5313e;
import p191hb.C5369a;
import p191hb.C5377i;
import p191hb.C5380l;
import p191hb.C5381m;
import p217ib.C5670a;
import p217ib.C5671b;
import p217ib.C5672c;
import p474u9.AbstractC10248r8;
import q00.AbstractC8471a;
import sa.C9429a;

/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends AbstractC5299c {

    /* JADX INFO: renamed from: H */
    public int f7145H;

    /* JADX INFO: renamed from: L */
    public C5313e f7146L;

    /* JADX INFO: renamed from: M */
    public boolean f7147M;

    /* JADX INFO: renamed from: Q */
    public final float f7148Q;

    /* JADX INFO: renamed from: V1 */
    public int f7149V1;

    /* JADX INFO: renamed from: X */
    public int f7150X;

    /* JADX INFO: renamed from: Y */
    public int f7151Y;

    /* JADX INFO: renamed from: Z */
    public int f7152Z;

    /* JADX INFO: renamed from: a */
    public C5670a f7153a;

    /* JADX INFO: renamed from: b */
    public final C5377i f7154b;

    /* JADX INFO: renamed from: c */
    public final ColorStateList f7155c;

    /* JADX INFO: renamed from: d */
    public final C5381m f7156d;

    /* JADX INFO: renamed from: e */
    public final C4678k f7157e;

    /* JADX INFO: renamed from: f */
    public final float f7158f;

    /* JADX INFO: renamed from: h2 */
    public WeakReference f7159h2;

    /* JADX INFO: renamed from: i2 */
    public WeakReference f7160i2;

    /* JADX INFO: renamed from: j2 */
    public final int f7161j2;

    /* JADX INFO: renamed from: k2 */
    public VelocityTracker f7162k2;

    /* JADX INFO: renamed from: l2 */
    public int f7163l2;

    /* JADX INFO: renamed from: m2 */
    public final LinkedHashSet f7164m2;

    /* JADX INFO: renamed from: n2 */
    public final C5671b f7165n2;

    /* JADX INFO: renamed from: s */
    public final boolean f7166s;

    public SideSheetBehavior() {
        this.f7157e = new C4678k(this);
        this.f7166s = true;
        this.f7145H = 5;
        this.f7148Q = 0.1f;
        this.f7161j2 = -1;
        this.f7164m2 = new LinkedHashSet();
        this.f7165n2 = new C5671b(this, 0);
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: c */
    public final void mo3693c(C5302f c5302f) {
        this.f7159h2 = null;
        this.f7146L = null;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: f */
    public final void mo3694f() {
        this.f7159h2 = null;
        this.f7146L = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:26:0x0042  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: g */
    public final boolean mo3678g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int actionMasked;
        C5313e c5313e;
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            if (AbstractC3889k0.m11297a(view) != null) {
                if (this.f7166s) {
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0 && (velocityTracker = this.f7162k2) != null) {
                        velocityTracker.recycle();
                        this.f7162k2 = null;
                    }
                    if (this.f7162k2 == null) {
                        this.f7162k2 = VelocityTracker.obtain();
                    }
                    this.f7162k2.addMovement(motionEvent);
                    if (actionMasked == 0) {
                        this.f7163l2 = (int) motionEvent.getX();
                    } else if ((actionMasked != 1 || actionMasked == 3) && this.f7147M) {
                        this.f7147M = false;
                        return false;
                    }
                    return this.f7147M && (c5313e = this.f7146L) != null && c5313e.m12786o(motionEvent);
                }
            }
        } else if (this.f7166s) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                velocityTracker.recycle();
                this.f7162k2 = null;
            }
            if (this.f7162k2 == null) {
                this.f7162k2 = VelocityTracker.obtain();
            }
            this.f7162k2.addMovement(motionEvent);
            if (actionMasked == 0) {
                if (actionMasked != 1) {
                    this.f7147M = false;
                    return false;
                }
                this.f7147M = false;
                return false;
            }
            this.f7163l2 = (int) motionEvent.getX();
            if (this.f7147M) {
            }
        }
        this.f7147M = true;
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0102  */
    /* JADX WARN: Code duplicated, block: B:74:0x0124  */
    /* JADX WARN: Code duplicated, block: B:76:0x013c  */
    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: h */
    public final boolean mo3645h(CoordinatorLayout coordinatorLayout, View view, int i11) {
        C5302f c5302f;
        C5381m c5381m;
        WeakReference weakReference;
        C5381m c5381mM12889a;
        View view2;
        WeakReference weakReference2;
        C5381m c5381mM12889a2;
        View view3;
        int left;
        int i12;
        int i13;
        View viewFindViewById;
        int i14;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        WeakReference weakReference3 = this.f7159h2;
        C5377i c5377i = this.f7154b;
        int iM13201c = 0;
        if (weakReference3 == null) {
            this.f7159h2 = new WeakReference(view);
            new C9429a(view);
            Resources resources = view.getResources();
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
            resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
            if (c5377i != null) {
                view.setBackground(c5377i);
                float elevation = this.f7158f;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                c5377i.m12881i(elevation);
            } else {
                ColorStateList colorStateList = this.f7155c;
                if (colorStateList != null) {
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    AbstractC3880h0.m11276f(view, colorStateList);
                }
            }
            int i15 = this.f7145H == 5 ? 4 : 0;
            if (view.getVisibility() != i15) {
                view.setVisibility(i15);
            }
            m3727w();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
            if (AbstractC3889k0.m11297a(view) == null) {
                AbstractC3898n0.m11323i(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i16 = Gravity.getAbsoluteGravity(((C5302f) view.getLayoutParams()).f24554c, i11) == 3 ? 1 : 0;
        C5670a c5670a = this.f7153a;
        if (c5670a != null) {
            switch (c5670a.f25796a) {
                case 0:
                    i14 = 1;
                    break;
                default:
                    i14 = 0;
                    break;
            }
            if (i14 != i16) {
                c5302f = null;
                c5381m = this.f7156d;
                if (i16 == 0) {
                    this.f7153a = new C5670a(this, 1);
                    if (c5381m != null) {
                        weakReference2 = this.f7159h2;
                        if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof C5302f)) {
                            c5302f = (C5302f) view3.getLayoutParams();
                        }
                        if (c5302f != null || ((ViewGroup.MarginLayoutParams) c5302f).rightMargin <= 0) {
                            C5380l c5380lM12898f = c5381m.m12898f();
                            c5380lM12898f.f24957f = new C5369a(0.0f);
                            c5380lM12898f.f24958g = new C5369a(0.0f);
                            c5381mM12889a2 = c5380lM12898f.m12889a();
                            if (c5377i != null) {
                                c5377i.setShapeAppearanceModel(c5381mM12889a2);
                            }
                        }
                    }
                } else {
                    if (i16 == 1) {
                        throw new IllegalArgumentException(AbstractC8471a.m17546g(i16, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                    }
                    this.f7153a = new C5670a(this, 0);
                    if (c5381m != null) {
                        weakReference = this.f7159h2;
                        if (weakReference != null && (view2 = (View) weakReference.get()) != null && (view2.getLayoutParams() instanceof C5302f)) {
                            c5302f = (C5302f) view2.getLayoutParams();
                        }
                        if (c5302f != null || ((ViewGroup.MarginLayoutParams) c5302f).leftMargin <= 0) {
                            C5380l c5380lM12898f2 = c5381m.m12898f();
                            c5380lM12898f2.f24956e = new C5369a(0.0f);
                            c5380lM12898f2.f24959h = new C5369a(0.0f);
                            c5381mM12889a = c5380lM12898f2.m12889a();
                            if (c5377i != null) {
                                c5377i.setShapeAppearanceModel(c5381mM12889a);
                            }
                        }
                    }
                }
            }
        } else {
            c5302f = null;
            c5381m = this.f7156d;
            if (i16 == 0) {
                this.f7153a = new C5670a(this, 1);
                if (c5381m != null) {
                    weakReference2 = this.f7159h2;
                    if (weakReference2 != null) {
                        c5302f = (C5302f) view3.getLayoutParams();
                    }
                    if (c5302f != null) {
                        C5380l c5380lM12898f3 = c5381m.m12898f();
                        c5380lM12898f3.f24957f = new C5369a(0.0f);
                        c5380lM12898f3.f24958g = new C5369a(0.0f);
                        c5381mM12889a2 = c5380lM12898f3.m12889a();
                        if (c5377i != null) {
                            c5377i.setShapeAppearanceModel(c5381mM12889a2);
                        }
                    } else {
                        C5380l c5380lM12898f4 = c5381m.m12898f();
                        c5380lM12898f4.f24957f = new C5369a(0.0f);
                        c5380lM12898f4.f24958g = new C5369a(0.0f);
                        c5381mM12889a2 = c5380lM12898f4.m12889a();
                        if (c5377i != null) {
                            c5377i.setShapeAppearanceModel(c5381mM12889a2);
                        }
                    }
                }
            } else {
                if (i16 == 1) {
                    throw new IllegalArgumentException(AbstractC8471a.m17546g(i16, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                }
                this.f7153a = new C5670a(this, 0);
                if (c5381m != null) {
                    weakReference = this.f7159h2;
                    if (weakReference != null) {
                        c5302f = (C5302f) view2.getLayoutParams();
                    }
                    if (c5302f != null) {
                        C5380l c5380lM12898f5 = c5381m.m12898f();
                        c5380lM12898f5.f24956e = new C5369a(0.0f);
                        c5380lM12898f5.f24959h = new C5369a(0.0f);
                        c5381mM12889a = c5380lM12898f5.m12889a();
                        if (c5377i != null) {
                            c5377i.setShapeAppearanceModel(c5381mM12889a);
                        }
                    } else {
                        C5380l c5380lM12898f6 = c5381m.m12898f();
                        c5380lM12898f6.f24956e = new C5369a(0.0f);
                        c5380lM12898f6.f24959h = new C5369a(0.0f);
                        c5381mM12889a = c5380lM12898f6.m12889a();
                        if (c5377i != null) {
                            c5377i.setShapeAppearanceModel(c5381mM12889a);
                        }
                    }
                }
            }
        }
        if (this.f7146L == null) {
            this.f7146L = new C5313e(coordinatorLayout.getContext(), coordinatorLayout, this.f7165n2);
        }
        int iM13201c2 = this.f7153a.m13201c(view);
        coordinatorLayout.m805k(view, i11);
        this.f7151Y = coordinatorLayout.getWidth();
        switch (this.f7153a.f25796a) {
            case 0:
                left = coordinatorLayout.getLeft();
                break;
            default:
                left = coordinatorLayout.getRight();
                break;
        }
        this.f7152Z = left;
        this.f7150X = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            switch (this.f7153a.f25796a) {
                case 0:
                    i12 = marginLayoutParams.leftMargin;
                    break;
                default:
                    i12 = marginLayoutParams.rightMargin;
                    break;
            }
        } else {
            i12 = 0;
        }
        this.f7149V1 = i12;
        int i17 = this.f7145H;
        if (i17 == 1 || i17 == 2) {
            iM13201c = iM13201c2 - this.f7153a.m13201c(view);
        } else if (i17 != 3) {
            if (i17 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f7145H);
            }
            iM13201c = this.f7153a.m13200b();
        }
        WeakHashMap weakHashMap3 = AbstractC3898n0.f20462a;
        view.offsetLeftAndRight(iM13201c);
        if (this.f7160i2 == null && (i13 = this.f7161j2) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i13)) != null) {
            this.f7160i2 = new WeakReference(viewFindViewById);
        }
        Iterator it = this.f7164m2.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: i */
    public final boolean mo3646i(CoordinatorLayout coordinatorLayout, View view, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i11, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i12, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i13, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: o */
    public final void mo3650o(View view, Parcelable parcelable) {
        int i11 = ((C5672c) parcelable).f25800c;
        if (i11 == 1 || i11 == 2) {
            i11 = 5;
        }
        this.f7145H = i11;
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: p */
    public final Parcelable mo3651p(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new C5672c(this);
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: s */
    public final boolean mo3654s(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f7145H == 1 && actionMasked == 0) {
            return true;
        }
        if (m3725u()) {
            this.f7146L.m12780i(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f7162k2) != null) {
            velocityTracker.recycle();
            this.f7162k2 = null;
        }
        if (this.f7162k2 == null) {
            this.f7162k2 = VelocityTracker.obtain();
        }
        this.f7162k2.addMovement(motionEvent);
        if (m3725u() && actionMasked == 2 && !this.f7147M && m3725u()) {
            float fAbs = Math.abs(this.f7163l2 - motionEvent.getX());
            C5313e c5313e = this.f7146L;
            if (fAbs > c5313e.f24638b) {
                c5313e.m12773b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f7147M;
    }

    /* JADX INFO: renamed from: t */
    public final void m3724t(int i11) {
        View view;
        if (this.f7145H == i11) {
            return;
        }
        this.f7145H = i11;
        WeakReference weakReference = this.f7159h2;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i12 = this.f7145H == 5 ? 4 : 0;
        if (view.getVisibility() != i12) {
            view.setVisibility(i12);
        }
        Iterator it = this.f7164m2.iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
        m3727w();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m3725u() {
        if (this.f7146L != null) {
            return this.f7166s || this.f7145H == 1;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (r1.m12785n(r0, r3.getTop()) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        m3724t(2);
        r2.f7157e.m12127b(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3726v(View view, int i11, boolean z9) {
        int iM13199a;
        if (i11 == 3) {
            iM13199a = this.f7153a.m13199a();
        } else {
            if (i11 != 5) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Invalid state to get outer edge offset: "));
            }
            iM13199a = this.f7153a.m13200b();
        }
        C5313e c5313e = this.f7146L;
        if (c5313e != null) {
            if (!z9) {
                int top = view.getTop();
                c5313e.f24654r = view;
                c5313e.f24639c = -1;
                boolean zM12779h = c5313e.m12779h(iM13199a, top, 0, 0);
                if (!zM12779h && c5313e.f24637a == 0 && c5313e.f24654r != null) {
                    c5313e.f24654r = null;
                }
            }
        }
        m3724t(i11);
    }

    /* JADX INFO: renamed from: w */
    public final void m3727w() {
        View view;
        WeakReference weakReference = this.f7159h2;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC3898n0.m11320f(view, SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN);
        AbstractC3898n0.m11318d(view, 0);
        AbstractC3898n0.m11320f(view, SpenSettingSelectionInfo.FIND_TYPE_MATH);
        AbstractC3898n0.m11318d(view, 0);
        int i11 = 5;
        if (this.f7145H != 5) {
            AbstractC3898n0.m11321g(view, C4176b.f21281l, new C4583h0(i11, 2, this));
        }
        int i12 = 3;
        if (this.f7145H != 3) {
            AbstractC3898n0.m11321g(view, C4176b.f21279j, new C4583h0(i12, 2, this));
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.f7157e = new C4678k(this);
        this.f7166s = true;
        this.f7145H = 5;
        this.f7148Q = 0.1f;
        this.f7161j2 = -1;
        this.f7164m2 = new LinkedHashSet();
        this.f7165n2 = new C5671b(this, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3985a.f20738w);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f7155c = AbstractC10248r8.m19518a(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f7156d = C5381m.m12894b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).m12889a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.f7161j2 = resourceId;
            WeakReference weakReference = this.f7160i2;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f7160i2 = null;
            WeakReference weakReference2 = this.f7159h2;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1 && view.isLaidOut()) {
                    view.requestLayout();
                }
            }
        }
        C5381m c5381m = this.f7156d;
        if (c5381m != null) {
            C5377i c5377i = new C5377i(c5381m);
            this.f7154b = c5377i;
            c5377i.m12879g(context);
            ColorStateList colorStateList = this.f7155c;
            if (colorStateList != null) {
                this.f7154b.m12882j(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f7154b.setTint(typedValue.data);
            }
        }
        this.f7158f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.f7166s = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
