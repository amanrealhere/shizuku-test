package p048c8;

import p031b8.C1079b;
import p031b8.InterfaceC1083f;
import p087d8.AbstractC3957c;
import p498v7.C10703i;
import p498v7.C10718w;
import p543x7.C11643p;
import p543x7.InterfaceC11630c;

/* JADX INFO: renamed from: c8.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1590n implements InterfaceC1578b {

    /* JADX INFO: renamed from: a */
    public final String f6483a;

    /* JADX INFO: renamed from: b */
    public final EnumC1589m f6484b;

    /* JADX INFO: renamed from: c */
    public final C1079b f6485c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1083f f6486d;

    /* JADX INFO: renamed from: e */
    public final C1079b f6487e;

    /* JADX INFO: renamed from: f */
    public final C1079b f6488f;

    /* JADX INFO: renamed from: g */
    public final C1079b f6489g;

    /* JADX INFO: renamed from: h */
    public final C1079b f6490h;

    /* JADX INFO: renamed from: i */
    public final C1079b f6491i;

    /* JADX INFO: renamed from: j */
    public final boolean f6492j;

    /* JADX INFO: renamed from: k */
    public final boolean f6493k;

    public C1590n(String str, EnumC1589m enumC1589m, C1079b c1079b, InterfaceC1083f interfaceC1083f, C1079b c1079b2, C1079b c1079b3, C1079b c1079b4, C1079b c1079b5, C1079b c1079b6, boolean z9, boolean z11) {
        this.f6483a = str;
        this.f6484b = enumC1589m;
        this.f6485c = c1079b;
        this.f6486d = interfaceC1083f;
        this.f6487e = c1079b2;
        this.f6488f = c1079b3;
        this.f6489g = c1079b4;
        this.f6490h = c1079b5;
        this.f6491i = c1079b6;
        this.f6492j = z9;
        this.f6493k = z11;
    }

    @Override // p048c8.InterfaceC1578b
    /* JADX INFO: renamed from: a */
    public final InterfaceC11630c mo2694a(C10718w c10718w, C10703i c10703i, AbstractC3957c abstractC3957c) {
        return new C11643p(c10718w, abstractC3957c, this);
    }
}
