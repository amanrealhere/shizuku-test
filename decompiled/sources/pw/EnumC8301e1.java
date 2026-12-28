package pw;

import p509vt.C10806c;
import p511vw.InterfaceC10840q;
import p511vw.InterfaceC10841r;

/* JADX INFO: renamed from: pw.e1 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8301e1 implements InterfaceC10840q {
    LANGUAGE_VERSION(0),
    COMPILER_VERSION(1),
    API_VERSION(2);

    private static InterfaceC10841r internalValueMap = new C10806c((byte) 0, 15);
    private final int value;

    EnumC8301e1(int i11) {
        this.value = i11;
    }

    @Override // p511vw.InterfaceC10840q
    /* JADX INFO: renamed from: a */
    public final int mo17401a() {
        return this.value;
    }
}
