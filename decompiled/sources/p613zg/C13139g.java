package p613zg;

import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.TranslateCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateCapsuleListenerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: zg.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C13139g implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48360a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TranslateCapsuleListenerImpl f48361b;

    public /* synthetic */ C13139g(TranslateCapsuleListenerImpl translateCapsuleListenerImpl, int i11) {
        this.f48360a = i11;
        this.f48361b = translateCapsuleListenerImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f48360a;
        Unit unit = Unit.f28134a;
        TranslateCapsuleListenerImpl translateCapsuleListenerImpl = this.f48361b;
        switch (i11) {
            case 0:
                TranslateCapsuleCreator translateCapsuleCreator = TranslateCapsuleCreator.f10973a;
                translateCapsuleListenerImpl.onTranslateOn();
                break;
            case 1:
                TranslateCapsuleCreator translateCapsuleCreator2 = TranslateCapsuleCreator.f10973a;
                translateCapsuleListenerImpl.onTranslateOff();
                break;
            case 2:
                TranslateCapsuleCreator translateCapsuleCreator3 = TranslateCapsuleCreator.f10973a;
                translateCapsuleListenerImpl.onTranslateOn();
                break;
            default:
                TranslateCapsuleCreator translateCapsuleCreator4 = TranslateCapsuleCreator.f10973a;
                translateCapsuleListenerImpl.onTranslateOff();
                break;
        }
        return unit;
    }
}
