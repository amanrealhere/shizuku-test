package pw;

import p321nd.C7539a;
import p511vw.InterfaceC10840q;
import p511vw.InterfaceC10841r;

/* JADX INFO: renamed from: pw.q0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8328q0 implements InterfaceC10840q {
    IN(0),
    OUT(1),
    INV(2),
    STAR(3);

    private static InterfaceC10841r internalValueMap = new C7539a(15);
    private final int value;

    EnumC8328q0(int i11) {
        this.value = i11;
    }

    @Override // p511vw.InterfaceC10840q
    /* JADX INFO: renamed from: a */
    public final int mo17401a() {
        return this.value;
    }
}
