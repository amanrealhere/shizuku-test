package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.d3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1793d3 extends AbstractC1813f {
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
        C1805e3 c1805e3Mo3883d = C1817f3.f7554H.mo3883d();
        try {
            c1805e3Mo3883d.m4009l0(abstractC1957r, c1795d5);
            return c1805e3Mo3883d.mo3894t();
        } catch (C1760a7 e2) {
            c1805e3Mo3883d.mo3894t();
            throw e2;
        } catch (C2015v9 e11) {
            C1760a7 c1760a7M4713a = e11.m4713a();
            c1805e3Mo3883d.mo3894t();
            throw c1760a7M4713a;
        } catch (IOException e12) {
            C1760a7 c1760a7 = new C1760a7(e12.getMessage(), e12);
            c1805e3Mo3883d.mo3894t();
            throw c1760a7;
        }
    }
}
