package p498v7;

/* JADX INFO: renamed from: v7.s */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C10714s implements InterfaceC10716u {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10718w f42742a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f42743b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f42744c;

    public /* synthetic */ C10714s(C10718w c10718w, int i11, int i12) {
        this.f42742a = c10718w;
        this.f42743b = i11;
        this.f42744c = i12;
    }

    @Override // p498v7.InterfaceC10716u
    public final void run() {
        C10718w c10718w = this.f42742a;
        C10703i c10703i = c10718w.f42763a;
        int i11 = this.f42743b;
        int i12 = this.f42744c;
        if (c10703i == null) {
            c10718w.f42780s.add(new C10714s(c10718w, i11, i12));
        } else {
            c10718w.f42764b.m12847k(i11, i12 + 0.99f);
        }
    }
}
