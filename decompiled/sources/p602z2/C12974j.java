package p602z2;

/* JADX INFO: renamed from: z2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C12974j extends AbstractC12971g {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C12975k f47977H;

    public C12974j(C12975k c12975k) {
        this.f47977H = c12975k;
    }

    @Override // p602z2.AbstractC12971g
    /* JADX INFO: renamed from: f */
    public final String mo22511f() {
        C12972h c12972h = (C12972h) this.f47977H.f47978a.get();
        if (c12972h == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + c12972h.f47973a + "]";
    }
}
