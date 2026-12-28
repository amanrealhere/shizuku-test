package p081d2;

/* JADX INFO: renamed from: d2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3742f extends AbstractC3726b {

    /* JADX INFO: renamed from: d */
    public static C3742f f20024d;

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: j */
    public final int[] mo11019j(int i11) {
        int length = m11025p().length();
        if (length <= 0 || i11 >= length) {
            return null;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < length && m11025p().charAt(i11) == '\n' && (m11025p().charAt(i11) == '\n' || (i11 != 0 && m11025p().charAt(i11 - 1) != '\n'))) {
            i11++;
        }
        if (i11 >= length) {
            return null;
        }
        int i12 = i11 + 1;
        while (i12 < length && !m11080z(i12)) {
            i12++;
        }
        return m11024o(i11, i12);
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: x */
    public final int[] mo11033x(int i11) {
        int length = m11025p().length();
        if (length <= 0 || i11 <= 0) {
            return null;
        }
        if (i11 > length) {
            i11 = length;
        }
        while (i11 > 0 && m11025p().charAt(i11 - 1) == '\n' && !m11080z(i11)) {
            i11--;
        }
        if (i11 <= 0) {
            return null;
        }
        int i12 = i11 - 1;
        while (i12 > 0 && (m11025p().charAt(i12) == '\n' || (i12 != 0 && m11025p().charAt(i12 - 1) != '\n'))) {
            i12--;
        }
        return m11024o(i12, i11);
    }

    /* JADX INFO: renamed from: z */
    public final boolean m11080z(int i11) {
        if (i11 <= 0 || m11025p().charAt(i11 - 1) == '\n') {
            return false;
        }
        return i11 == m11025p().length() || m11025p().charAt(i11) == '\n';
    }
}
