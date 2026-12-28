package lv;

import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import p086d7.C3950h;
import p224iv.InterfaceC5842g;
import p224iv.InterfaceC5846j;
import p224iv.InterfaceC5847k;
import p432rv.InterfaceC9212m0;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: lv.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6932o0 extends C6904g1 implements InterfaceC5847k {

    /* JADX INFO: renamed from: i2 */
    public final Object f29958i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6932o0(AbstractC6911i0 abstractC6911i0, String name, String signature, Object obj) {
        super(abstractC6911i0, name, signature, obj);
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(signature, "signature");
        this.f29958i2 = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C3950h(14, this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p224iv.InterfaceC5848l
    /* JADX INFO: renamed from: c */
    public final InterfaceC5842g mo11110c() {
        return (C6929n0) this.f29958i2.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p224iv.InterfaceC5847k, p224iv.InterfaceC5848l
    /* JADX INFO: renamed from: c */
    public final InterfaceC5846j mo11110c() {
        return (C6929n0) this.f29958i2.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6932o0(AbstractC6911i0 abstractC6911i0, InterfaceC9212m0 descriptor) {
        super(abstractC6911i0, descriptor);
        AbstractC6405j.m14278f(descriptor, "descriptor");
        this.f29958i2 = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C3950h(14, this));
    }
}
