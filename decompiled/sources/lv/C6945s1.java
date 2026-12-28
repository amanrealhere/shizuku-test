package lv;

import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import p086d7.C3950h;
import p224iv.InterfaceC5852p;
import p432rv.InterfaceC9212m0;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: lv.s1 */
/* JADX INFO: loaded from: classes2.dex */
public class C6945s1 extends AbstractC6939q1 {

    /* JADX INFO: renamed from: V1 */
    public final Object f29989V1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6945s1(AbstractC6911i0 abstractC6911i0, InterfaceC9212m0 descriptor) {
        super(abstractC6911i0, descriptor);
        AbstractC6405j.m14278f(descriptor, "descriptor");
        this.f29989V1 = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C3950h(17, this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.KProperty
    /* JADX INFO: renamed from: b */
    public final InterfaceC5852p mo11109b() {
        return (C6942r1) this.f29989V1.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // lv.AbstractC6939q1
    /* JADX INFO: renamed from: w */
    public final AbstractC6930n1 mo15068w() {
        return (C6942r1) this.f29989V1.getValue();
    }
}
