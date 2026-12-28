package ws;

import io.ktor.network.util.AbstractC5734a;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6845c;
import lt.C6846d;
import p522w9.AbstractC11078ge;
import p522w9.AbstractC11191me;

/* JADX INFO: renamed from: ws.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C11471e implements Closeable {

    /* JADX INFO: renamed from: a */
    public final C6845c f44429a;

    /* JADX INFO: renamed from: a */
    public static final byte[] m20701a(C6845c c6845c, String hashName) {
        byte[] bArrDigest;
        AbstractC6405j.m14278f(hashName, "hashName");
        synchronized (c6845c) {
            C6846d c6846dM20490a = AbstractC11191me.m20490a(c6845c);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(hashName);
                AbstractC6405j.m14275c(messageDigest);
                ByteBuffer byteBuffer = (ByteBuffer) AbstractC5734a.f26009a.mo13350k();
                while (!c6846dM20490a.m15044h() && AbstractC11078ge.m20390a(c6846dM20490a, byteBuffer) != -1) {
                    try {
                        byteBuffer.flip();
                        messageDigest.update(byteBuffer);
                        byteBuffer.clear();
                    } catch (Throwable th2) {
                        AbstractC5734a.f26009a.mo13349R(byteBuffer);
                        throw th2;
                    }
                }
                bArrDigest = messageDigest.digest();
                AbstractC5734a.f26009a.mo13349R(byteBuffer);
                c6846dM20490a.m15048s();
            } catch (Throwable th3) {
                c6846dM20490a.m15048s();
                throw th3;
            }
        }
        AbstractC6405j.m14277e(bArrDigest, "synchronized(state) {\n  …        }\n        }\n    }");
        return bArrDigest;
    }

    /* JADX INFO: renamed from: d */
    public static final void m20702d(C6845c c6845c, C6846d packet) {
        AbstractC6405j.m14278f(packet, "packet");
        synchronized (c6845c) {
            if (packet.m15044h()) {
                return;
            }
            c6845c.m15036y(packet.m15037D());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f44429a.close();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C11471e) {
            return AbstractC6405j.m14274b(this.f44429a, ((C11471e) obj).f44429a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f44429a.hashCode();
    }

    public final String toString() {
        return "Digest(state=" + this.f44429a + ')';
    }
}
