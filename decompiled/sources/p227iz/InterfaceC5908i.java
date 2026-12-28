package p227iz;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: iz.i */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5908i extends InterfaceC5924y, ReadableByteChannel {
    /* JADX INFO: renamed from: E */
    String mo13506E(Charset charset);

    /* JADX INFO: renamed from: I */
    boolean mo13509I(long j11);

    /* JADX INFO: renamed from: K */
    String mo13511K();

    /* JADX INFO: renamed from: N */
    byte[] mo13514N(long j11);

    /* JADX INFO: renamed from: V */
    long mo13518V(C5906g c5906g);

    /* JADX INFO: renamed from: Y */
    void mo13521Y(long j11);

    /* JADX INFO: renamed from: b */
    C5906g mo13525b();

    /* JADX INFO: renamed from: b0 */
    int mo13526b0(C5915p c5915p);

    /* JADX INFO: renamed from: c0 */
    long mo13527c0();

    /* JADX INFO: renamed from: e0 */
    InputStream mo13530e0();

    /* JADX INFO: renamed from: i */
    C5909j mo13534i(long j11);

    /* JADX INFO: renamed from: m */
    byte[] mo13539m();

    /* JADX INFO: renamed from: n */
    boolean mo13540n();

    byte readByte();

    int readInt();

    short readShort();

    void skip(long j11);

    /* JADX INFO: renamed from: v */
    String mo13541v(long j11);
}
