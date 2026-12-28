package p578y9;

import p522w9.AbstractC11326u;

/* JADX INFO: renamed from: y9.g */
/* JADX INFO: loaded from: classes.dex */
public final class C12403g extends AbstractC11326u {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f46680f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C12456j f46681s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12403g(C12456j c12456j, int i11) {
        super(c12456j);
        this.f46680f = i11;
        this.f46681s = c12456j;
    }

    @Override // p522w9.AbstractC11326u
    /* JADX INFO: renamed from: a */
    public final Object mo20543a(int i11) {
        int i12 = this.f46680f;
        C12456j c12456j = this.f46681s;
        switch (i12) {
            case 0:
                Object obj = C12456j.f46748M;
                return c12456j.m21969b()[i11];
            case 1:
                return new C12439i(c12456j, i11);
            default:
                Object obj2 = C12456j.f46748M;
                return c12456j.m21970c()[i11];
        }
    }
}
