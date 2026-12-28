package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import p409qy.InterfaceC8731a;
import p409qy.InterfaceC8732b;

/* JADX INFO: renamed from: ry.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C9302i extends AbstractC9295f1 {

    /* JADX INFO: renamed from: c */
    public static final C9302i f38291c = new C9302i(C9305j.f38295a);

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: d */
    public final int mo18501d(Object obj) {
        byte[] bArr = (byte[]) obj;
        AbstractC6405j.m14278f(bArr, "<this>");
        return bArr.length;
    }

    @Override // p434ry.AbstractC9329r, p434ry.AbstractC9273a
    /* JADX INFO: renamed from: f */
    public final void mo18503f(InterfaceC8731a interfaceC8731a, int i11, Object obj) {
        C9299h builder = (C9299h) obj;
        AbstractC6405j.m14278f(builder, "builder");
        byte bMo17885j = interfaceC8731a.mo17885j(this.f38280b, i11);
        builder.mo18509b(builder.mo18510d() + 1);
        byte[] bArr = builder.f38286a;
        int i12 = builder.f38287b;
        builder.f38287b = i12 + 1;
        bArr[i12] = bMo17885j;
    }

    @Override // p434ry.AbstractC9273a
    /* JADX INFO: renamed from: g */
    public final Object mo18504g(Object obj) {
        byte[] bArr = (byte[]) obj;
        AbstractC6405j.m14278f(bArr, "<this>");
        C9299h c9299h = new C9299h();
        c9299h.f38286a = bArr;
        c9299h.f38287b = bArr.length;
        c9299h.mo18509b(10);
        return c9299h;
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: j */
    public final Object mo18506j() {
        return new byte[0];
    }

    @Override // p434ry.AbstractC9295f1
    /* JADX INFO: renamed from: k */
    public final void mo18507k(InterfaceC8732b encoder, Object obj, int i11) {
        byte[] content = (byte[]) obj;
        AbstractC6405j.m14278f(encoder, "encoder");
        AbstractC6405j.m14278f(content, "content");
        for (int i12 = 0; i12 < i11; i12++) {
            encoder.mo17905x(this.f38280b, i12, content[i12]);
        }
    }
}
