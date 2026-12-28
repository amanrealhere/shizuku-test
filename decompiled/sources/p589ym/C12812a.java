package p589ym;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.TranslationConst;
import com.samsung.context.sdk.samsunganalytics.internal.connection.EnumC3288a;
import com.samsung.context.sdk.samsunganalytics.internal.sender.C3295d;
import com.samsung.context.sdk.samsunganalytics.internal.sender.EnumC3293b;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import mo.InterfaceC7289a;
import org.json.JSONObject;
import p004a3.AbstractC0073a;
import p124en.AbstractC4274a;
import p474u9.AbstractC10206n7;
import p474u9.AbstractC10217o7;
import p555xm.AbstractC12034a;

/* JADX INFO: renamed from: ym.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12812a implements InterfaceC7289a {

    /* JADX INFO: renamed from: a */
    public final EnumC3293b f47396a;

    /* JADX INFO: renamed from: b */
    public final C12813b f47397b;

    /* JADX INFO: renamed from: c */
    public final LinkedBlockingQueue f47398c;

    /* JADX INFO: renamed from: d */
    public final C3295d f47399d;

    /* JADX INFO: renamed from: e */
    public HttpsURLConnection f47400e;

    /* JADX INFO: renamed from: f */
    public final Boolean f47401f;

    /* JADX INFO: renamed from: s */
    public static final EnumC3288a f47395s = EnumC3288a.SEND_LOG;

    /* JADX INFO: renamed from: H */
    public static final EnumC3288a f47394H = EnumC3288a.SEND_BUFFERED_LOG;

    public C12812a(C3295d c3295d, C12813b c12813b) {
        this.f47400e = null;
        this.f47401f = Boolean.FALSE;
        this.f47399d = c3295d;
        this.f47397b = c12813b;
        this.f47396a = c3295d.f18777d;
    }

    /* JADX INFO: renamed from: a */
    public final void m22300a(int i11, String str) {
        if (i11 == 200 && str.equalsIgnoreCase("1000")) {
            return;
        }
        boolean zBooleanValue = this.f47401f.booleanValue();
        C12813b c12813b = this.f47397b;
        if (!zBooleanValue) {
            StringBuilder sb2 = new StringBuilder();
            C3295d c3295d = this.f47399d;
            c12813b.m22304a(AbstractC0073a.m157i(c3295d.f18775b, "", sb2), c3295d.f18776c, c3295d.f18777d.m10008a());
        } else {
            while (true) {
                LinkedBlockingQueue linkedBlockingQueue = this.f47398c;
                if (linkedBlockingQueue.isEmpty()) {
                    return;
                }
                C3295d c3295d2 = (C3295d) linkedBlockingQueue.poll();
                c12813b.m22304a(AbstractC0073a.m157i(c3295d2.f18775b, "", new StringBuilder()), c3295d2.f18776c, c3295d2.f18777d.m10008a());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m22301b(BufferedReader bufferedReader) {
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException e2) {
                AbstractC10217o7.m19478d("[DLS Client] " + e2.getMessage());
                return;
            }
        }
        HttpsURLConnection httpsURLConnection = this.f47400e;
        if (httpsURLConnection != null) {
            httpsURLConnection.disconnect();
        }
    }

    @Override // mo.InterfaceC7289a
    /* JADX INFO: renamed from: c */
    public final int mo430c() throws Throwable {
        int i11;
        BufferedReader bufferedReader = null;
        try {
            try {
                int responseCode = this.f47400e.getResponseCode();
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(this.f47400e.getInputStream()));
                try {
                    String string = new JSONObject(bufferedReader2.readLine()).getString("rc");
                    if (responseCode == 200 && string.equalsIgnoreCase("1000")) {
                        AbstractC10217o7.m19475a("[DLS Sender] send result success : " + responseCode + " " + string);
                        i11 = 1;
                    } else {
                        AbstractC10217o7.m19475a("[DLS Sender] send result fail : " + responseCode + " " + string);
                        i11 = -7;
                    }
                    m22300a(responseCode, string);
                    m22301b(bufferedReader2);
                    return i11;
                } catch (Exception e2) {
                    e = e2;
                    bufferedReader = bufferedReader2;
                    AbstractC10217o7.m19477c("[DLS Client] Send fail.");
                    AbstractC10217o7.m19478d("[DLS Client] " + e.getMessage());
                    m22300a(0, "");
                    m22301b(bufferedReader);
                    return -41;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    m22301b(bufferedReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m22302d() {
        if (!this.f47401f.booleanValue()) {
            return this.f47399d.f18776c;
        }
        Iterator it = this.f47398c.iterator();
        StringBuilder sb2 = new StringBuilder(((C3295d) it.next()).f18776c);
        while (it.hasNext()) {
            C3295d c3295d = (C3295d) it.next();
            sb2.append("\u000e");
            sb2.append(c3295d.f18776c);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    public final void m22303e(URL url, String str, String str2) throws IOException {
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
        this.f47400e = httpsURLConnection;
        httpsURLConnection.setSSLSocketFactory(((SSLContext) AbstractC12034a.f45834a.f32546a).getSocketFactory());
        this.f47400e.setRequestMethod(str2);
        HttpsURLConnection httpsURLConnection2 = this.f47400e;
        Boolean bool = this.f47401f;
        httpsURLConnection2.addRequestProperty("Content-Encoding", bool.booleanValue() ? "gzip" : "text");
        this.f47400e.setConnectTimeout(3000);
        this.f47400e.setDoOutput(true);
        BufferedOutputStream bufferedOutputStream = bool.booleanValue() ? new BufferedOutputStream(new GZIPOutputStream(this.f47400e.getOutputStream())) : new BufferedOutputStream(this.f47400e.getOutputStream());
        bufferedOutputStream.write(str.getBytes());
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    @Override // mo.InterfaceC7289a
    public final void run() {
        try {
            EnumC3288a enumC3288a = this.f47401f.booleanValue() ? f47394H : f47395s;
            Uri.Builder builderBuildUpon = Uri.parse(enumC3288a.m10000b()).buildUpon();
            String strValueOf = String.valueOf(System.currentTimeMillis());
            builderBuildUpon.appendQueryParameter("ts", strValueOf).appendQueryParameter("type", this.f47396a.m10008a()).appendQueryParameter(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, "414-399-1005648").appendQueryParameter("hc", AbstractC10206n7.m19473a("414-399-1005648" + strValueOf + AbstractC4274a.f21534a));
            URL url = new URL(builderBuildUpon.build().toString());
            String strM22302d = m22302d();
            if (TextUtils.isEmpty(strM22302d)) {
                Log.w("SamsungAnalytics605079", "[DLS Client] body is empty");
            } else {
                m22303e(url, strM22302d, enumC3288a.m9999a());
                AbstractC10217o7.m19478d("[DLS Client] Send to DLS : ".concat(strM22302d));
            }
        } catch (Exception e2) {
            AbstractC10217o7.m19477c("[DLS Client] Send fail.");
            AbstractC10217o7.m19478d("[DLS Client] " + e2.getMessage());
        }
    }

    public C12812a(EnumC3293b enumC3293b, LinkedBlockingQueue linkedBlockingQueue, C12813b c12813b) {
        this.f47400e = null;
        this.f47398c = linkedBlockingQueue;
        this.f47397b = c12813b;
        this.f47401f = Boolean.TRUE;
        this.f47396a = enumC3293b;
    }
}
