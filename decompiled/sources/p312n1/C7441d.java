package p312n1;

import android.view.View;
import androidx.core.util.Supplier;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper;
import com.samsung.android.app.settings.OpenSourceLicensesActivity;
import com.samsung.android.app.settings.PreferenceSettingsActivity;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenshot.CaptureTextExtractionActivity;
import com.samsung.android.app.smartcapture.screenshot.core.ScreenshotRemoteService;
import com.samsung.android.vexfwk.sdk.imgstyletransfer.VexFwkImageStyleTransfer;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkImageObjectRemover;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjRemover;
import com.samsung.android.vexfwk.sdk.objeraser.VexFwkObjectExtractor;
import com.samsung.android.vexfwk.sdk.winedetector.VexFwkWineDetector;
import io.grpc.internal.DnsNameResolverProvider;
import io.grpc.internal.PickFirstLoadBalancerProvider;
import io.grpc.okhttp.OkHttpChannelProvider;
import io.grpc.util.SecretRoundRobinLoadBalancerProvider$Provider;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import nz.InterfaceC7707a;
import p010a9.C0179d;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p133f.InterfaceC4445b;
import p301m3.C7141d;
import p324nn.AbstractC7563a;
import p324nn.C7568f;
import p324nn.InterfaceC7565c;
import p341ob.C7845i;
import p341ob.InterfaceC7841e;
import p361oz.C8070a;
import p361oz.C8071b;
import p403qr.C8644l1;
import p403qr.C8661r0;
import p403qr.C8673v0;
import p430rr.C9116u3;
import p482un.InterfaceC10387d;
import p491v.InterfaceC10509c4;
import p522w9.AbstractC11099hg;
import p556xn.AbstractC12035a;
import p580yb.AbstractC12764b0;
import p609zb.InterfaceC13079f;
import p609zb.InterfaceC13084k;
import p621zt.InterfaceC13183a;
import p621zt.InterfaceC13184b;
import vn.InterfaceC10765c;

/* JADX INFO: renamed from: n1.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7441d implements InterfaceC7447j, InterfaceC7707a, InterfaceC3894m, InterfaceC4445b, ObjectCaptureDrawHelper.OnMoveClipListener, Supplier, InterfaceC13084k, InterfaceC13183a, InterfaceC13184b, InterfaceC13079f, InterfaceC10387d, InterfaceC7565c, InterfaceC10765c, InterfaceC10509c4, InterfaceC7841e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31141a;

    public /* synthetic */ C7441d(int i11) {
        this.f31141a = i11;
    }

    /* JADX INFO: renamed from: h */
    private final void m15972h() {
    }

    @Override // p482un.InterfaceC10387d
    /* JADX INFO: renamed from: a */
    public void mo15973a(HttpURLConnection httpURLConnection) throws ProtocolException {
        httpURLConnection.setRequestMethod("GET");
    }

    @Override // p609zb.InterfaceC13079f
    public Object apply(Object obj) {
        return ((C9116u3) obj).f37759a;
    }

    @Override // vn.InterfaceC10765c
    /* JADX INFO: renamed from: b */
    public void mo15974b(C0179d c0179d) {
        c0179d.m413D("GET", null);
    }

    @Override // p133f.InterfaceC4445b
    /* JADX INFO: renamed from: c */
    public void mo572c(Object obj) {
        int i11 = PreferenceSettingsActivity.f9967C2;
    }

    @Override // nz.InterfaceC7707a
    /* JADX INFO: renamed from: d */
    public Object mo13874d(C8071b c8071b) {
        return C8070a.f34131a;
    }

    @Override // p621zt.InterfaceC13184b
    /* JADX INFO: renamed from: e */
    public void mo574e(Throwable th2) {
        switch (this.f31141a) {
            case 12:
                Log.m7178d("ScreenRecorderUtils", "Error in playing sound " + th2);
                break;
            case 20:
                int i11 = ScreenshotRemoteService.f14858f;
                com.samsung.android.app.smartcapture.baseutil.log.Log.m6502b("ScreenshotRemoteService", "failed to report capture event: " + th2);
                break;
            default:
                int i12 = ScreenshotRemoteService.f14858f;
                com.samsung.android.app.smartcapture.baseutil.log.Log.m6502b("ScreenshotRemoteService", "failed to embed manifest: " + th2);
                break;
        }
    }

    @Override // p341ob.InterfaceC7841e
    /* JADX INFO: renamed from: f */
    public boolean mo15975f(C7845i c7845i) {
        return AbstractC12764b0.f47210g.contains(Integer.valueOf(c7845i.f32702e));
    }

    @Override // p312n1.InterfaceC7447j
    /* JADX INFO: renamed from: g */
    public double mo15314g(double d11) {
        double d12;
        switch (this.f31141a) {
            case 0:
                double dPow = d11 < 0.0d ? -d11 : d11;
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d12 = 0.9478672985781991d;
                } else {
                    d12 = 0.07739938080495357d;
                }
                return Math.copySign(dPow / d12, d11);
            case 1:
                double d13 = d11 < 0.0d ? -d11 : d11;
                return Math.copySign(d13 >= 0.04045d ? Math.pow((0.9478672985781991d * d13) + 0.05213270142180095d, 2.4d) : d13 * 0.07739938080495357d, d11);
            default:
                return d11;
        }
    }

    @Override // androidx.core.util.Supplier
    public Object get() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, KeyManagementException {
        C7568f c7568f;
        C7568f c7568f2;
        switch (this.f31141a) {
            case 7:
                return VexFwkImageStyleTransfer.Companion.capabilities$lambda$1$lambda$0();
            case 8:
                Logger logger = C8661r0.f36434c;
                ArrayList arrayList = new ArrayList();
                try {
                    boolean z9 = PickFirstLoadBalancerProvider.f25851k;
                    arrayList.add(PickFirstLoadBalancerProvider.class);
                    break;
                } catch (ClassNotFoundException e2) {
                    logger.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e2);
                }
                try {
                    int i11 = SecretRoundRobinLoadBalancerProvider$Provider.f25888k;
                    arrayList.add(SecretRoundRobinLoadBalancerProvider$Provider.class);
                    break;
                } catch (ClassNotFoundException e11) {
                    logger.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e11);
                }
                return Collections.unmodifiableList(arrayList);
            case 9:
                Logger logger2 = C8673v0.f36472c;
                ArrayList arrayList2 = new ArrayList();
                try {
                    arrayList2.add(OkHttpChannelProvider.class);
                    break;
                } catch (ClassNotFoundException e12) {
                    logger2.log(Level.FINE, "Unable to find OkHttpChannelProvider", (Throwable) e12);
                }
                try {
                    arrayList2.add(Class.forName("io.grpc.netty.NettyChannelProvider"));
                    break;
                } catch (ClassNotFoundException e13) {
                    logger2.log(Level.FINE, "Unable to find NettyChannelProvider", (Throwable) e13);
                }
                try {
                    arrayList2.add(Class.forName("io.grpc.netty.UdsNettyChannelProvider"));
                    break;
                } catch (ClassNotFoundException e14) {
                    logger2.log(Level.FINE, "Unable to find UdsNettyChannelProvider", (Throwable) e14);
                }
                return Collections.unmodifiableList(arrayList2);
            case 10:
                Logger logger3 = C8644l1.f36398d;
                ArrayList arrayList3 = new ArrayList();
                try {
                    boolean z11 = DnsNameResolverProvider.f25850a;
                    arrayList3.add(DnsNameResolverProvider.class);
                    break;
                } catch (ClassNotFoundException e15) {
                    logger3.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e15);
                }
                try {
                    arrayList3.add(Class.forName("io.grpc.binder.internal.IntentNameResolverProvider"));
                    break;
                } catch (ClassNotFoundException e16) {
                    logger3.log(Level.FINE, "Unable to find IntentNameResolverProvider", (Throwable) e16);
                }
                return Collections.unmodifiableList(arrayList3);
            case 11:
            case 12:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 24:
            case 25:
            default:
                try {
                    c7568f = new C7568f(Integer.valueOf(Integer.parseInt(AbstractC12035a.m21472h("ro.build.version.oneui", Integer.toString(0)))));
                    break;
                } catch (Throwable th2) {
                    c7568f = new C7568f(0, AbstractC7563a.m16099a(th2));
                }
                int iIntValue = ((Integer) c7568f.f31666d).intValue();
                if (iIntValue <= 0) {
                    try {
                        c7568f2 = new C7568f(Integer.valueOf(Integer.parseInt(AbstractC12035a.m21472h("ro.build.version.sep", Integer.toString(0)))));
                    } catch (Throwable th3) {
                        c7568f2 = new C7568f(0, AbstractC7563a.m16099a(th3));
                    }
                    iIntValue = ((Integer) c7568f2.f31666d).intValue() - 90000;
                    break;
                }
                return Integer.valueOf(iIntValue >= 0 ? iIntValue : 0);
            case 13:
                return VexFwkImageObjectRemover.supportedModes_delegate$lambda$13$lambda$12();
            case 14:
                return VexFwkObjRemover.supportedModes_delegate$lambda$11$lambda$10();
            case 15:
                return VexFwkObjectExtractor.isContourSupported_delegate$lambda$16$lambda$14$lambda$13();
            case 17:
                return VexFwkWineDetector.detectWineImpl$lambda$8$lambda$5$lambda$4$lambda$3();
            case 23:
                KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                keyStore.load(null, null);
                KeyStore keyStore2 = KeyStore.getInstance("AndroidCAStore");
                keyStore2.load(null, null);
                Enumeration<String> enumerationAliases = keyStore2.aliases();
                while (enumerationAliases.hasMoreElements()) {
                    String strNextElement = enumerationAliases.nextElement();
                    X509Certificate x509Certificate = (X509Certificate) keyStore2.getCertificate(strNextElement);
                    if (strNextElement.startsWith("system:")) {
                        keyStore.setCertificateEntry(strNextElement, x509Certificate);
                    }
                }
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init(keyStore);
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, trustManagerFactory.getTrustManagers(), null);
                return sSLContext;
            case 26:
                String strM21472h = AbstractC12035a.m21472h("ro.product.system.name", null);
                String iSO3Country = new Locale("", AbstractC12035a.m21472h((strM21472h == null || !strM21472h.contains("xrvst")) ? "ro.csc.countryiso_code" : "mdc.countryiso_code", "KO")).getISO3Country();
                return iSO3Country.trim().length() == 3 ? iSO3Country : "KOR";
            case 27:
                int iIntValue2 = ((Integer) AbstractC11099hg.m20404a(new C7441d(28), 0, false).f31666d).intValue();
                String str = (iIntValue2 / 10000) + "." + ((iIntValue2 / 100) % 100) + "." + (iIntValue2 % 100);
                AbstractC12035a.f45835a.m2770e("One UI version : " + str);
                return str;
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper.OnMoveClipListener
    public void onMoveClip() {
    }

    @Override // p621zt.InterfaceC13183a, p324nn.InterfaceC7564b
    public void run() {
        switch (this.f31141a) {
            case 11:
                break;
            default:
                int i11 = ScreenshotRemoteService.f14858f;
                break;
        }
    }

    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View view, C3896m1 c3896m1) {
        switch (this.f31141a) {
            case 4:
                int i11 = OpenSourceLicensesActivity.f9966w2;
                C7141d c7141dMo11294f = c3896m1.f20458a.mo11294f(655);
                view.setPadding(c7141dMo11294f.f30400a, c7141dMo11294f.f30401b, c7141dMo11294f.f30402c, c7141dMo11294f.f30403d);
                view.invalidate();
                break;
            default:
                int i12 = CaptureTextExtractionActivity.f14650R2;
                C7141d c7141dMo11294f2 = c3896m1.f20458a.mo11294f(527);
                view.setPadding(c7141dMo11294f2.f30400a, 0, c7141dMo11294f2.f30402c, c7141dMo11294f2.f30403d);
                view.invalidate();
                break;
        }
        return C3896m1.f20457b;
    }
}
