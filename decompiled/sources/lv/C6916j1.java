package lv;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import p224iv.InterfaceC5852p;
import p432rv.InterfaceC9212m0;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: lv.j1 */
/* JADX INFO: loaded from: classes2.dex */
public class C6916j1 extends AbstractC6939q1 implements Function2 {

    /* JADX INFO: renamed from: V1 */
    public final Object f29928V1;

    /* JADX INFO: renamed from: h2 */
    public final Object f29929h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6916j1(AbstractC6911i0 abstractC6911i0, InterfaceC9212m0 descriptor) {
        super(abstractC6911i0, descriptor);
        AbstractC6405j.m14278f(descriptor, "descriptor");
        EnumC6861j enumC6861j = EnumC6861j.PUBLICATION;
        this.f29928V1 = AbstractC11248pe.m20528a(enumC6861j, new C6908h1(this, 0));
        this.f29929h2 = AbstractC11248pe.m20528a(enumC6861j, new C6908h1(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.KProperty
    /* JADX INFO: renamed from: b */
    public final InterfaceC5852p mo11109b() {
        return (C6912i1) this.f29928V1.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C6912i1) this.f29928V1.getValue()).call(obj, obj2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // lv.AbstractC6939q1
    /* JADX INFO: renamed from: w */
    public final AbstractC6930n1 mo15068w() {
        return (C6912i1) this.f29928V1.getValue();
    }
}
