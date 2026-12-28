package p513vy;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.InterfaceC5908i;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: vy.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10864g0 extends Reader {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5908i f43256a;

    /* JADX INFO: renamed from: b */
    public final Charset f43257b;

    /* JADX INFO: renamed from: c */
    public boolean f43258c;

    /* JADX INFO: renamed from: d */
    public InputStreamReader f43259d;

    public C10864g0(InterfaceC5908i source, Charset charset) {
        AbstractC6405j.m14278f(source, "source");
        AbstractC6405j.m14278f(charset, "charset");
        this.f43256a = source;
        this.f43257b = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Unit unit;
        this.f43258c = true;
        InputStreamReader inputStreamReader = this.f43259d;
        if (inputStreamReader != null) {
            inputStreamReader.close();
            unit = Unit.f28134a;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.f43256a.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cbuf, int i11, int i12) throws IOException {
        AbstractC6405j.m14278f(cbuf, "cbuf");
        if (this.f43258c) {
            throw new IOException("Stream closed");
        }
        InputStreamReader inputStreamReader = this.f43259d;
        if (inputStreamReader == null) {
            InterfaceC5908i interfaceC5908i = this.f43256a;
            inputStreamReader = new InputStreamReader(interfaceC5908i.mo13530e0(), AbstractC11571b.m20839s(interfaceC5908i, this.f43257b));
            this.f43259d = inputStreamReader;
        }
        return inputStreamReader.read(cbuf, i11, i12);
    }
}
