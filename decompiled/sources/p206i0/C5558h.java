package p206i0;

import p143f9.C4679l;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: i0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C5558h {

    /* JADX INFO: renamed from: a */
    public final int f25460a;

    /* JADX INFO: renamed from: b */
    public final int f25461b;

    /* JADX INFO: renamed from: c */
    public final C4679l f25462c;

    public C5558h(int i11, int i12, C4679l c4679l) {
        this.f25460a = i11;
        this.f25461b = i12;
        this.f25462c = c4679l;
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "startIndex should be >= 0, but was ").toString());
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "size should be >0, but was ").toString());
        }
    }
}
