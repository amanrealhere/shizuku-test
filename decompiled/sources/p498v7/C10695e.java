package p498v7;

import az.C0948c;
import com.airbnb.lottie.LottieAnimationView;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import p188h8.AbstractC5359b;
import p188h8.AbstractC5364g;

/* JADX INFO: renamed from: v7.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C10695e implements InterfaceC10720y {
    @Override // p498v7.InterfaceC10720y
    public final void onResult(Object obj) {
        Throwable th2 = (Throwable) obj;
        C10695e c10695e = LottieAnimationView.f6753i2;
        C0948c c0948c = AbstractC5364g.f24836a;
        if (!(th2 instanceof SocketException) && !(th2 instanceof ClosedChannelException) && !(th2 instanceof InterruptedIOException) && !(th2 instanceof ProtocolException) && !(th2 instanceof SSLException) && !(th2 instanceof UnknownHostException) && !(th2 instanceof UnknownServiceException)) {
            throw new IllegalStateException("Unable to parse composition", th2);
        }
        AbstractC5359b.m12838c("Unable to load composition.", th2);
    }
}
