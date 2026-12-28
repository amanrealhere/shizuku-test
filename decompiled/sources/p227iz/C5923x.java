package p227iz;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: iz.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C5923x extends C5904e {

    /* JADX INFO: renamed from: m */
    public final Socket f26555m;

    public C5923x(Socket socket) {
        AbstractC6405j.m14278f(socket, "socket");
        this.f26555m = socket;
    }

    @Override // p227iz.C5904e
    /* JADX INFO: renamed from: j */
    public final void mo10858j() {
        Socket socket = this.f26555m;
        try {
            socket.close();
        } catch (AssertionError e2) {
            if (!AbstractC5901b.m13495e(e2)) {
                throw e2;
            }
            AbstractC5914o.f26528a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
        } catch (Exception e11) {
            AbstractC5914o.f26528a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e11);
        }
    }

    /* JADX INFO: renamed from: k */
    public final IOException m13569k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
