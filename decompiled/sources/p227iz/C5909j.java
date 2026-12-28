package p227iz;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p004a3.AbstractC0073a;
import p253jz.AbstractC6247b;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: iz.j */
/* JADX INFO: loaded from: classes2.dex */
public class C5909j implements Serializable, Comparable {

    /* JADX INFO: renamed from: d */
    public static final C5909j f26513d = new C5909j(new byte[0]);

    /* JADX INFO: renamed from: a */
    public final byte[] f26514a;

    /* JADX INFO: renamed from: b */
    public transient int f26515b;

    /* JADX INFO: renamed from: c */
    public transient String f26516c;

    public C5909j(byte[] data) {
        AbstractC6405j.m14278f(data, "data");
        this.f26514a = data;
    }

    /* JADX INFO: renamed from: g */
    public static final C5909j m13543g(byte... data) {
        AbstractC6405j.m14278f(data, "data");
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
        return new C5909j(bArrCopyOf);
    }

    /* JADX INFO: renamed from: a */
    public String mo13544a() {
        byte[] map = AbstractC5899a.f26490a;
        byte[] bArr = this.f26514a;
        AbstractC6405j.m14278f(bArr, "<this>");
        AbstractC6405j.m14278f(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            byte b9 = bArr[i11];
            int i13 = i11 + 2;
            byte b11 = bArr[i11 + 1];
            i11 += 3;
            byte b12 = bArr[i13];
            bArr2[i12] = map[(b9 & 255) >> 2];
            bArr2[i12 + 1] = map[((b9 & 3) << 4) | ((b11 & 255) >> 4)];
            int i14 = i12 + 3;
            bArr2[i12 + 2] = map[((b11 & 15) << 2) | ((b12 & 255) >> 6)];
            i12 += 4;
            bArr2[i14] = map[b12 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b13 = bArr[i11];
            bArr2[i12] = map[(b13 & 255) >> 2];
            bArr2[i12 + 1] = map[(b13 & 3) << 4];
            bArr2[i12 + 2] = 61;
            bArr2[i12 + 3] = 61;
        } else if (length2 == 2) {
            int i15 = i11 + 1;
            byte b14 = bArr[i11];
            byte b15 = bArr[i15];
            bArr2[i12] = map[(b14 & 255) >> 2];
            bArr2[i12 + 1] = map[((b14 & 3) << 4) | ((b15 & 255) >> 4)];
            bArr2[i12 + 2] = map[(b15 & 15) << 2];
            bArr2[i12 + 3] = 61;
        }
        return new String(bArr2, AbstractC12151a.f46090a);
    }

    /* JADX INFO: renamed from: b */
    public C5909j mo13545b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f26514a, 0, mo13546c());
        byte[] bArrDigest = messageDigest.digest();
        AbstractC6405j.m14275c(bArrDigest);
        return new C5909j(bArrDigest);
    }

    /* JADX INFO: renamed from: c */
    public int mo13546c() {
        return this.f26514a.length;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C5909j other = (C5909j) obj;
        AbstractC6405j.m14278f(other, "other");
        int iMo13546c = mo13546c();
        int iMo13546c2 = other.mo13546c();
        int iMin = Math.min(iMo13546c, iMo13546c2);
        for (int i11 = 0; i11 < iMin; i11++) {
            int iMo13549f = mo13549f(i11) & 255;
            int iMo13549f2 = other.mo13549f(i11) & 255;
            if (iMo13549f != iMo13549f2) {
                return iMo13549f < iMo13549f2 ? -1 : 1;
            }
        }
        if (iMo13546c == iMo13546c2) {
            return 0;
        }
        return iMo13546c < iMo13546c2 ? -1 : 1;
    }

    /* JADX INFO: renamed from: d */
    public String mo13547d() {
        byte[] bArr = this.f26514a;
        char[] cArr = new char[bArr.length * 2];
        int i11 = 0;
        for (byte b9 : bArr) {
            int i12 = i11 + 1;
            char[] cArr2 = AbstractC6247b.f27689a;
            cArr[i11] = cArr2[(b9 >> 4) & 15];
            i11 += 2;
            cArr[i12] = cArr2[b9 & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: e */
    public byte[] mo13548e() {
        return this.f26514a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5909j) {
            C5909j c5909j = (C5909j) obj;
            int iMo13546c = c5909j.mo13546c();
            byte[] bArr = this.f26514a;
            if (iMo13546c == bArr.length && c5909j.mo13551i(bArr, 0, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public byte mo13549f(int i11) {
        return this.f26514a[i11];
    }

    /* JADX INFO: renamed from: h */
    public boolean mo13550h(C5909j other, int i11) {
        AbstractC6405j.m14278f(other, "other");
        return other.mo13551i(this.f26514a, 0, 0, i11);
    }

    public int hashCode() {
        int i11 = this.f26515b;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = Arrays.hashCode(this.f26514a);
        this.f26515b = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo13551i(byte[] other, int i11, int i12, int i13) {
        AbstractC6405j.m14278f(other, "other");
        if (i11 < 0) {
            return false;
        }
        byte[] bArr = this.f26514a;
        return i11 <= bArr.length - i13 && i12 >= 0 && i12 <= other.length - i13 && AbstractC5901b.m13491a(bArr, i11, i12, other, i13);
    }

    /* JADX INFO: renamed from: j */
    public C5909j mo13552j() {
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f26514a;
            if (i11 >= bArr.length) {
                return this;
            }
            byte b9 = bArr[i11];
            if (b9 >= 65 && b9 <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i11] = (byte) (b9 + 32);
                for (int i12 = i11 + 1; i12 < bArrCopyOf.length; i12++) {
                    byte b11 = bArrCopyOf[i12];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i12] = (byte) (b11 + 32);
                    }
                }
                return new C5909j(bArrCopyOf);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: k */
    public byte[] mo13553k() {
        byte[] bArr = this.f26514a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        AbstractC6405j.m14277e(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: l */
    public final String m13554l() {
        String str = this.f26516c;
        if (str != null) {
            return str;
        }
        byte[] bArrMo13548e = mo13548e();
        AbstractC6405j.m14278f(bArrMo13548e, "<this>");
        String str2 = new String(bArrMo13548e, AbstractC12151a.f46090a);
        this.f26516c = str2;
        return str2;
    }

    /* JADX INFO: renamed from: n */
    public void mo13555n(C5906g c5906g, int i11) {
        c5906g.write(this.f26514a, 0, i11);
    }

    /* JADX WARN: Code duplicated, block: B:179:0x01b6 A[EDGE_INSN: B:179:0x01b6->B:180:0x01b7 BREAK  A[LOOP:0: B:7:0x000e->B:241:0x000e]] */
    public String toString() {
        byte b9;
        int i11;
        C5909j c5909j = this;
        byte[] bArr = c5909j.f26514a;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        loop0: while (i12 < length) {
            byte b11 = bArr[i12];
            if (b11 < 0) {
                if ((b11 >> 5) != -2) {
                    if ((b11 >> 4) != -2) {
                        if ((b11 >> 3) != -2) {
                            if (i14 == 64) {
                                break;
                            }
                            i13 = -1;
                            break;
                        }
                        int i15 = i12 + 3;
                        if (length > i15) {
                            byte b12 = bArr[i12 + 1];
                            if ((b12 & 192) != 128) {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                            byte b13 = bArr[i12 + 2];
                            if ((b13 & 192) != 128) {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                            byte b14 = bArr[i15];
                            if ((b14 & 192) != 128) {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                            int i16 = (((b14 ^ 3678080) ^ (b13 << 6)) ^ (b12 << 12)) ^ (b11 << 18);
                            if (i16 <= 1114111) {
                                if (55296 <= i16 && i16 < 57344) {
                                    if (i14 == 64) {
                                        break;
                                    }
                                    i13 = -1;
                                    break;
                                }
                                if (i16 >= 65536) {
                                    i11 = i14 + 1;
                                    if (i14 == 64) {
                                        break;
                                    }
                                    if ((i16 != 10 && i16 != 13 && ((i16 >= 0 && i16 < 32) || (127 <= i16 && i16 < 160))) || i16 == 65533) {
                                        i13 = -1;
                                        break;
                                    }
                                    i13 += i16 < 65536 ? 1 : 2;
                                    i12 += 4;
                                    i14 = i11;
                                } else {
                                    if (i14 == 64) {
                                        break;
                                    }
                                    i13 = -1;
                                    break;
                                }
                            } else {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                        } else {
                            if (i14 == 64) {
                                break;
                            }
                            i13 = -1;
                            break;
                        }
                    } else {
                        int i17 = i12 + 2;
                        if (length > i17) {
                            byte b15 = bArr[i12 + 1];
                            if ((b15 & 192) != 128) {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                            byte b16 = bArr[i17];
                            if ((b16 & 192) != 128) {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                            int i18 = ((b16 ^ (-123008)) ^ (b15 << 6)) ^ (b11 << 12);
                            if (i18 >= 2048) {
                                if (55296 <= i18 && i18 < 57344) {
                                    if (i14 == 64) {
                                        break;
                                    }
                                    i13 = -1;
                                    break;
                                }
                                i11 = i14 + 1;
                                if (i14 == 64) {
                                    break;
                                }
                                if ((i18 != 10 && i18 != 13 && ((i18 >= 0 && i18 < 32) || (127 <= i18 && i18 < 160))) || i18 == 65533) {
                                    i13 = -1;
                                    break;
                                }
                                i13 += i18 < 65536 ? 1 : 2;
                                i12 += 3;
                                i14 = i11;
                            } else {
                                if (i14 == 64) {
                                    break;
                                }
                                i13 = -1;
                                break;
                            }
                        } else {
                            if (i14 == 64) {
                                break;
                            }
                            i13 = -1;
                            break;
                        }
                    }
                } else {
                    int i19 = i12 + 1;
                    if (length > i19) {
                        byte b17 = bArr[i19];
                        if ((b17 & 192) != 128) {
                            if (i14 == 64) {
                                break;
                            }
                            i13 = -1;
                            break;
                        }
                        int i21 = (b17 ^ 3968) ^ (b11 << 6);
                        if (i21 >= 128) {
                            i11 = i14 + 1;
                            if (i14 == 64) {
                                break;
                            }
                            if ((i21 != 10 && i21 != 13 && ((i21 >= 0 && i21 < 32) || (127 <= i21 && i21 < 160))) || i21 == 65533) {
                                i13 = -1;
                                break;
                            }
                            i13 += i21 < 65536 ? 1 : 2;
                            i12 += 2;
                            i14 = i11;
                        } else {
                            if (i14 == 64) {
                                break;
                            }
                            i13 = -1;
                            break;
                        }
                    } else {
                        if (i14 == 64) {
                            break;
                        }
                        i13 = -1;
                        break;
                    }
                }
            } else {
                int i22 = i14 + 1;
                if (i14 == 64) {
                    break;
                }
                if ((b11 == 10 || b11 == 13 || ((b11 < 0 || b11 >= 32) && (127 > b11 || b11 >= 160))) && b11 != 65533) {
                    i13 += b11 < 65536 ? 1 : 2;
                    i12++;
                    while (true) {
                        i14 = i22;
                        if (i12 < length && (b9 = bArr[i12]) >= 0) {
                            i12++;
                            i22 = i14 + 1;
                            if (i14 == 64) {
                                break loop0;
                            }
                            if ((b9 == 10 || b9 == 13 || ((b9 < 0 || b9 >= 32) && (127 > b9 || b9 >= 160))) && b9 != 65533) {
                                i13 += b9 < 65536 ? 1 : 2;
                            }
                        }
                    }
                }
                i13 = -1;
                break;
            }
        }
        if (i13 != -1) {
            String strM13554l = c5909j.m13554l();
            String strSubstring = strM13554l.substring(0, i13);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            String strM21691l = AbstractC12172v.m21691l(AbstractC12172v.m21691l(AbstractC12172v.m21691l(strSubstring, "\\", "\\\\", false), "\n", "\\n", false), "\r", "\\r", false);
            if (i13 >= strM13554l.length()) {
                return AbstractC0073a.m155g(']', "[text=", strM21691l);
            }
            return "[size=" + bArr.length + " text=" + strM21691l + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + c5909j.mo13547d() + ']';
        }
        StringBuilder sb2 = new StringBuilder("[size=");
        sb2.append(bArr.length);
        sb2.append(" hex=");
        if (64 > bArr.length) {
            throw new IllegalArgumentException(AbstractC0073a.m166r(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
        }
        if (64 != bArr.length) {
            c5909j = new C5909j(AbstractC7329l.m15697n(0, 64, bArr));
        }
        sb2.append(c5909j.mo13547d());
        sb2.append("…]");
        return sb2.toString();
    }
}
