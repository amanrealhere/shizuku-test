package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.animation.BaseInterpolator;
import android.view.animation.LinearInterpolator;
import com.samsung.android.sesl.token.SeslTokenTypography;

/* JADX INFO: renamed from: androidx.fragment.app.d2 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0434d2 implements InterfaceC0450h2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1845a;

    public /* synthetic */ C0434d2(int i11) {
        this.f1845a = i11;
    }

    @Override // androidx.fragment.app.InterfaceC0450h2
    /* JADX INFO: renamed from: a */
    public final AnimatorSet mo1271a(C0458j2 c0458j2, boolean z9, boolean z11, C0454i2 c0454i2) {
        BaseInterpolator baseInterpolator;
        BaseInterpolator baseInterpolator2;
        switch (this.f1845a) {
            case 0:
                if (z9) {
                    c0458j2.getClass();
                    baseInterpolator = C0458j2.f1934d;
                } else {
                    baseInterpolator = C0458j2.f1936f;
                }
                return C0458j2.m1344a(C0458j2.m1345b(baseInterpolator, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, c0458j2.f1938a.getTranslationX() + c0454i2.f1921b, c0454i2.f1920a));
            case 1:
                int i11 = c0454i2.f1921b;
                float translationX = z11 ? c0458j2.f1938a.getTranslationX() + i11 : (c0454i2.f1920a + i11 + c0454i2.f1922c) * (-0.33f);
                if (z9) {
                    c0458j2.getClass();
                    baseInterpolator2 = C0458j2.f1934d;
                } else {
                    baseInterpolator2 = C0458j2.f1936f;
                }
                c0458j2.getClass();
                ObjectAnimator objectAnimatorM1345b = C0458j2.m1345b(baseInterpolator2, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, translationX, i11);
                if (!z9 || z11) {
                    return C0458j2.m1344a(objectAnimatorM1345b);
                }
                Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
                Keyframe keyframeOfFloat2 = Keyframe.ofFloat(1.0f, 1.0f);
                LinearInterpolator linearInterpolator = C0458j2.f1936f;
                PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe("alpha", keyframeOfFloat, keyframeOfFloat2);
                ObjectAnimator objectAnimator = new ObjectAnimator();
                objectAnimator.setInterpolator(linearInterpolator);
                objectAnimator.setValues(propertyValuesHolderOfKeyframe);
                objectAnimator.setDuration(150);
                return C0458j2.m1344a(objectAnimatorM1345b, objectAnimator);
            case 2:
                c0458j2.getClass();
                return C0458j2.m1344a(C0458j2.m1345b(C0458j2.f1935e, 450, c0454i2.f1920a, c0454i2.f1921b));
            default:
                c0458j2.getClass();
                ObjectAnimator objectAnimatorM1345b2 = C0458j2.m1345b(C0458j2.f1935e, 450, c0454i2.f1921b, c0454i2.f1920a * (-0.33f));
                Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.0f, 1.0f);
                Keyframe keyframeOfFloat4 = Keyframe.ofFloat(1.0f, 0.0f);
                LinearInterpolator linearInterpolator2 = C0458j2.f1936f;
                PropertyValuesHolder propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe("alpha", keyframeOfFloat3, keyframeOfFloat4);
                ObjectAnimator objectAnimator2 = new ObjectAnimator();
                objectAnimator2.setInterpolator(linearInterpolator2);
                objectAnimator2.setValues(propertyValuesHolderOfKeyframe2);
                objectAnimator2.setDuration(150);
                return C0458j2.m1344a(objectAnimatorM1345b2, objectAnimator2);
        }
    }
}
