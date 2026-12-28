package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import lu.C6869r;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;

/* JADX INFO: renamed from: ry.s1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9334s1 extends AbstractC9295f1 {

    /* JADX INFO: renamed from: c */
    public static final C9334s1 f38342c = new C9334s1(C9337t1.f38344a);

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        byte[] collectionSize = ((C6869r) obj).f29842a;
        AbstractC6405j.m14278f(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // p434ry.AbstractC9329r, p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        C9331r1 builder = (C9331r1) obj;
        AbstractC6405j.m14278f(builder, "builder");
        byte bMo17919w = interfaceC8731a.mo17886k(this.f38280b, i11).mo17919w();
        builder.mo18509b(builder.mo18510d() + 1);
        byte[] bArr = builder.f38337a;
        int i12 = builder.f38338b;
        builder.f38338b = i12 + 1;
        bArr[i12] = bMo17919w;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        byte[] toBuilder = ((C6869r) obj).f29842a;
        AbstractC6405j.m14278f(toBuilder, "$this$toBuilder");
        C9331r1 c9331r1 = new C9331r1();
        c9331r1.f38337a = toBuilder;
        c9331r1.f38338b = toBuilder.length;
        c9331r1.mo18509b(10);
        return c9331r1;
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: j */
    public final Object mo18506j() {
        return new C6869r(new byte[0]);
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: k */
    public final void mo18507k(InterfaceC8732b encoder, Object obj, int i11) {
        byte[] bArr = ((C6869r) obj).f29842a;
        AbstractC6405j.m14278f(encoder, "encoder");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo17904w(this.f38280b, i12).mo17931k(bArr[i12]);
        }
    }
}
