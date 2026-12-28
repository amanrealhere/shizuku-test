package r50;

import java.util.concurrent.Executor;
import p504vm.C10762a;
import q00.C8473c;

/* JADX INFO: renamed from: r50.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C8872l implements InterfaceC8856d {

    /* JADX INFO: renamed from: a */
    public final Executor f36965a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8856d f36966b;

    public C8872l(Executor executor, InterfaceC8856d interfaceC8856d) {
        this.f36965a = executor;
        this.f36966b = interfaceC8856d;
    }

    @Override // r50.InterfaceC8856d
    /* JADX INFO: renamed from: D */
    public final C10762a mo18137D() {
        return this.f36966b.mo18137D();
    }

    @Override // r50.InterfaceC8856d
    public final void cancel() {
        this.f36966b.cancel();
    }

    @Override // r50.InterfaceC8856d
    public final C8879o0 execute() {
        return this.f36966b.execute();
    }

    @Override // r50.InterfaceC8856d
    public final boolean isCanceled() {
        return this.f36966b.isCanceled();
    }

    @Override // r50.InterfaceC8856d
    /* JADX INFO: renamed from: l */
    public final void mo18138l(InterfaceC8862g interfaceC8862g) {
        this.f36966b.mo18138l(new C8473c(13, this, interfaceC8862g, false));
    }

    @Override // r50.InterfaceC8856d
    public final InterfaceC8856d clone() {
        return new C8872l(this.f36965a, this.f36966b.clone());
    }
}
