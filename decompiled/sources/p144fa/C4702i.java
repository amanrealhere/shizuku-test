package p144fa;

import com.google.android.material.appbar.AppBarLayout;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p278l5.RunnableC6587e0;

/* JADX INFO: renamed from: fa.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4702i implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22981a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f22982b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f22983c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f22984d;

    public /* synthetic */ C4702i(Object obj, int i11, boolean z9, int i12) {
        this.f22981a = i12;
        this.f22984d = obj;
        this.f22982b = i11;
        this.f22983c = z9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f22981a) {
            case 0:
                AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) this.f22984d;
                baseBehavior.getClass();
                return "onLayoutChild apply pendingAction=0x" + Integer.toHexString(this.f22982b) + " animate=" + this.f22983c + " offset=" + baseBehavior.m12197t();
            default:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = (AiAssistSmartSelectActivity) this.f22984d;
                aiAssistSmartSelectActivity.runOnUiThread(new RunnableC6587e0(aiAssistSmartSelectActivity, this.f22982b, this.f22983c));
                return Unit.f28134a;
        }
    }
}
