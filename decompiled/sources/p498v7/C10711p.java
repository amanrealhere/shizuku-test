package p498v7;

/* JADX INFO: renamed from: v7.p */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C10711p implements InterfaceC10716u {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42732a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10718w f42733b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f42734c;

    public /* synthetic */ C10711p(C10718w c10718w, int i11, int i12) {
        this.f42732a = i12;
        this.f42733b = c10718w;
        this.f42734c = i11;
    }

    @Override // p498v7.InterfaceC10716u
    public final void run() {
        switch (this.f42732a) {
            case 0:
                this.f42733b.m20054o(this.f42734c);
                break;
            case 1:
                this.f42733b.m20057r(this.f42734c);
                break;
            default:
                this.f42733b.m20053n(this.f42734c);
                break;
        }
    }
}
