package p083d4;

import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p111e4.C4176b;
import p111e4.InterfaceC4189o;

/* JADX INFO: renamed from: d4.n0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3898n0 {

    /* JADX INFO: renamed from: a */
    public static WeakHashMap f20462a;

    /* JADX INFO: renamed from: b */
    public static final int[] f20463b = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: c */
    public static final ViewTreeObserverOnGlobalLayoutListenerC3868d0 f20464c = new ViewTreeObserverOnGlobalLayoutListenerC3868d0();

    /* JADX INFO: renamed from: a */
    public static C3909s0 m11315a(View view) {
        if (f20462a == null) {
            f20462a = new WeakHashMap();
        }
        C3909s0 c3909s0 = (C3909s0) f20462a.get(view);
        if (c3909s0 != null) {
            return c3909s0;
        }
        C3909s0 c3909s1 = new C3909s0(view);
        f20462a.put(view, c3909s1);
        return c3909s1;
    }

    /* JADX INFO: renamed from: b */
    public static C3896m1 m11316b(View view, C3896m1 c3896m1) {
        WindowInsets windowInsetsM11313e = c3896m1.m11313e();
        if (windowInsetsM11313e != null) {
            WindowInsets windowInsetsM11305a = AbstractC3895m0.m11305a(view, windowInsetsM11313e);
            if (!windowInsetsM11305a.equals(windowInsetsM11313e)) {
                return C3896m1.m11308f(view, windowInsetsM11305a);
            }
        }
        return c3896m1;
    }

    /* JADX INFO: renamed from: c */
    public static ArrayList m11317c(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: d */
    public static void m11318d(View view, int i11) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z9 = AbstractC3889k0.m11297a(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z9) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z9 ? 32 : SpenSettingSelectionInfo.FIND_TYPE_TABLE);
                accessibilityEventObtain.setContentChangeTypes(i11);
                if (z9) {
                    accessibilityEventObtain.getText().add(AbstractC3889k0.m11297a(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i11 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i11);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i11);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(AbstractC3889k0.m11297a(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static C3896m1 m11319e(View view, C3896m1 c3896m1) {
        WindowInsets windowInsetsM11313e = c3896m1.m11313e();
        if (windowInsetsM11313e != null) {
            WindowInsets windowInsetsM11266a = AbstractC3874f0.m11266a(view, windowInsetsM11313e);
            if (!windowInsetsM11266a.equals(windowInsetsM11313e)) {
                return C3896m1.m11308f(view, windowInsetsM11266a);
            }
        }
        return c3896m1;
    }

    /* JADX INFO: renamed from: f */
    public static void m11320f(View view, int i11) {
        ArrayList arrayListM11317c = m11317c(view);
        for (int i12 = 0; i12 < arrayListM11317c.size(); i12++) {
            if (((C4176b) arrayListM11317c.get(i12)).m11571a() == i11) {
                arrayListM11317c.remove(i12);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m11321g(View view, C4176b c4176b, InterfaceC4189o interfaceC4189o) {
        C3861b c3861b;
        C4176b c4176b2 = new C4176b(null, c4176b.f21289b, null, interfaceC4189o, c4176b.f21290c);
        View.AccessibilityDelegate accessibilityDelegateM11301a = AbstractC3892l0.m11301a(view);
        if (accessibilityDelegateM11301a == null) {
            c3861b = null;
        } else {
            c3861b = accessibilityDelegateM11301a instanceof C3858a ? ((C3858a) accessibilityDelegateM11301a).f20421a : new C3861b(accessibilityDelegateM11301a);
        }
        if (c3861b == null) {
            c3861b = new C3861b();
        }
        m11322h(view, c3861b);
        m11320f(view, c4176b2.m11571a());
        m11317c(view).add(c4176b2);
        m11318d(view, 0);
    }

    /* JADX INFO: renamed from: h */
    public static void m11322h(View view, C3861b c3861b) {
        if (c3861b == null && (AbstractC3892l0.m11301a(view) instanceof C3858a)) {
            c3861b = new C3861b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(c3861b == null ? null : c3861b.getBridge());
    }

    /* JADX INFO: renamed from: i */
    public static void m11323i(View view, CharSequence charSequence) {
        new C3865c0(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 0).m11261f(view, charSequence);
        ViewTreeObserverOnGlobalLayoutListenerC3868d0 viewTreeObserverOnGlobalLayoutListenerC3868d0 = f20464c;
        if (charSequence == null) {
            viewTreeObserverOnGlobalLayoutListenerC3868d0.f20435a.remove(view);
            view.removeOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC3868d0);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC3868d0);
        } else {
            viewTreeObserverOnGlobalLayoutListenerC3868d0.f20435a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(viewTreeObserverOnGlobalLayoutListenerC3868d0);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC3868d0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static void m11324j(View view) {
        if (view instanceof InterfaceC3879h) {
            ((InterfaceC3879h) view).stopNestedScroll(1);
        }
    }
}
