package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.l6 */
/* JADX INFO: loaded from: classes.dex */
public final class C1892l6 implements InterfaceC1846h8 {

    /* JADX INFO: renamed from: b */
    public static final C1892l6 f7798b = new C1892l6(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7799a;

    public /* synthetic */ C1892l6(int i11) {
        this.f7799a = i11;
    }

    @Override // com.google.protobuf.InterfaceC1846h8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1834g8 mo4076a(Class cls) {
        switch (this.f7799a) {
            case 0:
                if (!AbstractC1940p6.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (InterfaceC1834g8) AbstractC1940p6.m4461z(cls.asSubclass(AbstractC1940p6.class)).mo4467y(EnumC1928o6.BUILD_MESSAGE_INFO);
                } catch (Exception e2) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e2);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.protobuf.InterfaceC1846h8
    /* JADX INFO: renamed from: b */
    public final boolean mo4077b(Class cls) {
        switch (this.f7799a) {
            case 0:
                return AbstractC1940p6.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
