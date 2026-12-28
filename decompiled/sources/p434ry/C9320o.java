package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;

/* JADX INFO: renamed from: ry.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C9320o extends AbstractC9295f1 {

    /* JADX INFO: renamed from: c */
    public static final C9320o f38314c = new C9320o(C9323p.f38319a);

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        char[] cArr = (char[]) obj;
        AbstractC6405j.m14278f(cArr, "<this>");
        return cArr.length;
    }

    @Override // p434ry.AbstractC9329r, p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        C9317n builder = (C9317n) obj;
        AbstractC6405j.m14278f(builder, "builder");
        char cMo17892y = interfaceC8731a.mo17892y(this.f38280b, i11);
        builder.mo18509b(builder.mo18510d() + 1);
        char[] cArr = builder.f38310a;
        int i12 = builder.f38311b;
        builder.f38311b = i12 + 1;
        cArr[i12] = cMo17892y;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        char[] cArr = (char[]) obj;
        AbstractC6405j.m14278f(cArr, "<this>");
        C9317n c9317n = new C9317n();
        c9317n.f38310a = cArr;
        c9317n.f38311b = cArr.length;
        c9317n.mo18509b(10);
        return c9317n;
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: j */
    public final Object mo18506j() {
        return new char[0];
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: k */
    public final void mo18507k(InterfaceC8732b encoder, Object obj, int i11) {
        char[] content = (char[]) obj;
        AbstractC6405j.m14278f(encoder, "encoder");
        AbstractC6405j.m14278f(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo17897m(this.f38280b, i12, content[i12]);
        }
    }
}
