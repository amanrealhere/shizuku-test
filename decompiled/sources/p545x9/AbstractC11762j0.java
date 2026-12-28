package p545x9;

import androidx.fragment.app.C0436e0;
import p295lx.EnumC6981c1;
import p360ox.AbstractC8068j;
import p360ox.EnumC8069k;

/* JADX INFO: renamed from: x9.j0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11762j0 {
    /* JADX INFO: renamed from: a */
    public static final EnumC8069k m21078a(EnumC6981c1 enumC6981c1) {
        int i11 = AbstractC8068j.f34129a[enumC6981c1.ordinal()];
        if (i11 == 1) {
            return EnumC8069k.INV;
        }
        if (i11 == 2) {
            return EnumC8069k.IN;
        }
        if (i11 == 3) {
            return EnumC8069k.OUT;
        }
        throw new C0436e0(7);
    }
}
