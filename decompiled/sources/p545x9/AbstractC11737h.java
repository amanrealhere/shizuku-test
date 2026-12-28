package p545x9;

import cx.C3576b;
import cx.EnumC3577c;
import kotlin.jvm.internal.AbstractC6405j;
import p328nw.AbstractC7673l;
import p328nw.C7668g;
import p328nw.C7672k;

/* JADX INFO: renamed from: x9.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11737h {
    /* JADX INFO: renamed from: a */
    public static final Object m21038a(Object possiblyPrimitiveType, boolean z9) {
        EnumC3577c enumC3577c;
        AbstractC6405j.m14278f(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (!z9) {
            return possiblyPrimitiveType;
        }
        AbstractC7673l abstractC7673l = (AbstractC7673l) possiblyPrimitiveType;
        if (!(abstractC7673l instanceof C7672k) || (enumC3577c = ((C7672k) abstractC7673l).f32130i) == null) {
            return abstractC7673l;
        }
        String strM10792d = C3576b.m10789b(enumC3577c.m10799g()).m10792d();
        AbstractC6405j.m14277e(strM10792d, "getInternalName(...)");
        return C7668g.m16206t0(strM10792d);
    }
}
