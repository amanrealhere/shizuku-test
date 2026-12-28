package com.google.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.protobuf.i9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1859i9 implements InterfaceC1765b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7660a = 1;

    /* JADX INFO: renamed from: b */
    public InterfaceC1765b f7661b;

    /* JADX INFO: renamed from: c */
    public boolean f7662c;

    /* JADX INFO: renamed from: d */
    public AbstractC1752a f7663d;

    /* JADX INFO: renamed from: e */
    public AbstractC1777c f7664e;

    public C1859i9(AbstractC1777c abstractC1777c, C2001u7 c2001u7, boolean z9) {
        Charset charset = AbstractC2048y6.f8318a;
        abstractC1777c.getClass();
        this.f7664e = abstractC1777c;
        this.f7661b = c2001u7;
        this.f7662c = z9;
    }

    @Override // com.google.protobuf.InterfaceC1765b
    /* JADX INFO: renamed from: a */
    public final void mo3924a() {
        InterfaceC1765b interfaceC1765b;
        switch (this.f7660a) {
            case 0:
                if (((AbstractC1987t5) this.f7663d) != null) {
                    this.f7664e = null;
                }
                if (this.f7662c && (interfaceC1765b = this.f7661b) != null) {
                    interfaceC1765b.mo3924a();
                    this.f7662c = false;
                    break;
                }
                break;
            default:
                m4141j();
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public AbstractC1777c m4133b() {
        this.f7662c = true;
        return m4137f();
    }

    /* JADX INFO: renamed from: c */
    public AbstractC1880k6 m4134c() {
        this.f7662c = true;
        return m4138g();
    }

    /* JADX INFO: renamed from: d */
    public AbstractC1752a m4135d() {
        if (this.f7663d == null) {
            AbstractC1752a abstractC1752aMo3850B = this.f7664e.mo3850B(this);
            this.f7663d = abstractC1752aMo3850B;
            abstractC1752aMo3850B.mo3863J(this.f7664e);
            this.f7663d.mo3859F();
        }
        return this.f7663d;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC1987t5 m4136e() {
        if (((AbstractC1987t5) this.f7663d) == null) {
            AbstractC1987t5 abstractC1987t5 = (AbstractC1987t5) ((AbstractC1880k6) this.f7664e).mo3850B(this);
            this.f7663d = abstractC1987t5;
            abstractC1987t5.mo3863J((AbstractC1880k6) this.f7664e);
            ((AbstractC1987t5) this.f7663d).f8108c = true;
        }
        return (AbstractC1987t5) this.f7663d;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC1777c m4137f() {
        if (this.f7664e == null) {
            this.f7664e = this.f7663d.mo3894t();
        }
        return this.f7664e;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC1880k6 m4138g() {
        if (((AbstractC1880k6) this.f7664e) == null) {
            this.f7664e = (AbstractC1880k6) ((AbstractC1987t5) this.f7663d).mo3894t();
        }
        return (AbstractC1880k6) this.f7664e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    /* JADX INFO: renamed from: h */
    public void m4139h(AbstractC1777c abstractC1777c) {
        if (this.f7663d == null) {
            AbstractC1777c abstractC1777c2 = this.f7664e;
            if (abstractC1777c2 == abstractC1777c2.mo3881a()) {
                this.f7664e = abstractC1777c;
            } else {
                m4135d().mo3863J(abstractC1777c);
            }
        } else {
            m4135d().mo3863J(abstractC1777c);
        }
        m4141j();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public void m4140i(AbstractC1880k6 abstractC1880k6) {
        InterfaceC1765b interfaceC1765b;
        if (((AbstractC1987t5) this.f7663d) == null) {
            AbstractC1777c abstractC1777c = (AbstractC1880k6) this.f7664e;
            if (abstractC1777c == abstractC1777c.mo3881a()) {
                this.f7664e = abstractC1880k6;
            } else {
                m4136e().mo3863J(abstractC1880k6);
            }
        } else {
            m4136e().mo3863J(abstractC1880k6);
        }
        if (((AbstractC1987t5) this.f7663d) != null) {
            this.f7664e = null;
        }
        if (!this.f7662c || (interfaceC1765b = this.f7661b) == null) {
            return;
        }
        interfaceC1765b.mo3924a();
        this.f7662c = false;
    }

    /* JADX INFO: renamed from: j */
    public void m4141j() {
        InterfaceC1765b interfaceC1765b;
        if (this.f7663d != null) {
            this.f7664e = null;
        }
        if (!this.f7662c || (interfaceC1765b = this.f7661b) == null) {
            return;
        }
        interfaceC1765b.mo3924a();
        this.f7662c = false;
    }

    /* JADX INFO: renamed from: k */
    public void m4142k(AbstractC1777c abstractC1777c) {
        Charset charset = AbstractC2048y6.f8318a;
        abstractC1777c.getClass();
        this.f7664e = abstractC1777c;
        AbstractC1752a abstractC1752a = this.f7663d;
        if (abstractC1752a != null) {
            abstractC1752a.mo3856B();
            this.f7663d = null;
        }
        m4141j();
    }

    public C1859i9(AbstractC1880k6 abstractC1880k6, C2001u7 c2001u7, boolean z9) {
        Charset charset = AbstractC2048y6.f8318a;
        abstractC1880k6.getClass();
        this.f7664e = abstractC1880k6;
        this.f7661b = c2001u7;
        this.f7662c = z9;
    }
}
