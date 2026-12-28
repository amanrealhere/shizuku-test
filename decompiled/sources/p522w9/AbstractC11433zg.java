package p522w9;

import androidx.fragment.app.C0436e0;
import kotlin.jvm.internal.AbstractC6405j;
import p328nw.C7679r;
import p457t9.C9778s;
import p545x9.AbstractC11676ba;
import tw.C9896d;
import tw.C9897e;

/* JADX INFO: renamed from: w9.zg */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11433zg {

    /* JADX INFO: renamed from: a */
    public static C9778s f44340a;

    /* JADX INFO: renamed from: a */
    public static C7679r m20691a(AbstractC11676ba abstractC11676ba) {
        if (abstractC11676ba instanceof C9897e) {
            C9897e c9897e = (C9897e) abstractC11676ba;
            String name = c9897e.f40561b;
            String desc = c9897e.f40562c;
            AbstractC6405j.m14278f(name, "name");
            AbstractC6405j.m14278f(desc, "desc");
            return new C7679r(name.concat(desc));
        }
        if (!(abstractC11676ba instanceof C9896d)) {
            throw new C0436e0(7);
        }
        C9896d c9896d = (C9896d) abstractC11676ba;
        String name2 = c9896d.f40559b;
        String desc2 = c9896d.f40560c;
        AbstractC6405j.m14278f(name2, "name");
        AbstractC6405j.m14278f(desc2, "desc");
        return new C7679r(name2 + '#' + desc2);
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C11379wg m20692b(String str) {
        C11379wg c11379wg;
        byte b9 = (byte) (((byte) (0 | 1)) | 2);
        if (b9 != 3) {
            StringBuilder sb2 = new StringBuilder();
            if ((b9 & 1) == 0) {
                sb2.append(" enableFirelog");
            }
            if ((b9 & 2) == 0) {
                sb2.append(" firelogEventType");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
        }
        C11269qg c11269qg = new C11269qg(str, 1);
        synchronized (AbstractC11433zg.class) {
            try {
                if (f44340a == null) {
                    f44340a = new C9778s(3);
                }
                c11379wg = (C11379wg) f44340a.m15600c(c11269qg);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c11379wg;
        return c11379wg;
    }
}
