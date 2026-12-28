package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0372k0 implements InterfaceC0393r0 {

    /* JADX INFO: renamed from: a */
    public InterfaceC0393r0[] f1679a;

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0393r0
    /* JADX INFO: renamed from: a */
    public final C0349c1 mo1106a(Class cls) {
        for (InterfaceC0393r0 interfaceC0393r0 : this.f1679a) {
            if (interfaceC0393r0.mo1107b(cls)) {
                return interfaceC0393r0.mo1106a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0393r0
    /* JADX INFO: renamed from: b */
    public final boolean mo1107b(Class cls) {
        for (InterfaceC0393r0 interfaceC0393r0 : this.f1679a) {
            if (interfaceC0393r0.mo1107b(cls)) {
                return true;
            }
        }
        return false;
    }
}
