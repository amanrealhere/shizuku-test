package af;

import android.security.keystore.StrongBoxUnavailableException;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import com.samsung.android.aidrawing.view.anim.BoundingBoxAnimator;
import com.samsung.android.app.sdk.deepsky.objectcapture.impl.ReusableSession;
import com.samsung.android.app.sdk.deepsky.objectcapture.impl.VexObjectCaptureImpl;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarTextSearchButton;
import com.samsung.android.app.smartcapture.aiassist.setting.AiSelectSATokenManager;
import com.samsung.android.app.smartcapture.baseutil.view.ExcludingScreenCapture;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkProvider;
import com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcr;
import com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2;
import com.samsung.android.vexfwk.sdk.unifiedDetector.VexFwkUnifiedDetector;
import com.sec.spac.core.infra.storage.AbstractC3407d;
import java.io.IOException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.concurrent.TimeUnit;
import javax.crypto.SecretKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p099dq.C4010a;
import p127eq.AbstractC4292d;
import p513vy.C10852a0;
import p513vy.C10869j;
import p513vy.C10887z;
import p534wx.AbstractC11564l;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: af.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0244b implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f732a;

    public /* synthetic */ C0244b(int i11) {
        this.f732a = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        SecretKey secretKey;
        SecretKey secretKeyM10385c;
        SecretKey secretKeyM10386d;
        int i11 = this.f732a;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                return unit;
            case 1:
                boolean z9 = ScreenWriterActivity.f15264M3;
                return null;
            case 2:
                return unit;
            case 3:
                return Boolean.TRUE;
            case 4:
                AiSelectSATokenManager aiSelectSATokenManager = AiSelectSATokenManager.f12216a;
                return unit;
            case 5:
                return ReusableSession.executor_delegate$lambda$3();
            case 6:
                return VexObjectCaptureImpl.clipperSession$lambda$15();
            case 7:
                return Unit.f28134a;
            case 8:
                return VexFwkBarcodeScanner.supportedModesInternal_delegate$lambda$0();
            case 9:
                return VexFwkBarcodeScanner.supportedModes_delegate$lambda$3();
            case 10:
                return Integer.valueOf(VexFwkBarcodeScanner.supportedMaxCount_delegate$lambda$4());
            case 11:
                return VexFwkBarcodeScanner.supportedUseCases_delegate$lambda$7();
            case 12:
                return VexFwkBarcodeScanner.supportedImageTypes_delegate$lambda$8();
            case 13:
                return Integer.valueOf(VexFwkProvider.ndkVersion_delegate$lambda$6());
            case 14:
                return VexFwkImageOcr.capabilities_delegate$lambda$21();
            case 15:
                return VexFwkImageOcr.ocrOptionVersion_delegate$lambda$24();
            case 16:
                return VexFwkImageOcrV2.capabilities_delegate$lambda$4();
            case 17:
                return VexFwkImageOcrV2.ocrOptionVersion_delegate$lambda$7();
            case 18:
                return VexFwkImageOcrV2.ocrResultVersion_delegate$lambda$10();
            case 19:
                return Boolean.valueOf(VexFwkUnifiedDetector.isAvailable_delegate$lambda$0());
            case 20:
                return VexFwkUnifiedDetector.supportedModes_delegate$lambda$3();
            case 21:
                return VexFwkUnifiedDetector.supportedTagsPerMode_delegate$lambda$7();
            case 22:
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                Key key = keyStore.getKey("com.sec.spac.sdk.db.master_key.v1", null);
                secretKey = key instanceof SecretKey ? (SecretKey) key : null;
                if (secretKey != null) {
                    return secretKey;
                }
                try {
                    return AbstractC3407d.m10385c(true);
                } catch (StrongBoxUnavailableException unused) {
                    secretKeyM10385c = AbstractC3407d.m10385c(false);
                    return secretKeyM10385c;
                } catch (ProviderException unused2) {
                    secretKeyM10385c = AbstractC3407d.m10385c(false);
                    return secretKeyM10385c;
                }
            case 23:
                KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
                keyStore2.load(null);
                Key key2 = keyStore2.getKey("com.sec.spac.sdk.settings.master_key.v1", null);
                secretKey = key2 instanceof SecretKey ? (SecretKey) key2 : null;
                if (secretKey != null) {
                    return secretKey;
                }
                try {
                    return AbstractC3407d.m10386d(true);
                } catch (StrongBoxUnavailableException unused3) {
                    secretKeyM10386d = AbstractC3407d.m10386d(false);
                    return secretKeyM10386d;
                } catch (ProviderException unused4) {
                    secretKeyM10386d = AbstractC3407d.m10386d(false);
                    return secretKeyM10386d;
                }
            case 24:
                int i12 = AiDrawingAnimator.f9560c;
                return unit;
            case 25:
                int i13 = BoundingBoxAnimator.f9564j;
                return unit;
            case 26:
                int i14 = ToolbarTextSearchButton.f11215g;
                return unit;
            case 27:
                ExcludingScreenCapture excludingScreenCapture = ExcludingScreenCapture.f13454a;
                return (Class) AbstractC11564l.m20812e(AbstractC11564l.m20818k(AbstractC7329l.m15687d(new String[]{"android.window.ScreenCaptureInternal", "android.window.ScreenCapture"}), new C4010a(5)));
            case 28:
                return new C10869j(15L, TimeUnit.SECONDS);
            default:
                C10887z c10887z = new C10887z();
                C10869j connectionPool = (C10869j) AbstractC4292d.f21549b.getValue();
                AbstractC6405j.m14278f(connectionPool, "connectionPool");
                c10887z.f43359b = connectionPool;
                TimeUnit unit2 = TimeUnit.SECONDS;
                c10887z.m20280a(10L, unit2);
                c10887z.m20281b(10L, unit2);
                c10887z.m20282c(10L, unit2);
                AbstractC6405j.m14278f(unit2, "unit");
                c10887z.f43379v = AbstractC11571b.m20822b(10L, unit2);
                c10887z.f43365h = true;
                return new C10852a0(c10887z);
        }
    }
}
