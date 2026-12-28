package p295lx;

/* JADX INFO: renamed from: lx.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6974a0 extends AbstractC7004o {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f30049c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6974a0(AbstractC6977b0 abstractC6977b0, int i11) {
        super(abstractC6977b0);
        this.f30049c = i11;
    }

    @Override // p295lx.AbstractC7002n
    /* JADX INFO: renamed from: H0 */
    public final AbstractC7002n mo15121H0(AbstractC6977b0 abstractC6977b0) {
        switch (this.f30049c) {
            case 0:
                return new C6974a0(abstractC6977b0, 0);
            default:
                return new C6974a0(abstractC6977b0, 1);
        }
    }

    @Override // p295lx.AbstractC7002n, p295lx.AbstractC7022x
    /* JADX INFO: renamed from: k0 */
    public final boolean mo15124k0() {
        switch (this.f30049c) {
            case 0:
                return false;
            default:
                return true;
        }
    }
}
