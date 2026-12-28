package p522w9;

/* JADX INFO: renamed from: w9.r */
/* JADX INFO: loaded from: classes.dex */
public final class C11271r extends AbstractC11326u {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f44135f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C11380x f44136s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11271r(C11380x c11380x, int i11) {
        super(c11380x);
        this.f44135f = i11;
        this.f44136s = c11380x;
    }

    @Override // p522w9.AbstractC11326u
    /* JADX INFO: renamed from: a */
    public final Object mo20543a(int i11) {
        int i12 = this.f44135f;
        C11380x c11380x = this.f44136s;
        switch (i12) {
            case 0:
                Object obj = C11380x.f44253M;
                return c11380x.m20641b()[i11];
            case 1:
                return new C11344v(c11380x, i11);
            default:
                Object obj2 = C11380x.f44253M;
                return c11380x.m20642c()[i11];
        }
    }
}
