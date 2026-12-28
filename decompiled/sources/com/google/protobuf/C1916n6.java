package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.n6 */
/* JADX INFO: loaded from: classes.dex */
public final class C1916n6 extends AbstractC1813f {

    /* JADX INFO: renamed from: b */
    public final AbstractC1940p6 f7868b;

    public C1916n6(AbstractC1940p6 abstractC1940p6) {
        this.f7868b = abstractC1940p6;
    }

    @Override // com.google.protobuf.InterfaceC2026w8
    /* JADX INFO: renamed from: c */
    public final Object mo3897c(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        return AbstractC1940p6.m4459G(this.f7868b, abstractC1957r, c1795d5);
    }

    @Override // com.google.protobuf.AbstractC1813f
    /* JADX INFO: renamed from: h */
    public final InterfaceC1870j8 mo4025h(byte[] bArr, int i11, C1795d5 c1795d5) throws C1760a7 {
        AbstractC1940p6 abstractC1940p6 = this.f7868b;
        if (i11 == 0) {
            return abstractC1940p6;
        }
        AbstractC1940p6 abstractC1940p6M4465F = abstractC1940p6.m4465F();
        try {
            C2062z8 c2062z8 = C2062z8.f8351c;
            c2062z8.getClass();
            InterfaceC1835g9 interfaceC1835g9M4781a = c2062z8.m4781a(abstractC1940p6M4465F.getClass());
            interfaceC1835g9M4781a.mo4056f(abstractC1940p6M4465F, bArr, 0, i11, new C1849i(c1795d5));
            interfaceC1835g9M4781a.mo4052b(abstractC1940p6M4465F);
            return abstractC1940p6M4465F;
        } catch (C1760a7 e2) {
            if (e2.f7420a) {
                throw new C1760a7(e2.getMessage(), e2);
            }
            throw e2;
        } catch (C2015v9 e11) {
            throw e11.m4713a();
        } catch (IOException e12) {
            if (e12.getCause() instanceof C1760a7) {
                throw ((C1760a7) e12.getCause());
            }
            throw new C1760a7(e12.getMessage(), e12);
        } catch (IndexOutOfBoundsException unused) {
            throw C1760a7.m3918h();
        }
    }
}
