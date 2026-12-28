package ec;

import java.io.Serializable;
import java.util.Objects;
import p146fc.AbstractC4727c;
import p578y9.AbstractC12562of;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ec.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4222a implements Serializable {

    /* JADX INFO: renamed from: a */
    public final String f21347a;

    /* JADX INFO: renamed from: b */
    public final int f21348b;

    public C4222a(String str, int i11) {
        this.f21347a = str;
        this.f21348b = i11;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0096  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    /* JADX INFO: renamed from: a */
    public static C4222a m11690a(String str) {
        String strSubstring;
        String strSubstring2;
        byte b9;
        Long lValueOf;
        byte b11;
        Integer num;
        String[] strArr;
        str.getClass();
        if (str.startsWith("[")) {
            AbstractC12580pf.m22106c("Bracketed host-port string must start with a bracket: %s", str, str.charAt(0) == '[');
            int iIndexOf = str.indexOf(58);
            int iLastIndexOf = str.lastIndexOf(93);
            AbstractC12580pf.m22106c("Invalid bracketed host/port: %s", str, iIndexOf > -1 && iLastIndexOf > iIndexOf);
            String strSubstring3 = str.substring(1, iLastIndexOf);
            int i11 = iLastIndexOf + 1;
            if (i11 == str.length()) {
                strArr = new String[]{strSubstring3, ""};
            } else {
                AbstractC12580pf.m22106c("Only a colon may follow a close bracket: %s", str, str.charAt(i11) == ':');
                int i12 = iLastIndexOf + 2;
                for (int i13 = i12; i13 < str.length(); i13++) {
                    AbstractC12580pf.m22106c("Port must be numeric: %s", str, Character.isDigit(str.charAt(i13)));
                }
                strArr = new String[]{strSubstring3, str.substring(i12)};
            }
            strSubstring = strArr[0];
            strSubstring2 = strArr[1];
        } else {
            int iIndexOf2 = str.indexOf(58);
            if (iIndexOf2 >= 0) {
                int i14 = iIndexOf2 + 1;
                if (str.indexOf(58, i14) == -1) {
                    strSubstring = str.substring(0, iIndexOf2);
                    strSubstring2 = str.substring(i14);
                } else {
                    strSubstring = str;
                    strSubstring2 = null;
                }
            } else {
                strSubstring = str;
                strSubstring2 = null;
            }
        }
        if (AbstractC12562of.m22086a(strSubstring2)) {
            num = -1;
        } else {
            strSubstring2.getClass();
            if (!strSubstring2.isEmpty()) {
                int i15 = strSubstring2.charAt(0) == '-' ? 1 : 0;
                if (i15 != strSubstring2.length()) {
                    int i16 = i15 + 1;
                    char cCharAt = strSubstring2.charAt(i15);
                    if (cCharAt < 128) {
                        b9 = AbstractC4727c.f23066a[cCharAt];
                    } else {
                        byte[] bArr = AbstractC4727c.f23066a;
                        b9 = -1;
                    }
                    if (b9 >= 0 && b9 < 10) {
                        long j11 = -b9;
                        long j12 = 10;
                        long j13 = Long.MIN_VALUE / j12;
                        while (true) {
                            if (i16 >= strSubstring2.length()) {
                                if (i15 == 0) {
                                    if (j11 != Long.MIN_VALUE) {
                                        lValueOf = Long.valueOf(-j11);
                                        break;
                                    }
                                    break;
                                }
                                lValueOf = Long.valueOf(j11);
                                break;
                            }
                            int i17 = i16 + 1;
                            char cCharAt2 = strSubstring2.charAt(i16);
                            if (cCharAt2 < 128) {
                                b11 = AbstractC4727c.f23066a[cCharAt2];
                            } else {
                                byte[] bArr2 = AbstractC4727c.f23066a;
                                b11 = -1;
                            }
                            if (b11 >= 0 && b11 < 10 && j11 >= j13) {
                                long j14 = j11 * j12;
                                long j15 = b11;
                                if (j14 >= j15 - Long.MIN_VALUE) {
                                    j11 = j14 - j15;
                                    i16 = i17;
                                }
                            }
                            lValueOf = null;
                            break;
                        }
                    }
                    lValueOf = null;
                    break;
                }
                lValueOf = null;
                break;
            }
            lValueOf = null;
            break;
            Integer numValueOf = (lValueOf == null || lValueOf.longValue() != ((long) lValueOf.intValue())) ? null : Integer.valueOf(lValueOf.intValue());
            AbstractC12580pf.m22106c("Unparseable port number: %s", str, numValueOf != null);
            int iIntValue = numValueOf.intValue();
            AbstractC12580pf.m22106c("Port number out of range: %s", str, iIntValue >= 0 && iIntValue <= 65535);
            num = numValueOf;
        }
        return new C4222a(strSubstring, num.intValue());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4222a) {
            C4222a c4222a = (C4222a) obj;
            if (Objects.equals(this.f21347a, c4222a.f21347a) && this.f21348b == c4222a.f21348b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f21347a, Integer.valueOf(this.f21348b));
    }

    public final String toString() {
        String str = this.f21347a;
        StringBuilder sb2 = new StringBuilder(str.length() + 8);
        if (str.indexOf(58) >= 0) {
            sb2.append('[');
            sb2.append(str);
            sb2.append(']');
        } else {
            sb2.append(str);
        }
        int i11 = this.f21348b;
        if (i11 >= 0) {
            sb2.append(':');
            sb2.append(i11);
        }
        return sb2.toString();
    }
}
