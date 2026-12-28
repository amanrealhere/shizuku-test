package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;

/* JADX INFO: renamed from: ry.n1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9319n1 extends AbstractC9295f1 {

    /* JADX INFO: renamed from: c */
    public static final C9319n1 f38313c = new C9319n1(C9322o1.f38317a);

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        short[] sArr = (short[]) obj;
        AbstractC6405j.m14278f(sArr, "<this>");
        return sArr.length;
    }

    @Override // p434ry.AbstractC9329r, p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        C9316m1 builder = (C9316m1) obj;
        AbstractC6405j.m14278f(builder, "builder");
        short sMo17891x = interfaceC8731a.mo17891x(this.f38280b, i11);
        builder.mo18509b(builder.mo18510d() + 1);
        short[] sArr = builder.f38308a;
        int i12 = builder.f38309b;
        builder.f38309b = i12 + 1;
        sArr[i12] = sMo17891x;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        short[] sArr = (short[]) obj;
        AbstractC6405j.m14278f(sArr, "<this>");
        C9316m1 c9316m1 = new C9316m1();
        c9316m1.f38308a = sArr;
        c9316m1.f38309b = sArr.length;
        c9316m1.mo18509b(10);
        return c9316m1;
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: j */
    public final Object mo18506j() {
        return new short[0];
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: k */
    public final void mo18507k(InterfaceC8732b encoder, Object obj, int i11) {
        short[] content = (short[]) obj;
        AbstractC6405j.m14278f(encoder, "encoder");
        AbstractC6405j.m14278f(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo17901t(this.f38280b, i12, content[i12]);
        }
    }
}
