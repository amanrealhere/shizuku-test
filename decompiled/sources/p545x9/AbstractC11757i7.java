package p545x9;

import p004a3.AbstractC0073a;
import p410qz.AbstractC8808z;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: x9.i7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11757i7 {
    /* JADX INFO: renamed from: a */
    public static void m21070a(AbstractC8808z abstractC8808z) {
        String str;
        int i11 = abstractC8808z.f36749b;
        if (i11 == 128) {
            return;
        }
        if (i11 == 64) {
            str = "APPLICATION";
        } else if (i11 != 128) {
            str = i11 != 192 ? "UNIVERSAL" : "PRIVATE";
        } else {
            str = "CONTEXT";
        }
        throw new IllegalArgumentException(AbstractC0073a.m162n("Expected ", "CONTEXT", " tag but found ", str));
    }

    /* JADX INFO: renamed from: b */
    public static String m21071b(int i11, int i12) {
        String str;
        if (i11 == 64) {
            str = "[APPLICATION ";
        } else if (i11 != 128) {
            str = i11 != 192 ? "[UNIVERSAL " : "[PRIVATE ";
        } else {
            str = "[CONTEXT ";
        }
        return AbstractC8471a.m17546g(i12, str, "]");
    }
}
