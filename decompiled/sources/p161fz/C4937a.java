package p161fz;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: fz.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4937a extends ProxySelector {

    /* JADX INFO: renamed from: a */
    public static final C4937a f23425a = new C4937a();

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }

    @Override // java.net.ProxySelector
    public final List select(URI uri) {
        if (uri != null) {
            return AbstractC7333p.m15779i(Proxy.NO_PROXY);
        }
        throw new IllegalArgumentException("uri must not be null");
    }
}
