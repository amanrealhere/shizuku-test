package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;

/* JADX INFO: renamed from: ry.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9303i0 extends AbstractC9295f1 {

    /* JADX INFO: renamed from: c */
    public static final C9303i0 f38292c = new C9303i0(C9306j0.f38297a);

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        int[] iArr = (int[]) obj;
        AbstractC6405j.m14278f(iArr, "<this>");
        return iArr.length;
    }

    @Override // p434ry.AbstractC9329r, p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        C9300h0 builder = (C9300h0) obj;
        AbstractC6405j.m14278f(builder, "builder");
        int iMo17889t = interfaceC8731a.mo17889t(this.f38280b, i11);
        builder.mo18509b(builder.mo18510d() + 1);
        int[] iArr = builder.f38288a;
        int i12 = builder.f38289b;
        builder.f38289b = i12 + 1;
        iArr[i12] = iMo17889t;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        int[] iArr = (int[]) obj;
        AbstractC6405j.m14278f(iArr, "<this>");
        C9300h0 c9300h0 = new C9300h0();
        c9300h0.f38288a = iArr;
        c9300h0.f38289b = iArr.length;
        c9300h0.mo18509b(10);
        return c9300h0;
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: j */
    public final Object mo18506j() {
        return new int[0];
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: k */
    public final void mo18507k(InterfaceC8732b encoder, Object obj, int i11) {
        int[] content = (int[]) obj;
        AbstractC6405j.m14278f(encoder, "encoder");
        AbstractC6405j.m14278f(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo17906z(i12, content[i12], this.f38280b);
        }
    }
}
