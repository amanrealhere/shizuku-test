package ps;

import kotlin.jvm.internal.AbstractC6405j;
import lu.C6862k;
import p404qs.AbstractC8695i;
import p404qs.C8690d;
import p404qs.C8691e;

/* JADX INFO: renamed from: ps.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C8263i {

    /* JADX INFO: renamed from: a */
    public final C8691e f34818a;

    /* JADX INFO: renamed from: b */
    public int f34819b;

    /* JADX INFO: renamed from: c */
    public int[] f34820c;

    public C8263i(C8691e builder) {
        AbstractC6405j.m14278f(builder, "builder");
        this.f34818a = builder;
        this.f34820c = (int[]) AbstractC8265k.f34822b.mo13350k();
    }

    /* JADX INFO: renamed from: a */
    public final C8690d m17356a(String str) {
        long[] jArr = AbstractC8695i.f36522a;
        int iM17856b = AbstractC8695i.m17856b(str, 0, str.length());
        int i11 = this.f34819b;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i12 * 8;
            int[] iArr = this.f34820c;
            if (iArr[i13] == iM17856b) {
                return (C8690d) this.f34818a.subSequence(iArr[i13 + 4], iArr[i13 + 5]);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final C8690d m17357b(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i11 >= this.f34819b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i12 = i11 * 8;
        int[] iArr = this.f34820c;
        return (C8690d) this.f34818a.subSequence(iArr[i12 + 2], iArr[i12 + 3]);
    }

    /* JADX INFO: renamed from: c */
    public final void m17358c(int i11, int i12, int i13, int i14, int i15, int i16) {
        int i17 = this.f34819b;
        int i18 = i17 * 8;
        int[] iArr = this.f34820c;
        if (i18 >= iArr.length) {
            throw new C6862k("An operation is not implemented: Implement headers overflow");
        }
        iArr[i18] = i11;
        iArr[i18 + 1] = i12;
        iArr[i18 + 2] = i13;
        iArr[i18 + 3] = i14;
        iArr[i18 + 4] = i15;
        iArr[i18 + 5] = i16;
        iArr[i18 + 6] = -1;
        iArr[i18 + 7] = -1;
        this.f34819b = i17 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m17359d() {
        this.f34819b = 0;
        int[] iArr = this.f34820c;
        int[] iArr2 = AbstractC8265k.f34821a;
        this.f34820c = iArr2;
        if (iArr != iArr2) {
            AbstractC8265k.f34822b.mo13349R(iArr);
        }
    }

    /* JADX INFO: renamed from: e */
    public final C8690d m17360e(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i11 >= this.f34819b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i12 = i11 * 8;
        int[] iArr = this.f34820c;
        return (C8690d) this.f34818a.subSequence(iArr[i12 + 4], iArr[i12 + 5]);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int[] iArr = AbstractC8265k.f34821a;
        int i11 = this.f34819b;
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append((CharSequence) "");
            sb2.append((CharSequence) m17357b(i12));
            sb2.append((CharSequence) " => ");
            sb2.append((CharSequence) m17360e(i12));
            sb2.append((CharSequence) "\n");
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
