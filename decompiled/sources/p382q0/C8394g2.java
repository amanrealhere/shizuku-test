package p382q0;

import androidx.compose.p017ui.layout.AbstractC0302a;
import java.util.List;
import java.util.NoSuchElementException;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0035i0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p104dv.AbstractC4040a;
import p494v2.C10640a;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: q0.g2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8394g2 implements InterfaceC0035i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8418m2 f35585a;

    public C8394g2(C8418m2 c8418m2) {
        this.f35585a = c8418m2;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 mo56a(InterfaceC0039k0 interfaceC0039k0, List list, long j11) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC0032h0 interfaceC0032h0 = (InterfaceC0032h0) list.get(i11);
            if (AbstractC0302a.m783a(interfaceC0032h0) == EnumC8457w1.THUMB) {
                AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(j11);
                int size2 = list.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    InterfaceC0032h0 interfaceC0032h1 = (InterfaceC0032h0) list.get(i12);
                    if (AbstractC0302a.m783a(interfaceC0032h1) == EnumC8457w1.TRACK) {
                        AbstractC0055s0 abstractC0055s0Mo94z2 = interfaceC0032h1.mo94z(C10640a.m19958a(AbstractC12324ba.m21855j(-abstractC0055s0Mo94z.f104a, j11, 0), 0, 0, 0, 0, 11));
                        int i13 = abstractC0055s0Mo94z.f104a + abstractC0055s0Mo94z2.f104a;
                        int iMax = Math.max(abstractC0055s0Mo94z2.f105b, abstractC0055s0Mo94z.f105b);
                        float f11 = abstractC0055s0Mo94z2.f105b;
                        C8418m2 c8418m2 = this.f35585a;
                        c8418m2.f35703g.m18964g(f11);
                        c8418m2.f35701e.m18966g(i13);
                        return interfaceC0039k0.mo109U(i13, iMax, C7340w.f30922a, new C8390f2(abstractC0055s0Mo94z2, abstractC0055s0Mo94z.f104a / 2, (iMax - abstractC0055s0Mo94z2.f105b) / 2, abstractC0055s0Mo94z, AbstractC4040a.m11465b(c8418m2.m17512b() * abstractC0055s0Mo94z2.f104a), (iMax - abstractC0055s0Mo94z.f105b) / 2));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
