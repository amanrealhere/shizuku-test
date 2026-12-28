package p545x9;

import java.nio.charset.Charset;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import p268kt.AbstractC6436a;
import p355os.C7978e;

/* JADX INFO: renamed from: x9.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11917w {
    /* JADX INFO: renamed from: a */
    public static final Charset m21308a(C7978e c7978e) {
        AbstractC6405j.m14278f(c7978e, "<this>");
        String strM11032w = c7978e.m11032w("charset");
        if (strM11032w != null) {
            try {
                return Charset.forName(strM11032w);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final C7978e m21309b(C7978e c7978e, Charset charset) {
        AbstractC6405j.m14278f(c7978e, "<this>");
        AbstractC6405j.m14278f(charset, "charset");
        String lowerCase = c7978e.f33868d.toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return !lowerCase.equals("text") ? c7978e : c7978e.m17050A(AbstractC6436a.m14323d(charset));
    }
}
