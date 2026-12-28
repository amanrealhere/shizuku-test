package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;

/* JADX INFO: renamed from: ry.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9318n0 extends AbstractC9295f1 {

    /* JADX INFO: renamed from: c */
    public static final C9318n0 f38312c = new C9318n0(C9321o0.f38315a);

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        long[] jArr = (long[]) obj;
        AbstractC6405j.m14278f(jArr, "<this>");
        return jArr.length;
    }

    @Override // p434ry.AbstractC9329r, p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        C9315m0 builder = (C9315m0) obj;
        AbstractC6405j.m14278f(builder, "builder");
        long jMo17888s = interfaceC8731a.mo17888s(this.f38280b, i11);
        builder.mo18509b(builder.mo18510d() + 1);
        long[] jArr = builder.f38306a;
        int i12 = builder.f38307b;
        builder.f38307b = i12 + 1;
        jArr[i12] = jMo17888s;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        long[] jArr = (long[]) obj;
        AbstractC6405j.m14278f(jArr, "<this>");
        C9315m0 c9315m0 = new C9315m0();
        c9315m0.f38306a = jArr;
        c9315m0.f38307b = jArr.length;
        c9315m0.mo18509b(10);
        return c9315m0;
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: j */
    public final Object mo18506j() {
        return new long[0];
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: k */
    public final void mo18507k(InterfaceC8732b encoder, Object obj, int i11) {
        long[] content = (long[]) obj;
        AbstractC6405j.m14278f(encoder, "encoder");
        AbstractC6405j.m14278f(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo17898p(this.f38280b, i12, content[i12]);
        }
    }
}
