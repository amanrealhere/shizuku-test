package p545x9;

import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import mc.C7244a;
import mu.AbstractC7333p;
import q00.AbstractC8471a;
import ss.AbstractC9520c;
import ss.C9518a;
import ss.C9521d;
import ss.C9522e;
import ss.C9523f;
import ss.C9525h;
import ss.InterfaceC9519b;

/* JADX INFO: renamed from: x9.y9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11951y9 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final C7244a m21362a(AbstractC9520c abstractC9520c, int i11, boolean z9) {
        int i12 = 0;
        if (abstractC9520c instanceof C9525h) {
            String strQuote = Pattern.quote(((C9525h) abstractC9520c).f39162a);
            AbstractC6405j.m14277e(strQuote, "quote(...)");
            return new C7244a(strQuote, 0, 6);
        }
        if (abstractC9520c instanceof C9523f) {
            return new C7244a("\\d", 0, 6);
        }
        if (!(abstractC9520c instanceof InterfaceC9519b)) {
            if (abstractC9520c instanceof C9518a) {
                if (abstractC9520c instanceof C9518a) {
                    C7244a c7244aM21362a = m21362a(((C9518a) abstractC9520c).f39157a, i11, true);
                    return new C7244a(AbstractC8471a.m17550k(new StringBuilder(), c7244aM21362a.f30704a, '+'), c7244aM21362a.f30705b, 4);
                }
                throw new IllegalStateException(("Unsupported simple grammar element: " + abstractC9520c).toString());
            }
            if (!(abstractC9520c instanceof C9522e)) {
                throw new IllegalStateException(("Unsupported grammar element: " + abstractC9520c).toString());
            }
            StringBuilder sb2 = new StringBuilder("[");
            C9522e c9522e = (C9522e) abstractC9520c;
            sb2.append(c9522e.f39159a);
            sb2.append('-');
            sb2.append(c9522e.f39160b);
            sb2.append(']');
            return new C7244a(sb2.toString(), 0, 6);
        }
        StringBuilder sb3 = new StringBuilder();
        int i13 = z9 ? i11 + 1 : i11;
        for (Object obj : ((InterfaceC9519b) abstractC9520c).mo18689a()) {
            int i14 = i12 + 1;
            if (i12 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            C7244a c7244aM21362a2 = m21362a((AbstractC9520c) obj, i13, true);
            if (i12 != 0 && (abstractC9520c instanceof C9521d)) {
                sb3.append("|");
            }
            sb3.append(c7244aM21362a2.f30704a);
            i13 += c7244aM21362a2.f30705b;
            i12 = i14;
        }
        int i15 = i13 - i11;
        if (z9) {
            i15--;
        }
        String string = sb3.toString();
        AbstractC6405j.m14277e(string, "expression.toString()");
        return new C7244a(string, i15, z9);
    }
}
