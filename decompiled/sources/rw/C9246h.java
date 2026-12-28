package rw;

import androidx.fragment.app.C0436e0;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6867p;
import mu.AbstractC7332o;
import pw.C8320m0;
import pw.C8322n0;
import pw.C8324o0;
import pw.EnumC8318l0;

/* JADX INFO: renamed from: rw.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C9246h implements InterfaceC9244f {

    /* JADX INFO: renamed from: a */
    public final C8324o0 f38164a;

    /* JADX INFO: renamed from: b */
    public final C8322n0 f38165b;

    public C9246h(C8324o0 strings, C8322n0 qualifiedNames) {
        AbstractC6405j.m14278f(strings, "strings");
        AbstractC6405j.m14278f(qualifiedNames, "qualifiedNames");
        this.f38164a = strings;
        this.f38165b = qualifiedNames;
    }

    @Override // rw.InterfaceC9244f
    /* JADX INFO: renamed from: a */
    public final String mo18489a(int i11) {
        C6867p c6867pM18491c = m18491c(i11);
        List list = (List) c6867pM18491c.f29838a;
        String strM15727O = AbstractC7332o.m15727O((List) c6867pM18491c.f29839b, ".", null, null, null, 62);
        if (list.isEmpty()) {
            return strM15727O;
        }
        return AbstractC7332o.m15727O(list, "/", null, null, null, 62) + '/' + strM15727O;
    }

    @Override // rw.InterfaceC9244f
    /* JADX INFO: renamed from: b */
    public final boolean mo18490b(int i11) {
        return ((Boolean) m18491c(i11).f29840c).booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public final C6867p m18491c(int i11) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z9 = false;
        while (i11 != -1) {
            C8320m0 c8320m0 = (C8320m0) this.f38165b.f35196b.get(i11);
            String str = (String) this.f38164a.f35205b.get(c8320m0.f35178d);
            EnumC8318l0 enumC8318l0 = c8320m0.f35179e;
            AbstractC6405j.m14275c(enumC8318l0);
            int i12 = AbstractC9245g.f38163a[enumC8318l0.ordinal()];
            if (i12 == 1) {
                linkedList2.addFirst(str);
            } else if (i12 == 2) {
                linkedList.addFirst(str);
            } else {
                if (i12 != 3) {
                    throw new C0436e0(7);
                }
                linkedList2.addFirst(str);
                z9 = true;
            }
            i11 = c8320m0.f35177c;
        }
        return new C6867p(linkedList, linkedList2, Boolean.valueOf(z9));
    }

    @Override // rw.InterfaceC9244f
    public final String getString(int i11) {
        String str = (String) this.f38164a.f35205b.get(i11);
        AbstractC6405j.m14277e(str, "getString(...)");
        return str;
    }
}
