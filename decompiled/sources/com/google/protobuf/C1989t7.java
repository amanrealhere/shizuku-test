package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.t7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1989t7 implements InterfaceC1846h8 {

    /* JADX INFO: renamed from: a */
    public InterfaceC1846h8[] f8110a;

    @Override // com.google.protobuf.InterfaceC1846h8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1834g8 mo4076a(Class cls) {
        for (InterfaceC1846h8 interfaceC1846h8 : this.f8110a) {
            if (interfaceC1846h8.mo4077b(cls)) {
                return interfaceC1846h8.mo4076a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.protobuf.InterfaceC1846h8
    /* JADX INFO: renamed from: b */
    public final boolean mo4077b(Class cls) {
        for (InterfaceC1846h8 interfaceC1846h8 : this.f8110a) {
            if (interfaceC1846h8.mo4077b(cls)) {
                return true;
            }
        }
        return false;
    }
}
