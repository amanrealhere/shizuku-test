package pw;

import p500v9.C10736h;
import p511vw.InterfaceC10840q;
import p511vw.InterfaceC10841r;

/* JADX INFO: renamed from: pw.d1 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8298d1 implements InterfaceC10840q {
    WARNING(0),
    ERROR(1),
    HIDDEN(2);

    private static InterfaceC10841r internalValueMap = new C10736h(15);
    private final int value;

    EnumC8298d1(int i11) {
        this.value = i11;
    }

    @Override // p511vw.InterfaceC10840q
    /* JADX INFO: renamed from: a */
    public final int mo17401a() {
        return this.value;
    }
}
