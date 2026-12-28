package pw;

import p457t9.C9781v;
import p511vw.InterfaceC10840q;
import p511vw.InterfaceC10841r;

/* JADX INFO: renamed from: pw.x0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8342x0 implements InterfaceC10840q {
    IN(0),
    OUT(1),
    INV(2);

    private static InterfaceC10841r internalValueMap = new C9781v();
    private final int value;

    EnumC8342x0(int i11) {
        this.value = i11;
    }

    @Override // p511vw.InterfaceC10840q
    /* JADX INFO: renamed from: a */
    public final int mo17401a() {
        return this.value;
    }
}
