package fi;

import android.app.KeyguardManager;
import android.content.ComponentName;
import android.content.Context;
import android.util.Log;
import android.util.Xml;
import com.samsung.android.app.smartcapture.aiassist.util.InvisibleWatermarkEmbedder;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paClient;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p228j.AbstractC5960r;
import p228j.AbstractC5962s;
import p228j.AbstractC5964u;
import p228j.LayoutInflaterFactory2C5937f0;
import p232j3.AbstractC6025b;
import p316n5.AbstractC7485f;
import p316n5.ExecutorC7483d;
import p522w9.AbstractC11267qe;
import p600z.C12927a;
import p600z.C12937f;
import p603z3.C12986d;
import p603z3.C12987e;

/* JADX INFO: renamed from: fi.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4741b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23098a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f23099b;

    public /* synthetic */ RunnableC4741b(Context context, int i11) {
        this.f23098a = i11;
        this.f23099b = context;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0130 A[EXC_TOP_SPLITTER, PHI: r6
      0x0130: PHI (r6v6 java.lang.String) = (r6v3 java.lang.String), (r6v8 java.lang.String) binds: [B:67:0x013e, B:61:0x012e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Object systemService;
        String attributeValue;
        Context context;
        Object objM20541a;
        int i11 = this.f23098a;
        int i12 = 3;
        Context context2 = this.f23099b;
        switch (i11) {
            case 0:
                InvisibleWatermarkEmbedder invisibleWatermarkEmbedder = InvisibleWatermarkEmbedder.f12438a;
                try {
                    AbstractC6405j.m14275c(context2);
                    invisibleWatermarkEmbedder.m6094c(context2);
                    return;
                } catch (Throwable th2) {
                    AbstractC11267qe.m20541a(th2);
                    return;
                }
            case 1:
                ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                    C12937f c12937f = AbstractC5964u.f26788e;
                    c12937f.getClass();
                    C12927a c12927a = new C12927a(c12937f);
                    while (true) {
                        if (c12927a.hasNext()) {
                            AbstractC5964u abstractC5964u = (AbstractC5964u) ((WeakReference) c12927a.next()).get();
                            if (abstractC5964u != null && (context = ((LayoutInflaterFactory2C5937f0) abstractC5964u).f26633L) != null) {
                                systemService = context.getSystemService("locale");
                            }
                        } else {
                            systemService = null;
                        }
                    }
                    if ((systemService != null ? new C12986d(new C12987e(AbstractC5962s.m13668a(systemService))) : C12986d.f47996b).f47997a.f47998a.isEmpty()) {
                        synchronized (AbstractC6025b.f26941a) {
                            attributeValue = "";
                            try {
                                FileInputStream fileInputStreamOpenFileInput = context2.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                                try {
                                    try {
                                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                                        xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                                        int depth = xmlPullParserNewPullParser.getDepth();
                                        while (true) {
                                            int next = xmlPullParserNewPullParser.next();
                                            if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                                                if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                                    attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                                }
                                                break;
                                            }
                                        }
                                        if (fileInputStreamOpenFileInput != null) {
                                            try {
                                                fileInputStreamOpenFileInput.close();
                                                break;
                                            } catch (IOException unused) {
                                            }
                                        }
                                    } catch (IOException | XmlPullParserException unused2) {
                                        Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                                        if (fileInputStreamOpenFileInput != null) {
                                            fileInputStreamOpenFileInput.close();
                                        }
                                        break;
                                    }
                                    if (attributeValue.isEmpty()) {
                                        context2.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                                    }
                                } catch (Throwable th3) {
                                    if (fileInputStreamOpenFileInput == null) {
                                        throw th3;
                                    }
                                    try {
                                        fileInputStreamOpenFileInput.close();
                                        throw th3;
                                    } catch (IOException unused3) {
                                        throw th3;
                                    }
                                }
                            } catch (FileNotFoundException unused4) {
                            }
                        }
                        Object systemService2 = context2.getSystemService("locale");
                        if (systemService2 != null) {
                            AbstractC5962s.m13669b(systemService2, AbstractC5960r.m13662a(attributeValue));
                        }
                    }
                    context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                }
                AbstractC5964u.f26787d = true;
                return;
            case 2:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new RunnableC4741b(context2, i12));
                return;
            case 3:
                AbstractC7485f.m16028t(context2, new ExecutorC7483d(0), AbstractC7485f.f31312a, false);
                return;
            case 4:
                HashMap map = DeviceUtils.f12964a;
                SepWrapper.KeyguardManager.m6654a((KeyguardManager) context2.getSystemService("keyguard"));
                return;
            default:
                C2paEmbedder.f13120a.getClass();
                C2paEmbedder.f13123d.removeCallbacks(C2paEmbedder.f13125f);
                C2paClient c2paClient = C2paEmbedder.f13124e;
                if (c2paClient != null) {
                    try {
                        c2paClient.release();
                    } catch (Throwable th4) {
                        AbstractC11267qe.m20541a(th4);
                    }
                    break;
                }
                C2paEmbedder.f13124e = null;
                try {
                    C2paClient c2paClient2 = new C2paClient(context2.getApplicationContext());
                    c2paClient2.getC2paService();
                    C2paEmbedder.f13124e = c2paClient2;
                    objM20541a = Boolean.valueOf(C2paEmbedder.f13123d.postDelayed(C2paEmbedder.f13125f, 15000L));
                    break;
                } catch (Throwable th5) {
                    objM20541a = AbstractC11267qe.m20541a(th5);
                }
                Throwable thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    C2paEmbedder.f13121b.mo6509a(AbstractC2834b.m8492i("C2PA warm-up failed: ", thM14262a.getMessage()), new Object[0]);
                    return;
                }
                return;
        }
    }
}
