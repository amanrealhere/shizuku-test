package p474u9;

import com.google.protobuf.AbstractC1944pa;
import com.google.protobuf.AbstractC1957r;
import com.google.protobuf.EnumC2004ua;
import com.google.protobuf.EnumC2064za;

/* JADX INFO: renamed from: u9.k5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10171k5 {
    /* JADX INFO: renamed from: a */
    public static Object m19430a(AbstractC1957r abstractC1957r, EnumC2004ua enumC2004ua, EnumC2064za enumC2064za) {
        switch (AbstractC1944pa.f7957a[enumC2004ua.ordinal()]) {
            case 1:
                return Double.valueOf(abstractC1957r.mo4376m());
            case 2:
                return Float.valueOf(abstractC1957r.mo4380q());
            case 3:
                return Long.valueOf(abstractC1957r.mo4383t());
            case 4:
                return Long.valueOf(abstractC1957r.mo4360F());
            case 5:
                return Integer.valueOf(abstractC1957r.mo4382s());
            case 6:
                return Long.valueOf(abstractC1957r.mo4379p());
            case 7:
                return Integer.valueOf(abstractC1957r.mo4378o());
            case 8:
                return Boolean.valueOf(abstractC1957r.mo4374k());
            case 9:
                return abstractC1957r.mo4375l();
            case 10:
                return Integer.valueOf(abstractC1957r.mo4359E());
            case 11:
                return Integer.valueOf(abstractC1957r.mo4387x());
            case 12:
                return Long.valueOf(abstractC1957r.mo4388y());
            case 13:
                return Integer.valueOf(abstractC1957r.mo4389z());
            case 14:
                return Long.valueOf(abstractC1957r.mo4355A());
            case 15:
                return enumC2064za.mo4725a(abstractC1957r);
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
