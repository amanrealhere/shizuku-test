package p234j5;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Insets;
import android.graphics.Rect;
import android.media.SoundPool;
import android.os.IInterface;
import android.view.View;
import android.view.WindowInsets;
import androidx.picker.eyeDropper.SeslEyeDropperActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.multiprocess.RemoteListenableDelegatingWorker;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import bd.C1106b;
import bd.C1115k;
import bd.C1116l;
import ca.C1615m;
import ca.InterfaceC1605c;
import ca.InterfaceC1606d;
import ca.InterfaceC1607e;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslationOnboardingRequest;
import com.samsung.android.app.settings.SettingsActivity;
import com.samsung.android.app.settings.SettingsFragment;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.setting.SettingsLargeScreenModeHelper;
import com.samsung.android.app.smartcapture.screenrecorder.view.PenSizeSlider;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollAreaDetectListener;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.DetectionResult;
import com.samsung.android.app.smartcapture.solution.solutionadapter.barcode.MlKitBarcodeExtractor;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.MlkitTextExtractor;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.OnCompleteListener;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.sec.spac.core.data.local.p075db.dao.C3361v;
import com.sec.spac.core.data.local.p075db.dao.C3363x;
import fj.RunnableC4750h;
import gl.C5141b;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.Supplier;
import kotlin.jvm.internal.AbstractC6405j;
import mn.AbstractC7286a;
import nz.InterfaceC7707a;
import p008a7.C0157t;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p133f.C4444a;
import p133f.InterfaceC4445b;
import p156fu.C4887a;
import p183h3.C5302f;
import p191hb.C5374f;
import p195hi.C5422b;
import p265kk.C6365a;
import p271kx.C6455o;
import p301m3.C7141d;
import p305m7.BinderC7227p;
import p305m7.InterfaceC7214c;
import p305m7.InterfaceC7216e;
import p305m7.InterfaceC7225n;
import p306m8.C7238b;
import p318n7.C7500f;
import p318n7.C7510p;
import p324nn.AbstractC7563a;
import p324nn.C7568f;
import p324nn.InterfaceC7564b;
import p324nn.InterfaceC7565c;
import p348on.C7886d;
import p361oz.C8071b;
import p361oz.C8073d;
import p399qn.C8598d;
import p420ra.InterfaceC8935g;
import p427rn.AbstractC8960c;
import p427rn.C8958a;
import p427rn.C8959b;
import p427rn.C8961d;
import p479ui.C10378c;
import p484uq.C10397c;
import p522w9.AbstractC11061fg;
import p522w9.AbstractC11099hg;
import p545x9.AbstractC11950y8;
import p556xn.AbstractC12035a;
import p556xn.AbstractC12036b;
import p606z6.C13043j0;
import p610zc.C13113q;
import p621zt.InterfaceC13183a;
import p621zt.InterfaceC13184b;
import sn.AbstractC9460a;
import sn.AbstractC9469j;
import sn.AbstractC9473n;
import sn.C9461b;
import sn.C9465f;
import sn.C9470k;
import sn.C9472m;
import sn.C9474o;
import sn.C9477r;
import td.C9788c;
import tn.InterfaceC9812c;

/* JADX INFO: renamed from: j5.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6099a implements InterfaceC3894m, OnCompleteListener, InterfaceC7707a, InterfaceC8935g, InterfaceC7225n, InterfaceC1607e, InterfaceC1606d, InterfaceC7564b, InterfaceC9812c, InterfaceC13183a, PenSizeSlider.OnPenSizeChangeListener, InterfaceC7565c, ScrollAreaDetectListener, TranslationOnboardingRequest, InterfaceC13184b, InterfaceC1605c, InterfaceC4445b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27183a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27184b;

    public /* synthetic */ C6099a(int i11, Object obj) {
        this.f27183a = i11;
        this.f27184b = obj;
    }

    @Override // ca.InterfaceC1605c
    /* JADX INFO: renamed from: a */
    public void mo267a(C1615m it) {
        C9788c c9788c = (C9788c) this.f27184b;
        int i11 = MlKitBarcodeExtractor.f16973b;
        AbstractC6405j.m14278f(it, "it");
        c9788c.close();
    }

    @Override // tn.InterfaceC9812c
    /* JADX INFO: renamed from: b */
    public void mo5192b(TreeMap treeMap, InputStream inputStream) {
        C7568f c7568f;
        C7568f c7568f2;
        C7568f c7568f3;
        int i11 = this.f27183a;
        Object obj = this.f27184b;
        switch (i11) {
            case 11:
                C7238b c7238b = (C7238b) obj;
                try {
                    c7568f = new C7568f(Long.valueOf(Long.parseLong(((String) ((List) treeMap.get("Cache-Control")).get(0)).split("=")[1])));
                } catch (Throwable th2) {
                    c7568f = new C7568f(86400L, AbstractC7563a.m16099a(th2));
                }
                final long jCurrentTimeMillis = System.currentTimeMillis() + (((Long) c7568f.f31666d).longValue() * 1000);
                Context context = (Context) c7238b.f30699d;
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("scsp.platform.configuration.preferences", 0).edit();
                editorEdit.putLong("expiredTime", jCurrentTimeMillis);
                editorEdit.apply();
                try {
                    c7568f2 = new C7568f((String) ((List) treeMap.get("etag")).get(0));
                } catch (Throwable th3) {
                    c7568f2 = new C7568f(null, AbstractC7563a.m16099a(th3));
                }
                final String str = (String) c7568f2.f31666d;
                SharedPreferences.Editor editorEdit2 = context.getSharedPreferences("scsp.platform.configuration.preferences", 0).edit();
                editorEdit2.putString("eTag", str);
                editorEdit2.apply();
                final int i12 = Integer.parseInt((String) ((List) treeMap.get("HTTP_STATUS")).get(0));
                C1106b c1106b = (C1106b) c7238b.f30697b;
                c1106b.m2768c(new Supplier() { // from class: qn.c
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        StringBuilder sbM8499p = AbstractC2834b.m8499p("status : ", i12, ", eTag : ", str, ", expiredTime : ");
                        sbM8499p.append(jCurrentTimeMillis);
                        return sbM8499p.toString();
                    }
                });
                if (i12 == 200) {
                    C13113q c13113q = (C13113q) new C6455o(inputStream).m14355l(C13113q.class);
                    c1106b.m2768c(new C8598d(c13113q, 0));
                    Iterator it = ((C1116l) c13113q.f48318a.keySet()).iterator();
                    while (((C1115k) it).hasNext()) {
                        String str2 = (String) ((C1115k) it).m2789b().f4970f;
                        String string = c13113q.m22587A(str2).m3824m().toString();
                        c1106b.m2768c(new C5141b(string, 1));
                        SharedPreferences.Editor editorEdit3 = context.getSharedPreferences("scsp.platform.configuration.preferences", 0).edit();
                        editorEdit3.putString(str2, string);
                        editorEdit3.apply();
                    }
                }
                break;
            default:
                C8958a c8958a = (C8958a) new C6455o(inputStream).m14355l(C8958a.class);
                ((C8959b) obj).f37276a.m2768c(new C6365a(3, c8958a));
                if (!AbstractC12036b.m21477d(c8958a.f37272a) && !AbstractC12036b.m21477d(c8958a.f37273b) && !AbstractC12036b.m21477d(c8958a.f37274c)) {
                    C8961d c8961d = AbstractC8960c.f37277a;
                    try {
                        c7568f3 = new C7568f(Long.valueOf(Long.parseLong(((String) ((List) treeMap.get("Cache-Control")).get(0)).split("=")[1])));
                    } catch (Throwable th4) {
                        c7568f3 = new C7568f(86400L, AbstractC7563a.m16099a(th4));
                    }
                    long jLongValue = ((Long) c7568f3.f31666d).longValue() * 1000;
                    c8961d.f37278c.accept(c8958a.f37272a);
                    c8961d.f37279d.accept(c8958a.f37273b);
                    c8961d.f37280e.accept(c8958a.f37274c);
                    c8961d.f37281f.accept(Long.valueOf(System.currentTimeMillis() + jLongValue));
                    break;
                }
                break;
        }
    }

    @Override // p133f.InterfaceC4445b
    /* JADX INFO: renamed from: c */
    public void mo572c(Object obj) {
        AiAssistSmartSelectActivity aiAssistSmartSelectActivity = (AiAssistSmartSelectActivity) this.f27184b;
        AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
        if (((C4444a) obj).f21964a != -1) {
            aiAssistSmartSelectActivity.f10412x2.mo6510b("Prevent to operate Ai Select due to finish Introduciton activity abnormaly", new Object[0]);
            AiAssistSmartSelectActivity.m5583G(aiAssistSmartSelectActivity, false, null, false, 6);
        }
    }

    @Override // nz.InterfaceC7707a
    /* JADX INFO: renamed from: d */
    public Object mo13874d(C8071b c8071b) {
        return (C8073d) this.f27184b;
    }

    @Override // p621zt.InterfaceC13184b
    /* JADX INFO: renamed from: e */
    public void mo574e(Throwable th2) {
        C10397c c10397c = (C10397c) this.f27184b;
        int i11 = MlKitBarcodeExtractor.f16973b;
        c10397c.invoke(th2);
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.scroll.ScrollAreaDetectListener
    /* JADX INFO: renamed from: f */
    public void mo7364f(DetectionResult detectionResult) {
        Rect rect;
        MainUiViewForScreenWrite mainUiViewForScreenWrite = (MainUiViewForScreenWrite) this.f27184b;
        int i11 = MainUiViewForScreenWrite.f14706P2;
        mainUiViewForScreenWrite.m7337r(detectionResult);
        ScrollCaptureManager scrollCaptureManager = mainUiViewForScreenWrite.f14792f;
        synchronized (scrollCaptureManager) {
            rect = scrollCaptureManager.f14968o;
        }
        if (rect == null && (detectionResult.f15049g || detectionResult.f15050h)) {
            mainUiViewForScreenWrite.m7283D(R.string.scroll_capture_not_available);
        }
        mainUiViewForScreenWrite.m7340u(detectionResult.f15048f, false);
    }

    @Override // p324nn.InterfaceC7565c
    public Object get() {
        int i11 = this.f27183a;
        Object obj = this.f27184b;
        switch (i11) {
            case 15:
                ((C5374f) obj).getClass();
                C9474o c9474o = AbstractC9473n.f38928a;
                String str = (String) c9474o.f38929c.get();
                if (AbstractC12036b.m21477d(str)) {
                    Context contextM15613a = AbstractC7286a.m15613a();
                    C1106b c1106b = AbstractC12035a.f45835a;
                    str = (String) AbstractC11099hg.m20404a(new C0157t(contextM15613a, 4), "", true).f31666d;
                    if (!AbstractC12036b.m21477d(str)) {
                        c9474o.f38929c.accept(str);
                    }
                }
                return str;
            case 16:
            default:
                return ((C9465f) ((C9461b) obj).f22786d).m18613a();
        }
    }

    @Override // p305m7.InterfaceC7225n
    /* JADX INFO: renamed from: m */
    public void mo43m(IInterface iInterface, BinderC7227p binderC7227p) {
        int i11 = this.f27183a;
        Object obj = this.f27184b;
        switch (i11) {
            case 5:
                RemoteListenableDelegatingWorker remoteListenableDelegatingWorker = (RemoteListenableDelegatingWorker) obj;
                InterfaceC7214c iListenableWorkerImpl = (InterfaceC7214c) iInterface;
                AbstractC6405j.m14278f(iListenableWorkerImpl, "iListenableWorkerImpl");
                String string = remoteListenableDelegatingWorker.f3473f.f3443a.toString();
                AbstractC6405j.m14277e(string, "toString(...)");
                byte[] bArrM20385a = AbstractC11061fg.m20385a(new C7500f(string, remoteListenableDelegatingWorker.f48228c.get()));
                AbstractC6405j.m14277e(bArrM20385a, "marshall(...)");
                iListenableWorkerImpl.mo15523b(binderC7227p, bArrM20385a);
                remoteListenableDelegatingWorker.f3474g.m15535b();
                break;
            default:
                String str = RemoteWorkManagerClient.f3477j;
                ((InterfaceC7216e) iInterface).mo15527G("ScreenshotWorker", AbstractC11061fg.m20385a(new C7510p((C13043j0) obj)), binderC7227p);
                break;
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
    public void onComplete(Task p3) {
        int i11 = this.f27183a;
        Object obj = this.f27184b;
        switch (i11) {
            case 1:
                ((C5422b) obj).invoke(p3);
                break;
            default:
                C2paEmbedder c2paEmbedder = C2paEmbedder.f13120a;
                AbstractC6405j.m14278f(p3, "p0");
                ((C10378c) obj).invoke(p3);
                break;
        }
    }

    @Override // ca.InterfaceC1607e
    public void onSuccess(Object obj) {
        int i11 = this.f27183a;
        Object obj2 = this.f27184b;
        switch (i11) {
            case 7:
                List list = MlkitTextExtractor.f17595d;
                ((C3363x) obj2).invoke(obj);
                break;
            default:
                int i12 = MlKitBarcodeExtractor.f16973b;
                ((C3361v) obj2).invoke(obj);
                break;
        }
    }

    @Override // ca.InterfaceC1606d
    /* JADX INFO: renamed from: p */
    public void mo2961p(Exception exc) {
        int i11 = this.f27183a;
        Object obj = this.f27184b;
        switch (i11) {
            case 8:
                List list = MlkitTextExtractor.f17595d;
                LoggerBase loggerBase = ((MlkitTextExtractor) obj).f17596a;
                String message = exc.getMessage();
                if (message == null) {
                    message = "";
                }
                loggerBase.mo6510b(message, new Object[0]);
                break;
            default:
                C4887a c4887a = (C4887a) obj;
                int i12 = MlKitBarcodeExtractor.f16973b;
                Log.m6501a("MlKitBarcodeExtractor", "Failed from MLKIT " + exc.getMessage());
                if (!c4887a.m12343a()) {
                    c4887a.m12344b(new Throwable(exc.getMessage()));
                }
                break;
        }
    }

    @Override // p324nn.InterfaceC7564b
    public void run() throws C7886d {
        int i11 = this.f27183a;
        Object obj = this.f27184b;
        switch (i11) {
            case 10:
                C6455o c6455o = (C6455o) obj;
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream) c6455o.f28243c, StandardCharsets.UTF_8));
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            c6455o.f28242b = sb2.toString();
                            return;
                        }
                        sb2.append(line.trim());
                    }
                } catch (IOException e2) {
                    throw new C7886d(60000000, "IOException occurred during data conversion received from the server.", e2);
                }
                break;
            case 12:
                ((SoundPool) obj).release();
                return;
            case 17:
                C9472m c9472m = (C9472m) obj;
                C9470k c9470k = AbstractC9469j.f38908a;
                c9470k.f38919e.m15614a();
                c9470k.f38920f.m15614a();
                synchronized (AbstractC9460a.f38886c) {
                    ((AbstractC11950y8) c9472m.f38887a.f22785c).mo18612a();
                    break;
                }
                return;
            default:
                C9477r.m18619e((C9477r) obj);
                return;
        }
    }

    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View view, C3896m1 c3896m1) {
        int i11 = this.f27183a;
        Object obj = this.f27184b;
        switch (i11) {
            case 0:
                SeslEyeDropperActivity seslEyeDropperActivity = (SeslEyeDropperActivity) obj;
                int i12 = SeslEyeDropperActivity.f2291A2;
                WindowInsets windowInsetsM11313e = c3896m1.m11313e();
                Objects.requireNonNull(windowInsetsM11313e);
                Insets insets = windowInsetsM11313e.getInsets(4);
                seslEyeDropperActivity.f2299z2 = insets;
                seslEyeDropperActivity.f2298y2.setPadding(insets.left, insets.top, insets.right, insets.bottom);
                seslEyeDropperActivity.f2293t2.post(new RunnableC4750h(9, seslEyeDropperActivity));
                return c3896m1;
            default:
                SettingsActivity settingsActivity = (SettingsActivity) obj;
                int i13 = SettingsActivity.f10003z2;
                C7141d c7141dMo11294f = c3896m1.f20458a.mo11294f(655);
                int iM6694a = SettingsLargeScreenModeHelper.m6694a(settingsActivity);
                int i14 = c7141dMo11294f.f30400a + iM6694a;
                int i15 = c7141dMo11294f.f30402c;
                int i16 = i15 + iM6694a;
                if (i14 > 0) {
                    View view2 = settingsActivity.f10004w2;
                    view2.setVisibility(0);
                    view2.getLayoutParams().width = i14;
                    view2.requestLayout();
                } else {
                    settingsActivity.f10004w2.setVisibility(8);
                }
                if (i16 > 0) {
                    View view3 = settingsActivity.f10005x2;
                    view3.setVisibility(0);
                    view3.getLayoutParams().width = i16;
                    view3.requestLayout();
                } else {
                    settingsActivity.f10005x2.setVisibility(8);
                }
                C5302f c5302f = (C5302f) view.getLayoutParams();
                c5302f.setMargins(c7141dMo11294f.f30400a, 0, i15, 0);
                view.setLayoutParams(c5302f);
                SettingsFragment settingsFragment = settingsActivity.f10006y2;
                RecyclerView recyclerView = settingsFragment != null ? settingsFragment.f30531c : null;
                if (recyclerView != null) {
                    recyclerView.setPadding(iM6694a, recyclerView.getPaddingTop(), iM6694a, recyclerView.getPaddingBottom());
                    recyclerView.setClipToPadding(false);
                    recyclerView.setScrollBarStyle(33554432);
                }
                AppBarLayout appBarLayout = (AppBarLayout) settingsActivity.findViewById(R.id.app_bar);
                C5302f c5302f2 = (C5302f) appBarLayout.getLayoutParams();
                c5302f2.setMargins(i14, 0, i16, 0);
                appBarLayout.setLayoutParams(c5302f2);
                FloatingToolbarLayout floatingToolbarLayout = (FloatingToolbarLayout) settingsActivity.findViewById(R.id.sesl_floating_toolbar_layout);
                SettingsFragment settingsFragment2 = settingsActivity.f10006y2;
                if (settingsFragment2 != null) {
                    floatingToolbarLayout.setRecyclerView(settingsFragment2.f30531c);
                }
                settingsActivity.m5471D(appBarLayout, floatingToolbarLayout, c7141dMo11294f);
                view.invalidate();
                return C3896m1.f20457b;
        }
    }
}
