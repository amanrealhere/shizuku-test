package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.fragment.app.q2 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0486q2 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC0486q2[] $VALUES;
    public static final C0478o2 Companion;
    public static final EnumC0486q2 GONE;
    public static final EnumC0486q2 INVISIBLE;
    public static final EnumC0486q2 REMOVED;
    public static final EnumC0486q2 VISIBLE;

    static {
        EnumC0486q2 enumC0486q2 = new EnumC0486q2("REMOVED", 0);
        REMOVED = enumC0486q2;
        EnumC0486q2 enumC0486q3 = new EnumC0486q2("VISIBLE", 1);
        VISIBLE = enumC0486q3;
        EnumC0486q2 enumC0486q4 = new EnumC0486q2("GONE", 2);
        GONE = enumC0486q4;
        EnumC0486q2 enumC0486q5 = new EnumC0486q2("INVISIBLE", 3);
        INVISIBLE = enumC0486q5;
        EnumC0486q2[] enumC0486q2Arr = {enumC0486q2, enumC0486q3, enumC0486q4, enumC0486q5};
        $VALUES = enumC0486q2Arr;
        $ENTRIES = AbstractC11664aa.m20951a(enumC0486q2Arr);
        Companion = new C0478o2();
    }

    public static EnumC0486q2 valueOf(String str) {
        return (EnumC0486q2) Enum.valueOf(EnumC0486q2.class, str);
    }

    public static EnumC0486q2[] values() {
        return (EnumC0486q2[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final void m1429a(View view, ViewGroup container) {
        AbstractC6405j.m14278f(view, "view");
        AbstractC6405j.m14278f(container, "container");
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Calling apply state");
        }
        int i11 = AbstractC0482p2.f2042a[ordinal()];
        if (i11 == 1) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                if (AbstractC0441f1.m1276J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            if (AbstractC0441f1.m1276J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                if (AbstractC0441f1.m1276J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + container);
                }
                container.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        if (i11 == 3) {
            if (AbstractC0441f1.m1276J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
            return;
        }
        if (i11 != 4) {
            throw new C0436e0(7);
        }
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
        }
        view.setVisibility(4);
    }
}
