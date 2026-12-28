package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;

/* JADX INFO: renamed from: ry.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9293f extends AbstractC9295f1 {

    /* JADX INFO: renamed from: c */
    public static final C9293f f38278c = new C9293f(C9296g.f38281a);

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        AbstractC6405j.m14278f(zArr, "<this>");
        return zArr.length;
    }

    @Override // p434ry.AbstractC9329r, p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        C9289e builder = (C9289e) obj;
        AbstractC6405j.m14278f(builder, "builder");
        boolean zMo17882d = interfaceC8731a.mo17882d(this.f38280b, i11);
        builder.mo18509b(builder.mo18510d() + 1);
        boolean[] zArr = builder.f38269a;
        int i12 = builder.f38270b;
        builder.f38270b = i12 + 1;
        zArr[i12] = zMo17882d;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        AbstractC6405j.m14278f(zArr, "<this>");
        C9289e c9289e = new C9289e();
        c9289e.f38269a = zArr;
        c9289e.f38270b = zArr.length;
        c9289e.mo18509b(10);
        return c9289e;
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: j */
    public final Object mo18506j() {
        return new boolean[0];
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: k */
    public final void mo18507k(InterfaceC8732b encoder, Object obj, int i11) {
        boolean[] content = (boolean[]) obj;
        AbstractC6405j.m14278f(encoder, "encoder");
        AbstractC6405j.m14278f(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo17894D(this.f38280b, i12, content[i12]);
        }
    }
}
