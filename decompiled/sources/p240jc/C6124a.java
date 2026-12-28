package p240jc;

import p342oc.C7873u;

/* JADX INFO: renamed from: jc.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6124a implements Comparable {

    /* JADX INFO: renamed from: a */
    public final C7873u f27239a;

    /* JADX INFO: renamed from: b */
    public final int f27240b;

    public C6124a(C7873u c7873u, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("handler < 0");
        }
        this.f27240b = i11;
        this.f27239a = c7873u;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C6124a c6124a) {
        int i11 = c6124a.f27240b;
        int i12 = this.f27240b;
        if (i12 < i11) {
            return -1;
        }
        if (i12 > i11) {
            return 1;
        }
        return this.f27239a.compareTo(c6124a.f27239a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C6124a) && compareTo((C6124a) obj) == 0;
    }

    public final int hashCode() {
        return this.f27239a.hashCode() + (this.f27240b * 31);
    }
}
