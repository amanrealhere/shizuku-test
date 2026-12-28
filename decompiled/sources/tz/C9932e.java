package tz;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.math.BigInteger;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;

/* JADX INFO: renamed from: tz.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9932e extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public final C8768l f40665a;

    /* JADX INFO: renamed from: b */
    public final C8768l f40666b;

    /* JADX INFO: renamed from: c */
    public final C8768l f40667c;

    public C9932e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f40665a = new C8768l(bigInteger);
        this.f40666b = new C8768l(bigInteger2);
        this.f40667c = new C8768l(bigInteger3);
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        C8756h c8756h = new C8756h(4);
        c8756h.m17969a(C8768l.m17997K(SpenSettingSelectionInfo.FIND_TYPE_FORMULA));
        c8756h.m17969a(this.f40665a);
        c8756h.m17969a(this.f40666b);
        c8756h.m17969a(this.f40667c);
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        return c8737a1;
    }
}
