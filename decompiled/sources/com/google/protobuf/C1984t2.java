package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.t2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1984t2 extends AbstractC1813f {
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
        C1996u2 c1996u2Mo3883d = C2008v2.f8157Q.mo3883d();
        try {
            c1996u2Mo3883d.m4658e0(abstractC1957r, c1795d5);
            return c1996u2Mo3883d.mo3894t();
        } catch (C1760a7 e2) {
            c1996u2Mo3883d.mo3894t();
            throw e2;
        } catch (C2015v9 e11) {
            C1760a7 c1760a7M4713a = e11.m4713a();
            c1996u2Mo3883d.mo3894t();
            throw c1760a7M4713a;
        } catch (IOException e12) {
            C1760a7 c1760a7 = new C1760a7(e12.getMessage(), e12);
            c1996u2Mo3883d.mo3894t();
            throw c1760a7;
        }
    }
}
