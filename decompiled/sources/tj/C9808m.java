package tj;

import android.view.animation.PathInterpolator;
import com.samsung.android.aidrawing.saccount.SAccountTokenManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.monitor.HardwareMonitor;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureUiAnimation;
import com.samsung.android.sdk.routines.p070v3.capability.NeedsApproval$Policy$$serializer;
import com.samsung.android.sdk.routines.p070v3.capability.RoutineItemDescription;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.LinkedParameter;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.sdk.routines.p070v3.util.ConfigUiAnchorPointKt;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p507vq.AbstractC10772a;
import p546xa.C12006v;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12691w0;

/* JADX INFO: renamed from: tj.m */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9808m implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40242a;

    public /* synthetic */ C9808m(int i11) {
        this.f40242a = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException, CertificateException {
        int i11 = this.f40242a;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                PathInterpolator pathInterpolator = ScrollCaptureUiAnimation.f14824b;
                return null;
            case 1:
                return NeedsApproval$Policy$$serializer.INSTANCE;
            case 2:
                return RoutineItemDescription.m8562a();
            case 3:
                return Long.valueOf(System.currentTimeMillis());
            case 4:
                String strM22207a = AbstractC12691w0.m22207a("ro.build.characteristics");
                return strM22207a == null ? "" : strM22207a;
            case 5:
                C2paEmbedder c2paEmbedder = C2paEmbedder.f13120a;
                return Executors.newSingleThreadExecutor();
            case 6:
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                byte[] bytes = "-----BEGIN CERTIFICATE-----\nMIICjzCCAjSgAwIBAgIUImUM1lqdNInzg7SVUr9QGzknBqwwCgYIKoZIzj0EAwIw\naDEaMBgGA1UEAwwRSW50ZWwgU0dYIFJvb3QgQ0ExGjAYBgNVBAoMEUludGVsIENv\ncnBvcmF0aW9uMRQwEgYDVQQHDAtTYW50YSBDbGFyYTELMAkGA1UECAwCQ0ExCzAJ\nBgNVBAYTAlVTMB4XDTE4MDUyMTEwNDUxMFoXDTQ5MTIzMTIzNTk1OVowaDEaMBgG\nA1UEAwwRSW50ZWwgU0dYIFJvb3QgQ0ExGjAYBgNVBAoMEUludGVsIENvcnBvcmF0\naW9uMRQwEgYDVQQHDAtTYW50YSBDbGFyYTELMAkGA1UECAwCQ0ExCzAJBgNVBAYT\nAlVTMFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEC6nEwMDIYZOj/iPWsCzaEKi7\n1OiOSLRFhWGjbnBVJfVnkY4u3IjkDYYL0MxO4mqsyYjlBalTVYxFP2sJBK5zlKOB\nuzCBuDAfBgNVHSMEGDAWgBQiZQzWWp00ifODtJVSv1AbOScGrDBSBgNVHR8ESzBJ\nMEegRaBDhkFodHRwczovL2NlcnRpZmljYXRlcy50cnVzdGVkc2VydmljZXMuaW50\nZWwuY29tL0ludGVsU0dYUm9vdENBLmRlcjAdBgNVHQ4EFgQUImUM1lqdNInzg7SV\nUr9QGzknBqwwDgYDVR0PAQH/BAQDAgEGMBIGA1UdEwEB/wQIMAYBAf8CAQEwCgYI\nKoZIzj0EAwIDSQAwRgIhAOW/5QkR+S9CiSDcNoowLuPRLsWGf/Yi7GSX94BgwTwg\nAiEA4J0lrHoMs+Xo5o/sX6O9QWxHRAvZUGOdRQ7cvqRXaqI=\n-----END CERTIFICATE-----".getBytes(AbstractC12151a.f46090a);
                AbstractC6405j.m14277e(bytes, "getBytes(...)");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                try {
                    Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(byteArrayInputStream);
                    AbstractC6405j.m14276d(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate = (X509Certificate) certificateGenerateCertificate;
                    byteArrayInputStream.close();
                    return x509Certificate;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(byteArrayInputStream, th2);
                        throw th3;
                    }
                }
            case 7:
                return LinkedParameter._childSerializers$_anonymous_();
            case 8:
                return ParameterRepresentation._childSerializers$_anonymous_();
            case 9:
                return ParameterRepresentation._childSerializers$_anonymous_$2();
            case 10:
                return ParameterRepresentation.DisplayItem._childSerializers$_anonymous_();
            case 11:
                return AbstractC10772a.m20109a("spac_ppd");
            case 12:
                int i12 = C12006v.f45704d3;
                return Boolean.FALSE;
            case 13:
                int i13 = C12006v.f45704d3;
                return unit;
            case 14:
                PathInterpolator pathInterpolator2 = CapsuleAnimationHandler.f10729h;
                return unit;
            case 15:
                HardwareMonitor hardwareMonitor = HardwareMonitor.f13242a;
                return Boolean.valueOf(DeviceUtils.m6290O());
            case 16:
                return ConfigUiAnchorPointKt.m8686a();
            case 17:
                SAccountTokenManager sAccountTokenManager = SAccountTokenManager.f9392a;
                return unit;
            case 18:
                SAccountTokenManager.f9407p = null;
                return unit;
            case 19:
                SAccountTokenManager.f9407p = null;
                return unit;
            default:
                return null;
        }
    }
}
