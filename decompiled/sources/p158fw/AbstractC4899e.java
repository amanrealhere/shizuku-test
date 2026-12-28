package p158fw;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7341x;
import p358ov.AbstractC8046p;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p564xv.C12127t;
import sv.EnumC9547m;
import sv.EnumC9549o;
import zw.C13190b;
import zw.C13197i;

/* JADX INFO: renamed from: fw.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4899e {

    /* JADX INFO: renamed from: a */
    public static final Object f23341a = AbstractC7313b0.m15640g(new Pair("PACKAGE", EnumSet.noneOf(EnumC9549o.class)), new Pair("TYPE", EnumSet.of(EnumC9549o.CLASS, EnumC9549o.FILE)), new Pair("ANNOTATION_TYPE", EnumSet.of(EnumC9549o.ANNOTATION_CLASS)), new Pair("TYPE_PARAMETER", EnumSet.of(EnumC9549o.TYPE_PARAMETER)), new Pair("FIELD", EnumSet.of(EnumC9549o.FIELD)), new Pair("LOCAL_VARIABLE", EnumSet.of(EnumC9549o.LOCAL_VARIABLE)), new Pair("PARAMETER", EnumSet.of(EnumC9549o.VALUE_PARAMETER)), new Pair("CONSTRUCTOR", EnumSet.of(EnumC9549o.CONSTRUCTOR)), new Pair("METHOD", EnumSet.of(EnumC9549o.FUNCTION, EnumC9549o.PROPERTY_GETTER, EnumC9549o.PROPERTY_SETTER)), new Pair("TYPE_USE", EnumSet.of(EnumC9549o.TYPE)));

    /* JADX INFO: renamed from: b */
    public static final Object f23342b = AbstractC7313b0.m15640g(new Pair("RUNTIME", EnumC9547m.RUNTIME), new Pair("CLASS", EnumC9547m.BINARY), new Pair("SOURCE", EnumC9547m.SOURCE));

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: a */
    public static C13190b m12361a(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof C12127t) {
                arrayList.add(obj);
            }
        }
        ArrayList<EnumC9549o> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterable iterable = (EnumSet) f23341a.get(C10473f.m19773e(((C12127t) it.next()).f46063b.name()).m19776b());
            if (iterable == null) {
                iterable = C7341x.f30923a;
            }
            AbstractC7337t.m15788r(arrayList2, iterable);
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        for (EnumC9549o enumC9549o : arrayList2) {
            C10470c topLevelFqName = AbstractC8046p.f34082u;
            AbstractC6405j.m14278f(topLevelFqName, "topLevelFqName");
            arrayList3.add(new C13197i(new C10469b(topLevelFqName.m19761b(), topLevelFqName.f41884a.m19768g()), C10473f.m19773e(enumC9549o.name())));
        }
        return new C13190b(arrayList3, C4898d.f23340a);
    }
}
