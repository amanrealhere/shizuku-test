package g00;

import b50.AbstractC1064d;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8805x0;

/* JADX INFO: renamed from: g00.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5007k extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C8805x0 f23597a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6005h f23598b;

    /* JADX INFO: renamed from: c */
    public AbstractC6013p f23599c;

    public C5007k(AbstractC6005h abstractC6005h, byte[] bArr) {
        this.f23598b = abstractC6005h;
        this.f23597a = new C8805x0(AbstractC1064d.m2647h(bArr));
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f23597a;
    }

    /* JADX INFO: renamed from: q */
    public final synchronized AbstractC6013p m12423q() {
        try {
            if (this.f23599c == null) {
                this.f23599c = this.f23598b.m13765g(this.f23597a.f36714a).m13816p();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f23599c;
    }

    public C5007k(AbstractC6013p abstractC6013p, boolean z9) {
        this.f23599c = abstractC6013p.m13816p();
        this.f23597a = new C8805x0(abstractC6013p.m13810h(z9));
    }
}
