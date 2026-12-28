package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;

/* JADX INFO: renamed from: ry.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9274a0 extends AbstractC9295f1 {

    /* JADX INFO: renamed from: c */
    public static final C9274a0 f38238c = new C9274a0(C9278b0.f38243a);

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        float[] fArr = (float[]) obj;
        AbstractC6405j.m14278f(fArr, "<this>");
        return fArr.length;
    }

    @Override // p434ry.AbstractC9329r, p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        C9353z builder = (C9353z) obj;
        AbstractC6405j.m14278f(builder, "builder");
        float fMo17884g = interfaceC8731a.mo17884g(this.f38280b, i11);
        builder.mo18509b(builder.mo18510d() + 1);
        float[] fArr = builder.f38374a;
        int i12 = builder.f38375b;
        builder.f38375b = i12 + 1;
        fArr[i12] = fMo17884g;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        float[] fArr = (float[]) obj;
        AbstractC6405j.m14278f(fArr, "<this>");
        C9353z c9353z = new C9353z();
        c9353z.f38374a = fArr;
        c9353z.f38375b = fArr.length;
        c9353z.mo18509b(10);
        return c9353z;
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: j */
    public final Object mo18506j() {
        return new float[0];
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: k */
    public final void mo18507k(InterfaceC8732b encoder, Object obj, int i11) {
        float[] content = (float[]) obj;
        AbstractC6405j.m14278f(encoder, "encoder");
        AbstractC6405j.m14278f(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo17902u(this.f38280b, i12, content[i12]);
        }
    }
}
