package nc;

import p392qc.C8562c;
import p392qc.C8566g;
import p545x9.AbstractC11828o6;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: nc.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7521a {

    /* JADX INFO: renamed from: a */
    public final int f31412a;

    /* JADX INFO: renamed from: b */
    public final C7527g f31413b;

    /* JADX INFO: renamed from: c */
    public final C8566g f31414c;

    /* JADX INFO: renamed from: d */
    public final int f31415d;

    public C7521a(int i11, C7527g c7527g, C8566g c8566g, int i12) {
        int i13;
        int i14;
        if (i11 < 0) {
            throw new IllegalArgumentException("label < 0");
        }
        try {
            if (c7527g.f36196a) {
                throw new C8562c(null, "mutable instance");
            }
            int length = c7527g.f36185b.length;
            if (length == 0) {
                throw new IllegalArgumentException("insns.size() == 0");
            }
            int i15 = length - 2;
            while (true) {
                if (i15 < 0) {
                    if (((AbstractC7526f) c7527g.m17672d(length - 1)).f31427a.f31444e == 1) {
                        throw new IllegalArgumentException("insns does not end with a branch or throwing instruction");
                    }
                    try {
                        if (c8566g.f36196a) {
                            throw new C8562c(null, "mutable instance");
                        }
                        if (i12 < -1) {
                            throw new IllegalArgumentException("primarySuccessor < -1");
                        }
                        if (i12 >= 0) {
                            int i16 = c8566g.f36194c;
                            if (!c8566g.f36195d) {
                                i13 = 0;
                                while (true) {
                                    if (i13 >= i16) {
                                        i13 = -i16;
                                        break;
                                    } else if (c8566g.f36193b[i13] == i12) {
                                        break;
                                    } else {
                                        i13++;
                                    }
                                }
                            } else {
                                int i17 = -1;
                                i13 = i16;
                                while (i13 > i17 + 1) {
                                    int i18 = ((i13 - i17) >> 1) + i17;
                                    if (i12 <= c8566g.f36193b[i18]) {
                                        i13 = i18;
                                    } else {
                                        i17 = i18;
                                    }
                                }
                                if (i13 != i16) {
                                    i14 = i12 != c8566g.f36193b[i13] ? -i13 : i14;
                                } else {
                                    i14 = -i16;
                                }
                                i13 = i14 - 1;
                            }
                            if (!((i13 >= 0 ? i13 : -1) >= 0)) {
                                throw new IllegalArgumentException("primarySuccessor " + i12 + " not in successors " + c8566g);
                            }
                        }
                        this.f31412a = i11;
                        this.f31413b = c7527g;
                        this.f31414c = c8566g;
                        this.f31415d = i12;
                        return;
                    } catch (NullPointerException unused) {
                        throw new NullPointerException("successors == null");
                    }
                }
                if (((AbstractC7526f) c7527g.m17672d(i15)).f31427a.f31444e != 1) {
                    throw new IllegalArgumentException(AbstractC8471a.m17546g(i15, "insns[", "] is a branch or can throw"));
                }
                i15--;
            }
        } catch (NullPointerException unused2) {
            throw new NullPointerException("insns == null");
        }
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "{" + AbstractC11828o6.m21129b(this.f31412a) + '}';
    }
}
