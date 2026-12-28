package p552xg;

import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarEditButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarButtonEnum;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarContainer;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xg.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12029f implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45825a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CapsuleUiViewModel f45826b;

    public /* synthetic */ C12029f(CapsuleUiViewModel capsuleUiViewModel, int i11) {
        this.f45825a = i11;
        this.f45826b = capsuleUiViewModel;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z9;
        int i11 = this.f45825a;
        CapsuleUiViewModel capsuleUiViewModel = this.f45826b;
        switch (i11) {
            case 0:
                ToolbarContainer toolbarContainer = capsuleUiViewModel.f10826s;
                if (toolbarContainer == null) {
                    AbstractC6405j.m14283k("toolbarContainer");
                    throw null;
                }
                Object obj = toolbarContainer.f11259d.get(Integer.valueOf(ToolbarButtonEnum.EDIT_BUTTON.getPosition()));
                AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarEditButton");
                ((ToolbarEditButton) obj).mo5790h();
                return Unit.f28134a;
            case 1:
                int i12 = CapsuleUiViewModel.f10813V1;
                Function1 function1 = capsuleUiViewModel.f10815L;
                if (function1 != null) {
                    return (Unit) function1.invoke(Boolean.FALSE);
                }
                AbstractC6405j.m14283k("closingServiceCallback");
                throw null;
            case 2:
                int i13 = CapsuleUiViewModel.f10813V1;
                Function1 function2 = capsuleUiViewModel.f10815L;
                if (function2 != null) {
                    return (Unit) function2.invoke(Boolean.FALSE);
                }
                AbstractC6405j.m14283k("closingServiceCallback");
                throw null;
            case 3:
                int i14 = CapsuleUiViewModel.f10813V1;
                Function1 function3 = capsuleUiViewModel.f10815L;
                if (function3 != null) {
                    return (Unit) function3.invoke(Boolean.FALSE);
                }
                AbstractC6405j.m14283k("closingServiceCallback");
                throw null;
            case 4:
                int i15 = CapsuleUiViewModel.f10813V1;
                Function1 function4 = capsuleUiViewModel.f10815L;
                if (function4 != null) {
                    return (Unit) function4.invoke(Boolean.FALSE);
                }
                AbstractC6405j.m14283k("closingServiceCallback");
                throw null;
            default:
                CapsuleController capsuleController = capsuleUiViewModel.f10823d;
                if (capsuleController == null) {
                    AbstractC6405j.m14283k("capsuleController");
                    throw null;
                }
                if (capsuleController.f10780k.f10724j.f10711b == 1) {
                    Rune.f13043a.getClass();
                    z9 = Rune.f13008I0;
                }
                return Boolean.valueOf(z9);
        }
    }
}
