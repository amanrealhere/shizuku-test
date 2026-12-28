package dz;

import org.conscrypt.Conscrypt;

/* JADX INFO: renamed from: dz.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4082e {
    /* JADX INFO: renamed from: a */
    public static boolean m11526a() {
        Conscrypt.Version version = Conscrypt.version();
        if (version.major() != 2) {
            if (version.major() <= 2) {
                return false;
            }
        } else if (version.minor() != 1) {
            if (version.minor() <= 1) {
                return false;
            }
        } else if (version.patch() < 0) {
            return false;
        }
        return true;
    }
}
