package y40;

import h00.InterfaceC5238g;
import l00.AbstractC6502o;
import l00.C6481d0;
import l00.C6485f0;

/* JADX INFO: renamed from: y40.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12271c implements InterfaceC5238g {

    /* JADX INFO: renamed from: H */
    public static final C12271c f46497H;

    /* JADX INFO: renamed from: L */
    public static final C12271c f46498L;

    /* JADX INFO: renamed from: M */
    public static final C12271c f46499M;

    /* JADX INFO: renamed from: Q */
    public static final C12271c f46500Q;

    /* JADX INFO: renamed from: X */
    public static final C12271c f46501X;

    /* JADX INFO: renamed from: Y */
    public static final C12271c f46502Y;

    /* JADX INFO: renamed from: a */
    public final int f46503a;

    /* JADX INFO: renamed from: b */
    public final int f46504b;

    /* JADX INFO: renamed from: c */
    public final int f46505c;

    /* JADX INFO: renamed from: d */
    public final int f46506d;

    /* JADX INFO: renamed from: e */
    public final int f46507e;

    /* JADX INFO: renamed from: f */
    public final AbstractC6502o f46508f;

    /* JADX INFO: renamed from: s */
    public final EnumC12274f f46509s;

    static {
        EnumC12274f enumC12274f = EnumC12274f.CLASSIC;
        f46497H = new C12271c(3, enumC12274f);
        EnumC12274f enumC12274f2 = EnumC12274f.CIRCUMZENITHAL;
        f46498L = new C12271c(3, enumC12274f2);
        EnumC12274f enumC12274f3 = EnumC12274f.COMPRESSED;
        f46499M = new C12271c(3, enumC12274f3);
        f46500Q = new C12271c(5, enumC12274f);
        f46501X = new C12271c(5, enumC12274f2);
        f46502Y = new C12271c(5, enumC12274f3);
    }

    public C12271c(int i11, EnumC12274f enumC12274f) {
        AbstractC6502o c6481d0;
        if (i11 == 3) {
            this.f46503a = 68;
            this.f46504b = 32;
            this.f46505c = 48;
            c6481d0 = new C6481d0();
        } else {
            if (i11 != 5) {
                throw new IllegalArgumentException("No valid version. Please choose one of the following: 3, 5");
            }
            this.f46503a = 96;
            this.f46504b = 36;
            this.f46505c = 64;
            c6481d0 = new C6485f0();
        }
        this.f46508f = c6481d0;
        int i12 = this.f46503a;
        int i13 = this.f46504b;
        int i14 = this.f46505c;
        this.f46506d = i12 + i13 + i14;
        this.f46507e = i13 + i14;
        this.f46509s = enumC12274f;
    }
}
