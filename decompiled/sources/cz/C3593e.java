package cz;

import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p227iz.C5906g;
import p227iz.C5909j;
import p227iz.C5918s;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: cz.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C3593e {

    /* JADX INFO: renamed from: c */
    public final C5918s f19454c;

    /* JADX INFO: renamed from: f */
    public int f19457f;

    /* JADX INFO: renamed from: g */
    public int f19458g;

    /* JADX INFO: renamed from: a */
    public int f19452a = SpenSettingSelectionInfo.FIND_TYPE_WEB;

    /* JADX INFO: renamed from: b */
    public final ArrayList f19453b = new ArrayList();

    /* JADX INFO: renamed from: d */
    public C3591d[] f19455d = new C3591d[8];

    /* JADX INFO: renamed from: e */
    public int f19456e = 7;

    public C3593e(C3613v c3613v) {
        this.f19454c = new C5918s(c3613v);
    }

    /* JADX INFO: renamed from: a */
    public final int m10824a(int i11) {
        int i12;
        int i13 = 0;
        if (i11 > 0) {
            int length = this.f19455d.length;
            while (true) {
                length--;
                i12 = this.f19456e;
                if (length < i12 || i11 <= 0) {
                    break;
                }
                C3591d c3591d = this.f19455d[length];
                AbstractC6405j.m14275c(c3591d);
                int i14 = c3591d.f19448c;
                i11 -= i14;
                this.f19458g -= i14;
                this.f19457f--;
                i13++;
            }
            C3591d[] c3591dArr = this.f19455d;
            System.arraycopy(c3591dArr, i12 + 1, c3591dArr, i12 + 1 + i13, this.f19457f);
            this.f19456e += i13;
        }
        return i13;
    }

    /* JADX INFO: renamed from: b */
    public final C5909j m10825b(int i11) throws IOException {
        if (i11 >= 0) {
            C3591d[] c3591dArr = AbstractC3597g.f19470a;
            if (i11 <= c3591dArr.length - 1) {
                return c3591dArr[i11].f19446a;
            }
        }
        int length = this.f19456e + 1 + (i11 - AbstractC3597g.f19470a.length);
        if (length >= 0) {
            C3591d[] c3591dArr2 = this.f19455d;
            if (length < c3591dArr2.length) {
                C3591d c3591d = c3591dArr2[length];
                AbstractC6405j.m14275c(c3591d);
                return c3591d.f19446a;
            }
        }
        throw new IOException("Header index too large " + (i11 + 1));
    }

    /* JADX INFO: renamed from: c */
    public final void m10826c(C3591d c3591d) {
        this.f19453b.add(c3591d);
        int i11 = c3591d.f19448c;
        int i12 = this.f19452a;
        if (i11 > i12) {
            C3591d[] c3591dArr = this.f19455d;
            AbstractC7329l.m15700q(0, c3591dArr.length, null, c3591dArr);
            this.f19456e = this.f19455d.length - 1;
            this.f19457f = 0;
            this.f19458g = 0;
            return;
        }
        m10824a((this.f19458g + i11) - i12);
        int i13 = this.f19457f + 1;
        C3591d[] c3591dArr2 = this.f19455d;
        if (i13 > c3591dArr2.length) {
            C3591d[] c3591dArr3 = new C3591d[c3591dArr2.length * 2];
            System.arraycopy(c3591dArr2, 0, c3591dArr3, c3591dArr2.length, c3591dArr2.length);
            this.f19456e = this.f19455d.length - 1;
            this.f19455d = c3591dArr3;
        }
        int i14 = this.f19456e;
        this.f19456e = i14 - 1;
        this.f19455d[i14] = c3591d;
        this.f19457f++;
        this.f19458g += i11;
    }

    /* JADX INFO: renamed from: d */
    public final C5909j m10827d() {
        C5918s source = this.f19454c;
        byte b9 = source.readByte();
        byte[] bArr = AbstractC11571b.f44690a;
        int i11 = b9 & 255;
        int i12 = 0;
        boolean z9 = (b9 & 128) == 128;
        long jM10828e = m10828e(i11, 127);
        if (!z9) {
            return source.mo13534i(jM10828e);
        }
        C5906g c5906g = new C5906g();
        int[] iArr = AbstractC3592d0.f19449a;
        AbstractC6405j.m14278f(source, "source");
        C3590c0 c3590c0 = AbstractC3592d0.f19451c;
        C3590c0 c3590c1 = c3590c0;
        int i13 = 0;
        for (long j11 = 0; j11 < jM10828e; j11++) {
            byte b11 = source.readByte();
            byte[] bArr2 = AbstractC11571b.f44690a;
            i12 = (i12 << 8) | (b11 & 255);
            i13 += 8;
            while (i13 >= 8) {
                int i14 = (i12 >>> (i13 - 8)) & ScoverState.TYPE_NFC_SMART_COVER;
                C3590c0[] c3590c0Arr = (C3590c0[]) c3590c1.f19439c;
                AbstractC6405j.m14275c(c3590c0Arr);
                c3590c1 = c3590c0Arr[i14];
                AbstractC6405j.m14275c(c3590c1);
                if (((C3590c0[]) c3590c1.f19439c) == null) {
                    c5906g.m13524a0(c3590c1.f19437a);
                    i13 -= c3590c1.f19438b;
                    c3590c1 = c3590c0;
                } else {
                    i13 -= 8;
                }
            }
        }
        while (i13 > 0) {
            int i15 = (i12 << (8 - i13)) & ScoverState.TYPE_NFC_SMART_COVER;
            C3590c0[] c3590c0Arr2 = (C3590c0[]) c3590c1.f19439c;
            AbstractC6405j.m14275c(c3590c0Arr2);
            C3590c0 c3590c2 = c3590c0Arr2[i15];
            AbstractC6405j.m14275c(c3590c2);
            int i16 = c3590c2.f19438b;
            if (((C3590c0[]) c3590c2.f19439c) != null || i16 > i13) {
                break;
            }
            c5906g.m13524a0(c3590c2.f19437a);
            i13 -= i16;
            c3590c1 = c3590c0;
        }
        return c5906g.mo13534i(c5906g.f26512b);
    }

    /* JADX INFO: renamed from: e */
    public final int m10828e(int i11, int i12) {
        int i13 = i11 & i12;
        if (i13 < i12) {
            return i13;
        }
        int i14 = 0;
        while (true) {
            byte b9 = this.f19454c.readByte();
            byte[] bArr = AbstractC11571b.f44690a;
            int i15 = b9 & 255;
            if ((b9 & 128) == 0) {
                return i12 + (i15 << i14);
            }
            i12 += (b9 & 127) << i14;
            i14 += 7;
        }
    }
}
