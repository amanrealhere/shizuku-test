package p210i4;

import java.util.ArrayList;
import p500v9.C10736h;

/* JADX INFO: renamed from: i4.g */
/* JADX INFO: loaded from: classes.dex */
public final class C5633g implements Cloneable {

    /* JADX INFO: renamed from: f */
    public static final C10736h f25693f = new C10736h(5);

    /* JADX INFO: renamed from: c */
    public long[] f25696c;

    /* JADX INFO: renamed from: d */
    public int f25697d;

    /* JADX INFO: renamed from: a */
    public ArrayList f25694a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public long f25695b = 0;

    /* JADX INFO: renamed from: e */
    public final C10736h f25698e = f25693f;

    /* JADX INFO: renamed from: a */
    public final boolean m13152a(int i11) {
        int i12;
        if (i11 < 64) {
            return (this.f25695b & (1 << i11)) != 0;
        }
        long[] jArr = this.f25696c;
        if (jArr != null && (i12 = (i11 / 64) - 1) < jArr.length) {
            return ((1 << (i11 % 64)) & jArr[i12]) != 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m13153b(AbstractC5627a abstractC5627a, int i11) throws Throwable {
        try {
            try {
                this.f25697d++;
                int size = this.f25694a.size();
                long[] jArr = this.f25696c;
                int length = jArr == null ? -1 : jArr.length - 1;
                m13155d(abstractC5627a, i11, length);
                m13154c(abstractC5627a, i11, (length + 2) * 64, size, 0L);
                int i12 = this.f25697d - 1;
                this.f25697d = i12;
                if (i12 == 0) {
                    long[] jArr2 = this.f25696c;
                    if (jArr2 != null) {
                        for (int length2 = jArr2.length - 1; length2 >= 0; length2--) {
                            long j11 = this.f25696c[length2];
                            if (j11 != 0) {
                                m13156e((length2 + 1) * 64, j11);
                                this.f25696c[length2] = 0;
                            }
                        }
                    }
                    long j12 = this.f25695b;
                    if (j12 != 0) {
                        m13156e(0, j12);
                        this.f25695b = 0L;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m13154c(AbstractC5627a abstractC5627a, int i11, int i12, int i13, long j11) {
        long j12 = 1;
        while (i12 < i13) {
            if ((j11 & j12) == 0) {
                Object obj = this.f25694a.get(i12);
                this.f25698e.getClass();
                C5639m c5639m = ((C5637k) obj).f25703a;
                AbstractC5638l abstractC5638l = (AbstractC5638l) c5639m.get();
                if (abstractC5638l == null) {
                    c5639m.m13169a();
                }
                if (abstractC5638l != null && ((AbstractC5627a) c5639m.f25720b) == abstractC5627a && abstractC5638l.mo4925k(i11, abstractC5627a)) {
                    abstractC5638l.m13166n();
                }
            }
            j12 <<= 1;
            i12++;
        }
    }

    public final Object clone() {
        C5633g c5633g;
        CloneNotSupportedException e2;
        synchronized (this) {
            try {
                c5633g = (C5633g) super.clone();
                try {
                    c5633g.f25695b = 0L;
                    c5633g.f25696c = null;
                    c5633g.f25697d = 0;
                    c5633g.f25694a = new ArrayList();
                    int size = this.f25694a.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        if (!m13152a(i11)) {
                            c5633g.f25694a.add(this.f25694a.get(i11));
                        }
                    }
                } catch (CloneNotSupportedException e11) {
                    e2 = e11;
                    e2.printStackTrace();
                }
            } catch (CloneNotSupportedException e12) {
                c5633g = null;
                e2 = e12;
            }
        }
        return c5633g;
    }

    /* JADX INFO: renamed from: d */
    public final void m13155d(AbstractC5627a abstractC5627a, int i11, int i12) {
        if (i12 < 0) {
            m13154c(abstractC5627a, i11, 0, Math.min(64, this.f25694a.size()), this.f25695b);
            return;
        }
        long j11 = this.f25696c[i12];
        int i13 = (i12 + 1) * 64;
        int iMin = Math.min(this.f25694a.size(), i13 + 64);
        m13155d(abstractC5627a, i11, i12 - 1);
        m13154c(abstractC5627a, i11, i13, iMin, j11);
    }

    /* JADX INFO: renamed from: e */
    public final void m13156e(int i11, long j11) {
        long j12 = Long.MIN_VALUE;
        for (int i12 = i11 + 63; i12 >= i11; i12--) {
            if ((j11 & j12) != 0) {
                this.f25694a.remove(i12);
            }
            j12 >>>= 1;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m13157f(int i11) {
        if (i11 < 64) {
            this.f25695b = (1 << i11) | this.f25695b;
            return;
        }
        int i12 = (i11 / 64) - 1;
        long[] jArr = this.f25696c;
        if (jArr == null) {
            this.f25696c = new long[this.f25694a.size() / 64];
        } else if (jArr.length <= i12) {
            long[] jArr2 = new long[this.f25694a.size() / 64];
            long[] jArr3 = this.f25696c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f25696c = jArr2;
        }
        long[] jArr4 = this.f25696c;
        jArr4[i12] = (1 << (i11 % 64)) | jArr4[i12];
    }
}
