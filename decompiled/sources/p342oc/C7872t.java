package p342oc;

import j10.C5990f;
import p373pc.C8218c;

/* JADX INFO: renamed from: oc.t */
/* JADX INFO: loaded from: classes.dex */
public final class C7872t extends AbstractC7874v {

    /* JADX INFO: renamed from: a */
    public final String f32744a;

    /* JADX INFO: renamed from: b */
    public final C5990f f32745b;

    static {
        new C7872t("");
    }

    public C7872t(String str) {
        if (str == null) {
            throw new NullPointerException("string == null");
        }
        this.f32744a = str.intern();
        int length = str.length();
        byte[] bArr = new byte[length * 3];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt != 0 && cCharAt < 128) {
                bArr[i11] = (byte) cCharAt;
                i11++;
            } else if (cCharAt < 2048) {
                bArr[i11] = (byte) (((cCharAt >> 6) & 31) | 192);
                bArr[i11 + 1] = (byte) ((cCharAt & '?') | 128);
                i11 += 2;
            } else {
                bArr[i11] = (byte) (((cCharAt >> '\f') & 15) | 224);
                bArr[i11 + 1] = (byte) (((cCharAt >> 6) & 63) | 128);
                bArr[i11 + 2] = (byte) ((cCharAt & '?') | 128);
                i11 += 3;
            }
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        this.f32745b = new C5990f(bArr2, 2);
    }

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        String str = this.f32744a;
        int length = str.length();
        StringBuilder sb2 = new StringBuilder((length * 3) / 2);
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= ' ' && cCharAt < 127) {
                if (cCharAt == '\'' || cCharAt == '\"' || cCharAt == '\\') {
                    sb2.append('\\');
                }
                sb2.append(cCharAt);
            } else if (cCharAt > 127) {
                sb2.append("\\u");
                sb2.append(Character.forDigit(cCharAt >> '\f', 16));
                sb2.append(Character.forDigit((cCharAt >> '\b') & 15, 16));
                sb2.append(Character.forDigit((cCharAt >> 4) & 15, 16));
                sb2.append(Character.forDigit(cCharAt & 15, 16));
            } else if (cCharAt == '\t') {
                sb2.append("\\t");
            } else if (cCharAt == '\n') {
                sb2.append("\\n");
            } else if (cCharAt != '\r') {
                char cCharAt2 = i11 < length + (-1) ? str.charAt(i11 + 1) : (char) 0;
                boolean z9 = cCharAt2 >= '0' && cCharAt2 <= '7';
                sb2.append('\\');
                for (int i12 = 6; i12 >= 0; i12 -= 3) {
                    char c11 = (char) (((cCharAt >> i12) & 7) + 48);
                    if (c11 != '0' || z9) {
                        sb2.append(c11);
                        z9 = true;
                    }
                }
                if (!z9) {
                    sb2.append('0');
                }
            } else {
                sb2.append("\\r");
            }
            i11++;
        }
        return sb2.toString();
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: d */
    public final int mo16605d(AbstractC7853a abstractC7853a) {
        return this.f32744a.compareTo(((C7872t) abstractC7853a).f32744a);
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: e */
    public final String mo16606e() {
        return "utf8";
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7872t)) {
            return false;
        }
        return this.f32744a.equals(((C7872t) obj).f32744a);
    }

    /* JADX INFO: renamed from: f */
    public final String m16613f() {
        return "\"" + mo13896a() + '\"';
    }

    @Override // p373pc.InterfaceC8219d
    public final C8218c getType() {
        return C8218c.f34704l2;
    }

    public final int hashCode() {
        return this.f32744a.hashCode();
    }

    public final String toString() {
        return "string{\"" + mo13896a() + "\"}";
    }
}
