package p392qc;

import com.google.protobuf.EnumC1814f0;
import java.io.FilterWriter;
import java.io.StringWriter;

/* JADX INFO: renamed from: qc.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8565f extends FilterWriter {

    /* JADX INFO: renamed from: a */
    public final String f36186a;

    /* JADX INFO: renamed from: b */
    public final int f36187b;

    /* JADX INFO: renamed from: c */
    public final int f36188c;

    /* JADX INFO: renamed from: d */
    public int f36189d;

    /* JADX INFO: renamed from: e */
    public boolean f36190e;

    /* JADX INFO: renamed from: f */
    public int f36191f;

    public C8565f(StringWriter stringWriter, int i11, String str) {
        super(stringWriter);
        if (i11 < 0) {
            throw new IllegalArgumentException("width < 0");
        }
        this.f36187b = i11 != 0 ? i11 : EnumC1814f0.EDITION_MAX_VALUE;
        int i12 = i11 >> 1;
        this.f36188c = i12;
        this.f36186a = str.length() == 0 ? null : str;
        this.f36189d = 0;
        this.f36190e = i12 != 0;
        this.f36191f = 0;
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public final void write(int i11) {
        int i12;
        synchronized (((FilterWriter) this).lock) {
            try {
                boolean z9 = true;
                if (this.f36190e) {
                    if (i11 == 32) {
                        int i13 = this.f36191f + 1;
                        this.f36191f = i13;
                        int i14 = this.f36188c;
                        if (i13 >= i14) {
                            this.f36191f = i14;
                            this.f36190e = false;
                        }
                    } else {
                        this.f36190e = false;
                    }
                }
                if (this.f36189d == this.f36187b && i11 != 10) {
                    ((FilterWriter) this).out.write(10);
                    this.f36189d = 0;
                }
                if (this.f36189d == 0) {
                    String str = this.f36186a;
                    if (str != null) {
                        ((FilterWriter) this).out.write(str);
                    }
                    if (!this.f36190e) {
                        int i15 = 0;
                        while (true) {
                            i12 = this.f36191f;
                            if (i15 >= i12) {
                                break;
                            }
                            ((FilterWriter) this).out.write(32);
                            i15++;
                        }
                        this.f36189d = i12;
                    }
                }
                ((FilterWriter) this).out.write(i11);
                if (i11 == 10) {
                    this.f36189d = 0;
                    if (this.f36188c == 0) {
                        z9 = false;
                    }
                    this.f36190e = z9;
                    this.f36191f = 0;
                } else {
                    this.f36189d++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public final void write(char[] cArr, int i11, int i12) {
        synchronized (((FilterWriter) this).lock) {
            while (i12 > 0) {
                try {
                    write(cArr[i11]);
                    i11++;
                    i12--;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public final void write(String str, int i11, int i12) {
        synchronized (((FilterWriter) this).lock) {
            while (i12 > 0) {
                try {
                    write(str.charAt(i11));
                    i11++;
                    i12--;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
