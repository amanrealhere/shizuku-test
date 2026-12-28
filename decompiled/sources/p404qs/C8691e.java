package p404qs;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p326nt.InterfaceC7650g;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qs.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C8691e implements CharSequence, Appendable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7650g f36508a;

    /* JADX INFO: renamed from: b */
    public ArrayList f36509b;

    /* JADX INFO: renamed from: c */
    public char[] f36510c;

    /* JADX INFO: renamed from: d */
    public String f36511d;

    /* JADX INFO: renamed from: e */
    public boolean f36512e;

    /* JADX INFO: renamed from: f */
    public int f36513f;

    /* JADX INFO: renamed from: s */
    public int f36514s;

    public C8691e() {
        InterfaceC7650g pool = AbstractC8693g.f36515a;
        AbstractC6405j.m14278f(pool, "pool");
        this.f36508a = pool;
    }

    /* JADX INFO: renamed from: a */
    public final char[] m17849a(int i11) {
        ArrayList arrayList = this.f36509b;
        if (arrayList != null) {
            char[] cArr = this.f36510c;
            AbstractC6405j.m14275c(cArr);
            return (char[]) arrayList.get(i11 / cArr.length);
        }
        if (i11 >= 2048) {
            m17854f(i11);
            throw null;
        }
        char[] cArr2 = this.f36510c;
        if (cArr2 != null) {
            return cArr2;
        }
        m17854f(i11);
        throw null;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c11) {
        char[] cArrM17852d = m17852d();
        char[] cArr = this.f36510c;
        AbstractC6405j.m14275c(cArr);
        int length = cArr.length;
        int i11 = this.f36513f;
        cArrM17852d[length - i11] = c11;
        this.f36511d = null;
        this.f36513f = i11 - 1;
        this.f36514s++;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final CharSequence m17850b(int i11, int i12) {
        if (i11 == i12) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(i12 - i11);
        for (int i13 = i11 - (i11 % SpenSettingSelectionInfo.FIND_TYPE_TABLE); i13 < i12; i13 += SpenSettingSelectionInfo.FIND_TYPE_TABLE) {
            char[] cArrM17849a = m17849a(i13);
            int iMin = Math.min(i12 - i13, SpenSettingSelectionInfo.FIND_TYPE_TABLE);
            for (int iMax = Math.max(0, i11 - i13); iMax < iMin; iMax++) {
                sb2.append(cArrM17849a[iMax]);
            }
        }
        return sb2;
    }

    /* JADX INFO: renamed from: c */
    public final char m17851c(int i11) {
        char[] cArrM17849a = m17849a(i11);
        char[] cArr = this.f36510c;
        AbstractC6405j.m14275c(cArr);
        return cArrM17849a[i11 % cArr.length];
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "index is negative: ").toString());
        }
        if (i11 < this.f36514s) {
            return m17851c(i11);
        }
        throw new IllegalArgumentException(AbstractC0073a.m166r(AbstractC10177l0.m19444j(i11, "index ", " is not in range [0, "), this.f36514s, ')').toString());
    }

    /* JADX INFO: renamed from: d */
    public final char[] m17852d() {
        if (this.f36513f != 0) {
            char[] cArr = this.f36510c;
            AbstractC6405j.m14275c(cArr);
            return cArr;
        }
        char[] cArr2 = (char[]) this.f36508a.mo13350k();
        char[] cArr3 = this.f36510c;
        this.f36510c = cArr2;
        this.f36513f = cArr2.length;
        this.f36512e = false;
        if (cArr3 != null) {
            ArrayList arrayList = this.f36509b;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f36509b = arrayList;
                arrayList.add(cArr3);
            }
            arrayList.add(cArr2);
        }
        return cArr2;
    }

    /* JADX INFO: renamed from: e */
    public final void m17853e() {
        ArrayList arrayList = this.f36509b;
        InterfaceC7650g interfaceC7650g = this.f36508a;
        if (arrayList != null) {
            this.f36510c = null;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                interfaceC7650g.mo13349R(arrayList.get(i11));
            }
        } else {
            char[] cArr = this.f36510c;
            if (cArr != null) {
                interfaceC7650g.mo13349R(cArr);
            }
            this.f36510c = null;
        }
        this.f36512e = true;
        this.f36509b = null;
        this.f36511d = null;
        this.f36514s = 0;
        this.f36513f = 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (this.f36514s == charSequence.length()) {
                int i11 = this.f36514s;
                for (int i12 = 0; i12 < i11; i12++) {
                    if (m17851c(i12) != charSequence.charAt(i12)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m17854f(int i11) {
        if (this.f36512e) {
            throw new IllegalStateException("Buffer is already released");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i11);
        sb2.append(" is not in range [0; ");
        char[] cArr = this.f36510c;
        AbstractC6405j.m14275c(cArr);
        sb2.append(cArr.length - this.f36513f);
        sb2.append(')');
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public final int hashCode() {
        String str = this.f36511d;
        if (str != null) {
            return str.hashCode();
        }
        int i11 = this.f36514s;
        int iM17851c = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            iM17851c = (iM17851c * 31) + m17851c(i12);
        }
        return iM17851c;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f36514s;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i11, int i12) {
        if (i11 <= i12) {
            if (i11 < 0) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "startIndex is negative: ").toString());
            }
            if (i12 <= this.f36514s) {
                return new C8690d(this, i11, i12);
            }
            throw new IllegalArgumentException(AbstractC0073a.m166r(AbstractC10177l0.m19444j(i12, "endIndex (", ") is greater than length ("), this.f36514s, ')').toString());
        }
        throw new IllegalArgumentException(("startIndex (" + i11 + ") should be less or equal to endIndex (" + i12 + ')').toString());
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        String str = this.f36511d;
        if (str != null) {
            return str;
        }
        String string = m17850b(0, this.f36514s).toString();
        this.f36511d = string;
        return string;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i11, int i12) {
        if (charSequence == null) {
            return this;
        }
        int i13 = i11;
        while (i13 < i12) {
            char[] cArrM17852d = m17852d();
            int length = cArrM17852d.length;
            int i14 = this.f36513f;
            int i15 = length - i14;
            int iMin = Math.min(i12 - i13, i14);
            for (int i16 = 0; i16 < iMin; i16++) {
                cArrM17852d[i15 + i16] = charSequence.charAt(i13 + i16);
            }
            i13 += iMin;
            this.f36513f -= iMin;
        }
        this.f36511d = null;
        this.f36514s = (i12 - i11) + this.f36514s;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence == null) {
            return this;
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }
}
