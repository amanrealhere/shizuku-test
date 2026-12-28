package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.s4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1974s4 extends AbstractC1813f {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2010v4 f8078b;

    public C1974s4(C2010v4 c2010v4) {
        this.f8078b = c2010v4;
    }

    @Override // com.google.protobuf.AbstractC1813f, com.google.protobuf.InterfaceC2026w8
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC1870j8 mo3895a(ByteString byteString, C1795d5 c1795d5) {
        return mo3895a(byteString, c1795d5);
    }

    @Override // com.google.protobuf.AbstractC1813f, com.google.protobuf.InterfaceC2026w8
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ InterfaceC1870j8 mo3896b(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        return mo3896b(abstractC1957r, c1795d5);
    }

    @Override // com.google.protobuf.InterfaceC2026w8
    /* JADX INFO: renamed from: c */
    public final Object mo3897c(AbstractC1957r abstractC1957r, C1795d5 c1795d5) throws C1760a7 {
        C1998u4 c1998u4 = new C1998u4(this.f8078b.f8170b);
        try {
            c1998u4.mo3862I(abstractC1957r, c1795d5);
            return c1998u4.mo3894t();
        } catch (C1760a7 e2) {
            c1998u4.mo3894t();
            throw e2;
        } catch (IOException e11) {
            C1760a7 c1760a7 = new C1760a7(e11.getMessage(), e11);
            c1998u4.mo3894t();
            throw c1760a7;
        }
    }
}
