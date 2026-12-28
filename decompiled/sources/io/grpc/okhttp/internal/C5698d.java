package io.grpc.okhttp.internal;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: renamed from: io.grpc.okhttp.internal.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5698d {

    /* JADX INFO: renamed from: a */
    public final String f25861a;

    /* JADX INFO: renamed from: b */
    public final int f25862b;

    /* JADX INFO: renamed from: c */
    public int f25863c;

    /* JADX INFO: renamed from: d */
    public int f25864d;

    /* JADX INFO: renamed from: e */
    public int f25865e;

    /* JADX INFO: renamed from: f */
    public int f25866f;

    /* JADX INFO: renamed from: g */
    public char[] f25867g;

    public C5698d(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f25861a = name;
        this.f25862b = name.length();
    }

    /* JADX INFO: renamed from: a */
    public final int m13240a(int i11) {
        int i12;
        int i13;
        int i14 = i11 + 1;
        int i15 = this.f25862b;
        String str = this.f25861a;
        if (i14 >= i15) {
            throw new IllegalStateException("Malformed DN: " + str);
        }
        char[] cArr = this.f25867g;
        char c11 = cArr[i11];
        if (c11 >= '0' && c11 <= '9') {
            i12 = c11 - '0';
        } else if (c11 >= 'a' && c11 <= 'f') {
            i12 = c11 - 'W';
        } else {
            if (c11 < 'A' || c11 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i12 = c11 - '7';
        }
        char c12 = cArr[i14];
        if (c12 >= '0' && c12 <= '9') {
            i13 = c12 - '0';
        } else if (c12 >= 'a' && c12 <= 'f') {
            i13 = c12 - 'W';
        } else {
            if (c12 < 'A' || c12 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i13 = c12 - '7';
        }
        return (i12 << 4) + i13;
    }

    /* JADX INFO: renamed from: b */
    public final char m13241b() {
        int i11;
        int i12;
        int i13 = this.f25863c + 1;
        this.f25863c = i13;
        int i14 = this.f25862b;
        if (i13 == i14) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f25861a);
        }
        char c11 = this.f25867g[i13];
        if (c11 != ' ' && c11 != '%' && c11 != '\\' && c11 != '_' && c11 != '\"' && c11 != '#') {
            switch (c11) {
                default:
                    switch (c11) {
                        case ';':
                        case '<':
                        case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                        case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                            break;
                        default:
                            int iM13240a = m13240a(i13);
                            this.f25863c++;
                            if (iM13240a < 128) {
                                return (char) iM13240a;
                            }
                            if (iM13240a < 192 || iM13240a > 247) {
                                return '?';
                            }
                            if (iM13240a <= 223) {
                                i11 = iM13240a & 31;
                                i12 = 1;
                            } else if (iM13240a <= 239) {
                                i11 = iM13240a & 15;
                                i12 = 2;
                            } else {
                                i11 = iM13240a & 7;
                                i12 = 3;
                            }
                            for (int i15 = 0; i15 < i12; i15++) {
                                int i16 = this.f25863c;
                                int i17 = i16 + 1;
                                this.f25863c = i17;
                                if (i17 == i14 || this.f25867g[i17] != '\\') {
                                    return '?';
                                }
                                int i18 = i16 + 2;
                                this.f25863c = i18;
                                int iM13240a2 = m13240a(i18);
                                this.f25863c++;
                                if ((iM13240a2 & 192) != 128) {
                                    return '?';
                                }
                                i11 = (i11 << 6) + (iM13240a2 & 63);
                            }
                            return (char) i11;
                    }
                case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                case '+':
                case ',':
                    return c11;
            }
        }
        return c11;
    }

    /* JADX INFO: renamed from: c */
    public final String m13242c() {
        int i11;
        int i12;
        int i13;
        char c11;
        int i14;
        char c12;
        char c13;
        while (true) {
            i11 = this.f25863c;
            i12 = this.f25862b;
            if (i11 >= i12 || this.f25867g[i11] != ' ') {
                break;
            }
            this.f25863c = i11 + 1;
        }
        if (i11 == i12) {
            return null;
        }
        this.f25864d = i11;
        this.f25863c = i11 + 1;
        while (true) {
            i13 = this.f25863c;
            if (i13 >= i12 || (c13 = this.f25867g[i13]) == '=' || c13 == ' ') {
                break;
            }
            this.f25863c = i13 + 1;
        }
        String str = this.f25861a;
        if (i13 >= i12) {
            throw new IllegalStateException("Unexpected end of DN: " + str);
        }
        this.f25865e = i13;
        if (this.f25867g[i13] == ' ') {
            while (true) {
                i14 = this.f25863c;
                if (i14 >= i12 || (c12 = this.f25867g[i14]) == '=' || c12 != ' ') {
                    break;
                }
                this.f25863c = i14 + 1;
            }
            if (this.f25867g[i14] != '=' || i14 == i12) {
                throw new IllegalStateException("Unexpected end of DN: " + str);
            }
        }
        this.f25863c++;
        while (true) {
            int i15 = this.f25863c;
            if (i15 >= i12 || this.f25867g[i15] != ' ') {
                break;
            }
            this.f25863c = i15 + 1;
        }
        int i16 = this.f25865e;
        int i17 = this.f25864d;
        if (i16 - i17 > 4) {
            char[] cArr = this.f25867g;
            if (cArr[i17 + 3] == '.' && (((c11 = cArr[i17]) == 'O' || c11 == 'o') && ((cArr[i17 + 1] == 'I' || cArr[i17 + 1] == 'i') && (cArr[i17 + 2] == 'D' || cArr[i17 + 2] == 'd')))) {
                this.f25864d = i17 + 4;
            }
        }
        char[] cArr2 = this.f25867g;
        int i18 = this.f25864d;
        return new String(cArr2, i18, i16 - i18);
    }
}
