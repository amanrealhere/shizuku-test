package mc;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p417r7.C8914b;

/* JADX INFO: renamed from: mc.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7244a {

    /* JADX INFO: renamed from: a */
    public String f30704a;

    /* JADX INFO: renamed from: b */
    public int f30705b;

    public /* synthetic */ C7244a(String str, int i11, int i12) {
        this(str, (i12 & 2) != 0 ? 0 : i11, false);
    }

    /* JADX INFO: renamed from: a */
    public char m15579a() {
        int i11 = this.f30705b;
        String str = this.f30704a;
        if (i11 < str.length()) {
            return str.charAt(this.f30705b);
        }
        return (char) 0;
    }

    /* JADX INFO: renamed from: b */
    public char m15580b(int i11) {
        String str = this.f30704a;
        if (i11 < str.length()) {
            return str.charAt(i11);
        }
        return (char) 0;
    }

    /* JADX INFO: renamed from: c */
    public int m15581c(int i11, String str) throws C8914b {
        char cM15580b = m15580b(this.f30705b);
        int i12 = 0;
        boolean z9 = false;
        while ('0' <= cM15580b && cM15580b <= '9') {
            i12 = (i12 * 10) + (cM15580b - '0');
            z9 = true;
            int i13 = this.f30705b + 1;
            this.f30705b = i13;
            cM15580b = m15580b(i13);
        }
        if (!z9) {
            throw new C8914b(str, 5);
        }
        if (i12 > i11) {
            return i11;
        }
        if (i12 < 0) {
            return 0;
        }
        return i12;
    }

    /* JADX INFO: renamed from: d */
    public boolean m15582d() {
        return this.f30705b < this.f30704a.length();
    }

    /* JADX INFO: renamed from: e */
    public void m15583e() {
        this.f30705b++;
    }

    public C7244a(String regexRaw, int i11, boolean z9) {
        AbstractC6405j.m14278f(regexRaw, "regexRaw");
        this.f30704a = z9 ? AbstractC0073a.m155g(')', "(", regexRaw) : regexRaw;
        this.f30705b = z9 ? i11 + 1 : i11;
    }

    public C7244a(int i11, String str) {
        this.f30705b = i11;
        this.f30704a = str;
    }
}
