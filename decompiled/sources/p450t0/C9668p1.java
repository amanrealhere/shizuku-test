package p450t0;

import bv.InterfaceC1205a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p600z.C12949p;

/* JADX INFO: renamed from: t0.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9668p1 implements Iterable, InterfaceC1205a {

    /* JADX INFO: renamed from: L */
    public HashMap f39941L;

    /* JADX INFO: renamed from: M */
    public C12949p f39942M;

    /* JADX INFO: renamed from: b */
    public int f39944b;

    /* JADX INFO: renamed from: d */
    public int f39946d;

    /* JADX INFO: renamed from: e */
    public int f39947e;

    /* JADX INFO: renamed from: f */
    public boolean f39948f;

    /* JADX INFO: renamed from: s */
    public int f39949s;

    /* JADX INFO: renamed from: a */
    public int[] f39943a = new int[0];

    /* JADX INFO: renamed from: c */
    public Object[] f39945c = new Object[0];

    /* JADX INFO: renamed from: H */
    public ArrayList f39940H = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final int m18898e(C9625c c9625c) {
        if (this.f39948f) {
            C9629d.m18778s("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (c9625c.m18741a()) {
            return c9625c.f39757a;
        }
        C9629d.m18756N("Anchor refers to a group that was removed");
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public final void m18899f() {
        this.f39941L = new HashMap();
    }

    /* JADX INFO: renamed from: h */
    public final C9665o1 m18900h() {
        if (this.f39948f) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f39947e++;
        return new C9665o1(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C9640g0(this, 0, this.f39944b);
    }

    /* JADX INFO: renamed from: j */
    public final C9674r1 m18901j() {
        if (this.f39948f) {
            C9629d.m18778s("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (this.f39947e > 0) {
            C9629d.m18778s("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.f39948f = true;
        this.f39949s++;
        return new C9674r1(this);
    }
}
