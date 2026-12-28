package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1813f implements InterfaceC2026w8 {

    /* JADX INFO: renamed from: a */
    public static final C1795d5 f7553a = C1795d5.m3988a();

    /* JADX INFO: renamed from: d */
    public static void m4021d(InterfaceC1870j8 interfaceC1870j8) throws C1760a7 {
        if (interfaceC1870j8 == null || interfaceC1870j8.mo3882b()) {
        } else {
            throw (interfaceC1870j8 instanceof AbstractC1801e ? ((AbstractC1801e) interfaceC1870j8).mo3955w() : new C2015v9()).m4713a();
        }
    }

    @Override // com.google.protobuf.InterfaceC2026w8
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1870j8 mo3895a(ByteString byteString, C1795d5 c1795d5) throws C1760a7 {
        AbstractC1957r abstractC1957rMo3847x = byteString.mo3847x();
        InterfaceC1870j8 interfaceC1870j8 = (InterfaceC1870j8) mo3897c(abstractC1957rMo3847x, c1795d5);
        abstractC1957rMo3847x.mo4368a(0);
        m4021d(interfaceC1870j8);
        return interfaceC1870j8;
    }

    @Override // com.google.protobuf.InterfaceC2026w8
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1870j8 mo3896b(AbstractC1957r abstractC1957r, C1795d5 c1795d5) throws C1760a7 {
        InterfaceC1870j8 interfaceC1870j8 = (InterfaceC1870j8) mo3897c(abstractC1957r, c1795d5);
        m4021d(interfaceC1870j8);
        return interfaceC1870j8;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC1870j8 m4024g(byte[] bArr, C1795d5 c1795d5) throws C1760a7 {
        InterfaceC1870j8 interfaceC1870j8Mo4025h = mo4025h(bArr, bArr.length, c1795d5);
        m4021d(interfaceC1870j8Mo4025h);
        return interfaceC1870j8Mo4025h;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC1870j8 mo4025h(byte[] bArr, int i11, C1795d5 c1795d5) throws C1760a7 {
        C1921o c1921oM4544h = AbstractC1957r.m4544h(bArr, 0, i11, false);
        InterfaceC1870j8 interfaceC1870j8 = (InterfaceC1870j8) mo3897c(c1921oM4544h, c1795d5);
        c1921oM4544h.mo4368a(0);
        return interfaceC1870j8;
    }
}
