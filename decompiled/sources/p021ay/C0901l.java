package p021ay;

import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.LinearLayout;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCaptureToolbar;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.capsule.GenerateStickersCapsule;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.feedback.FeedbackController;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightConfig;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import my.C7413a;
import my.C7414b;
import my.C7419g;
import p024b1.C0972b;
import p163g0.C4983t;
import p195hi.C5422b;
import p450t0.C9663o;

/* JADX INFO: renamed from: ay.l */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0901l implements Function3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3950a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3951b;

    public /* synthetic */ C0901l(int i11, Object obj) {
        this.f3950a = i11;
        this.f3951b = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i11 = this.f3950a;
        Object obj4 = this.f3951b;
        switch (i11) {
            case 0:
                ((C5422b) obj4).invoke((Throwable) obj);
                return Unit.f28134a;
            case 1:
                return ObjectCaptureToolbar.setGenerateStickersCapsule$lambda$1$lambda$0((GenerateStickersCapsule) obj4, (Rect) obj, (Rect) obj2, ((Boolean) obj3).booleanValue());
            case 2:
                return ProcessingLightConfig.makeConfigWithAnimator$lambda$1$lambda$0((ProcessingLightConfig) obj4, (VibeEffectControl) obj, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
            case 3:
                return WiggleAnimationConfig.build$lambda$15$lambda$14((HashMap) obj4, (VibeEffectControl) obj, ((Float) obj2).floatValue(), (Color) obj3);
            case 4:
                C7414b c7414b = (C7414b) obj4;
                C7414b.f31042H.set(c7414b, null);
                c7414b.mo14315d(null);
                return Unit.f28134a;
            case 5:
                ((C7419g) obj4).m15948e();
                return Unit.f28134a;
            case 6:
                C0972b c0972b = (C0972b) obj4;
                C4983t Card = (C4983t) obj;
                C9663o c9663o = (C9663o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                AbstractC6405j.m14278f(Card, "$this$Card");
                if ((iIntValue & 17) == 16 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    c0972b.invoke(c9663o, 0);
                }
                return Unit.f28134a;
            default:
                CapsuleController capsuleController = (CapsuleController) obj4;
                int iIntValue2 = ((Integer) obj).intValue();
                int iIntValue3 = ((Integer) obj2).intValue();
                int iIntValue4 = ((Integer) obj3).intValue();
                FeedbackController feedbackController = capsuleController.f10793x;
                RectF targetRect = capsuleController.f10769A;
                feedbackController.getClass();
                float f11 = FeedbackController.f11318f;
                AbstractC6405j.m14278f(targetRect, "targetRect");
                LinearLayout linearLayout = feedbackController.f11319a;
                float width = linearLayout.getWidth() / 2;
                float f12 = iIntValue3;
                float height = targetRect.top > f12 ? linearLayout.getHeight() - f11 : iIntValue4 + f11;
                linearLayout.setX(iIntValue2 - width);
                linearLayout.setY(f12 + height);
                return Unit.f28134a;
        }
    }

    public /* synthetic */ C0901l(C7414b c7414b, C7413a c7413a) {
        this.f3950a = 4;
        this.f3951b = c7414b;
    }
}
