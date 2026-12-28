package lv;

import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import p086d7.C3950h;
import p224iv.InterfaceC5842g;
import p224iv.InterfaceC5844h;
import p224iv.InterfaceC5845i;
import p432rv.InterfaceC9212m0;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: lv.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6926m0 extends C6892d1 implements InterfaceC5845i {

    /* JADX INFO: renamed from: i2 */
    public final Object f29948i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6926m0(AbstractC6911i0 abstractC6911i0, InterfaceC9212m0 descriptor) {
        super(abstractC6911i0, descriptor);
        AbstractC6405j.m14278f(descriptor, "descriptor");
        this.f29948i2 = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C3950h(13, this));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p224iv.InterfaceC5848l
    /* JADX INFO: renamed from: c */
    public final InterfaceC5842g mo11110c() {
        return (C6923l0) this.f29948i2.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p224iv.InterfaceC5845i, p224iv.InterfaceC5848l
    /* JADX INFO: renamed from: c */
    public final InterfaceC5844h mo11110c() {
        return (C6923l0) this.f29948i2.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6926m0(AbstractC6911i0 abstractC6911i0, String name, String signature, Object obj) {
        super(abstractC6911i0, name, signature, obj);
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(signature, "signature");
        this.f29948i2 = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C3950h(13, this));
    }
}
