package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.n3 */
/* JADX INFO: loaded from: classes.dex */
public final class C1913n3 extends AbstractC1987t5 {

    /* JADX INFO: renamed from: e */
    public int f7859e;

    /* JADX INFO: renamed from: f */
    public List f7860f;

    public C1913n3() {
        super(null);
        this.f7860f = Collections.EMPTY_LIST;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: G */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1961r3) {
            m4326d0((C1961r3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: H */
    public final /* bridge */ /* synthetic */ AbstractC1752a mo3862I(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4327e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: I */
    public final /* bridge */ /* synthetic */ AbstractC1789d mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4327e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: J */
    public final AbstractC1752a mo3863J(AbstractC1777c abstractC1777c) {
        if (abstractC1777c instanceof C1961r3) {
            m4326d0((C1961r3) abstractC1777c);
            return this;
        }
        super.mo3863J(abstractC1777c);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1987t5
    /* JADX INFO: renamed from: V */
    public final C1856i6 mo3889V() {
        C1856i6 c1856i6 = AbstractC2045y3.f8291f0;
        c1856i6.mo4132c(C1961r3.class, C1913n3.class);
        return c1856i6;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final AbstractC1777c mo3881a() {
        return C1961r3.f8040e;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: build */
    public final InterfaceC1870j8 mo3874z() {
        C1961r3 c1961r3Mo3894t = mo3894t();
        if (c1961r3Mo3894t.mo3882b()) {
            return c1961r3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1961r3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final C1961r3 mo3894t() {
        C1961r3 c1961r3 = new C1961r3(this);
        c1961r3.f8043d = (byte) -1;
        if ((this.f7859e & 1) != 0) {
            this.f7860f = Collections.unmodifiableList(this.f7860f);
            this.f7859e &= -2;
        }
        c1961r3.f8042c = this.f7860f;
        m4633Y();
        return c1961r3;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4326d0(C1961r3 c1961r3) {
        if (c1961r3 == C1961r3.f8040e) {
            return;
        }
        if (!c1961r3.f8042c.isEmpty()) {
            if (this.f7860f.isEmpty()) {
                this.f7860f = c1961r3.f8042c;
                this.f7859e &= -2;
            } else {
                if ((this.f7859e & 1) == 0) {
                    this.f7860f = new ArrayList(this.f7860f);
                    this.f7859e |= 1;
                }
                this.f7860f.addAll(c1961r3.f8042c);
            }
            m4634Z();
        }
        mo3865L(c1961r3.f7740b);
        m4634Z();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4327e0(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        c1795d5.getClass();
        boolean z9 = false;
        while (!z9) {
            try {
                try {
                    int iMo4358D = abstractC1957r.mo4358D();
                    if (iMo4358D != 0) {
                        if (iMo4358D == 10) {
                            C1949q3 c1949q3 = (C1949q3) abstractC1957r.mo4384u(C1949q3.f7979Y, c1795d5);
                            if ((this.f7859e & 1) == 0) {
                                this.f7860f = new ArrayList(this.f7860f);
                                this.f7859e = 1 | this.f7859e;
                            }
                            this.f7860f.add(c1949q3);
                        } else if (!mo3858E().m4747A(iMo4358D, abstractC1957r)) {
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

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: g */
    public final C1757a4 mo3893g() {
        return AbstractC2045y3.f8289e0;
    }

    @Override // com.google.protobuf.AbstractC1752a, com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        m4327e0(abstractC1957r, c1795d5);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: z */
    public final AbstractC1777c mo3874z() {
        C1961r3 c1961r3Mo3894t = mo3894t();
        if (c1961r3Mo3894t.mo3882b()) {
            return c1961r3Mo3894t;
        }
        throw AbstractC1752a.m3854N(c1961r3Mo3894t);
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return C1961r3.f8040e;
    }
}
