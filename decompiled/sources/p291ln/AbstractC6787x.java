package p291ln;

import aq.AbstractC0746p;
import com.sec.spac.shaded.google.protobuf.C3473l2;
import com.sec.spac.shaded.google.protobuf.C3481n2;
import com.sec.spac.shaded.google.protobuf.C3504t1;
import com.sec.spac.shaded.google.protobuf.C3511v1;
import com.sec.spac.shaded.google.protobuf.C3513w0;
import com.sec.spac.shaded.google.protobuf.C3516x0;
import com.sec.spac.shaded.google.protobuf.EnumC3452g1;
import com.sec.spac.shaded.google.protobuf.EnumC3477m2;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import p316n5.C7480a;

/* JADX INFO: renamed from: ln.x */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6787x {

    /* JADX INFO: renamed from: a */
    public static volatile C7480a f29515a;

    /* JADX INFO: renamed from: b */
    public static volatile C7480a f29516b;

    /* JADX INFO: renamed from: a */
    public static C3481n2 m14980a(Object obj) {
        C3473l2 c3473l2M10645F = C3481n2.m10645F();
        if (obj == null) {
            EnumC3452g1 enumC3452g1 = EnumC3452g1.NULL_VALUE;
            c3473l2M10645F.m10468c();
            C3481n2.m10649v((C3481n2) c3473l2M10645F.f19181b, enumC3452g1);
            return (C3481n2) c3473l2M10645F.m10466a();
        }
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            c3473l2M10645F.m10468c();
            C3481n2.m10646s((C3481n2) c3473l2M10645F.f19181b, zBooleanValue);
            return (C3481n2) c3473l2M10645F.m10466a();
        }
        if (obj instanceof Number) {
            double dDoubleValue = ((Number) obj).doubleValue();
            c3473l2M10645F.m10468c();
            C3481n2.m10650w((C3481n2) c3473l2M10645F.f19181b, dDoubleValue);
            return (C3481n2) c3473l2M10645F.m10466a();
        }
        if (obj instanceof String) {
            c3473l2M10645F.m10468c();
            C3481n2.m10651x((C3481n2) c3473l2M10645F.f19181b, (String) obj);
            return (C3481n2) c3473l2M10645F.m10466a();
        }
        if (obj instanceof Map) {
            C3504t1 c3504t1M10746v = C3511v1.m10746v();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                String str = (String) entry.getKey();
                C3481n2 c3481n2M14980a = m14980a(entry.getValue());
                c3504t1M10746v.getClass();
                Objects.requireNonNull(str);
                c3504t1M10746v.m10468c();
                C3511v1.m10744s((C3511v1) c3504t1M10746v.f19181b).put(str, c3481n2M14980a);
            }
            C3511v1 c3511v1 = (C3511v1) c3504t1M10746v.m10466a();
            c3473l2M10645F.m10468c();
            C3481n2.m10647t((C3481n2) c3473l2M10645F.f19181b, c3511v1);
            return (C3481n2) c3473l2M10645F.m10466a();
        }
        if (obj instanceof Iterable) {
            C3513w0 c3513w0M10751v = C3516x0.m10751v();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                C3481n2 c3481n2M14980a2 = m14980a(it.next());
                c3513w0M10751v.m10468c();
                C3516x0.m10749s((C3516x0) c3513w0M10751v.f19181b, c3481n2M14980a2);
            }
            C3516x0 c3516x0 = (C3516x0) c3513w0M10751v.m10466a();
            c3473l2M10645F.m10468c();
            C3481n2.m10648u(c3516x0, (C3481n2) c3473l2M10645F.f19181b);
            return (C3481n2) c3473l2M10645F.m10466a();
        }
        if (!(obj instanceof Object[])) {
            String string = obj.toString();
            c3473l2M10645F.m10468c();
            C3481n2.m10651x((C3481n2) c3473l2M10645F.f19181b, string);
            return (C3481n2) c3473l2M10645F.m10466a();
        }
        C3513w0 c3513w0M10751v2 = C3516x0.m10751v();
        for (Object obj2 : (Object[]) obj) {
            C3481n2 c3481n2M14980a3 = m14980a(obj2);
            c3513w0M10751v2.m10468c();
            C3516x0.m10749s((C3516x0) c3513w0M10751v2.f19181b, c3481n2M14980a3);
        }
        C3516x0 c3516x1 = (C3516x0) c3513w0M10751v2.m10466a();
        c3473l2M10645F.m10468c();
        C3481n2.m10648u(c3516x1, (C3481n2) c3473l2M10645F.f19181b);
        return (C3481n2) c3473l2M10645F.m10466a();
    }

    /* JADX INFO: renamed from: b */
    public static Serializable m14981b(C3481n2 v5) {
        AbstractC6405j.m14278f(v5, "v");
        EnumC3477m2 enumC3477m2M10653A = v5.m10653A();
        int i11 = enumC3477m2M10653A == null ? -1 : AbstractC0746p.f3621a[enumC3477m2M10653A.ordinal()];
        if (i11 == 2) {
            return Double.valueOf(v5.m10655C());
        }
        if (i11 == 3) {
            return v5.m10656D();
        }
        if (i11 == 4) {
            return Boolean.valueOf(v5.m10658y());
        }
        if (i11 != 5) {
            if (i11 != 6) {
                return null;
            }
            InterfaceC3483o0<C3481n2> interfaceC3483o0M10752u = v5.m10654B().m10752u();
            AbstractC6405j.m14277e(interfaceC3483o0M10752u, "getValuesList(...)");
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(interfaceC3483o0M10752u, 10));
            for (C3481n2 c3481n2 : interfaceC3483o0M10752u) {
                AbstractC6405j.m14275c(c3481n2);
                arrayList.add(m14981b(c3481n2));
            }
            return arrayList;
        }
        C3511v1 c3511v1M10657E = v5.m10657E();
        AbstractC6405j.m14277e(c3511v1M10657E, "getStructValue(...)");
        Map mapM10747u = c3511v1M10657E.m10747u();
        AbstractC6405j.m14277e(mapM10747u, "getFieldsMap(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(mapM10747u.size()));
        for (Map.Entry entry : mapM10747u.entrySet()) {
            Object key = entry.getKey();
            C3481n2 c3481n3 = (C3481n2) entry.getValue();
            AbstractC6405j.m14275c(c3481n3);
            linkedHashMap.put(key, m14981b(c3481n3));
        }
        return linkedHashMap;
    }
}
