package p450t0;

import bv.InterfaceC1205a;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: t0.q1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9671q1 implements Iterable, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final C9668p1 f39950a;

    /* JADX INFO: renamed from: b */
    public final int f39951b;

    /* JADX INFO: renamed from: c */
    public final int f39952c;

    public C9671q1(C9668p1 c9668p1, int i11, int i12) {
        this.f39950a = c9668p1;
        this.f39951b = i11;
        this.f39952c = i12;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i11;
        ArrayList arrayList;
        int iM18754L;
        C9668p1 c9668p1 = this.f39950a;
        if (c9668p1.f39949s != this.f39952c) {
            throw new ConcurrentModificationException();
        }
        HashMap map = c9668p1.f39941L;
        C9625c c9625c = null;
        int i12 = this.f39951b;
        if (map != null) {
            if (c9668p1.f39948f) {
                C9629d.m18778s("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i12 >= 0 && i12 < (i11 = c9668p1.f39944b) && (iM18754L = C9629d.m18754L((arrayList = c9668p1.f39940H), i12, i11)) >= 0) {
                c9625c = (C9625c) arrayList.get(iM18754L);
            }
            if (c9625c != null) {
            }
        }
        return new C9640g0(c9668p1, i12 + 1, c9668p1.f39943a[(i12 * 5) + 3] + i12);
    }
}
