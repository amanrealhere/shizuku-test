package p430rr;

import java.text.MessageFormat;
import java.util.logging.Level;
import p403qr.AbstractC8618d;
import p403qr.C8628g0;
import p403qr.EnumC8614c;

/* JADX INFO: renamed from: rr.v1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9121v1 extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public C8628g0 f37802j;

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: u */
    public final void mo17717u(EnumC8614c enumC8614c, String str) {
        C8628g0 c8628g0 = this.f37802j;
        Level levelM18382P = C9063n.m18382P(enumC8614c);
        if (C9084q.f37664c.isLoggable(levelM18382P)) {
            C9084q.m18394a(c8628g0, levelM18382P, str);
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: v */
    public final void mo17718v(EnumC8614c enumC8614c, String str, Object... objArr) {
        C8628g0 c8628g0 = this.f37802j;
        Level levelM18382P = C9063n.m18382P(enumC8614c);
        if (C9084q.f37664c.isLoggable(levelM18382P)) {
            C9084q.m18394a(c8628g0, levelM18382P, MessageFormat.format(str, objArr));
        }
    }
}
