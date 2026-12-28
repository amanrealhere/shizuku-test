package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;

/* JADX INFO: renamed from: ry.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C9335t extends AbstractC9295f1 {

    /* JADX INFO: renamed from: c */
    public static final C9335t f38343c = new C9335t(C9338u.f38346a);

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        double[] dArr = (double[]) obj;
        AbstractC6405j.m14278f(dArr, "<this>");
        return dArr.length;
    }

    @Override // p434ry.AbstractC9329r, p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        C9332s builder = (C9332s) obj;
        AbstractC6405j.m14278f(builder, "builder");
        double dMo17879D = interfaceC8731a.mo17879D(this.f38280b, i11);
        builder.mo18509b(builder.mo18510d() + 1);
        double[] dArr = builder.f38339a;
        int i12 = builder.f38340b;
        builder.f38340b = i12 + 1;
        dArr[i12] = dMo17879D;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        double[] dArr = (double[]) obj;
        AbstractC6405j.m14278f(dArr, "<this>");
        C9332s c9332s = new C9332s();
        c9332s.f38339a = dArr;
        c9332s.f38340b = dArr.length;
        c9332s.mo18509b(10);
        return c9332s;
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: j */
    public final Object mo18506j() {
        return new double[0];
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: k */
    public final void mo18507k(InterfaceC8732b encoder, Object obj, int i11) {
        double[] content = (double[]) obj;
        AbstractC6405j.m14278f(encoder, "encoder");
        AbstractC6405j.m14278f(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo17896d(this.f38280b, i12, content[i12]);
        }
    }
}
