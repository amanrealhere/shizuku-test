package p154fs;

import as.C0770b;
import gt.AbstractC5163e;
import io.ktor.utils.p222io.jvm.javaio.C5786i;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11430zd;

/* JADX INFO: renamed from: fs.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C4867n extends InputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5786i f23260a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC5163e f23261b;

    public C4867n(C5786i c5786i, AbstractC5163e abstractC5163e) {
        this.f23260a = c5786i;
        this.f23261b = abstractC5163e;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f23260a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        this.f23260a.close();
        AbstractC11430zd.m20690b(((C0770b) this.f23261b.f24158a).m2298e());
    }

    @Override // java.io.InputStream
    public final int read() {
        return this.f23260a.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] b9, int i11, int i12) {
        AbstractC6405j.m14278f(b9, "b");
        return this.f23260a.read(b9, i11, i12);
    }
}
