package p003a2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import mu.AbstractC7332o;
import p042c2.C1433h0;
import p042c2.EnumC1421d0;
import p492v0.C10626a;
import p494v2.EnumC10649j;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: a2.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0066y implements InterfaceC0027f1 {

    /* JADX INFO: renamed from: a */
    public EnumC10649j f136a = EnumC10649j.Rtl;

    /* JADX INFO: renamed from: b */
    public float f137b;

    /* JADX INFO: renamed from: c */
    public float f138c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0023e0 f139d;

    public C0066y(C0023e0 c0023e0) {
        this.f139d = c0023e0;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f138c;
    }

    @Override // p003a2.InterfaceC0042m
    /* JADX INFO: renamed from: M */
    public final boolean mo111M() {
        EnumC1421d0 enumC1421d0 = this.f139d.f64a.f5764q2.f5911c;
        return enumC1421d0 == EnumC1421d0.LookaheadLayingOut || enumC1421d0 == EnumC1421d0.LookaheadMeasuring;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f137b;
    }

    @Override // p003a2.InterfaceC0042m
    public final EnumC10649j getLayoutDirection() {
        return this.f136a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p003a2.InterfaceC0027f1
    /* JADX INFO: renamed from: h */
    public final List mo82h(Object obj, Function2 function2) throws NoSuchMethodException, ClassNotFoundException {
        C1433h0 c1433h0;
        C0023e0 c0023e0 = this.f139d;
        c0023e0.m74e();
        C1433h0 c1433h1 = c0023e0.f64a;
        EnumC1421d0 enumC1421d0 = c1433h1.f5764q2.f5911c;
        EnumC1421d0 enumC1421d1 = EnumC1421d0.Measuring;
        if (enumC1421d0 != enumC1421d1 && enumC1421d0 != EnumC1421d0.LayingOut && enumC1421d0 != EnumC1421d0.LookaheadMeasuring && enumC1421d0 != EnumC1421d0.LookaheadLayingOut) {
            AbstractC12687ve.m22203b("subcompose can only be used inside the measure or layout blocks");
            throw null;
        }
        HashMap map = c0023e0.f71s;
        Object obj2 = map.get(obj);
        Object obj3 = obj2;
        if (obj2 == null) {
            C1433h0 c1433h2 = (C1433h0) c0023e0.f58M.remove(obj);
            if (c1433h2 != null) {
                int i11 = c0023e0.f60V1;
                if (i11 <= 0) {
                    AbstractC12687ve.m22203b("Check failed.");
                    throw null;
                }
                c0023e0.f60V1 = i11 - 1;
                c1433h0 = c1433h2;
            } else {
                C1433h0 c1433h0M78j = c0023e0.m78j(obj);
                if (c1433h0M78j == null) {
                    int i12 = c0023e0.f67d;
                    C1433h0 c1433h3 = new C1433h0(2);
                    c1433h1.f5744Q = true;
                    c1433h1.m3189y(i12, c1433h3);
                    c1433h1.f5744Q = false;
                    c1433h0 = c1433h3;
                } else {
                    c1433h0 = c1433h0M78j;
                }
            }
            map.put(obj, c1433h0);
            obj3 = c1433h0;
        }
        C1433h0 c1433h4 = (C1433h0) obj3;
        if (AbstractC7332o.m15723K(c0023e0.f67d, c1433h1.m3181q()) != c1433h4) {
            int iM19938k = ((C10626a) c1433h1.m3181q()).f42449a.m19938k(c1433h4);
            int i13 = c0023e0.f67d;
            if (iM19938k < i13) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i13 != iM19938k) {
                c1433h1.f5744Q = true;
                c1433h1.m3154I(iM19938k, i13, 1);
                c1433h1.f5744Q = false;
            }
        }
        c0023e0.f67d++;
        c0023e0.m77h(c1433h4, obj, function2);
        return (enumC1421d0 == enumC1421d1 || enumC1421d0 == EnumC1421d0.LayingOut) ? c1433h4.m3178n() : c1433h4.m3177m();
    }

    @Override // p003a2.InterfaceC0039k0
    /* JADX INFO: renamed from: n */
    public final InterfaceC0037j0 mo110n(int i11, int i12, Map map, Function1 function1) {
        if ((i11 & (-16777216)) == 0 && ((-16777216) & i12) == 0) {
            return new C0064x(i11, i12, map, this, this.f139d, function1);
        }
        AbstractC12687ve.m22203b("Size(" + i11 + " x " + i12 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }
}
