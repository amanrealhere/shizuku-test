package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w */
/* JADX INFO: loaded from: classes.dex */
public final class C0407w implements InterfaceC0393r0 {

    /* JADX INFO: renamed from: b */
    public static final C0407w f1748b = new C0407w(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1749a;

    public /* synthetic */ C0407w(int i11) {
        this.f1749a = i11;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0393r0
    /* JADX INFO: renamed from: a */
    public final C0349c1 mo1106a(Class cls) {
        switch (this.f1749a) {
            case 0:
                if (!AbstractC0341a0.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C0349c1) AbstractC0341a0.m888d(cls.asSubclass(AbstractC0341a0.class)).mo892c(EnumC0416z.BUILD_MESSAGE_INFO);
                } catch (Exception e2) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e2);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0393r0
    /* JADX INFO: renamed from: b */
    public final boolean mo1107b(Class cls) {
        switch (this.f1749a) {
            case 0:
                return AbstractC0341a0.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
