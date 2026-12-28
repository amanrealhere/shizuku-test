package p537x;

import java.util.Iterator;

/* JADX INFO: renamed from: x.b */
/* JADX INFO: loaded from: classes.dex */
public final class C11577b extends AbstractC11580e implements Iterator {

    /* JADX INFO: renamed from: a */
    public C11578c f44804a;

    /* JADX INFO: renamed from: b */
    public C11578c f44805b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f44806c;

    public C11577b(C11578c c11578c, C11578c c11578c2, int i11) {
        this.f44806c = i11;
        this.f44804a = c11578c2;
        this.f44805b = c11578c;
    }

    @Override // p537x.AbstractC11580e
    /* JADX INFO: renamed from: a */
    public final void mo20851a(C11578c c11578c) {
        C11578c c11578c2;
        C11578c c11578cM20852b = null;
        if (this.f44804a == c11578c && c11578c == this.f44805b) {
            this.f44805b = null;
            this.f44804a = null;
        }
        C11578c c11578c3 = this.f44804a;
        if (c11578c3 == c11578c) {
            switch (this.f44806c) {
                case 0:
                    c11578c2 = c11578c3.f44810d;
                    break;
                default:
                    c11578c2 = c11578c3.f44809c;
                    break;
            }
            this.f44804a = c11578c2;
        }
        C11578c c11578c4 = this.f44805b;
        if (c11578c4 == c11578c) {
            C11578c c11578c5 = this.f44804a;
            if (c11578c4 != c11578c5 && c11578c5 != null) {
                c11578cM20852b = m20852b(c11578c4);
            }
            this.f44805b = c11578cM20852b;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C11578c m20852b(C11578c c11578c) {
        switch (this.f44806c) {
            case 0:
                return c11578c.f44809c;
            default:
                return c11578c.f44810d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f44805b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C11578c c11578c = this.f44805b;
        C11578c c11578c2 = this.f44804a;
        this.f44805b = (c11578c == c11578c2 || c11578c2 == null) ? null : m20852b(c11578c);
        return c11578c;
    }
}
