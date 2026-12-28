package p382q0;

import androidx.compose.p017ui.layout.AbstractC0302a;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7340w;
import p003a2.AbstractC0016c;
import p003a2.AbstractC0055s0;
import p003a2.C0040l;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0035i0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p104dv.AbstractC4040a;
import p163g0.InterfaceC4952e;
import p163g0.InterfaceC4957g;
import p494v2.C10640a;

/* JADX INFO: renamed from: q0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C8419n implements InterfaceC0035i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8403j f35711a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4952e f35712b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4957g f35713c;

    public C8419n(C8403j c8403j, InterfaceC4952e interfaceC4952e, InterfaceC4957g interfaceC4957g) {
        this.f35711a = c8403j;
        this.f35712b = interfaceC4952e;
        this.f35713c = interfaceC4957g;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 mo56a(InterfaceC0039k0 interfaceC0039k0, List list, long j11) {
        int iM19965h;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC0032h0 interfaceC0032h0 = (InterfaceC0032h0) list.get(i11);
            if (AbstractC6405j.m14274b(AbstractC0302a.m783a(interfaceC0032h0), "navigationIcon")) {
                AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(C10640a.m19958a(j11, 0, 0, 0, 0, 14));
                int size2 = list.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    InterfaceC0032h0 interfaceC0032h1 = (InterfaceC0032h0) list.get(i12);
                    if (AbstractC6405j.m14274b(AbstractC0302a.m783a(interfaceC0032h1), "actionIcons")) {
                        AbstractC0055s0 abstractC0055s0Mo94z2 = interfaceC0032h1.mo94z(C10640a.m19958a(j11, 0, 0, 0, 0, 14));
                        if (C10640a.m19965h(j11) == Integer.MAX_VALUE) {
                            iM19965h = C10640a.m19965h(j11);
                        } else {
                            iM19965h = (C10640a.m19965h(j11) - abstractC0055s0Mo94z.f104a) - abstractC0055s0Mo94z2.f104a;
                            if (iM19965h < 0) {
                                iM19965h = 0;
                            }
                        }
                        int i13 = iM19965h;
                        int size3 = list.size();
                        for (int i14 = 0; i14 < size3; i14++) {
                            InterfaceC0032h0 interfaceC0032h2 = (InterfaceC0032h0) list.get(i14);
                            if (AbstractC6405j.m14274b(AbstractC0302a.m783a(interfaceC0032h2), "title")) {
                                AbstractC0055s0 abstractC0055s0Mo94z3 = interfaceC0032h2.mo94z(C10640a.m19958a(j11, 0, i13, 0, 0, 12));
                                C0040l c0040l = AbstractC0016c.f45b;
                                int iMo107S = abstractC0055s0Mo94z3.mo107S(c0040l) != Integer.MIN_VALUE ? abstractC0055s0Mo94z3.mo107S(c0040l) : 0;
                                getClass();
                                int iM19964g = C10640a.m19964g(j11) == Integer.MAX_VALUE ? C10640a.m19964g(j11) : C10640a.m19964g(j11) + (Float.isNaN(0.0f) ? 0 : AbstractC4040a.m11465b(0.0f));
                                return interfaceC0039k0.mo109U(C10640a.m19965h(j11), iM19964g, C7340w.f30922a, new C8415m(abstractC0055s0Mo94z, iM19964g, abstractC0055s0Mo94z3, this.f35712b, j11, abstractC0055s0Mo94z2, interfaceC0039k0, this.f35713c, iMo107S));
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
