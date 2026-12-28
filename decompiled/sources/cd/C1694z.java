package cd;

import java.io.IOException;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;
import p610zc.C13117u;
import p610zc.EnumC13098e0;

/* JADX INFO: renamed from: cd.z */
/* JADX INFO: loaded from: classes.dex */
public final class C1694z extends AbstractC13102g0 {

    /* JADX INFO: renamed from: b */
    public static final C1690x f6715b = new C1690x(0, new C1694z(EnumC13098e0.LAZILY_PARSED_NUMBER));

    /* JADX INFO: renamed from: a */
    public final EnumC13098e0 f6716a;

    public C1694z(EnumC13098e0 enumC13098e0) {
        this.f6716a = enumC13098e0;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        EnumC5413b enumC5413bMo3509g0 = c5412a.mo3509g0();
        int i11 = AbstractC1692y.f6714a[enumC5413bMo3509g0.ordinal()];
        if (i11 == 1) {
            c5412a.mo3505W();
            return null;
        }
        if (i11 == 2 || i11 == 3) {
            return this.f6716a.mo22563a(c5412a);
        }
        throw new C13117u("Expecting number, got: " + enumC5413bMo3509g0 + "; at path " + c5412a.mo3514s());
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        c5414c.mo3526P((Number) obj);
    }
}
