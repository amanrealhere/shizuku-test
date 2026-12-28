package p578y9;

import android.os.Build;
import java.lang.reflect.Field;
import p545x9.AbstractC11804m6;

/* JADX INFO: renamed from: y9.v0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12673v0 {
    /* JADX INFO: renamed from: a */
    public static int m22196a() {
        Field fieldM21104c = AbstractC11804m6.m21104c("SEM_PLATFORM_INT", Build.VERSION.class);
        if (fieldM21104c == null || !(AbstractC11804m6.m21102a(null, fieldM21104c) instanceof Integer)) {
            return -1;
        }
        return ((Integer) AbstractC11804m6.m21102a(null, fieldM21104c)).intValue();
    }
}
