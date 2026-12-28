package p154fs;

import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import es.C4294a;
import es.C4295b;
import h50.AbstractC5324b;
import h50.InterfaceC5323a;
import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;
import p267ks.C6432e;

/* JADX INFO: renamed from: fs.m0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4866m0 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC5323a f23259a = AbstractC5324b.m12803e("io.ktor.client.plugins.HttpTimeout");

    /* JADX INFO: renamed from: a */
    public static final C4294a m12336a(C6432e request, IOException iOException) {
        Object obj;
        AbstractC6405j.m14278f(request, "request");
        StringBuilder sb2 = new StringBuilder("Connect timeout has expired [url=");
        sb2.append(request.f28192a);
        sb2.append(", connect_timeout=");
        C4862k0 c4862k0 = C4864l0.f23253d;
        C4858i0 c4858i0 = (C4858i0) request.m14319a();
        if (c4858i0 == null || (obj = c4858i0.f23240b) == null) {
            obj = ModelDownloader.MODEL_FEATURE_UNKNOWN;
        }
        sb2.append(obj);
        sb2.append(" ms]");
        return new C4294a(sb2.toString(), iOException);
    }

    /* JADX INFO: renamed from: b */
    public static final C4295b m12337b(C6432e request, Throwable th2) {
        Object obj;
        AbstractC6405j.m14278f(request, "request");
        StringBuilder sb2 = new StringBuilder("Socket timeout has expired [url=");
        sb2.append(request.f28192a);
        sb2.append(", socket_timeout=");
        C4862k0 c4862k0 = C4864l0.f23253d;
        C4858i0 c4858i0 = (C4858i0) request.m14319a();
        if (c4858i0 == null || (obj = c4858i0.f23241c) == null) {
            obj = ModelDownloader.MODEL_FEATURE_UNKNOWN;
        }
        sb2.append(obj);
        sb2.append("] ms");
        return new C4295b(sb2.toString(), th2);
    }
}
