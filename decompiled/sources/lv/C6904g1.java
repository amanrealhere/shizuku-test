package lv;

import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import p224iv.InterfaceC5852p;
import p224iv.InterfaceC5855s;
import p224iv.InterfaceC5856t;
import p432rv.InterfaceC9212m0;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: lv.g1 */
/* JADX INFO: loaded from: classes2.dex */
public class C6904g1 extends AbstractC6939q1 implements InterfaceC5856t {

    /* JADX INFO: renamed from: V1 */
    public final Object f29914V1;

    /* JADX INFO: renamed from: h2 */
    public final Object f29915h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6904g1(AbstractC6911i0 abstractC6911i0, String name, String signature, Object obj) {
        super(abstractC6911i0, name, signature, obj);
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(signature, "signature");
        EnumC6861j enumC6861j = EnumC6861j.PUBLICATION;
        this.f29914V1 = AbstractC11248pe.m20528a(enumC6861j, new C6896e1(this, 0));
        this.f29915h2 = AbstractC11248pe.m20528a(enumC6861j, new C6896e1(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.KProperty
    /* JADX INFO: renamed from: b */
    public final InterfaceC5852p mo11109b() {
        return (C6900f1) this.f29914V1.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p224iv.InterfaceC5856t
    public final Object get(Object obj) {
        return ((C6900f1) this.f29914V1.getValue()).call(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // lv.AbstractC6939q1
    /* JADX INFO: renamed from: w */
    public final AbstractC6930n1 mo15068w() {
        return (C6900f1) this.f29914V1.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.KProperty
    /* JADX INFO: renamed from: b */
    public final InterfaceC5855s mo11109b() {
        return (C6900f1) this.f29914V1.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6904g1(AbstractC6911i0 abstractC6911i0, InterfaceC9212m0 descriptor) {
        super(abstractC6911i0, descriptor);
        AbstractC6405j.m14278f(descriptor, "descriptor");
        EnumC6861j enumC6861j = EnumC6861j.PUBLICATION;
        this.f29914V1 = AbstractC11248pe.m20528a(enumC6861j, new C6896e1(this, 0));
        this.f29915h2 = AbstractC11248pe.m20528a(enumC6861j, new C6896e1(this, 1));
    }
}
