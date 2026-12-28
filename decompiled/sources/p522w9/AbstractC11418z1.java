package p522w9;

import kotlin.jvm.internal.AbstractC6405j;
import p129ew.C4328o;
import p202hx.AbstractC5515z;
import p432rv.AbstractC9217p;
import p432rv.EnumC9187c;
import pw.EnumC8294c0;
import pw.EnumC8310h1;

/* JADX INFO: renamed from: w9.z1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11418z1 {
    /* JADX INFO: renamed from: a */
    public static final C4328o m20685a(EnumC8310h1 enumC8310h1) {
        switch (enumC8310h1 == null ? -1 : AbstractC5515z.f25354b[enumC8310h1.ordinal()]) {
            case 1:
                C4328o INTERNAL = AbstractC9217p.f38083d;
                AbstractC6405j.m14277e(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                C4328o PRIVATE = AbstractC9217p.f38080a;
                AbstractC6405j.m14277e(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                C4328o PRIVATE_TO_THIS = AbstractC9217p.f38081b;
                AbstractC6405j.m14277e(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                C4328o PROTECTED = AbstractC9217p.f38082c;
                AbstractC6405j.m14277e(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                C4328o PUBLIC = AbstractC9217p.f38084e;
                AbstractC6405j.m14277e(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                C4328o LOCAL = AbstractC9217p.f38085f;
                AbstractC6405j.m14277e(LOCAL, "LOCAL");
                return LOCAL;
            default:
                C4328o PRIVATE2 = AbstractC9217p.f38080a;
                AbstractC6405j.m14277e(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final EnumC9187c m20686b(EnumC8294c0 enumC8294c0) {
        int i11 = enumC8294c0 == null ? -1 : AbstractC5515z.f25353a[enumC8294c0.ordinal()];
        if (i11 == 1) {
            return EnumC9187c.DECLARATION;
        }
        if (i11 == 2) {
            return EnumC9187c.FAKE_OVERRIDE;
        }
        if (i11 != 3) {
            return i11 != 4 ? EnumC9187c.DECLARATION : EnumC9187c.SYNTHESIZED;
        }
        return EnumC9187c.DELEGATION;
    }
}
