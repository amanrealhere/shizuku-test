package p278l5;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.widget.Button;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.TextView;
import androidx.picker.widget.C0581a;
import androidx.picker.widget.SeslDatePickerSpinnerLayout;
import androidx.picker.widget.SeslNumberPicker;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p004a3.AbstractC0073a;
import p115e8.C4206c;
import p545x9.AbstractC11804m6;
import p578y9.AbstractC12522mb;

/* JADX INFO: renamed from: l5.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6583c0 extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f28758e = 0;

    /* JADX INFO: renamed from: a */
    public final Rect f28759a = new Rect();

    /* JADX INFO: renamed from: b */
    public final int[] f28760b = new int[2];

    /* JADX INFO: renamed from: c */
    public int f28761c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0581a f28762d;

    public C6583c0(C0581a c0581a) {
        this.f28762d = c0581a;
    }

    /* JADX INFO: renamed from: f */
    public static void m14641f(float f11, Rect rect) {
        if (f11 != 1.0f) {
            rect.left = (int) ((rect.left * f11) + 0.5f);
            rect.top = (int) ((rect.top * f11) + 0.5f);
            rect.right = (int) ((rect.right * f11) + 0.5f);
            rect.bottom = (int) ((rect.bottom * f11) + 0.5f);
        }
    }

    /* JADX INFO: renamed from: a */
    public final AccessibilityNodeInfo m14642a(int i11, int i12, int i13, int i14, int i15, String str) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        accessibilityNodeInfoObtain.setClassName(Button.class.getName());
        C0581a c0581a = this.f28762d;
        accessibilityNodeInfoObtain.setPackageName(((Context) c0581a.f19915c).getPackageName());
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        accessibilityNodeInfoObtain.setSource(seslNumberPicker, i11);
        accessibilityNodeInfoObtain.setParent(seslNumberPicker);
        accessibilityNodeInfoObtain.setText(str);
        accessibilityNodeInfoObtain.setTooltipText(c0581a.f2474e);
        accessibilityNodeInfoObtain.setClickable(true);
        accessibilityNodeInfoObtain.setLongClickable(true);
        accessibilityNodeInfoObtain.setEnabled(seslNumberPicker.isEnabled());
        Rect rect = this.f28759a;
        rect.set(i12, i13, i14, i15);
        seslNumberPicker.getClass();
        accessibilityNodeInfoObtain.setVisibleToUser(AbstractC12522mb.m22032c(rect, seslNumberPicker));
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        int[] iArr = this.f28760b;
        seslNumberPicker.getLocationOnScreen(iArr);
        rect.offset(iArr[0], iArr[1]);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        if (this.f28761c != i11) {
            accessibilityNodeInfoObtain.addAction(64);
        } else {
            accessibilityNodeInfoObtain.addAction(128);
        }
        if (seslNumberPicker.isEnabled()) {
            accessibilityNodeInfoObtain.addAction(16);
        }
        return accessibilityNodeInfoObtain;
    }

    /* JADX INFO: renamed from: b */
    public final void m14643b(ArrayList arrayList, int i11, String str) {
        if (i11 == 1) {
            String strM14645d = m14645d();
            if (TextUtils.isEmpty(strM14645d) || !strM14645d.toLowerCase().contains(str)) {
                return;
            }
            arrayList.add(createAccessibilityNodeInfo(1));
            return;
        }
        if (i11 == 2) {
            Editable text = this.f28762d.f2477f.getText();
            if (TextUtils.isEmpty(text) || !text.toString().toLowerCase().contains(str)) {
                return;
            }
            arrayList.add(createAccessibilityNodeInfo(2));
            return;
        }
        if (i11 != 3) {
            return;
        }
        String strM14646e = m14646e();
        if (TextUtils.isEmpty(strM14646e) || !strM14646e.toLowerCase().contains(str)) {
            return;
        }
        arrayList.add(createAccessibilityNodeInfo(3));
    }

    /* JADX INFO: renamed from: c */
    public final String m14644c(boolean z9) {
        String strM1594E;
        C0581a c0581a = this.f28762d;
        int iM1598I = c0581a.f2500p;
        if (c0581a.f2451T) {
            iM1598I = c0581a.m1598I(iM1598I);
        }
        if (iM1598I <= c0581a.f2498o) {
            InterfaceC6608q interfaceC6608q = c0581a.f2514w;
            if (interfaceC6608q != null) {
                strM1594E = ((SeslDatePickerSpinnerLayout) ((C4206c) interfaceC6608q).f21320b).f2397n2[iM1598I];
            } else {
                String[] strArr = c0581a.f2494m;
                strM1594E = strArr == null ? c0581a.m1594E(iM1598I) : strArr[iM1598I - c0581a.f2496n];
            }
        } else {
            strM1594E = null;
        }
        return (strM1594E == null || !z9) ? strM1594E : AbstractC0073a.m167s(AbstractC2834b.m8500q(strM1594E, ArcCommonLog.TAG_COMMA), c0581a.f2474e, ArcCommonLog.TAG_COMMA);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0190  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v18 */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i11) {
        Method method;
        Object objM21109h;
        float fIntValue;
        Class<?> cls;
        Field field;
        ?? r11;
        C0581a c0581a = this.f28762d;
        Context context = (Context) c0581a.f19915c;
        int i12 = c0581a.f2455V;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        int left = seslNumberPicker.getLeft();
        int right = seslNumberPicker.getRight();
        int top = seslNumberPicker.getTop();
        int bottom = seslNumberPicker.getBottom();
        int scrollX = seslNumberPicker.getScrollX();
        int scrollY = seslNumberPicker.getScrollY();
        if (c0581a.f2478f0 != -1 || c0581a.f2469c0 != Integer.MIN_VALUE) {
            int[] iArr = this.f28760b;
            Rect rect = this.f28759a;
            if (i11 == -1) {
                int i13 = (right - left) + scrollX;
                int i14 = (bottom - top) + scrollY;
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                accessibilityNodeInfoObtain.setClassName(NumberPicker.class.getName());
                accessibilityNodeInfoObtain.setPackageName(context.getPackageName());
                accessibilityNodeInfoObtain.setSource(seslNumberPicker);
                if (c0581a.f2451T || c0581a.f2500p > c0581a.f2496n) {
                    accessibilityNodeInfoObtain.addChild(seslNumberPicker, 1);
                }
                accessibilityNodeInfoObtain.addChild(seslNumberPicker, 2);
                if (c0581a.f2451T || c0581a.f2500p < c0581a.f2498o) {
                    accessibilityNodeInfoObtain.addChild(seslNumberPicker, 3);
                }
                accessibilityNodeInfoObtain.setParent((View) seslNumberPicker.getParentForAccessibility());
                accessibilityNodeInfoObtain.setEnabled(seslNumberPicker.isEnabled());
                accessibilityNodeInfoObtain.setScrollable(true);
                Resources resources = context.getResources();
                try {
                    method = Resources.class.getMethod("getCompatibilityInfo", null);
                } catch (NoSuchMethodException unused) {
                    method = null;
                }
                if (method == null || (objM21109h = AbstractC11804m6.m21109h(resources, method, new Object[0])) == null || !objM21109h.getClass().getName().equals("android.content.res.CompatibilityInfo")) {
                    objM21109h = null;
                }
                if (objM21109h != null) {
                    try {
                        cls = Class.forName("android.content.res.CompatibilityInfo");
                    } catch (ClassNotFoundException unused2) {
                        cls = null;
                    }
                    if (cls != null) {
                        try {
                            field = cls.getField("applicationScale");
                        } catch (NoSuchFieldException unused3) {
                            field = null;
                        }
                    } else {
                        field = null;
                    }
                    if (field != null) {
                        Object objM21102a = AbstractC11804m6.m21102a(objM21109h, field);
                        if (objM21102a instanceof Integer) {
                            fIntValue = ((Integer) objM21102a).intValue();
                        } else {
                            fIntValue = 1.0f;
                        }
                    } else {
                        fIntValue = 1.0f;
                    }
                } else {
                    fIntValue = 1.0f;
                }
                rect.set(scrollX, scrollY, i13, i14);
                m14641f(fIntValue, rect);
                accessibilityNodeInfoObtain.setBoundsInParent(rect);
                accessibilityNodeInfoObtain.setVisibleToUser(AbstractC12522mb.m22032c(null, seslNumberPicker));
                seslNumberPicker.getLocationOnScreen(iArr);
                rect.offset(iArr[0], iArr[1]);
                m14641f(fIntValue, rect);
                accessibilityNodeInfoObtain.setBoundsInScreen(rect);
                if (this.f28761c != -1) {
                    accessibilityNodeInfoObtain.addAction(64);
                } else {
                    accessibilityNodeInfoObtain.addAction(128);
                }
                if (seslNumberPicker.isEnabled()) {
                    if (c0581a.f2451T || c0581a.f2500p < c0581a.f2498o) {
                        accessibilityNodeInfoObtain.addAction(SpenSettingSelectionInfo.FIND_TYPE_WEB);
                    }
                    if (c0581a.f2451T || c0581a.f2500p > c0581a.f2496n) {
                        accessibilityNodeInfoObtain.addAction(SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
                    }
                }
                return accessibilityNodeInfoObtain;
            }
            if (i11 == 1) {
                return m14642a(1, scrollX, scrollY, (right - left) + scrollX, c0581a.f2465a0 + i12, m14645d());
            }
            if (i11 == 2) {
                int i15 = c0581a.f2465a0 + i12;
                int i16 = (right - left) + scrollX;
                int i17 = c0581a.f2467b0 - i12;
                AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo = c0581a.f2477f.createAccessibilityNodeInfo();
                accessibilityNodeInfoCreateAccessibilityNodeInfo.setSource(seslNumberPicker, 2);
                if (this.f28761c != 2) {
                    r11 = 0;
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.setAccessibilityFocused(false);
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.addAction(64);
                } else {
                    r11 = 0;
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.setAccessibilityFocused(true);
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.addAction(128);
                }
                if (!c0581a.f2489j0) {
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.setClassName(TextView.class.getName());
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.setText(m14644c(r11));
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.setTooltipText(c0581a.f2474e);
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.setSelected(true);
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.setAccessibilityFocused(r11);
                } else if (c0581a.f2514w != null) {
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.setText(m14644c(r11));
                }
                rect.set(scrollX, i15, i16, i17);
                seslNumberPicker.getClass();
                accessibilityNodeInfoCreateAccessibilityNodeInfo.setVisibleToUser(AbstractC12522mb.m22032c(rect, seslNumberPicker));
                accessibilityNodeInfoCreateAccessibilityNodeInfo.setBoundsInParent(rect);
                seslNumberPicker.getLocationOnScreen(iArr);
                rect.offset(iArr[r11], iArr[1]);
                accessibilityNodeInfoCreateAccessibilityNodeInfo.setBoundsInScreen(rect);
                return accessibilityNodeInfoCreateAccessibilityNodeInfo;
            }
            if (i11 == 3) {
                return m14642a(3, scrollX, c0581a.f2467b0 - i12, (right - left) + scrollX, (bottom - top) + scrollY, m14646e());
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo2 = super.createAccessibilityNodeInfo(i11);
        return accessibilityNodeInfoCreateAccessibilityNodeInfo2 == null ? AccessibilityNodeInfo.obtain() : accessibilityNodeInfoCreateAccessibilityNodeInfo2;
    }

    /* JADX INFO: renamed from: d */
    public final String m14645d() {
        C0581a c0581a = this.f28762d;
        int i11 = c0581a.f2502q;
        if (i11 == 1 || !c0581a.f2504r) {
            i11 = 1;
        }
        int iM1598I = c0581a.f2500p - i11;
        if (c0581a.f2451T) {
            iM1598I = c0581a.m1598I(iM1598I);
        }
        int i12 = c0581a.f2496n;
        if (iM1598I < i12) {
            return null;
        }
        InterfaceC6608q interfaceC6608q = c0581a.f2514w;
        if (interfaceC6608q != null) {
            return ((SeslDatePickerSpinnerLayout) ((C4206c) interfaceC6608q).f21320b).f2397n2[iM1598I];
        }
        String[] strArr = c0581a.f2494m;
        return strArr == null ? c0581a.m1594E(iM1598I) : strArr[iM1598I - i12];
    }

    /* JADX INFO: renamed from: e */
    public final String m14646e() {
        C0581a c0581a = this.f28762d;
        int i11 = c0581a.f2502q;
        if (i11 == 1 || !c0581a.f2504r) {
            i11 = 1;
        }
        int iM1598I = c0581a.f2500p + i11;
        if (c0581a.f2451T) {
            iM1598I = c0581a.m1598I(iM1598I);
        }
        if (iM1598I > c0581a.f2498o) {
            return null;
        }
        InterfaceC6608q interfaceC6608q = c0581a.f2514w;
        if (interfaceC6608q != null) {
            return ((SeslDatePickerSpinnerLayout) ((C4206c) interfaceC6608q).f21320b).f2397n2[iM1598I];
        }
        String[] strArr = c0581a.f2494m;
        return strArr == null ? c0581a.m1594E(iM1598I) : strArr[iM1598I - c0581a.f2496n];
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i11) {
        if (TextUtils.isEmpty(str)) {
            return Collections.EMPTY_LIST;
        }
        String lowerCase = str.toLowerCase();
        ArrayList arrayList = new ArrayList();
        if (i11 == -1) {
            m14643b(arrayList, 1, lowerCase);
            m14643b(arrayList, 2, lowerCase);
            m14643b(arrayList, 3, lowerCase);
            return arrayList;
        }
        if (i11 != 1 && i11 != 2 && i11 != 3) {
            return super.findAccessibilityNodeInfosByText(str, i11);
        }
        m14643b(arrayList, i11, lowerCase);
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final void m14647g(int i11, int i12, String str) {
        C0581a c0581a = this.f28762d;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        if (c0581a.f2470c1.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i12);
            accessibilityEventObtain.setClassName(Button.class.getName());
            accessibilityEventObtain.setPackageName(((Context) c0581a.f19915c).getPackageName());
            accessibilityEventObtain.getText().add(str);
            accessibilityEventObtain.setEnabled(seslNumberPicker.isEnabled());
            accessibilityEventObtain.setSource(seslNumberPicker, i11);
            seslNumberPicker.requestSendAccessibilityEvent(seslNumberPicker, accessibilityEventObtain);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m14648h(int i11, int i12) {
        C0581a c0581a = this.f28762d;
        if (i11 == 1) {
            if (c0581a.f2451T || c0581a.f2500p > c0581a.f2496n) {
                m14647g(i11, i12, m14645d());
                return;
            }
            return;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                return;
            }
            if (c0581a.f2451T || c0581a.f2500p < c0581a.f2498o) {
                m14647g(i11, i12, m14646e());
                return;
            }
            return;
        }
        AccessibilityManager accessibilityManager = c0581a.f2470c1;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        EditText editText = c0581a.f2477f;
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i12);
            editText.onInitializeAccessibilityEvent(accessibilityEventObtain);
            editText.onPopulateAccessibilityEvent(accessibilityEventObtain);
            accessibilityEventObtain.setSource(seslNumberPicker, 2);
            seslNumberPicker.requestSendAccessibilityEvent(seslNumberPicker, accessibilityEventObtain);
        }
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i11, int i12, Bundle bundle) {
        boolean z9;
        C0581a c0581a = this.f28762d;
        EditText editText = c0581a.f2477f;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) c0581a.f19914b;
        if (!c0581a.f2507s0) {
            int right = seslNumberPicker.getRight();
            int bottom = seslNumberPicker.getBottom();
            if (i11 == -1) {
                Method method = null;
                if (i12 != 64) {
                    if (i12 != 128) {
                        if (i12 != 4096) {
                            if (i12 == 8192) {
                                if (seslNumberPicker.isEnabled() && (c0581a.f2451T || c0581a.f2500p > c0581a.f2496n)) {
                                    c0581a.m1613Z(false);
                                    c0581a.m1591B(false);
                                    c0581a.m1613Z(true);
                                    return true;
                                }
                            }
                            return super.performAction(i11, i12, bundle);
                        }
                        if (seslNumberPicker.isEnabled() && (c0581a.f2451T || c0581a.f2500p < c0581a.f2498o)) {
                            c0581a.m1613Z(false);
                            c0581a.m1591B(true);
                            c0581a.m1613Z(true);
                            return true;
                        }
                    } else if (this.f28761c == i11) {
                        this.f28761c = Integer.MIN_VALUE;
                        try {
                            method = View.class.getMethod("clearAccessibilityFocus", null);
                        } catch (NoSuchMethodException unused) {
                        }
                        if (method != null) {
                            AbstractC11804m6.m21109h(seslNumberPicker, method, new Object[0]);
                        }
                        return true;
                    }
                } else if (this.f28761c != i11) {
                    this.f28761c = i11;
                    try {
                        method = View.class.getMethod("requestAccessibilityFocus", null);
                    } catch (NoSuchMethodException unused2) {
                    }
                    if (method != null) {
                        AbstractC11804m6.m21109h(seslNumberPicker, method, new Object[0]);
                    }
                    return true;
                }
            } else if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        return super.performAction(i11, i12, bundle);
                    }
                    if (i12 != 16) {
                        if (i12 != 64) {
                            if (i12 == 128 && this.f28761c == i11) {
                                this.f28761c = Integer.MIN_VALUE;
                                m14648h(i11, SpenSettingSelectionInfo.FIND_TYPE_LINK);
                                seslNumberPicker.invalidate(0, c0581a.f2467b0, right, bottom);
                                return true;
                            }
                        } else if (this.f28761c != i11) {
                            this.f28761c = i11;
                            m14648h(i11, SpenSettingSelectionInfo.FIND_TYPE_VIDEO);
                            seslNumberPicker.invalidate(0, c0581a.f2467b0, right, bottom);
                            return true;
                        }
                    } else if (seslNumberPicker.isEnabled()) {
                        c0581a.m1613Z(false);
                        c0581a.m1591B(true);
                        m14648h(i11, 1);
                        c0581a.m1613Z(true);
                        return true;
                    }
                } else if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 == 16) {
                            z9 = true;
                            if (seslNumberPicker.isEnabled()) {
                                if (c0581a.f2489j0) {
                                    c0581a.m1612Y();
                                    return true;
                                }
                                return z9;
                            }
                        } else if (i12 == 32) {
                            z9 = true;
                            if (seslNumberPicker.isEnabled()) {
                                c0581a.f2459X = true;
                                if (c0581a.f2489j0) {
                                    c0581a.f2505r0 = true;
                                    return true;
                                }
                                return z9;
                            }
                        } else if (i12 != 64) {
                            if (i12 != 128) {
                                return editText.performAccessibilityAction(i12, bundle);
                            }
                            if (this.f28761c == i11) {
                                this.f28761c = Integer.MIN_VALUE;
                                m14648h(i11, SpenSettingSelectionInfo.FIND_TYPE_LINK);
                                seslNumberPicker.invalidate(0, c0581a.f2465a0, right, c0581a.f2467b0);
                                return true;
                            }
                        } else if (this.f28761c != i11) {
                            this.f28761c = i11;
                            m14648h(i11, SpenSettingSelectionInfo.FIND_TYPE_VIDEO);
                            seslNumberPicker.invalidate(0, c0581a.f2465a0, right, c0581a.f2467b0);
                            return true;
                        }
                    } else if (seslNumberPicker.isEnabled() && editText.isFocused()) {
                        editText.clearFocus();
                        return true;
                    }
                } else if (seslNumberPicker.isEnabled() && !editText.isFocused()) {
                    return editText.requestFocus();
                }
            } else if (i12 != 16) {
                if (i12 != 64) {
                    if (i12 == 128 && this.f28761c == i11) {
                        this.f28761c = Integer.MIN_VALUE;
                        m14648h(i11, SpenSettingSelectionInfo.FIND_TYPE_LINK);
                        seslNumberPicker.invalidate(0, 0, right, c0581a.f2465a0);
                        return true;
                    }
                } else if (this.f28761c != i11) {
                    this.f28761c = i11;
                    m14648h(i11, SpenSettingSelectionInfo.FIND_TYPE_VIDEO);
                    seslNumberPicker.invalidate(0, 0, right, c0581a.f2465a0);
                    return true;
                }
            } else if (seslNumberPicker.isEnabled()) {
                c0581a.m1613Z(false);
                c0581a.m1591B(false);
                m14648h(i11, 1);
                c0581a.m1613Z(true);
                return true;
            }
        }
        return false;
    }
}
