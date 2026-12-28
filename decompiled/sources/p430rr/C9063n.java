package p430rr;

import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import java.text.MessageFormat;
import java.util.logging.Level;
import p403qr.AbstractC8618d;
import p403qr.C8615c0;
import p403qr.C8628g0;
import p403qr.EnumC8611b0;
import p403qr.EnumC8614c;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C9063n extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final C9084q f37598j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC9083p5 f37599k;

    public C9063n(C9084q c9084q, InterfaceC9083p5 interfaceC9083p5) {
        this.f37598j = c9084q;
        AbstractC12580pf.m22112i(interfaceC9083p5, ImageConst.KEY_PARAM_TIME);
        this.f37599k = interfaceC9083p5;
    }

    /* JADX INFO: renamed from: P */
    public static Level m18382P(EnumC8614c enumC8614c) {
        int i11 = AbstractC9056m.f37586a[enumC8614c.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return Level.FINE;
        }
        return i11 != 3 ? Level.FINEST : Level.FINER;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m18383O(EnumC8614c enumC8614c) {
        if (enumC8614c == EnumC8614c.DEBUG) {
            return false;
        }
        synchronized (this.f37598j.f37665a) {
        }
        return false;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: u */
    public final void mo17717u(EnumC8614c enumC8614c, String str) {
        EnumC8611b0 enumC8611b0;
        C9084q c9084q = this.f37598j;
        C8628g0 c8628g0 = c9084q.f37666b;
        Level levelM18382P = m18382P(enumC8614c);
        if (C9084q.f37664c.isLoggable(levelM18382P)) {
            C9084q.m18394a(c8628g0, levelM18382P, str);
        }
        if (!m18383O(enumC8614c) || enumC8614c == EnumC8614c.DEBUG) {
            return;
        }
        int i11 = AbstractC9056m.f37586a[enumC8614c.ordinal()];
        if (i11 != 1) {
            enumC8611b0 = i11 != 2 ? EnumC8611b0.CT_INFO : EnumC8611b0.CT_WARNING;
        } else {
            enumC8611b0 = EnumC8611b0.CT_ERROR;
        }
        EnumC8611b0 enumC8611b1 = enumC8611b0;
        long jMo18358c = this.f37599k.mo18358c();
        AbstractC12580pf.m22112i(str, "description");
        AbstractC12580pf.m22112i(enumC8611b1, "severity");
        new C8615c0(str, enumC8611b1, jMo18358c, null);
        synchronized (c9084q.f37665a) {
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: v */
    public final void mo17718v(EnumC8614c enumC8614c, String str, Object... objArr) {
        mo17717u(enumC8614c, (m18383O(enumC8614c) || C9084q.f37664c.isLoggable(m18382P(enumC8614c))) ? MessageFormat.format(str, objArr) : null);
    }
}
