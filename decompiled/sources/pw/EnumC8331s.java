package pw;

import p500v9.C10736h;
import p511vw.InterfaceC10840q;
import p511vw.InterfaceC10841r;

/* JADX INFO: renamed from: pw.s */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8331s implements InterfaceC10840q {
    RETURNS_CONSTANT(0),
    CALLS(1),
    RETURNS_NOT_NULL(2);

    private static InterfaceC10841r internalValueMap = new C10736h(14);
    private final int value;

    EnumC8331s(int i11) {
        this.value = i11;
    }

    @Override // p511vw.InterfaceC10840q
    /* JADX INFO: renamed from: a */
    public final int mo17401a() {
        return this.value;
    }
}
