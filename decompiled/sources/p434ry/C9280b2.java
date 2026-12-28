package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import lu.C6876y;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;

/* JADX INFO: renamed from: ry.b2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9280b2 extends AbstractC9295f1 {

    /* JADX INFO: renamed from: c */
    public static final C9280b2 f38247c = new C9280b2(C9284c2.f38260a);

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        short[] collectionSize = ((C6876y) obj).f29849a;
        AbstractC6405j.m14278f(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // p434ry.AbstractC9329r, p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        C9276a2 builder = (C9276a2) obj;
        AbstractC6405j.m14278f(builder, "builder");
        short sMo17920z = interfaceC8731a.mo17886k(this.f38280b, i11).mo17920z();
        builder.mo18509b(builder.mo18510d() + 1);
        short[] sArr = builder.f38241a;
        int i12 = builder.f38242b;
        builder.f38242b = i12 + 1;
        sArr[i12] = sMo17920z;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        short[] toBuilder = ((C6876y) obj).f29849a;
        AbstractC6405j.m14278f(toBuilder, "$this$toBuilder");
        C9276a2 c9276a2 = new C9276a2();
        c9276a2.f38241a = toBuilder;
        c9276a2.f38242b = toBuilder.length;
        c9276a2.mo18509b(10);
        return c9276a2;
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: j */
    public final Object mo18506j() {
        return new C6876y(new short[0]);
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: k */
    public final void mo18507k(InterfaceC8732b encoder, Object obj, int i11) {
        short[] sArr = ((C6876y) obj).f29849a;
        AbstractC6405j.m14278f(encoder, "encoder");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo17904w(this.f38280b, i12).mo17928h(sArr[i12]);
        }
    }
}
