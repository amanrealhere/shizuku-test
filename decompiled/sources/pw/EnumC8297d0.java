package pw;

import p263kd.C6359a;
import p511vw.InterfaceC10840q;
import p511vw.InterfaceC10841r;

/* JADX INFO: renamed from: pw.d0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8297d0 implements InterfaceC10840q {
    FINAL(0),
    OPEN(1),
    ABSTRACT(2),
    SEALED(3);

    private static InterfaceC10841r internalValueMap = new C6359a(15);
    private final int value;

    EnumC8297d0(int i11) {
        this.value = i11;
    }

    @Override // p511vw.InterfaceC10840q
    /* JADX INFO: renamed from: a */
    public final int mo17401a() {
        return this.value;
    }
}
