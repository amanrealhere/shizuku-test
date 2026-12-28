package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import lu.C6873v;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;

/* JADX INFO: renamed from: ry.y1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9352y1 extends AbstractC9295f1 {

    /* JADX INFO: renamed from: c */
    public static final C9352y1 f38373c = new C9352y1(C9355z1.f38379a);

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        long[] collectionSize = ((C6873v) obj).f29846a;
        AbstractC6405j.m14278f(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // p434ry.AbstractC9329r, p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        C9349x1 builder = (C9349x1) obj;
        AbstractC6405j.m14278f(builder, "builder");
        long jMo17915p = interfaceC8731a.mo17886k(this.f38280b, i11).mo17915p();
        builder.mo18509b(builder.mo18510d() + 1);
        long[] jArr = builder.f38368a;
        int i12 = builder.f38369b;
        builder.f38369b = i12 + 1;
        jArr[i12] = jMo17915p;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        long[] toBuilder = ((C6873v) obj).f29846a;
        AbstractC6405j.m14278f(toBuilder, "$this$toBuilder");
        C9349x1 c9349x1 = new C9349x1();
        c9349x1.f38368a = toBuilder;
        c9349x1.f38369b = toBuilder.length;
        c9349x1.mo18509b(10);
        return c9349x1;
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: j */
    public final Object mo18506j() {
        return new C6873v(new long[0]);
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: k */
    public final void mo18507k(InterfaceC8732b encoder, Object obj, int i11) {
        long[] jArr = ((C6873v) obj).f29846a;
        AbstractC6405j.m14278f(encoder, "encoder");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo17904w(this.f38280b, i12).mo17921A(jArr[i12]);
        }
    }
}
