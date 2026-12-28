package p526wg;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewController;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: wg.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C11452d implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44370a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AiAssistSmartSelectActivity f44371b;

    public /* synthetic */ C11452d(int i11, AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        this.f44370a = i11;
        this.f44371b = aiAssistSmartSelectActivity;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i11;
        Integer num;
        int i12 = this.f44370a;
        AiAssistSmartSelectActivity aiAssistSmartSelectActivity = this.f44371b;
        MotionEvent event = (MotionEvent) obj;
        Integer num2 = (Integer) obj2;
        switch (i12) {
            case 0:
                num2.getClass();
                AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
                AbstractC6405j.m14278f(event, "event");
                if (!event.isFromSource(8194) && !event.isFromSource(1048584)) {
                    return null;
                }
                int x2 = (int) event.getX();
                int y6 = (int) event.getY();
                Rect rect = new Rect();
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                List<LinearLayout> listM15780j = AbstractC7333p.m15780j(aiSelectMainLayoutBinding.f11955v2, aiSelectMainLayoutBinding.f11945l2, aiSelectMainLayoutBinding.f11956w2, aiSelectMainLayoutBinding.f11946m2);
                if (!listM15780j.isEmpty()) {
                    for (LinearLayout linearLayout : listM15780j) {
                        if (linearLayout.isShown() && linearLayout.getGlobalVisibleRect(rect) && rect.contains(x2, y6)) {
                            return null;
                        }
                    }
                }
                CropHandlerViewController cropHandlerViewController = aiAssistSmartSelectActivity.f10393l3;
                if (cropHandlerViewController == null) {
                    return null;
                }
                if (cropHandlerViewController.f11690o) {
                    if ((event.getButtonState() & 1) == 0 || (i11 = cropHandlerViewController.f11689n) == 0) {
                        int i13 = cropHandlerViewController.f11689n;
                        cropHandlerViewController.m5900b(event, true);
                        int i14 = cropHandlerViewController.f11689n;
                        cropHandlerViewController.f11689n = i13;
                        i11 = i14;
                    }
                    if (i11 == CropHandlerViewController.f11673x || i11 == CropHandlerViewController.f11667A) {
                        num = 1017;
                    } else if (i11 == CropHandlerViewController.f11674y || i11 == CropHandlerViewController.f11675z) {
                        num = 1016;
                    } else if (i11 == CropHandlerViewController.f11668B || i11 == CropHandlerViewController.f11669C) {
                        num = 1014;
                    } else if (i11 == CropHandlerViewController.f11670D || i11 == CropHandlerViewController.f11671E) {
                        num = 1015;
                    } else {
                        num = null;
                    }
                } else {
                    num = null;
                }
                if (num != null) {
                    return PointerIcon.getSystemIcon(aiAssistSmartSelectActivity, num.intValue());
                }
                return null;
            default:
                int iIntValue = num2.intValue();
                AiAssistSmartSelectActivity.Companion companion2 = AiAssistSmartSelectActivity.f10317q4;
                AbstractC6405j.m14278f(event, "event");
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding2 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding2 != null) {
                    return aiSelectMainLayoutBinding2.f11950q2.onResolvePointerIcon(event, iIntValue);
                }
                return null;
        }
    }
}
