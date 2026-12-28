package p372pb;

import g10.C5031p;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import p475ub.InterfaceC10364y;
import p578y9.AbstractC12315b1;

/* JADX INFO: renamed from: pb.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8213a {

    /* JADX INFO: renamed from: a */
    public long f34636a = -1;

    /* JADX INFO: renamed from: b */
    public String f34637b;

    /* JADX INFO: renamed from: c */
    public InterfaceC10364y f34638c;

    /* JADX INFO: renamed from: d */
    public final HttpURLConnection f34639d;

    public C8213a(HttpURLConnection httpURLConnection) {
        this.f34639d = httpURLConnection;
        httpURLConnection.setInstanceFollowRedirects(false);
    }

    /* JADX INFO: renamed from: a */
    public final C5031p m17311a() throws IOException {
        InterfaceC10364y interfaceC10364y = this.f34638c;
        HttpURLConnection httpURLConnection = this.f34639d;
        if (interfaceC10364y != null) {
            String str = this.f34637b;
            if (str != null) {
                httpURLConnection.addRequestProperty("Content-Type", str);
            }
            long j11 = this.f34636a;
            if (j11 >= 0) {
                httpURLConnection.setRequestProperty("Content-Length", Long.toString(j11));
            }
            String requestMethod = httpURLConnection.getRequestMethod();
            if ("POST".equals(requestMethod) || "PUT".equals(requestMethod)) {
                httpURLConnection.setDoOutput(true);
                if (j11 < 0 || j11 > 2147483647L) {
                    httpURLConnection.setChunkedStreamingMode(0);
                } else {
                    httpURLConnection.setFixedLengthStreamingMode((int) j11);
                }
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    try {
                        this.f34638c.mo532c(outputStream);
                        outputStream.close();
                    } catch (Throwable th2) {
                        try {
                            outputStream.close();
                        } catch (IOException unused) {
                        }
                        throw th2;
                    }
                } catch (IOException e2) {
                    try {
                        if (httpURLConnection.getResponseCode() > 0) {
                            try {
                                outputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                    } catch (IOException unused3) {
                    }
                    throw e2;
                }
            } else {
                AbstractC12315b1.m21845a(j11 == 0, "%s with non-zero content length is not supported", requestMethod);
            }
        } else if ("DELETE".equals(httpURLConnection.getRequestMethod())) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setFixedLengthStreamingMode(0L);
        }
        try {
            httpURLConnection.connect();
            return new C5031p(httpURLConnection);
        } catch (Throwable th3) {
            httpURLConnection.disconnect();
            throw th3;
        }
    }
}
