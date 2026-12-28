package p513vy;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: vy.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10870j0 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static EnumC10872k0 m20250a(String javaName) {
        AbstractC6405j.m14278f(javaName, "javaName");
        int iHashCode = javaName.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (javaName.equals("TLSv1.1")) {
                            return EnumC10872k0.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (javaName.equals("TLSv1.2")) {
                            return EnumC10872k0.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (javaName.equals("TLSv1.3")) {
                            return EnumC10872k0.TLS_1_3;
                        }
                        break;
                }
            } else if (javaName.equals("TLSv1")) {
                return EnumC10872k0.TLS_1_0;
            }
        } else if (javaName.equals("SSLv3")) {
            return EnumC10872k0.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(javaName));
    }
}
