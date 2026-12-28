package p508vs;

import java.io.IOException;
import java.net.SocketOption;
import java.net.StandardSocketOptions;
import java.nio.channels.SocketChannel;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: vs.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10796k {

    /* JADX INFO: renamed from: a */
    public static final boolean f43089a;

    static {
        boolean z9;
        try {
            Class.forName("java.net.StandardSocketOptions");
            z9 = true;
        } catch (ClassNotFoundException unused) {
            z9 = false;
        }
        f43089a = z9;
    }

    /* JADX INFO: renamed from: a */
    public static final void m20136a(SocketChannel socketChannel, C10803r options) throws IOException {
        AbstractC6405j.m14278f(options, "options");
        int i11 = options.f43105c;
        Integer numValueOf = Integer.valueOf(i11);
        if (i11 < 0) {
            numValueOf = null;
        }
        boolean z9 = f43089a;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (z9) {
                socketChannel.setOption((SocketOption<Integer>) StandardSocketOptions.SO_LINGER, Integer.valueOf(iIntValue));
            } else {
                socketChannel.socket().setSoLinger(true, iIntValue);
            }
        }
        if (z9) {
            socketChannel.setOption((SocketOption<Boolean>) StandardSocketOptions.TCP_NODELAY, Boolean.valueOf(options.f43104b));
        } else {
            socketChannel.socket().setTcpNoDelay(options.f43104b);
        }
    }
}
