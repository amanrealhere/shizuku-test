package p358ov;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p489uw.C10469b;
import p489uw.C10470c;

/* JADX INFO: renamed from: ov.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8034d {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashSet f34007a;

    static {
        Set<EnumC8042l> set = EnumC8042l.NUMBER_TYPES;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(set, 10));
        for (EnumC8042l primitiveType : set) {
            AbstractC6405j.m14278f(primitiveType, "primitiveType");
            arrayList.add(AbstractC8047q.f34099l.m19760a(primitiveType.m17106f()));
        }
        ArrayList<C10470c> arrayListM15745g0 = AbstractC7332o.m15745g0(AbstractC7332o.m15745g0(AbstractC7332o.m15745g0(arrayList, AbstractC8046p.f34065f.m19770i()), AbstractC8046p.f34069h.m19770i()), AbstractC8046p.f34071j.m19770i());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C10470c topLevelFqName : arrayListM15745g0) {
            AbstractC6405j.m14278f(topLevelFqName, "topLevelFqName");
            linkedHashSet.add(new C10469b(topLevelFqName.m19761b(), topLevelFqName.f41884a.m19768g()));
        }
        f34007a = linkedHashSet;
    }
}
