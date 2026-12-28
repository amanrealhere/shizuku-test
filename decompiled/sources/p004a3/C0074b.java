package p004a3;

import java.util.Arrays;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: a3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0074b {

    /* JADX INFO: renamed from: b */
    public final C0075c f162b;

    /* JADX INFO: renamed from: c */
    public final C0076d f163c;

    /* JADX INFO: renamed from: a */
    public int f161a = 0;

    /* JADX INFO: renamed from: d */
    public int f164d = 8;

    /* JADX INFO: renamed from: e */
    public int[] f165e = new int[8];

    /* JADX INFO: renamed from: f */
    public int[] f166f = new int[8];

    /* JADX INFO: renamed from: g */
    public float[] f167g = new float[8];

    /* JADX INFO: renamed from: h */
    public int f168h = -1;

    /* JADX INFO: renamed from: i */
    public int f169i = -1;

    /* JADX INFO: renamed from: j */
    public boolean f170j = false;

    public C0074b(C0075c c0075c, C0076d c0076d) {
        this.f162b = c0075c;
        this.f163c = c0076d;
    }

    /* JADX INFO: renamed from: a */
    public final void m175a(C0083k c0083k, float f11, boolean z9) {
        if (f11 <= -0.001f || f11 >= 0.001f) {
            int i11 = this.f168h;
            C0075c c0075c = this.f162b;
            if (i11 == -1) {
                this.f168h = 0;
                this.f167g[0] = f11;
                this.f165e[0] = c0083k.f214b;
                this.f166f[0] = -1;
                c0083k.f212X++;
                c0083k.m292a(c0075c);
                this.f161a++;
                if (this.f170j) {
                    return;
                }
                int i12 = this.f169i + 1;
                this.f169i = i12;
                int[] iArr = this.f165e;
                if (i12 >= iArr.length) {
                    this.f170j = true;
                    this.f169i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i13 = -1;
            for (int i14 = 0; i11 != -1 && i14 < this.f161a; i14++) {
                int i15 = this.f165e[i11];
                int i16 = c0083k.f214b;
                if (i15 == i16) {
                    float[] fArr = this.f167g;
                    float f12 = fArr[i11] + f11;
                    if (f12 > -0.001f && f12 < 0.001f) {
                        f12 = 0.0f;
                    }
                    fArr[i11] = f12;
                    if (f12 == 0.0f) {
                        if (i11 == this.f168h) {
                            this.f168h = this.f166f[i11];
                        } else {
                            int[] iArr2 = this.f166f;
                            iArr2[i13] = iArr2[i11];
                        }
                        if (z9) {
                            c0083k.m293b(c0075c);
                        }
                        if (this.f170j) {
                            this.f169i = i11;
                        }
                        c0083k.f212X--;
                        this.f161a--;
                        return;
                    }
                    return;
                }
                if (i15 < i16) {
                    i13 = i11;
                }
                i11 = this.f166f[i11];
            }
            int length = this.f169i;
            int i17 = length + 1;
            if (this.f170j) {
                int[] iArr3 = this.f165e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i17;
            }
            int[] iArr4 = this.f165e;
            if (length >= iArr4.length && this.f161a < iArr4.length) {
                int i18 = 0;
                while (true) {
                    int[] iArr5 = this.f165e;
                    if (i18 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i18] == -1) {
                        length = i18;
                        break;
                    }
                    i18++;
                }
            }
            int[] iArr6 = this.f165e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i19 = this.f164d * 2;
                this.f164d = i19;
                this.f170j = false;
                this.f169i = length - 1;
                this.f167g = Arrays.copyOf(this.f167g, i19);
                this.f165e = Arrays.copyOf(this.f165e, this.f164d);
                this.f166f = Arrays.copyOf(this.f166f, this.f164d);
            }
            this.f165e[length] = c0083k.f214b;
            this.f167g[length] = f11;
            if (i13 != -1) {
                int[] iArr7 = this.f166f;
                iArr7[length] = iArr7[i13];
                iArr7[i13] = length;
            } else {
                this.f166f[length] = this.f168h;
                this.f168h = length;
            }
            c0083k.f212X++;
            c0083k.m292a(c0075c);
            this.f161a++;
            if (!this.f170j) {
                this.f169i++;
            }
            int i21 = this.f169i;
            int[] iArr8 = this.f165e;
            if (i21 >= iArr8.length) {
                this.f170j = true;
                this.f169i = iArr8.length - 1;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m176b() {
        int i11 = this.f168h;
        for (int i12 = 0; i11 != -1 && i12 < this.f161a; i12++) {
            C0083k c0083k = ((C0083k[]) this.f163c.f180d)[this.f165e[i11]];
            if (c0083k != null) {
                c0083k.m293b(this.f162b);
            }
            i11 = this.f166f[i11];
        }
        this.f168h = -1;
        this.f169i = -1;
        this.f170j = false;
        this.f161a = 0;
    }

    /* JADX INFO: renamed from: c */
    public final float m177c(C0083k c0083k) {
        int i11 = this.f168h;
        for (int i12 = 0; i11 != -1 && i12 < this.f161a; i12++) {
            if (this.f165e[i11] == c0083k.f214b) {
                return this.f167g[i11];
            }
            i11 = this.f166f[i11];
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final int m178d() {
        return this.f161a;
    }

    /* JADX INFO: renamed from: e */
    public final C0083k m179e(int i11) {
        int i12 = this.f168h;
        for (int i13 = 0; i12 != -1 && i13 < this.f161a; i13++) {
            if (i13 == i11) {
                return ((C0083k[]) this.f163c.f180d)[this.f165e[i12]];
            }
            i12 = this.f166f[i12];
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final float m180f(int i11) {
        int i12 = this.f168h;
        for (int i13 = 0; i12 != -1 && i13 < this.f161a; i13++) {
            if (i13 == i11) {
                return this.f167g[i12];
            }
            i12 = this.f166f[i12];
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: g */
    public final void m181g(C0083k c0083k, float f11) {
        if (f11 == 0.0f) {
            m182h(c0083k, true);
            return;
        }
        int i11 = this.f168h;
        C0075c c0075c = this.f162b;
        if (i11 == -1) {
            this.f168h = 0;
            this.f167g[0] = f11;
            this.f165e[0] = c0083k.f214b;
            this.f166f[0] = -1;
            c0083k.f212X++;
            c0083k.m292a(c0075c);
            this.f161a++;
            if (this.f170j) {
                return;
            }
            int i12 = this.f169i + 1;
            this.f169i = i12;
            int[] iArr = this.f165e;
            if (i12 >= iArr.length) {
                this.f170j = true;
                this.f169i = iArr.length - 1;
                return;
            }
            return;
        }
        int i13 = -1;
        for (int i14 = 0; i11 != -1 && i14 < this.f161a; i14++) {
            int i15 = this.f165e[i11];
            int i16 = c0083k.f214b;
            if (i15 == i16) {
                this.f167g[i11] = f11;
                return;
            }
            if (i15 < i16) {
                i13 = i11;
            }
            i11 = this.f166f[i11];
        }
        int length = this.f169i;
        int i17 = length + 1;
        if (this.f170j) {
            int[] iArr2 = this.f165e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i17;
        }
        int[] iArr3 = this.f165e;
        if (length >= iArr3.length && this.f161a < iArr3.length) {
            int i18 = 0;
            while (true) {
                int[] iArr4 = this.f165e;
                if (i18 >= iArr4.length) {
                    break;
                }
                if (iArr4[i18] == -1) {
                    length = i18;
                    break;
                }
                i18++;
            }
        }
        int[] iArr5 = this.f165e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i19 = this.f164d * 2;
            this.f164d = i19;
            this.f170j = false;
            this.f169i = length - 1;
            this.f167g = Arrays.copyOf(this.f167g, i19);
            this.f165e = Arrays.copyOf(this.f165e, this.f164d);
            this.f166f = Arrays.copyOf(this.f166f, this.f164d);
        }
        this.f165e[length] = c0083k.f214b;
        this.f167g[length] = f11;
        if (i13 != -1) {
            int[] iArr6 = this.f166f;
            iArr6[length] = iArr6[i13];
            iArr6[i13] = length;
        } else {
            this.f166f[length] = this.f168h;
            this.f168h = length;
        }
        c0083k.f212X++;
        c0083k.m292a(c0075c);
        int i21 = this.f161a + 1;
        this.f161a = i21;
        if (!this.f170j) {
            this.f169i++;
        }
        int[] iArr7 = this.f165e;
        if (i21 >= iArr7.length) {
            this.f170j = true;
        }
        if (this.f169i >= iArr7.length) {
            this.f170j = true;
            this.f169i = iArr7.length - 1;
        }
    }

    /* JADX INFO: renamed from: h */
    public final float m182h(C0083k c0083k, boolean z9) {
        int i11 = this.f168h;
        if (i11 == -1) {
            return 0.0f;
        }
        int i12 = 0;
        int i13 = -1;
        while (i11 != -1 && i12 < this.f161a) {
            if (this.f165e[i11] == c0083k.f214b) {
                if (i11 == this.f168h) {
                    this.f168h = this.f166f[i11];
                } else {
                    int[] iArr = this.f166f;
                    iArr[i13] = iArr[i11];
                }
                if (z9) {
                    c0083k.m293b(this.f162b);
                }
                c0083k.f212X--;
                this.f161a--;
                this.f165e[i11] = -1;
                if (this.f170j) {
                    this.f169i = i11;
                }
                return this.f167g[i11];
            }
            i12++;
            i13 = i11;
            i11 = this.f166f[i11];
        }
        return 0.0f;
    }

    public final String toString() {
        int i11 = this.f168h;
        String string = "";
        for (int i12 = 0; i11 != -1 && i12 < this.f161a; i12++) {
            StringBuilder sbM170v = AbstractC0073a.m170v(AbstractC10177l0.m19441g(string, " -> "));
            sbM170v.append(this.f167g[i11]);
            sbM170v.append(" : ");
            StringBuilder sbM170v2 = AbstractC0073a.m170v(sbM170v.toString());
            sbM170v2.append(((C0083k[]) this.f163c.f180d)[this.f165e[i11]]);
            string = sbM170v2.toString();
            i11 = this.f166f[i11];
        }
        return string;
    }
}
