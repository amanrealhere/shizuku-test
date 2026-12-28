package a50;

import rw.C9240b;

/* JADX INFO: renamed from: a50.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0117d {

    /* JADX INFO: renamed from: a */
    public final int f303a;

    /* JADX INFO: renamed from: b */
    public final int f304b;

    public /* synthetic */ AbstractC0117d(int i11, int i12) {
        this.f303a = i11;
        this.f304b = i12;
    }

    /* JADX INFO: renamed from: a */
    public static C9240b m334a(AbstractC0117d abstractC0117d) {
        return new C9240b(abstractC0117d.f303a + abstractC0117d.f304b, 1);
    }

    /* JADX INFO: renamed from: b */
    public static C9240b m335b() {
        return new C9240b(0, 1);
    }

    /* JADX INFO: renamed from: c */
    public abstract short[] mo336c(int i11, byte[] bArr);

    /* JADX INFO: renamed from: d */
    public abstract Object mo337d(int i11);
}
