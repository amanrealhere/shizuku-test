package p021ay;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: ay.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0911o0 implements InterfaceC0938x0 {

    /* JADX INFO: renamed from: a */
    public final boolean f3965a;

    public C0911o0(boolean z9) {
        this.f3965a = z9;
    }

    @Override // p021ay.InterfaceC0938x0
    /* JADX INFO: renamed from: a */
    public final boolean mo2338a() {
        return this.f3965a;
    }

    @Override // p021ay.InterfaceC0938x0
    /* JADX INFO: renamed from: b */
    public final C0900k1 mo2339b() {
        return null;
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("Empty{"), this.f3965a ? "Active" : "New", '}');
    }
}
