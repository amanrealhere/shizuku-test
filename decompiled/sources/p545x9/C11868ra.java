package p545x9;

import p578y9.AbstractC12721xc;

/* JADX INFO: renamed from: x9.ra */
/* JADX INFO: loaded from: classes.dex */
public final class C11868ra extends AbstractC11880sa {

    /* JADX INFO: renamed from: c */
    public final transient int f45444c;

    /* JADX INFO: renamed from: d */
    public final transient int f45445d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC11880sa f45446e;

    public C11868ra(AbstractC11880sa abstractC11880sa, int i11, int i12) {
        this.f45446e = abstractC11880sa;
        this.f45444c = i11;
        this.f45445d = i12;
    }

    @Override // p545x9.AbstractC11783k9
    /* JADX INFO: renamed from: f */
    public final int mo21094f() {
        return this.f45446e.mo21095h() + this.f45444c + this.f45445d;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12721xc.m22237a(i11, this.f45445d);
        return this.f45446e.get(i11 + this.f45444c);
    }

    @Override // p545x9.AbstractC11783k9
    /* JADX INFO: renamed from: h */
    public final int mo21095h() {
        return this.f45446e.mo21095h() + this.f45444c;
    }

    @Override // p545x9.AbstractC11783k9
    /* JADX INFO: renamed from: j */
    public final Object[] mo21096j() {
        return this.f45446e.mo21096j();
    }

    @Override // p545x9.AbstractC11880sa, java.util.List
    /* JADX INFO: renamed from: k */
    public final AbstractC11880sa subList(int i11, int i12) {
        AbstractC12721xc.m22238b(i11, i12, this.f45445d);
        int i13 = this.f45444c;
        return this.f45446e.subList(i11 + i13, i12 + i13);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45445d;
    }
}
