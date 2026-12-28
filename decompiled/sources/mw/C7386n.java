package mw;

import java.util.ArrayList;
import java.util.Iterator;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: mw.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C7386n {

    /* JADX INFO: renamed from: a */
    public final C7390r f30998a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f30999b;

    /* JADX INFO: renamed from: c */
    public final String f31000c;

    /* JADX INFO: renamed from: d */
    public final C7386n f31001d;

    public C7386n(C7390r c7390r, ArrayList arrayList, String str) {
        this.f30998a = c7390r;
        this.f30999b = arrayList;
        this.f31000c = str;
        C7386n c7386n = null;
        if (str != null) {
            C7390r c7390rM15808a = c7390r != null ? c7390r.m15808a() : null;
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C7390r c7390r2 = (C7390r) it.next();
                arrayList2.add(c7390r2 != null ? c7390r2.m15808a() : null);
            }
            c7386n = new C7386n(c7390rM15808a, arrayList2, null);
        }
        this.f31001d = c7386n;
    }
}
