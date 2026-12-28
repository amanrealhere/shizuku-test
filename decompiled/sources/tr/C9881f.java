package tr;

import com.google.protobuf.EnumC1814f0;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p227iz.C5900a0;
import p227iz.C5906g;
import p227iz.C5918s;
import p227iz.InterfaceC5924y;

/* JADX INFO: renamed from: tr.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9881f implements InterfaceC5924y {

    /* JADX INFO: renamed from: a */
    public final C5918s f40526a;

    /* JADX INFO: renamed from: b */
    public int f40527b;

    /* JADX INFO: renamed from: c */
    public byte f40528c;

    /* JADX INFO: renamed from: d */
    public int f40529d;

    /* JADX INFO: renamed from: e */
    public int f40530e;

    /* JADX INFO: renamed from: f */
    public short f40531f;

    public C9881f(C5918s c5918s) {
        this.f40526a = c5918s;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public final long mo2962O(C5906g c5906g, long j11) throws IOException {
        int i11;
        int i12;
        do {
            int i13 = this.f40530e;
            C5918s c5918s = this.f40526a;
            if (i13 == 0) {
                c5918s.skip(this.f40531f);
                this.f40531f = (short) 0;
                if ((this.f40528c & 4) == 0) {
                    i11 = this.f40529d;
                    int iM19123a = C9885j.m19123a(c5918s);
                    this.f40530e = iM19123a;
                    this.f40527b = iM19123a;
                    byte b9 = (byte) (c5918s.readByte() & 255);
                    this.f40528c = (byte) (c5918s.readByte() & 255);
                    Logger logger = C9885j.f40544a;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(AbstractC9882g.m19113a(true, this.f40529d, this.f40527b, b9, this.f40528c));
                    }
                    i12 = c5918s.readInt() & EnumC1814f0.EDITION_MAX_VALUE;
                    this.f40529d = i12;
                    if (b9 != 9) {
                        C9885j.m19125c("%s != TYPE_CONTINUATION", Byte.valueOf(b9));
                        throw null;
                    }
                }
            } else {
                long jMo2962O = c5918s.mo2962O(c5906g, Math.min(j11, i13));
                if (jMo2962O != -1) {
                    this.f40530e -= (int) jMo2962O;
                    return jMo2962O;
                }
            }
            return -1L;
        } while (i12 == i11);
        C9885j.m19125c("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2964c() {
        return this.f40526a.f26540a.mo2964c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
