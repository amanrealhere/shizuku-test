package pw;

import p509vt.C10806c;
import p511vw.InterfaceC10840q;
import p511vw.InterfaceC10841r;

/* JADX INFO: renamed from: pw.t */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8333t implements InterfaceC10840q {
    AT_MOST_ONCE(0),
    EXACTLY_ONCE(1),
    AT_LEAST_ONCE(2);

    private static InterfaceC10841r internalValueMap = new C10806c(0, 14);
    private final int value;

    EnumC8333t(int i11) {
        this.value = i11;
    }

    @Override // p511vw.InterfaceC10840q
    /* JADX INFO: renamed from: a */
    public final int mo17401a() {
        return this.value;
    }
}
