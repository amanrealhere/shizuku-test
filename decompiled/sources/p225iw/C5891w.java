package p225iw;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p130ex.C4341b;
import p130ex.C4345f;
import p130ex.C4351l;
import p130ex.InterfaceC4354o;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p622zv.EnumC13187c;

/* JADX INFO: renamed from: iw.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C5891w implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26471a;

    /* JADX INFO: renamed from: b */
    public final AbstractC5864a0 f26472b;

    public /* synthetic */ C5891w(AbstractC5864a0 abstractC5864a0, int i11) {
        this.f26471a = i11;
        this.f26472b = abstractC5864a0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f26471a) {
            case 0:
                C4345f kindFilter = C4345f.f21695m;
                InterfaceC4354o.f21721a.getClass();
                C4351l c4351l = C4351l.f21714b;
                AbstractC6405j.m14278f(kindFilter, "kindFilter");
                List list = kindFilter.f21702a;
                EnumC13187c enumC13187c = EnumC13187c.WHEN_GET_ALL_DESCRIPTORS;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                boolean zM11802a = kindFilter.m11802a(C4345f.f21694l);
                AbstractC5864a0 abstractC5864a0 = this.f26472b;
                if (zM11802a) {
                    for (C10473f c10473f : abstractC5864a0.mo13415h(kindFilter, c4351l)) {
                        c4351l.invoke(c10473f);
                        AbstractC10488k.m19782a(linkedHashSet, abstractC5864a0.mo11798e(c10473f, enumC13187c));
                    }
                }
                if (kindFilter.m11802a(C4345f.f21691i) && !list.contains(C4341b.f21680a)) {
                    for (C10473f c10473f2 : abstractC5864a0.mo13416i(kindFilter, c4351l)) {
                        c4351l.invoke(c10473f2);
                        linkedHashSet.addAll(abstractC5864a0.mo11799f(c10473f2, enumC13187c));
                    }
                }
                if (kindFilter.m11802a(C4345f.f21692j) && !list.contains(C4341b.f21680a)) {
                    for (C10473f c10473f3 : abstractC5864a0.mo13421o(kindFilter)) {
                        c4351l.invoke(c10473f3);
                        linkedHashSet.addAll(abstractC5864a0.mo11796c(c10473f3, enumC13187c));
                    }
                }
                return AbstractC7332o.m15762v0(linkedHashSet);
            case 1:
                return this.f26472b.mo13418k();
            case 2:
                return this.f26472b.mo13416i(C4345f.f21698p, null);
            case 3:
                return this.f26472b.mo13421o(C4345f.f21699q);
            default:
                return this.f26472b.mo13415h(C4345f.f21697o, null);
        }
    }
}
