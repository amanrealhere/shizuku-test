package p430rr;

import p403qr.C8660r;
import p403qr.C8666t;
import p403qr.InterfaceC8636j;

/* JADX INFO: renamed from: rr.l4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9054l4 implements InterfaceC9089q4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37584a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f37585b;

    public /* synthetic */ C9054l4(int i11, Object obj) {
        this.f37584a = i11;
        this.f37585b = obj;
    }

    @Override // p430rr.InterfaceC9089q4
    /* JADX INFO: renamed from: a */
    public final void mo18380a(C9124v4 c9124v4) {
        switch (this.f37584a) {
            case 0:
                c9124v4.f37884a.mo18303b((InterfaceC8636j) this.f37585b);
                break;
            case 1:
                c9124v4.f37884a.mo18278j((C8660r) this.f37585b);
                break;
            default:
                c9124v4.f37884a.mo18281m((C8666t) this.f37585b);
                break;
        }
    }
}
