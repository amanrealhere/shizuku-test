package p511vw;

/* JADX INFO: renamed from: vw.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C10837n implements Comparable {

    /* JADX INFO: renamed from: a */
    public final int f43159a;

    /* JADX INFO: renamed from: b */
    public final EnumC10834l0 f43160b;

    /* JADX INFO: renamed from: c */
    public final boolean f43161c;

    public C10837n(int i11, EnumC10834l0 enumC10834l0, boolean z9) {
        this.f43159a = i11;
        this.f43160b = enumC10834l0;
        this.f43161c = z9;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f43159a - ((C10837n) obj).f43159a;
    }
}
