package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.BaseInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import java.util.EnumMap;

/* JADX INFO: renamed from: androidx.fragment.app.j2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0458j2 {

    /* JADX INFO: renamed from: d */
    public static final PathInterpolator f1934d = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: e */
    public static final PathInterpolator f1935e = new PathInterpolator(0.22f, 0.5f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: f */
    public static final LinearInterpolator f1936f = new LinearInterpolator();

    /* JADX INFO: renamed from: g */
    public static final EnumMap f1937g;

    /* JADX INFO: renamed from: a */
    public View f1938a;

    /* JADX INFO: renamed from: b */
    public final Context f1939b;

    /* JADX INFO: renamed from: c */
    public final int f1940c = Resources.getSystem().getDisplayMetrics().widthPixels;

    static {
        EnumMap enumMap = new EnumMap(EnumC0446g2.class);
        f1937g = enumMap;
        final C0434d2 c0434d2 = new C0434d2(0);
        final C0434d2 c0434d3 = new C0434d2(1);
        final C0434d2 c0434d4 = new C0434d2(2);
        final C0434d2 c0434d5 = new C0434d2(3);
        enumMap.put(EnumC0446g2.CLOSE_EXIT, c0434d2);
        enumMap.put(EnumC0446g2.CLOSE_ENTER, c0434d3);
        enumMap.put(EnumC0446g2.OPEN_ENTER, c0434d4);
        enumMap.put(EnumC0446g2.OPEN_EXIT, c0434d5);
        final int i11 = 0;
        enumMap.put(EnumC0446g2.CLOSE_EXIT_RTL, new InterfaceC0450h2() { // from class: androidx.fragment.app.e2
            @Override // androidx.fragment.app.InterfaceC0450h2
            /* JADX INFO: renamed from: a */
            public final AnimatorSet mo1271a(C0458j2 c0458j2, boolean z9, boolean z11, C0454i2 c0454i2) {
                int i12 = i11;
                C0434d2 c0434d6 = (C0434d2) c0434d2;
                switch (i12) {
                    case 0:
                        c0458j2.getClass();
                        break;
                    case 1:
                        c0458j2.getClass();
                        break;
                    case 2:
                        c0458j2.getClass();
                        break;
                    default:
                        c0458j2.getClass();
                        break;
                }
                return c0434d6.mo1271a(c0458j2, z9, z11, C0458j2.m1346c(c0454i2));
            }
        });
        final int i12 = 1;
        enumMap.put(EnumC0446g2.CLOSE_ENTER_RTL, new InterfaceC0450h2() { // from class: androidx.fragment.app.e2
            @Override // androidx.fragment.app.InterfaceC0450h2
            /* JADX INFO: renamed from: a */
            public final AnimatorSet mo1271a(C0458j2 c0458j2, boolean z9, boolean z11, C0454i2 c0454i2) {
                int i13 = i12;
                C0434d2 c0434d6 = (C0434d2) c0434d3;
                switch (i13) {
                    case 0:
                        c0458j2.getClass();
                        break;
                    case 1:
                        c0458j2.getClass();
                        break;
                    case 2:
                        c0458j2.getClass();
                        break;
                    default:
                        c0458j2.getClass();
                        break;
                }
                return c0434d6.mo1271a(c0458j2, z9, z11, C0458j2.m1346c(c0454i2));
            }
        });
        final int i13 = 2;
        enumMap.put(EnumC0446g2.OPEN_ENTER_RTL, new InterfaceC0450h2() { // from class: androidx.fragment.app.e2
            @Override // androidx.fragment.app.InterfaceC0450h2
            /* JADX INFO: renamed from: a */
            public final AnimatorSet mo1271a(C0458j2 c0458j2, boolean z9, boolean z11, C0454i2 c0454i2) {
                int i14 = i13;
                C0434d2 c0434d6 = (C0434d2) c0434d4;
                switch (i14) {
                    case 0:
                        c0458j2.getClass();
                        break;
                    case 1:
                        c0458j2.getClass();
                        break;
                    case 2:
                        c0458j2.getClass();
                        break;
                    default:
                        c0458j2.getClass();
                        break;
                }
                return c0434d6.mo1271a(c0458j2, z9, z11, C0458j2.m1346c(c0454i2));
            }
        });
        final int i14 = 3;
        enumMap.put(EnumC0446g2.OPEN_EXIT_RTL, new InterfaceC0450h2() { // from class: androidx.fragment.app.e2
            @Override // androidx.fragment.app.InterfaceC0450h2
            /* JADX INFO: renamed from: a */
            public final AnimatorSet mo1271a(C0458j2 c0458j2, boolean z9, boolean z11, C0454i2 c0454i2) {
                int i15 = i14;
                C0434d2 c0434d6 = (C0434d2) c0434d5;
                switch (i15) {
                    case 0:
                        c0458j2.getClass();
                        break;
                    case 1:
                        c0458j2.getClass();
                        break;
                    case 2:
                        c0458j2.getClass();
                        break;
                    default:
                        c0458j2.getClass();
                        break;
                }
                return c0434d6.mo1271a(c0458j2, z9, z11, C0458j2.m1346c(c0454i2));
            }
        });
    }

    public C0458j2(View view) {
        this.f1938a = view;
        this.f1939b = view.getContext();
    }

    /* JADX INFO: renamed from: a */
    public static AnimatorSet m1344a(Animator... animatorArr) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (animatorArr.length == 0) {
            return animatorSet;
        }
        if (animatorArr.length == 1) {
            animatorSet.play(animatorArr[0]);
            return animatorSet;
        }
        animatorSet.playTogether(animatorArr);
        return animatorSet;
    }

    /* JADX INFO: renamed from: b */
    public static ObjectAnimator m1345b(BaseInterpolator baseInterpolator, int i11, float f11, float f12) {
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe("x", Keyframe.ofFloat(0.0f, f11), Keyframe.ofFloat(1.0f, f12));
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setInterpolator(baseInterpolator);
        objectAnimator.setValues(propertyValuesHolderOfKeyframe);
        objectAnimator.setDuration(i11);
        return objectAnimator;
    }

    /* JADX INFO: renamed from: c */
    public static C0454i2 m1346c(C0454i2 c0454i2) {
        return new C0454i2(-c0454i2.f1920a, new int[]{-c0454i2.f1922c, -c0454i2.f1921b});
    }
}
