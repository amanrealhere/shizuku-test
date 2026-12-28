package p279l6;

/* JADX INFO: renamed from: l6.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6621a0 extends AbstractC6652v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28924a;

    /* JADX INFO: renamed from: b */
    public AbstractC6651u f28925b;

    public /* synthetic */ C6621a0() {
        this.f28924a = 1;
    }

    @Override // p279l6.AbstractC6652v, p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: a */
    public void mo5666a(AbstractC6651u abstractC6651u) {
        switch (this.f28924a) {
            case 1:
                C6623b0 c6623b0 = (C6623b0) this.f28925b;
                if (!c6623b0.f28931z2) {
                    c6623b0.m14731U();
                    c6623b0.f28931z2 = true;
                }
                break;
        }
    }

    @Override // p279l6.AbstractC6652v, p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: b */
    public void mo5667b(AbstractC6651u abstractC6651u) {
        switch (this.f28924a) {
            case 1:
                C6623b0 c6623b0 = (C6623b0) this.f28925b;
                int i11 = c6623b0.f28930y2 - 1;
                c6623b0.f28930y2 = i11;
                if (i11 == 0) {
                    c6623b0.f28931z2 = false;
                    c6623b0.m14736p();
                }
                abstractC6651u.mo14687J(this);
                break;
            case 2:
                this.f28925b.mo14690M();
                abstractC6651u.mo14687J(this);
                break;
        }
    }

    @Override // p279l6.AbstractC6652v, p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: g */
    public void mo5670g(AbstractC6651u abstractC6651u) {
        switch (this.f28924a) {
            case 0:
                C6623b0 c6623b0 = (C6623b0) this.f28925b;
                c6623b0.f28928w2.remove(abstractC6651u);
                if (!c6623b0.mo14683A()) {
                    c6623b0.m14730G(c6623b0, InterfaceC6650t.f28997G0, false);
                    c6623b0.f29020j2 = true;
                    c6623b0.m14730G(c6623b0, InterfaceC6650t.f28996F0, false);
                }
                break;
        }
    }

    public /* synthetic */ C6621a0(AbstractC6651u abstractC6651u, int i11) {
        this.f28924a = i11;
        this.f28925b = abstractC6651u;
    }
}
