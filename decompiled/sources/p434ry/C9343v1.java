package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import lu.C6871t;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;

/* JADX INFO: renamed from: ry.v1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9343v1 extends AbstractC9295f1 {

    /* JADX INFO: renamed from: c */
    public static final C9343v1 f38355c = new C9343v1(C9346w1.f38363a);

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        int[] collectionSize = ((C6871t) obj).f29844a;
        AbstractC6405j.m14278f(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // p434ry.AbstractC9329r, p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        C9340u1 builder = (C9340u1) obj;
        AbstractC6405j.m14278f(builder, "builder");
        int iMo17913n = interfaceC8731a.mo17886k(this.f38280b, i11).mo17913n();
        builder.mo18509b(builder.mo18510d() + 1);
        int[] iArr = builder.f38349a;
        int i12 = builder.f38350b;
        builder.f38350b = i12 + 1;
        iArr[i12] = iMo17913n;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        int[] toBuilder = ((C6871t) obj).f29844a;
        AbstractC6405j.m14278f(toBuilder, "$this$toBuilder");
        C9340u1 c9340u1 = new C9340u1();
        c9340u1.f38349a = toBuilder;
        c9340u1.f38350b = toBuilder.length;
        c9340u1.mo18509b(10);
        return c9340u1;
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: j */
    public final Object mo18506j() {
        return new C6871t(new int[0]);
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: k */
    public final void mo18507k(InterfaceC8732b encoder, Object obj, int i11) {
        int[] iArr = ((C6871t) obj).f29844a;
        AbstractC6405j.m14278f(encoder, "encoder");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo17904w(this.f38280b, i12).mo17936y(iArr[i12]);
        }
    }
}
