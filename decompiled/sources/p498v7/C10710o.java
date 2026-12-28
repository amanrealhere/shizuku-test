package p498v7;

/* JADX INFO: renamed from: v7.o */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C10710o implements InterfaceC10716u {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42729a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C10718w f42730b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f42731c;

    public /* synthetic */ C10710o(C10718w c10718w, String str, int i11) {
        this.f42729a = i11;
        this.f42730b = c10718w;
        this.f42731c = str;
    }

    @Override // p498v7.InterfaceC10716u
    public final void run() {
        switch (this.f42729a) {
            case 0:
                this.f42730b.m20056q(this.f42731c);
                break;
            case 1:
                this.f42730b.m20055p(this.f42731c);
                break;
            default:
                this.f42730b.m20058s(this.f42731c);
                break;
        }
    }
}
