package cz;

import com.google.protobuf.EnumC1814f0;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5900a0;
import p227iz.C5906g;
import p227iz.C5909j;
import p227iz.InterfaceC5908i;
import p227iz.InterfaceC5924y;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: cz.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C3613v implements InterfaceC5924y {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5908i f19536a;

    /* JADX INFO: renamed from: b */
    public int f19537b;

    /* JADX INFO: renamed from: c */
    public int f19538c;

    /* JADX INFO: renamed from: d */
    public int f19539d;

    /* JADX INFO: renamed from: e */
    public int f19540e;

    /* JADX INFO: renamed from: f */
    public int f19541f;

    public C3613v(InterfaceC5908i source) {
        AbstractC6405j.m14278f(source, "source");
        this.f19536a = source;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public final long mo2962O(C5906g sink, long j11) throws IOException {
        int i11;
        int i12;
        AbstractC6405j.m14278f(sink, "sink");
        do {
            int i13 = this.f19540e;
            InterfaceC5908i interfaceC5908i = this.f19536a;
            if (i13 == 0) {
                interfaceC5908i.skip(this.f19541f);
                this.f19541f = 0;
                if ((this.f19538c & 4) == 0) {
                    i11 = this.f19539d;
                    int iM20840t = AbstractC11571b.m20840t(interfaceC5908i);
                    this.f19540e = iM20840t;
                    this.f19537b = iM20840t;
                    int i14 = interfaceC5908i.readByte() & 255;
                    this.f19538c = interfaceC5908i.readByte() & 255;
                    Logger logger = C3614w.f19542d;
                    if (logger.isLoggable(Level.FINE)) {
                        C5909j c5909j = AbstractC3599h.f19473a;
                        logger.fine(AbstractC3599h.m10838a(this.f19539d, this.f19537b, i14, this.f19538c, true));
                    }
                    i12 = interfaceC5908i.readInt() & EnumC1814f0.EDITION_MAX_VALUE;
                    this.f19539d = i12;
                    if (i14 != 9) {
                        throw new IOException(i14 + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long jMo2962O = interfaceC5908i.mo2962O(sink, Math.min(j11, i13));
                if (jMo2962O != -1) {
                    this.f19540e -= (int) jMo2962O;
                    return jMo2962O;
                }
            }
            return -1L;
        } while (i12 == i11);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2964c() {
        return this.f19536a.mo2964c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
