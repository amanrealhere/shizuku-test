package p537x;

import java.util.Iterator;

/* JADX INFO: renamed from: x.d */
/* JADX INFO: loaded from: classes.dex */
public final class C11579d extends AbstractC11580e implements Iterator {

    /* JADX INFO: renamed from: a */
    public C11578c f44811a;

    /* JADX INFO: renamed from: b */
    public boolean f44812b = true;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11581f f44813c;

    public C11579d(C11581f c11581f) {
        this.f44813c = c11581f;
    }

    @Override // p537x.AbstractC11580e
    /* JADX INFO: renamed from: a */
    public final void mo20851a(C11578c c11578c) {
        C11578c c11578c2 = this.f44811a;
        if (c11578c == c11578c2) {
            C11578c c11578c3 = c11578c2.f44810d;
            this.f44811a = c11578c3;
            this.f44812b = c11578c3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f44812b) {
            return this.f44813c.f44814a != null;
        }
        C11578c c11578c = this.f44811a;
        return (c11578c == null || c11578c.f44809c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f44812b) {
            this.f44812b = false;
            this.f44811a = this.f44813c.f44814a;
        } else {
            C11578c c11578c = this.f44811a;
            this.f44811a = c11578c != null ? c11578c.f44809c : null;
        }
        return this.f44811a;
    }
}
