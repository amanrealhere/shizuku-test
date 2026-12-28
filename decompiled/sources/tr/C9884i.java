package tr;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5906g;
import p227iz.C5909j;
import p227iz.C5917r;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: tr.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C9884i implements Closeable {

    /* JADX INFO: renamed from: a */
    public final C5917r f40539a;

    /* JADX INFO: renamed from: b */
    public final C5906g f40540b;

    /* JADX INFO: renamed from: c */
    public final C9879d f40541c;

    /* JADX INFO: renamed from: d */
    public int f40542d;

    /* JADX INFO: renamed from: e */
    public boolean f40543e;

    public C9884i(C5917r c5917r) {
        this.f40539a = c5917r;
        C5906g c5906g = new C5906g();
        this.f40540b = c5906g;
        this.f40541c = new C9879d(c5906g);
        this.f40542d = 16384;
    }

    /* JADX INFO: renamed from: a */
    public final void m19121a(int i11, int i12, byte b9, byte b11) {
        Logger logger = C9885j.f40544a;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(AbstractC9882g.m19113a(false, i11, i12, b9, b11));
        }
        int i13 = this.f40542d;
        if (i12 > i13) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(AbstractC6317a.m14163g(i13, i12, "FRAME_SIZE_ERROR length > ", ": "));
        }
        if ((Integer.MIN_VALUE & i11) != 0) {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "reserved bit set: "));
        }
        int i14 = (i12 >>> 16) & ScoverState.TYPE_NFC_SMART_COVER;
        C5917r c5917r = this.f40539a;
        c5917r.writeByte(i14);
        c5917r.writeByte((i12 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
        c5917r.writeByte(i12 & ScoverState.TYPE_NFC_SMART_COVER);
        c5917r.writeByte(b9 & 255);
        c5917r.writeByte(b11 & 255);
        c5917r.writeInt(i11 & EnumC1814f0.EDITION_MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f40543e = true;
        this.f40539a.close();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    /* JADX INFO: renamed from: d */
    public final void m19122d(int i11, List list, boolean z9) throws IOException {
        int length;
        int length2;
        if (this.f40543e) {
            throw new IOException("closed");
        }
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            C9877b c9877b = (C9877b) list.get(i12);
            C5909j c5909jMo13552j = c9877b.f40507a.mo13552j();
            C5909j c5909j = c9877b.f40508b;
            Integer num = (Integer) AbstractC9880e.f40525c.get(c5909jMo13552j);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (length2 < 2 || length2 > 7) {
                    length = length2;
                    length2 = -1;
                } else {
                    C9877b[] c9877bArr = AbstractC9880e.f40524b;
                    if (c9877bArr[iIntValue].f40508b.equals(c5909j)) {
                        length = length2;
                    } else if (c9877bArr[length2].f40508b.equals(c5909j)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            C9879d c9879d = this.f40541c;
            if (length2 == -1) {
                int i13 = c9879d.f40521d + 1;
                while (true) {
                    C9877b[] c9877bArr2 = c9879d.f40519b;
                    if (i13 >= c9877bArr2.length) {
                        break;
                    }
                    if (c9877bArr2[i13].f40507a.equals(c5909jMo13552j)) {
                        if (c9879d.f40519b[i13].f40508b.equals(c5909j)) {
                            length2 = (i13 - c9879d.f40521d) + AbstractC9880e.f40524b.length;
                            break;
                        } else if (length == -1) {
                            length = (i13 - c9879d.f40521d) + AbstractC9880e.f40524b.length;
                        }
                    }
                    i13++;
                }
            }
            if (length2 != -1) {
                c9879d.m19111c(length2, 127, 128);
            } else if (length == -1) {
                c9879d.f40518a.m13524a0(64);
                c9879d.m19110b(c5909jMo13552j);
                c9879d.m19110b(c5909j);
                c9879d.m19109a(c9877b);
            } else {
                C5909j prefix = AbstractC9880e.f40523a;
                c5909jMo13552j.getClass();
                AbstractC6405j.m14278f(prefix, "prefix");
                if (!c5909jMo13552j.mo13550h(prefix, prefix.mo13546c()) || C9877b.f40506h.equals(c5909jMo13552j)) {
                    c9879d.m19111c(length, 63, 64);
                    c9879d.m19110b(c5909j);
                    c9879d.m19109a(c9877b);
                } else {
                    c9879d.m19111c(length, 15, 0);
                    c9879d.m19110b(c5909j);
                }
            }
        }
        C5906g c5906g = this.f40540b;
        long j11 = c5906g.f26512b;
        int iMin = (int) Math.min(this.f40542d, j11);
        long j12 = iMin;
        byte b9 = j11 == j12 ? (byte) 4 : (byte) 0;
        if (z9) {
            b9 = (byte) (b9 | 1);
        }
        m19121a(i11, iMin, (byte) 1, b9);
        C5917r c5917r = this.f40539a;
        c5917r.mo2966g(c5906g, j12);
        if (j11 > j12) {
            long j13 = j11 - j12;
            while (j13 > 0) {
                int iMin2 = (int) Math.min(this.f40542d, j13);
                long j14 = iMin2;
                j13 -= j14;
                m19121a(i11, iMin2, (byte) 9, j13 == 0 ? (byte) 4 : (byte) 0);
                c5917r.mo2966g(c5906g, j14);
            }
        }
    }
}
