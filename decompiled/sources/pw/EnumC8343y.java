package pw;

import p088d9.C3977g;
import p511vw.InterfaceC10840q;
import p511vw.InterfaceC10841r;

/* JADX INFO: renamed from: pw.y */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8343y implements InterfaceC10840q {
    TRUE(0),
    FALSE(1),
    NULL(2);

    private static InterfaceC10841r internalValueMap = new C3977g(15);
    private final int value;

    EnumC8343y(int i11) {
        this.value = i11;
    }

    @Override // p511vw.InterfaceC10840q
    /* JADX INFO: renamed from: a */
    public final int mo17401a() {
        return this.value;
    }
}
