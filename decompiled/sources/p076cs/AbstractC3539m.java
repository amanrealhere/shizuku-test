package p076cs;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p003a2.C0056t;
import p077ct.AbstractC3558s;
import p077ct.C3546g;
import p355os.AbstractC7994r;
import p355os.C7978e;
import p355os.C7990n;
import p355os.C7991o;
import rs.AbstractC9154f;

/* JADX INFO: renamed from: cs.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3539m {

    /* JADX INFO: renamed from: a */
    public static final Set f19332a;

    static {
        List list = AbstractC7994r.f33901a;
        f19332a = AbstractC7329l.m15683Q(new String[]{Date.TAG, "Expires", "Last-Modified", "If-Modified-Since", "If-Unmodified-Since"});
    }

    /* JADX INFO: renamed from: a */
    public static final void m10771a(C7991o c7991o, AbstractC9154f abstractC9154f, Function2 function2) {
        String strMo10783n;
        String strMo10783n2;
        C7990n c7990n = new C7990n(0);
        c7990n.m2698H0(c7991o);
        c7990n.m2698H0(abstractC9154f.mo2901c());
        Map values = (Map) c7990n.f4851b;
        AbstractC6405j.m14278f(values, "values");
        C3546g c3546g = new C3546g();
        for (Map.Entry entry : values.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add((String) list.get(i11));
            }
            c3546g.put(str, arrayList);
        }
        C0056t c0056t = new C0056t(function2);
        for (Map.Entry entry2 : c3546g.entrySet()) {
            c0056t.invoke((String) entry2.getKey(), (List) entry2.getValue());
        }
        List list2 = AbstractC7994r.f33901a;
        if (c7991o.mo10783n("User-Agent") == null && abstractC9154f.mo2901c().mo10783n("User-Agent") == null && !AbstractC3558s.f19389a) {
            function2.invoke("User-Agent", "Ktor client");
        }
        C7978e c7978eMo2900b = abstractC9154f.mo2900b();
        if ((c7978eMo2900b == null || (strMo10783n = c7978eMo2900b.toString()) == null) && (strMo10783n = abstractC9154f.mo2901c().mo10783n("Content-Type")) == null) {
            strMo10783n = c7991o.mo10783n("Content-Type");
        }
        Long lMo2899a = abstractC9154f.mo2899a();
        if ((lMo2899a == null || (strMo10783n2 = lMo2899a.toString()) == null) && (strMo10783n2 = abstractC9154f.mo2901c().mo10783n("Content-Length")) == null) {
            strMo10783n2 = c7991o.mo10783n("Content-Length");
        }
        if (strMo10783n != null) {
            function2.invoke("Content-Type", strMo10783n);
        }
        if (strMo10783n2 != null) {
            function2.invoke("Content-Length", strMo10783n2);
        }
    }
}
