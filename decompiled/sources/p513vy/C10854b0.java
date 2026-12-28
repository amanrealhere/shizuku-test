package p513vy;

import java.io.IOException;

/* JADX INFO: renamed from: vy.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10854b0 {
    /* JADX INFO: renamed from: a */
    public static EnumC10856c0 m20234a(String str) throws IOException {
        EnumC10856c0 enumC10856c0 = EnumC10856c0.HTTP_1_0;
        if (str.equals(enumC10856c0.protocol)) {
            return enumC10856c0;
        }
        EnumC10856c0 enumC10856c1 = EnumC10856c0.HTTP_1_1;
        if (str.equals(enumC10856c1.protocol)) {
            return enumC10856c1;
        }
        EnumC10856c0 enumC10856c2 = EnumC10856c0.H2_PRIOR_KNOWLEDGE;
        if (str.equals(enumC10856c2.protocol)) {
            return enumC10856c2;
        }
        EnumC10856c0 enumC10856c3 = EnumC10856c0.HTTP_2;
        if (str.equals(enumC10856c3.protocol)) {
            return enumC10856c3;
        }
        EnumC10856c0 enumC10856c4 = EnumC10856c0.SPDY_3;
        if (str.equals(enumC10856c4.protocol)) {
            return enumC10856c4;
        }
        EnumC10856c0 enumC10856c5 = EnumC10856c0.QUIC;
        if (str.equals(enumC10856c5.protocol)) {
            return enumC10856c5;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }
}
