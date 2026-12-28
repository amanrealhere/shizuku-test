package l00;

import h00.InterfaceC5242i;

/* JADX INFO: renamed from: l00.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6501n0 implements InterfaceC5242i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28478a;

    /* JADX INFO: renamed from: b */
    public final String f28479b;

    public /* synthetic */ C6501n0(String str, int i11) {
        this.f28478a = i11;
        this.f28479b = str;
    }

    @Override // h00.InterfaceC5242i
    /* JADX INFO: renamed from: a */
    public String mo2767a() {
        return this.f28479b;
    }

    public String toString() {
        switch (this.f28478a) {
            case 1:
                return this.f28479b;
            default:
                return super.toString();
        }
    }
}
