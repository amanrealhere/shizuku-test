package p206i0;

import android.os.Build;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: i0.o0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5573o0 {

    /* JADX INFO: renamed from: a */
    public static final C5556g f25499a;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        f25499a = lowerCase.equals("robolectric") ? new C5556g() : null;
    }
}
