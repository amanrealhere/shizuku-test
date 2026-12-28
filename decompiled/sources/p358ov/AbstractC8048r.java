package p358ov;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import mu.AbstractC7333p;
import p129ew.C4328o;
import p271kx.C6442b;
import p271kx.C6452l;
import p295lx.C6994j;
import p295lx.EnumC6981c1;
import p329nx.C7694l;
import p406qv.C8719o;
import p432rv.AbstractC9217p;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9227u;
import p488uv.C10424a0;
import p488uv.C10439i;
import p488uv.C10452o0;
import p489uw.C10473f;

/* JADX INFO: renamed from: ov.r */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8048r {

    /* JADX INFO: renamed from: a */
    public static final C10424a0 f34106a;

    static {
        C8719o c8719o = new C8719o(C7694l.f32171b, AbstractC8047q.f34093f, 1);
        EnumC9199g enumC9199g = EnumC9199g.INTERFACE;
        C10473f c10473fM19768g = AbstractC8047q.f34094g.f41884a.m19768g();
        C6442b c6442b = C6452l.f28237e;
        C10424a0 c10424a0 = new C10424a0(c8719o, enumC9199g, c10473fM19768g, c6442b);
        EnumC9237z enumC9237z = EnumC9237z.ABSTRACT;
        if (enumC9237z == null) {
            C10424a0.m19680I(6);
            throw null;
        }
        c10424a0.f41685H = enumC9237z;
        C4328o c4328o = AbstractC9217p.f38084e;
        if (c4328o == null) {
            C10424a0.m19680I(9);
            throw null;
        }
        c10424a0.f41686L = c4328o;
        List listM15779i = AbstractC7333p.m15779i(C10452o0.m19726c1(c10424a0, EnumC6981c1.IN_VARIANCE, C10473f.m19773e("T"), 0, c6442b));
        if (c10424a0.f41688Q != null) {
            throw new IllegalStateException("Type parameters are already set for " + c10424a0.getName());
        }
        ArrayList arrayList = new ArrayList(listM15779i);
        c10424a0.f41688Q = arrayList;
        c10424a0.f41687M = new C6994j(c10424a0, arrayList, c10424a0.f41689X, c10424a0.f41690Y);
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            C10424a0.m19680I(13);
            throw null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C10439i) ((InterfaceC9227u) it.next())).f41827H = c10424a0.mo14055n();
        }
        f34106a = c10424a0;
    }
}
