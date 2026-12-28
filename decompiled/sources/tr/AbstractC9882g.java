package tr;

import java.util.Locale;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: tr.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9882g {

    /* JADX INFO: renamed from: a */
    public static final String[] f40532a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: b */
    public static final String[] f40533b = new String[64];

    /* JADX INFO: renamed from: c */
    public static final String[] f40534c = new String[256];

    static {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            String[] strArr = f40534c;
            if (i12 >= strArr.length) {
                break;
            }
            strArr[i12] = String.format("%8s", Integer.toBinaryString(i12)).replace(' ', '0');
            i12++;
        }
        String[] strArr2 = f40533b;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i13 = iArr[0];
        strArr2[i13 | 8] = AbstractC0073a.m167s(new StringBuilder(), strArr2[i13], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i14 = 0; i14 < 3; i14++) {
            int i15 = iArr2[i14];
            int i16 = iArr[0];
            String[] strArr3 = f40533b;
            int i17 = i16 | i15;
            strArr3[i17] = strArr3[i16] + '|' + strArr3[i15];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i16]);
            sb2.append('|');
            strArr3[i17 | 8] = AbstractC0073a.m167s(sb2, strArr3[i15], "|PADDED");
        }
        while (true) {
            String[] strArr4 = f40533b;
            if (i11 >= strArr4.length) {
                return;
            }
            if (strArr4[i11] == null) {
                strArr4[i11] = f40534c[i11];
            }
            i11++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX INFO: renamed from: a */
    public static String m19113a(boolean z9, int i11, int i12, byte b9, byte b11) {
        String strReplace;
        String str = b9 < 10 ? f40532a[b9] : String.format("0x%02x", Byte.valueOf(b9));
        if (b11 == 0) {
            strReplace = "";
        } else {
            String[] strArr = f40534c;
            if (b9 == 2 || b9 == 3) {
                strReplace = strArr[b11];
            } else if (b9 == 4 || b9 == 6) {
                strReplace = b11 == 1 ? "ACK" : strArr[b11];
            } else if (b9 == 7 || b9 == 8) {
                strReplace = strArr[b11];
            } else {
                String str2 = b11 < 64 ? f40533b[b11] : strArr[b11];
                if (b9 != 5 || (b11 & 4) == 0) {
                    strReplace = (b9 != 0 || (b11 & 32) == 0) ? str2 : str2.replace("PRIORITY", "COMPRESSED");
                } else {
                    strReplace = str2.replace("HEADERS", "PUSH_PROMISE");
                }
            }
        }
        return String.format(Locale.US, "%s 0x%08x %5d %-13s %s", z9 ? "<<" : ">>", Integer.valueOf(i11), Integer.valueOf(i12), str, strReplace);
    }
}
