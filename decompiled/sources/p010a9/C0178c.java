package p010a9;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import pw.C8332s0;
import pw.C8334t0;
import pw.C8346z0;

/* JADX INFO: renamed from: a9.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0178c {

    /* JADX INFO: renamed from: a */
    public List f521a;

    public C0178c(C8346z0 typeTable) {
        AbstractC6405j.m14278f(typeTable, "typeTable");
        List list = typeTable.f35365c;
        if ((typeTable.f35364b & 1) == 1) {
            int i11 = typeTable.f35366d;
            AbstractC6405j.m14277e(list, "getTypeList(...)");
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            int i12 = 0;
            for (Object obj : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                C8334t0 c8334t0M17453g = (C8334t0) obj;
                if (i12 >= i11) {
                    c8334t0M17453g.getClass();
                    C8332s0 c8332s0M17455s = C8334t0.m17455s(c8334t0M17453g);
                    c8332s0M17455s.f35243d |= 2;
                    c8332s0M17455s.f35245f = true;
                    c8334t0M17453g = c8332s0M17455s.m17453g();
                    if (!c8334t0M17453g.mo17391b()) {
                        throw new C0436e0();
                    }
                }
                arrayList.add(c8334t0M17453g);
                i12 = i13;
            }
            list = arrayList;
        }
        AbstractC6405j.m14277e(list, "run(...)");
        this.f521a = list;
    }

    /* JADX INFO: renamed from: a */
    public C8334t0 m409a(int i11) {
        return (C8334t0) this.f521a.get(i11);
    }

    public C0178c(List list) {
        this.f521a = list;
    }
}
