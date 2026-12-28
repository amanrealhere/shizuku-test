package p404qs;

import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qs.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C8690d implements CharSequence {

    /* JADX INFO: renamed from: a */
    public final int f36504a;

    /* JADX INFO: renamed from: b */
    public final int f36505b;

    /* JADX INFO: renamed from: c */
    public String f36506c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C8691e f36507d;

    public C8690d(C8691e c8691e, int i11, int i12) {
        this.f36507d = c8691e;
        this.f36504a = i11;
        this.f36505b = i12;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i11) {
        int i12 = this.f36504a + i11;
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "index is negative: ").toString());
        }
        if (i12 < this.f36505b) {
            return this.f36507d.m17851c(i12);
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "index (", ") should be less than length (");
        sbM19444j.append(length());
        sbM19444j.append(')');
        throw new IllegalArgumentException(sbM19444j.toString().toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence.length() == length()) {
                int length = length();
                for (int i11 = 0; i11 < length; i11++) {
                    if (this.f36507d.m17851c(this.f36504a + i11) != charSequence.charAt(i11)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f36506c;
        if (str != null) {
            return str.hashCode();
        }
        int iM17851c = 0;
        for (int i11 = this.f36504a; i11 < this.f36505b; i11++) {
            iM17851c = (iM17851c * 31) + this.f36507d.m17851c(i11);
        }
        return iM17851c;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f36505b - this.f36504a;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "start is negative: ").toString());
        }
        if (i11 > i12) {
            throw new IllegalArgumentException(("start (" + i11 + ") should be less or equal to end (" + i12 + ')').toString());
        }
        int i13 = this.f36505b;
        int i14 = this.f36504a;
        if (i12 <= i13 - i14) {
            if (i11 == i12) {
                return "";
            }
            return new C8690d(this.f36507d, i11 + i14, i14 + i12);
        }
        throw new IllegalArgumentException(("end should be less than length (" + length() + ')').toString());
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.f36506c;
        if (str != null) {
            return str;
        }
        String string = this.f36507d.m17850b(this.f36504a, this.f36505b).toString();
        this.f36506c = string;
        return string;
    }
}
