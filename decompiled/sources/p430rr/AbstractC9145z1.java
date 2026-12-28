package p430rr;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Logger;
import p193hd.C5412a;
import p193hd.EnumC5413b;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.z1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9145z1 {

    /* JADX INFO: renamed from: a */
    public static final Logger f37994a = Logger.getLogger(AbstractC9145z1.class.getName());

    /* JADX INFO: renamed from: a */
    public static Object m18449a(C5412a c5412a) throws IOException {
        AbstractC12580pf.m22117n("unexpected end of JSON", c5412a.mo3522y());
        switch (AbstractC9139y1.f37982a[c5412a.mo3509g0().ordinal()]) {
            case 1:
                c5412a.mo3506a();
                ArrayList arrayList = new ArrayList();
                while (c5412a.mo3522y()) {
                    arrayList.add(m18449a(c5412a));
                }
                AbstractC12580pf.m22117n("Bad token: " + c5412a.m12950t(false), c5412a.mo3509g0() == EnumC5413b.END_ARRAY);
                c5412a.mo3510j();
                return Collections.unmodifiableList(arrayList);
            case 2:
                c5412a.mo3508d();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (c5412a.mo3522y()) {
                    String strMo3504T = c5412a.mo3504T();
                    AbstractC12580pf.m22106c("Duplicate key found: %s", strMo3504T, !linkedHashMap.containsKey(strMo3504T));
                    linkedHashMap.put(strMo3504T, m18449a(c5412a));
                }
                AbstractC12580pf.m22117n("Bad token: " + c5412a.m12950t(false), c5412a.mo3509g0() == EnumC5413b.END_OBJECT);
                c5412a.mo3511l();
                return Collections.unmodifiableMap(linkedHashMap);
            case 3:
                return c5412a.mo3507a0();
            case 4:
                return Double.valueOf(c5412a.mo3501L());
            case 5:
                return Boolean.valueOf(c5412a.mo3500J());
            case 6:
                c5412a.mo3505W();
                return null;
            default:
                throw new IllegalStateException("Bad token: " + c5412a.m12950t(false));
        }
    }
}
