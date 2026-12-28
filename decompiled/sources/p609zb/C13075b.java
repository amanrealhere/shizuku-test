package p609zb;

import p578y9.AbstractC12526mf;

/* JADX INFO: renamed from: zb.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13075b extends AbstractC12526mf {

    /* JADX INFO: renamed from: a */
    public final char f48248a;

    public C13075b(char c11) {
        this.f48248a = c11;
    }

    @Override // p578y9.AbstractC12526mf
    /* JADX INFO: renamed from: b */
    public final boolean mo22046b(char c11) {
        return c11 == this.f48248a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CharMatcher.is('");
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        char c11 = this.f48248a;
        for (int i11 = 0; i11 < 4; i11++) {
            cArr[5 - i11] = "0123456789ABCDEF".charAt(c11 & 15);
            c11 = (char) (c11 >> 4);
        }
        sb2.append(String.copyValueOf(cArr));
        sb2.append("')");
        return sb2.toString();
    }
}
