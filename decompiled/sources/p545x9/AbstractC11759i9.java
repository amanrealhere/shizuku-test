package p545x9;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p191hb.C5374f;
import sy.AbstractC9564c;
import sy.C9562b;
import sy.C9570h;
import sy.C9572j;
import sy.C9579q;

/* JADX INFO: renamed from: x9.i9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11759i9 {
    /* JADX INFO: renamed from: a */
    public static C9579q m21073a(Function1 function1) {
        C9562b from = AbstractC9564c.f39263d;
        AbstractC6405j.m14278f(from, "from");
        C9570h c9570h = new C9570h();
        C9572j c9572j = from.f39264a;
        c9570h.f39275a = c9572j.f39287a;
        c9570h.f39276b = c9572j.f39291e;
        c9570h.f39277c = c9572j.f39288b;
        c9570h.f39278d = c9572j.f39289c;
        c9570h.f39279e = c9572j.f39290d;
        String str = c9572j.f39292f;
        c9570h.f39280f = str;
        c9570h.f39281g = c9572j.f39293g;
        c9570h.f39282h = c9572j.f39297k;
        c9570h.f39283i = c9572j.f39295i;
        c9570h.f39284j = c9572j.f39296j;
        c9570h.f39285k = c9572j.f39294h;
        c9570h.f39286l = from.f39265b;
        function1.invoke(c9570h);
        if (c9570h.f39279e) {
            if (!AbstractC6405j.m14274b(str, "    ")) {
                for (int i11 = 0; i11 < str.length(); i11++) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw new IllegalArgumentException("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str).toString());
                    }
                }
            }
        } else if (!AbstractC6405j.m14274b(str, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        C9572j c9572j2 = new C9572j(c9570h.f39275a, c9570h.f39277c, c9570h.f39278d, c9570h.f39279e, c9570h.f39276b, c9570h.f39280f, c9570h.f39281g, c9570h.f39285k, c9570h.f39283i, c9570h.f39284j, c9570h.f39282h);
        C5374f module = c9570h.f39286l;
        AbstractC6405j.m14278f(module, "module");
        return new C9579q(c9572j2, module);
    }
}
