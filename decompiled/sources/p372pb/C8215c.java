package p372pb;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.Arrays;
import javax.net.ssl.SSLSocketFactory;
import p334o2.C7783n;
import p341ob.AbstractC7848l;

/* JADX INFO: renamed from: pb.c */
/* JADX INFO: loaded from: classes.dex */
public final class C8215c extends AbstractC7848l {

    /* JADX INFO: renamed from: d */
    public static final String[] f34642d;

    /* JADX INFO: renamed from: b */
    public final C7783n f34643b;

    /* JADX INFO: renamed from: c */
    public final SSLSocketFactory f34644c;

    static {
        String[] strArr = {"DELETE", "GET", "HEAD", "OPTIONS", "POST", "PUT", "TRACE"};
        f34642d = strArr;
        Arrays.sort(strArr);
    }

    public C8215c(C7783n c7783n, SSLSocketFactory sSLSocketFactory) {
        this.f34643b = c7783n == null ? System.getProperty("com.google.api.client.should_use_proxy") != null ? new C7783n(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(System.getProperty("https.proxyHost"), Integer.parseInt(System.getProperty("https.proxyPort"))))) : new C7783n((Object) null) : c7783n;
        this.f34644c = sSLSocketFactory;
    }
}
