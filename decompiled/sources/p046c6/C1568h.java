package p046c6;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: c6.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1568h implements Comparable {

    /* JADX INFO: renamed from: a */
    public final int f6412a;

    /* JADX INFO: renamed from: b */
    public final int f6413b;

    /* JADX INFO: renamed from: c */
    public final String f6414c;

    /* JADX INFO: renamed from: d */
    public final String f6415d;

    public C1568h(int i11, int i12, String from, String to) {
        AbstractC6405j.m14278f(from, "from");
        AbstractC6405j.m14278f(to, "to");
        this.f6412a = i11;
        this.f6413b = i12;
        this.f6414c = from;
        this.f6415d = to;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1568h other = (C1568h) obj;
        AbstractC6405j.m14278f(other, "other");
        int i11 = this.f6412a - other.f6412a;
        return i11 == 0 ? this.f6413b - other.f6413b : i11;
    }
}
