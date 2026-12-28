package kn;

import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.AbstractC1777c;
import com.google.protobuf.AbstractC1789d;
import com.google.protobuf.AbstractC1952q6;
import com.google.protobuf.AbstractC1957r;
import com.google.protobuf.C1757a4;
import com.google.protobuf.C1760a7;
import com.google.protobuf.C1776ba;
import com.google.protobuf.C1795d5;
import com.google.protobuf.C1964r6;
import com.google.protobuf.InterfaceC1858i8;
import com.google.protobuf.InterfaceC1870j8;

/* JADX INFO: renamed from: kn.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6376b extends AbstractC1952q6 {

    /* JADX INFO: renamed from: H */
    public String f28104H;

    /* JADX INFO: renamed from: s */
    public int f28105s;

    public C6376b() {
        super(null);
        this.f28104H = "";
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C6377c) {
            m14229r0((C6377c) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m14230s0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m14230s0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C6377c) {
            m14229r0((C6377c) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5, com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: L */
    public final AbstractC1752a mo3865L(C1776ba c1776ba) {
        super.mo3865L(c1776ba);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5, com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: Q */
    public final AbstractC1752a mo3869Q(C1776ba c1776ba) {
        this.f8109d = c1776ba;
        m4634Z();
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C6377c.f28106f;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C6377c c6377cMo3894t = mo3894t();
        if (c6377cMo3894t.mo3882b()) {
            return c6377cMo3894t;
        }
        throw AbstractC1752a.m3854N(c6377cMo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC6382h.f28123a;
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: m0 */
    public final C1964r6 mo3889V() {
        C1964r6 c1964r6 = AbstractC6382h.f28124b;
        c1964r6.m4560d(C6377c.class, C6376b.class);
        return c1964r6;
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: n0 */
    public final AbstractC1952q6 mo3865L(C1776ba c1776ba) {
        super.mo3865L(c1776ba);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1952q6
    /* JADX INFO: renamed from: p0 */
    public final AbstractC1952q6 mo3869Q(C1776ba c1776ba) {
        this.f8109d = c1776ba;
        m4634Z();
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public final C6377c mo3894t() {
        C6377c c6377c = new C6377c(this);
        c6377c.f28108d = "";
        c6377c.f28109e = (byte) -1;
        int i11 = this.f28105s;
        if (i11 != 0 && (i11 & 1) != 0) {
            c6377c.f28108d = this.f28104H;
        }
        m4633Y();
        return c6377c;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m14229r0(C6377c c6377c) {
        if (c6377c == C6377c.f28106f) {
            return;
        }
        if (!c6377c.m14231R().isEmpty()) {
            this.f28104H = c6377c.f28108d;
            this.f28105s |= 1;
            m4634Z();
        }
        super.mo3865L(c6377c.f7740b);
        m4634Z();
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m14230s0(abstractC1957r, c1795d5);
        return this;
    }

    /* JADX INFO: renamed from: s0 */
    public final void m14230s0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            this.f28104H = abstractC1957r.mo4357C();
                            this.f28105s |= 1;
                        } else if (!m4667g0(abstractC1957r, c1795d5, iMo4358D)) {
                        }
                    }
                    z9 = true;
                } catch (C1760a7 e2) {
                    throw e2.m3919i();
                }
            } catch (Throwable th2) {
                m4634Z();
                throw th2;
            }
        }
        m4634Z();
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C6377c c6377cMo3894t = mo3894t();
        if (c6377cMo3894t.mo3882b()) {
            return c6377cMo3894t;
        }
        throw AbstractC1752a.m3854N(c6377cMo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C6377c.f28106f;
    }
}
