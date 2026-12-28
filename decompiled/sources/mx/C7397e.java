package mx;

import androidx.fragment.app.C0436e0;
import androidx.room.C0656l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p251jx.C6212e;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7022x;
import p295lx.C7020w;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p360ox.EnumC8060b;
import p360ox.InterfaceC8062d;
import p432rv.InterfaceC9224s0;
import p545x9.AbstractC11732g6;
import p596yw.C12895c;

/* JADX INFO: renamed from: mx.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C7397e {

    /* JADX INFO: renamed from: a */
    public static final C7397e f31017a = new C7397e();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [lx.w] */
    /* JADX WARN: Type inference failed for: r0v2, types: [lx.w] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r3v0, types: [rv.s0] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX INFO: renamed from: b */
    public static AbstractC6977b0 m15877b(AbstractC6977b0 abstractC6977b0) {
        AbstractC7022x abstractC7022xMo15190b;
        InterfaceC7001m0 interfaceC7001m0Mo15168i0 = abstractC6977b0.mo15168i0();
        ?? r5 = 0;
        if (interfaceC7001m0Mo15168i0 instanceof C12895c) {
            C12895c c12895c = (C12895c) interfaceC7001m0Mo15168i0;
            AbstractC7007p0 abstractC7007p0 = c12895c.f47658a;
            AbstractC7007p0 abstractC7007p1 = abstractC7007p0.mo15189a() == EnumC6981c1.IN_VARIANCE ? abstractC7007p0 : null;
            AbstractC6978b1 abstractC6978b1Mo15131s0 = (abstractC7007p1 == null || (abstractC7022xMo15190b = abstractC7007p1.mo15190b()) == null) ? null : abstractC7022xMo15190b.mo15131s0();
            if (c12895c.f47659b == null) {
                Collection collectionMo15193g = c12895c.mo15193g();
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(collectionMo15193g, 10));
                Iterator it = collectionMo15193g.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC7022x) it.next()).mo15131s0());
                }
                c12895c.f47659b = new C7401i(abstractC7007p0, new C6212e(1, arrayList), (InterfaceC9224s0) r5, 8);
            }
            EnumC8060b enumC8060b = EnumC8060b.FOR_SUBTYPING;
            C7401i c7401i = c12895c.f47659b;
            AbstractC6405j.m14275c(c7401i);
            return new C7400h(enumC8060b, c7401i, abstractC6978b1Mo15131s0, abstractC6977b0.mo15167a0(), abstractC6977b0.mo15124k0(), 32);
        }
        if (!(interfaceC7001m0Mo15168i0 instanceof C7020w) || !abstractC6977b0.mo15124k0()) {
            return abstractC6977b0;
        }
        ?? r1 = (C7020w) interfaceC7001m0Mo15168i0;
        LinkedHashSet linkedHashSet = r1.f30115b;
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(linkedHashSet, 10));
        Iterator it2 = linkedHashSet.iterator();
        boolean z9 = false;
        while (it2.hasNext()) {
            arrayList2.add(AbstractC11732g6.m21030h((AbstractC7022x) it2.next()));
            z9 = true;
        }
        if (z9) {
            AbstractC7022x abstractC7022x = r1.f30114a;
            AbstractC6978b1 abstractC6978b1M21030h = abstractC7022x != null ? AbstractC11732g6.m21030h(abstractC7022x) : null;
            arrayList2.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
            linkedHashSet2.hashCode();
            C7020w c7020w = new C7020w(linkedHashSet2);
            c7020w.f30114a = abstractC6978b1M21030h;
            r5 = c7020w;
        }
        if (r5 != 0) {
            r1 = r5;
        }
        return r1.m15212b();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC6978b1 m15878a(InterfaceC8062d type) {
        AbstractC6978b1 abstractC6978b1M15144f;
        AbstractC6405j.m14278f(type, "type");
        if (!(type instanceof AbstractC7022x)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        AbstractC6978b1 abstractC6978b1Mo15131s0 = ((AbstractC7022x) type).mo15131s0();
        if (abstractC6978b1Mo15131s0 instanceof AbstractC6977b0) {
            abstractC6978b1M15144f = m15877b((AbstractC6977b0) abstractC6978b1Mo15131s0);
        } else {
            if (!(abstractC6978b1Mo15131s0 instanceof AbstractC7010r)) {
                throw new C0436e0(7);
            }
            AbstractC7010r abstractC7010r = (AbstractC7010r) abstractC6978b1Mo15131s0;
            AbstractC6977b0 abstractC6977b0 = abstractC7010r.f30102c;
            AbstractC6977b0 abstractC6977b1 = abstractC7010r.f30101b;
            AbstractC6977b0 abstractC6977b0M15877b = m15877b(abstractC6977b1);
            AbstractC6977b0 abstractC6977b0M15877b2 = m15877b(abstractC6977b0);
            abstractC6978b1M15144f = (abstractC6977b0M15877b == abstractC6977b1 && abstractC6977b0M15877b2 == abstractC6977b0) ? abstractC6978b1Mo15131s0 : AbstractC6979c.m15144f(abstractC6977b0M15877b, abstractC6977b0M15877b2);
        }
        C0656l c0656l = new C0656l(1, this, C7397e.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0, 16);
        AbstractC7022x abstractC7022xM15145g = AbstractC6979c.m15145g(abstractC6978b1Mo15131s0);
        return AbstractC6979c.m15138H(abstractC6978b1M15144f, abstractC7022xM15145g != null ? (AbstractC7022x) c0656l.invoke(abstractC7022xM15145g) : null);
    }
}
