package p545x9;

import p417r7.C8914b;

/* JADX INFO: renamed from: x9.q8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11854q8 {
    /* JADX INFO: renamed from: a */
    public static void m21185a(String str) throws C8914b {
        if (str.length() == 0) {
            throw new C8914b("Empty array name", 4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21186b(String str) throws C8914b {
        if (str == null || str.length() == 0) {
            throw new C8914b("Empty property name", 4);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21187c(String str) throws C8914b {
        if (str == null || str.length() == 0) {
            throw new C8914b("Empty schema namespace URI", 4);
        }
    }
}
