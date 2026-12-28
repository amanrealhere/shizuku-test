package pw;

import p191hb.C5374f;
import p511vw.InterfaceC10840q;
import p511vw.InterfaceC10841r;

/* JADX INFO: renamed from: pw.c0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8294c0 implements InterfaceC10840q {
    DECLARATION(0),
    FAKE_OVERRIDE(1),
    DELEGATION(2),
    SYNTHESIZED(3);

    private static InterfaceC10841r internalValueMap = new C5374f(15);
    private final int value;

    EnumC8294c0(int i11) {
        this.value = i11;
    }

    @Override // p511vw.InterfaceC10840q
    /* JADX INFO: renamed from: a */
    public final int mo17401a() {
        return this.value;
    }
}
