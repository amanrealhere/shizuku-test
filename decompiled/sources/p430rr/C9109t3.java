package p430rr;

import p403qr.AbstractC8618d;
import p403qr.C8648n;
import p403qr.EnumC8645m;

/* JADX INFO: renamed from: rr.t3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9109t3 {

    /* JADX INFO: renamed from: a */
    public final AbstractC8618d f37732a;

    /* JADX INFO: renamed from: b */
    public EnumC8645m f37733b;

    /* JADX INFO: renamed from: c */
    public boolean f37734c = false;

    /* JADX INFO: renamed from: d */
    public C8648n f37735d = C8648n.m17816a(EnumC8645m.IDLE);

    public C9109t3(AbstractC8618d abstractC8618d, EnumC8645m enumC8645m) {
        this.f37732a = abstractC8618d;
        this.f37733b = enumC8645m;
    }

    /* JADX INFO: renamed from: a */
    public static void m18409a(C9109t3 c9109t3, EnumC8645m enumC8645m) {
        c9109t3.f37733b = enumC8645m;
        if (enumC8645m == EnumC8645m.READY || enumC8645m == EnumC8645m.TRANSIENT_FAILURE) {
            c9109t3.f37734c = true;
        } else if (enumC8645m == EnumC8645m.IDLE) {
            c9109t3.f37734c = false;
        }
    }
}
