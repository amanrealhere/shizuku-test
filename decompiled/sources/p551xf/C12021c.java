package p551xf;

import com.samsung.android.app.sdk.deepsky.textextraction.action.ActionManager;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleFactory;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: xf.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12021c implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45796a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CapsuleFactory f45797b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ CapsuleActionType f45798c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ActionManager f45799d;

    public /* synthetic */ C12021c(CapsuleFactory capsuleFactory, CapsuleActionType capsuleActionType, ActionManager actionManager, int i11) {
        this.f45796a = i11;
        this.f45797b = capsuleFactory;
        this.f45798c = capsuleActionType;
        this.f45799d = actionManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f45796a) {
            case 0:
                return CapsuleFactory.createAiSuggestionCapsuleListener$lambda$27(this.f45797b, this.f45798c, this.f45799d);
            default:
                return CapsuleFactory.createAiSuggestionCapsuleListener$lambda$27$lambda$26(this.f45797b, this.f45798c, this.f45799d);
        }
    }
}
