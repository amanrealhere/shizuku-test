package pw;

import p088d9.C3977g;
import p511vw.InterfaceC10840q;
import p511vw.InterfaceC10841r;

/* JADX INFO: renamed from: pw.h1 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8310h1 implements InterfaceC10840q {
    INTERNAL(0),
    PRIVATE(1),
    PROTECTED(2),
    PUBLIC(3),
    PRIVATE_TO_THIS(4),
    LOCAL(5);

    private static InterfaceC10841r internalValueMap = new C3977g(16);
    private final int value;

    EnumC8310h1(int i11) {
        this.value = i11;
    }

    @Override // p511vw.InterfaceC10840q
    /* JADX INFO: renamed from: a */
    public final int mo17401a() {
        return this.value;
    }
}
