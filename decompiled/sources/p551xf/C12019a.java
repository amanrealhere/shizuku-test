package p551xf;

import com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleFactory;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: xf.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12019a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45790a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CapsuleFactory f45791b;

    public /* synthetic */ C12019a(CapsuleFactory capsuleFactory, int i11) {
        this.f45790a = i11;
        this.f45791b = capsuleFactory;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f45790a;
        CapsuleFactory capsuleFactory = this.f45791b;
        CapsuleActionType capsuleActionType = (CapsuleActionType) obj;
        switch (i11) {
            case 0:
                return CapsuleFactory.createEntityCapsules$lambda$12$lambda$10(capsuleFactory, capsuleActionType);
            case 1:
                return CapsuleFactory.createEntityCapsules$lambda$12$lambda$11(capsuleFactory, capsuleActionType);
            case 2:
                return CapsuleFactory.createAiSuggestionCapsule$lambda$24(capsuleFactory, capsuleActionType);
            default:
                return CapsuleFactory.createAiSuggestionCapsule$lambda$25(capsuleFactory, capsuleActionType);
        }
    }
}
