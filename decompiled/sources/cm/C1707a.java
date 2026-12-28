package cm;

import android.animation.ValueAnimator;
import android.graphics.Point;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.CircleRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.OutlineRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.shader.CircleShader;
import com.samsung.android.app.smartcapture.smartselect.view.SelectableModeController;
import com.samsung.android.sesl.visualeffect.lighteffects.common.config.AnimatableAttribute;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6412q;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: cm.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1707a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6746a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6747b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f6748c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f6749d;

    public /* synthetic */ C1707a(Object obj, Object obj2, Object obj3, int i11) {
        this.f6746a = i11;
        this.f6747b = obj;
        this.f6748c = obj2;
        this.f6749d = obj3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        int i11 = this.f6746a;
        Object obj = this.f6749d;
        Object obj2 = this.f6748c;
        Object obj3 = this.f6747b;
        switch (i11) {
            case 0:
                AnimatableAttribute.applyAttrs$lambda$3$lambda$0((ValueAnimator) obj3, (AnimatableAttribute) obj2, (VibeEffectControl) obj, animation);
                break;
            case 1:
                Point point = (Point) obj2;
                Point point2 = (Point) obj;
                int i12 = CircleRenderer.f12549l;
                float fFloatValue = ((Float) AbstractC10177l0.m19437c(animation, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                CircleShader circleShader = ((CircleRenderer) obj3).f12551b;
                int i13 = point.x;
                float f11 = ((point2.x - i13) * fFloatValue) + i13;
                int i14 = point.y;
                circleShader.setFloatUniform("uStartPoint", f11, ((point2.y - i14) * fFloatValue) + i14);
                break;
            case 2:
                C6412q c6412q = (C6412q) obj2;
                OutlineRenderer outlineRenderer = (OutlineRenderer) obj;
                int i15 = OutlineRenderer.f12589I;
                AbstractC6405j.m14278f(animation, "animation");
                ((ValueAnimator) obj3).setInterpolator(new LinearInterpolator());
                Object animatedValue = animation.getAnimatedValue();
                AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue2 = ((Float) animatedValue).floatValue();
                c6412q.f28152a = fFloatValue2;
                outlineRenderer.f12608k.setFloatUniform("uDistance", fFloatValue2);
                outlineRenderer.f12609l.setFloatUniform("uDistance", c6412q.f28152a);
                View view = (View) outlineRenderer.f12598a.get();
                if (view != null) {
                    view.invalidate();
                }
                break;
            default:
                SelectableModeController selectableModeController = (SelectableModeController) obj3;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj2;
                selectableModeController.getClass();
                layoutParams.width = ((Integer) animation.getAnimatedValue()).intValue();
                ((View) obj).setLayoutParams(layoutParams);
                selectableModeController.f16331c.setLayoutParams(layoutParams);
                break;
        }
    }
}
