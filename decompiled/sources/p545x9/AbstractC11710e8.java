package p545x9;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p511vw.AbstractC10835m;
import p511vw.C10812a0;
import p511vw.C10827i;
import p511vw.C10837n;
import p511vw.C10838o;

/* JADX INFO: renamed from: x9.e8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11710e8 {
    /* JADX INFO: renamed from: a */
    public static final Object m20983a(AbstractC10835m abstractC10835m, C10838o extension) {
        AbstractC6405j.m14278f(abstractC10835m, "<this>");
        AbstractC6405j.m14278f(extension, "extension");
        if (abstractC10835m.m20214l(extension)) {
            return abstractC10835m.m20213k(extension);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m20984b(AbstractC10835m abstractC10835m, C10838o extension, int i11) {
        AbstractC6405j.m14278f(abstractC10835m, "<this>");
        AbstractC6405j.m14278f(extension, "extension");
        abstractC10835m.m20217p(extension);
        C10827i c10827i = abstractC10835m.f43158a;
        C10837n c10837n = extension.f43165d;
        c10827i.getClass();
        C10812a0 c10812a0 = c10827i.f43152a;
        if (!c10837n.f43161c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object obj = c10812a0.get(c10837n);
        if (i11 >= (obj == null ? 0 : ((List) obj).size())) {
            return null;
        }
        abstractC10835m.m20217p(extension);
        if (!c10837n.f43161c) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object obj2 = c10812a0.get(c10837n);
        if (obj2 != null) {
            return extension.m20218a(((List) obj2).get(i11));
        }
        throw new IndexOutOfBoundsException();
    }
}
