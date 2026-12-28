package p551xf;

import android.app.RemoteAction;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleFactory;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: xf.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12020b implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45792a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CapsuleFactory f45793b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ CapsuleActionType f45794c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ RemoteAction f45795d;

    public /* synthetic */ C12020b(CapsuleFactory capsuleFactory, CapsuleActionType capsuleActionType, RemoteAction remoteAction, int i11) {
        this.f45792a = i11;
        this.f45793b = capsuleFactory;
        this.f45794c = capsuleActionType;
        this.f45795d = remoteAction;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f45792a) {
            case 0:
                return CapsuleFactory.createEntityCapsuleListener$lambda$16(this.f45793b, this.f45794c, this.f45795d);
            default:
                return CapsuleFactory.createEntityCapsuleListener$lambda$16$lambda$15(this.f45793b, this.f45794c, this.f45795d);
        }
    }
}
