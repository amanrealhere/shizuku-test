package p184h4;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import md.C7247b;
import p081d2.C3812x;
import p083d4.AbstractC3898n0;
import p083d4.C3861b;
import p111e4.C4179e;
import p111e4.C4181g;
import p263kd.C6359a;
import p522w9.AbstractC11046f1;
import p600z.C12940g0;

/* JADX INFO: renamed from: h4.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5309a extends C3861b {

    /* JADX INFO: renamed from: k */
    public static final Rect f24617k = new Rect(EnumC1814f0.EDITION_MAX_VALUE, EnumC1814f0.EDITION_MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: l */
    public static final C6359a f24618l;

    /* JADX INFO: renamed from: m */
    public static final C7247b f24619m;

    /* JADX INFO: renamed from: e */
    public final AccessibilityManager f24624e;

    /* JADX INFO: renamed from: f */
    public final View f24625f;

    /* JADX INFO: renamed from: g */
    public C3812x f24626g;

    /* JADX INFO: renamed from: a */
    public final Rect f24620a = new Rect();

    /* JADX INFO: renamed from: b */
    public final Rect f24621b = new Rect();

    /* JADX INFO: renamed from: c */
    public final Rect f24622c = new Rect();

    /* JADX INFO: renamed from: d */
    public final int[] f24623d = new int[2];

    /* JADX INFO: renamed from: h */
    public int f24627h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i */
    public int f24628i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j */
    public int f24629j = Integer.MIN_VALUE;

    static {
        int i11 = 5;
        f24618l = new C6359a(i11);
        f24619m = new C7247b(i11);
    }

    public AbstractC5309a(View view) {
        this.f24625f = view;
        this.f24624e = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12762a(int i11) {
        if (this.f24628i != i11) {
            return false;
        }
        this.f24628i = Integer.MIN_VALUE;
        m12771n(i11, 8);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final AccessibilityEvent m12763b(int i11, int i12) {
        View view = this.f24625f;
        if (i11 == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i12);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i12);
        C4179e c4179eM12768i = m12768i(i11);
        accessibilityEventObtain2.getText().add(c4179eM12768i.m11582e());
        AccessibilityNodeInfo accessibilityNodeInfo = c4179eM12768i.f21294a;
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfo.isChecked());
        mo12769k(i11, accessibilityEventObtain2);
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfo.getClassName());
        accessibilityEventObtain2.setSource(view, i11);
        accessibilityEventObtain2.setPackageName(view.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    /* JADX INFO: renamed from: c */
    public final C4179e m12764c(int i11) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        C4179e c4179e = new C4179e(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        c4179e.m11583f("android.view.View");
        Rect rect = f24617k;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        c4179e.f21295b = -1;
        View view = this.f24625f;
        accessibilityNodeInfoObtain.setParent(view);
        mo6179l(i11, c4179e);
        if (c4179e.m11582e() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f24621b;
        accessibilityNodeInfoObtain.getBoundsInParent(rect2);
        Rect rect3 = this.f24620a;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect2.equals(rect) && rect3.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds or screen bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(view.getContext().getPackageName());
        c4179e.f21296c = i11;
        accessibilityNodeInfoObtain.setSource(view, i11);
        if (this.f24627h == i11) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            c4179e.m11579a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            c4179e.m11579a(64);
        }
        boolean z9 = this.f24628i == i11;
        if (z9) {
            c4179e.m11579a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            c4179e.m11579a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z9);
        int[] iArr = this.f24623d;
        view.getLocationOnScreen(iArr);
        boolean zEquals = rect3.equals(rect);
        AccessibilityNodeInfo accessibilityNodeInfo = c4179e.f21294a;
        if (zEquals) {
            accessibilityNodeInfoObtain.setBoundsInParent(rect2);
            Rect rect4 = new Rect();
            rect4.set(rect2);
            if (c4179e.f21295b != -1) {
                C4179e c4179e2 = new C4179e(AccessibilityNodeInfo.obtain());
                Rect rect5 = new Rect();
                for (int i12 = c4179e.f21295b; i12 != -1; i12 = c4179e2.f21295b) {
                    c4179e2.f21295b = -1;
                    AccessibilityNodeInfo accessibilityNodeInfo2 = c4179e2.f21294a;
                    accessibilityNodeInfo2.setParent(view, -1);
                    accessibilityNodeInfo2.setBoundsInParent(rect);
                    mo6179l(i12, c4179e2);
                    accessibilityNodeInfo2.getBoundsInParent(rect5);
                    rect4.offset(rect5.left, rect5.top);
                }
            }
            view.getLocationOnScreen(iArr);
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            accessibilityNodeInfo.setBoundsInScreen(rect4);
            accessibilityNodeInfo.getBoundsInScreen(rect3);
        }
        Rect rect6 = this.f24622c;
        if (view.getLocalVisibleRect(rect6)) {
            rect6.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect6)) {
                accessibilityNodeInfo.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getAlpha() > 0.0f && view2.getVisibility() == 0) {
                            parent = view2.getParent();
                        }
                    }
                    if (parent != null) {
                        accessibilityNodeInfo.setVisibleToUser(true);
                    }
                }
            }
        }
        return c4179e;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12765d(MotionEvent motionEvent) {
        int i11;
        AccessibilityManager accessibilityManager = this.f24624e;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iMo6176e = mo6176e(motionEvent.getX(), motionEvent.getY());
            int i12 = this.f24629j;
            if (i12 != iMo6176e) {
                this.f24629j = iMo6176e;
                m12771n(iMo6176e, 128);
                m12771n(i12, 256);
            }
            if (iMo6176e == Integer.MIN_VALUE) {
                return false;
            }
        } else {
            if (action != 10 || (i11 = this.f24629j) == Integer.MIN_VALUE) {
                return false;
            }
            if (i11 != Integer.MIN_VALUE) {
                this.f24629j = Integer.MIN_VALUE;
                m12771n(Integer.MIN_VALUE, 128);
                m12771n(i11, 256);
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo6176e(float f11, float f12);

    /* JADX INFO: renamed from: f */
    public abstract void mo6177f(ArrayList arrayList);

    /* JADX INFO: renamed from: g */
    public final void m12766g() {
        View view;
        ViewParent parent;
        if (!this.f24624e.isEnabled() || (parent = (view = this.f24625f).getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventM12763b = m12763b(-1, SpenSettingSelectionInfo.FIND_TYPE_TABLE);
        accessibilityEventM12763b.setContentChangeTypes(1);
        parent.requestSendAccessibilityEvent(view, accessibilityEventM12763b);
    }

    @Override // p083d4.C3861b
    public final C4181g getAccessibilityNodeProvider(View view) {
        if (this.f24626g == null) {
            this.f24626g = new C3812x(this, 1);
        }
        return this.f24626g;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    /* JADX WARN: Code duplicated, block: B:54:0x010f  */
    /* JADX WARN: Code duplicated, block: B:57:0x011e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0133  */
    /* JADX WARN: Code duplicated, block: B:68:0x0151  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a7  */
    /* JADX INFO: renamed from: h */
    public final boolean m12767h(int i11, Rect rect) {
        int i12;
        int i13;
        Object obj;
        C4179e c4179e;
        int i14;
        int i15;
        int i16;
        Rect rect2;
        int i17;
        Rect rect3;
        int i18;
        C4179e c4179e2;
        int i19;
        int iM20377d;
        int iM20378e;
        ArrayList arrayList = new ArrayList();
        mo6177f(arrayList);
        C12940g0 c12940g0 = new C12940g0(0);
        for (int i21 = 0; i21 < arrayList.size(); i21++) {
            c12940g0.m22439c(((Integer) arrayList.get(i21)).intValue(), m12764c(((Integer) arrayList.get(i21)).intValue()));
        }
        int i22 = this.f24628i;
        C4179e c4179e3 = i22 == Integer.MIN_VALUE ? null : (C4179e) c12940g0.m22438b(i22);
        C6359a c6359a = f24618l;
        C7247b c7247b = f24619m;
        View view = this.f24625f;
        if (i11 == 1 || i11 == 2) {
            i12 = 0;
            i13 = -1;
            boolean z9 = view.getLayoutDirection() == 1;
            c7247b.getClass();
            int i23 = c12940g0.f47862c;
            ArrayList arrayList2 = new ArrayList(i23);
            for (int i24 = 0; i24 < i23; i24++) {
                arrayList2.add((C4179e) c12940g0.m22440d(i24));
            }
            Collections.sort(arrayList2, new C5310b(z9, c6359a));
            if (i11 == 1) {
                int size = arrayList2.size();
                if (c4179e3 != null) {
                    size = arrayList2.indexOf(c4179e3);
                }
                int i25 = size - 1;
                if (i25 >= 0) {
                    obj = arrayList2.get(i25);
                } else {
                    obj = null;
                }
            } else {
                if (i11 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (c4179e3 == null ? -1 : arrayList2.lastIndexOf(c4179e3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            c4179e = (C4179e) obj;
        } else {
            if (i11 != 17 && i11 != 33 && i11 != 66 && i11 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect4 = new Rect();
            int i26 = this.f24628i;
            if (i26 != Integer.MIN_VALUE) {
                m12768i(i26).f21294a.getBoundsInScreen(rect4);
            } else {
                if (rect != null) {
                    rect4.set(rect);
                } else {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    if (i11 == 17) {
                        i16 = -1;
                        rect4.set(width, 0, width, height);
                    } else if (i11 == 33) {
                        i16 = -1;
                        rect4.set(0, height, width, height);
                    } else if (i11 == 66) {
                        i16 = -1;
                        rect4.set(-1, 0, -1, height);
                    } else {
                        if (i11 != 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i16 = -1;
                        rect4.set(0, -1, width, -1);
                    }
                }
                rect2 = new Rect(rect4);
                if (i11 != 17) {
                    i12 = 0;
                    rect2.offset(rect4.width() + 1, 0);
                } else if (i11 != 33) {
                    i12 = 0;
                    rect2.offset(0, rect4.height() + 1);
                } else if (i11 != 66) {
                    i12 = 0;
                    rect2.offset(-(rect4.width() + 1), 0);
                } else {
                    if (i11 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i12 = 0;
                    rect2.offset(0, -(rect4.height() + 1));
                }
                c7247b.getClass();
                i17 = c12940g0.f47862c;
                rect3 = new Rect();
                c4179e = null;
                for (i18 = i12; i18 < i17; i18++) {
                    c4179e2 = (C4179e) c12940g0.m22440d(i18);
                    if (c4179e2 == c4179e3) {
                        c6359a.getClass();
                        c4179e2.f21294a.getBoundsInScreen(rect3);
                        if (AbstractC11046f1.m20376c(rect4, rect3, i11)) {
                            if (AbstractC11046f1.m20376c(rect4, rect2, i11) || AbstractC11046f1.m20374a(i11, rect4, rect3, rect2)) {
                                rect2.set(rect3);
                                c4179e = c4179e2;
                            } else if (AbstractC11046f1.m20374a(i11, rect4, rect2, rect3)) {
                                int iM20377d2 = AbstractC11046f1.m20377d(rect4, rect3, i11);
                                int iM20378e2 = AbstractC11046f1.m20378e(rect4, rect3, i11);
                                i19 = (iM20378e2 * iM20378e2) + (iM20377d2 * 13 * iM20377d2);
                                iM20377d = AbstractC11046f1.m20377d(rect4, rect2, i11);
                                iM20378e = AbstractC11046f1.m20378e(rect4, rect2, i11);
                                if (i19 < (iM20378e * iM20378e) + (iM20377d * 13 * iM20377d)) {
                                    rect2.set(rect3);
                                    c4179e = c4179e2;
                                }
                            }
                        }
                    }
                }
                i13 = i16;
            }
            i16 = -1;
            rect2 = new Rect(rect4);
            if (i11 != 17) {
                i12 = 0;
                rect2.offset(rect4.width() + 1, 0);
            } else if (i11 != 33) {
                i12 = 0;
                rect2.offset(0, rect4.height() + 1);
            } else if (i11 != 66) {
                i12 = 0;
                rect2.offset(-(rect4.width() + 1), 0);
            } else {
                if (i11 == 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                i12 = 0;
                rect2.offset(0, -(rect4.height() + 1));
            }
            c7247b.getClass();
            i17 = c12940g0.f47862c;
            rect3 = new Rect();
            c4179e = null;
            while (i18 < i17) {
                c4179e2 = (C4179e) c12940g0.m22440d(i18);
                if (c4179e2 == c4179e3) {
                    c6359a.getClass();
                    c4179e2.f21294a.getBoundsInScreen(rect3);
                    if (AbstractC11046f1.m20376c(rect4, rect3, i11)) {
                        if (AbstractC11046f1.m20376c(rect4, rect2, i11)) {
                            rect2.set(rect3);
                            c4179e = c4179e2;
                        } else if (AbstractC11046f1.m20374a(i11, rect4, rect2, rect3)) {
                            int iM20377d3 = AbstractC11046f1.m20377d(rect4, rect3, i11);
                            int iM20378e3 = AbstractC11046f1.m20378e(rect4, rect3, i11);
                            i19 = (iM20378e3 * iM20378e3) + (iM20377d3 * 13 * iM20377d3);
                            iM20377d = AbstractC11046f1.m20377d(rect4, rect2, i11);
                            iM20378e = AbstractC11046f1.m20378e(rect4, rect2, i11);
                            if (i19 < (iM20378e * iM20378e) + (iM20377d * 13 * iM20377d)) {
                                rect2.set(rect3);
                                c4179e = c4179e2;
                            }
                        }
                    }
                }
            }
            i13 = i16;
        }
        C4179e c4179e4 = c4179e;
        if (c4179e4 == null) {
            i15 = Integer.MIN_VALUE;
        } else {
            int i27 = c12940g0.f47862c;
            int i28 = i12;
            while (true) {
                if (i28 >= i27) {
                    i14 = i13;
                    break;
                }
                if (c12940g0.f47861b[i28] == c4179e4) {
                    i14 = i28;
                    break;
                }
                i28++;
            }
            i15 = c12940g0.f47860a[i14];
        }
        return m12770m(i15);
    }

    /* JADX INFO: renamed from: i */
    public final C4179e m12768i(int i11) {
        if (i11 != -1) {
            return m12764c(i11);
        }
        View view = this.f24625f;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        C4179e c4179e = new C4179e(accessibilityNodeInfoObtain);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        mo6177f(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            c4179e.f21294a.addChild(view, ((Integer) arrayList.get(i12)).intValue());
        }
        return c4179e;
    }

    /* JADX INFO: renamed from: j */
    public abstract boolean mo6178j(int i11, int i12);

    /* JADX INFO: renamed from: k */
    public void mo12769k(int i11, AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo6179l(int i11, C4179e c4179e);

    /* JADX INFO: renamed from: m */
    public final boolean m12770m(int i11) {
        int i12;
        View view = this.f24625f;
        if ((!view.isFocused() && !view.requestFocus()) || (i12 = this.f24628i) == i11) {
            return false;
        }
        if (i12 != Integer.MIN_VALUE) {
            m12762a(i12);
        }
        if (i11 == Integer.MIN_VALUE) {
            return false;
        }
        this.f24628i = i11;
        m12771n(i11, 8);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final void m12771n(int i11, int i12) {
        View view;
        ViewParent parent;
        if (i11 == Integer.MIN_VALUE || !this.f24624e.isEnabled() || (parent = (view = this.f24625f).getParent()) == null) {
            return;
        }
        parent.requestSendAccessibilityEvent(view, m12763b(i11, i12));
    }
}
