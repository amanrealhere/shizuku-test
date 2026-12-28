package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.aa */
/* JADX INFO: loaded from: classes.dex */
public final class C1763aa extends AbstractC1813f {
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
        int iMo4358D;
        C2039x9 c2039x9M3946j = C1776ba.m3946j();
        do {
            try {
                iMo4358D = abstractC1957r.mo4358D();
                if (iMo4358D == 0) {
                    break;
                }
            } catch (C1760a7 e2) {
                c2039x9M3946j.mo3874z();
                throw e2;
            } catch (IOException e11) {
                C1760a7 c1760a7 = new C1760a7(e11.getMessage(), e11);
                c2039x9M3946j.mo3874z();
                throw c1760a7;
            }
        } while (c2039x9M3946j.m4747A(iMo4358D, abstractC1957r));
        return c2039x9M3946j.mo3874z();
    }
}
