package af;

import ac.AbstractC0220f;
import ac.C0222h;
import ac.C0231q;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Looper;
import android.os.RemoteException;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.InterfaceC0316g0;
import androidx.room.C0624a0;
import bd.AbstractC1128x;
import bd.InterfaceC1119o;
import cg.C1701c;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsFragment;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import com.samsung.android.app.smartcapture.screenwriter.capture.GlobalScreenshot;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.CouponClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.MembershipClassifier;
import com.samsung.android.app.smartcapture.toolbar.view.textextraction.FloatingWindowTextExtractionCustomView;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.sdk.routines.p070v3.interfaces.ResponseCallback;
import com.samsung.android.sdk.scs.base.tasks.OnCompleteListener;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.core.ActionParamExtraction;
import com.samsung.android.sdk.scs.p071ai.core.IntentQueryGeneration;
import com.samsung.android.sdk.scs.p071ai.visual.ImageEditorGenerator;
import com.samsung.android.sdk.scs.p071ai.visual.WallpaperGenerator;
import com.samsung.android.spen.pen.recogengine.ICoreSpenTextRecognizer;
import com.samsung.android.spen.pen.recogengine.SpenTextRecognizer;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperBaseFuture;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcessFuture;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p028b5.AbstractC1054w0;
import p028b5.C1009c;
import p028b5.C1011c1;
import p028b5.C1017e1;
import p028b5.C1019f0;
import p028b5.C1020f1;
import p028b5.C1021g;
import p028b5.C1030k0;
import p028b5.C1032l0;
import p028b5.C1034m0;
import p028b5.C1036n0;
import p033bk.RunnableC1137a;
import p044c4.C1543n;
import p045c5.C1552b;
import p080d1.AbstractC3709o;
import p083d4.C3890k1;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;
import p084d5.C3929c;
import p112e5.C4193a;
import p119ed.AbstractC4227c;
import p133f.InterfaceC4445b;
import p139f5.C4569b;
import p139f5.C4576e;
import p139f5.C4580g;
import p139f5.C4599p0;
import p139f5.C4604s;
import p139f5.C4607t0;
import p139f5.C4610v;
import p139f5.C4613w0;
import p139f5.C4619z0;
import p139f5.InterfaceC4584i;
import p139f5.InterfaceC4589k0;
import p301m3.C7141d;
import p450t0.InterfaceC9679t0;
import p474u9.AbstractC10195m7;
import p545x9.AbstractC11770j8;
import p621zt.InterfaceC13184b;

/* JADX INFO: renamed from: af.l */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0254l implements InterfaceC3894m, InterfaceC0316g0, InterfaceC1119o, InterfaceC13184b, ResponseCallback, OnCompleteListener, VexFwkHelperBaseFuture.OnCompletedCallback, InterfaceC4445b, ICoreSpenTextRecognizer.ICoreRecognitionListener, InterfaceC4589k0, ImageFileManager.PrepareListener, FloatingWindowTextExtractionCustomView.OnTouchUpListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f753a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f754b;

    public /* synthetic */ C0254l(int i11, Object obj) {
        this.f753a = i11;
        this.f754b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public void m570a() {
        Function2 function2 = (Function2) this.f754b;
        synchronized (AbstractC3709o.f19855b) {
            AbstractC3709o.f19860g = AbstractC7332o.m15740b0(AbstractC3709o.f19860g, function2);
        }
    }

    @Override // bd.InterfaceC1119o
    /* JADX INFO: renamed from: b */
    public Object mo571b() {
        int i11 = this.f753a;
        Object obj = this.f754b;
        switch (i11) {
            case 4:
                Constructor constructor = (Constructor) obj;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e2) {
                    AbstractC10195m7 abstractC10195m7 = AbstractC4227c.f21357a;
                    throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.14.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
                } catch (InstantiationException e11) {
                    throw new RuntimeException("Failed to invoke constructor '" + AbstractC4227c.m11701b(constructor) + "' with no args", e11);
                } catch (InvocationTargetException e12) {
                    throw new RuntimeException("Failed to invoke constructor '" + AbstractC4227c.m11701b(constructor) + "' with no args", e12.getCause());
                }
            default:
                Class cls = (Class) obj;
                try {
                    return AbstractC1128x.f4990a.mo2797a(cls);
                } catch (Exception e13) {
                    throw new RuntimeException(AbstractC0073a.m161m("Unable to create instance of ", cls, ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem."), e13);
                }
        }
    }

    @Override // p133f.InterfaceC4445b
    /* JADX INFO: renamed from: c */
    public void mo572c(Object obj) {
        ((Function1) ((InterfaceC9679t0) this.f754b).getValue()).invoke(obj);
    }

    @Override // p139f5.InterfaceC4589k0
    /* JADX INFO: renamed from: d */
    public void mo573d(C4610v c4610v) {
        boolean z9;
        int i11 = this.f753a;
        Object obj = this.f754b;
        switch (i11) {
            case 22:
                C4613w0 c4613w0 = (C4613w0) obj;
                if (c4610v.mo12064a() && c4610v.f22703j.isEmpty()) {
                    C4599p0 c4599p0 = c4610v.f22707n;
                    C4613w0 c4613w1 = c4599p0.f22642c;
                    long j11 = c4613w1.f22742c;
                    long j12 = c4613w0.f22742c;
                    C1036n0 c1036n0 = c4613w0.f22740a;
                    if (j11 < j12) {
                        int i12 = c1036n0.f4622a;
                        C1036n0 c1036n1 = c4613w1.f22740a;
                        if (i12 == c1036n1.f4622a && c1036n0.f4624c == c1036n1.f4624c && c1036n0.f4627f == c1036n1.f4627f && c1036n0.f4628g == c1036n1.f4628g) {
                            C1030k0 c1030k0 = c4599p0.f22640a;
                            int i13 = c4599p0.f22641b;
                            C1036n0 c1036n2 = c4599p0.f22643d;
                            C1036n0 c1036n3 = c4599p0.f22644e;
                            int i14 = c4599p0.f22645f;
                            C1032l0 c1032l0 = c4599p0.f22646g;
                            int i15 = c4599p0.f22647h;
                            boolean z11 = c4599p0.f22648i;
                            AbstractC1054w0 abstractC1054w0 = c4599p0.f22649j;
                            int i16 = c4599p0.f22650k;
                            C1020f1 c1020f1 = c4599p0.f22651l;
                            C1019f0 c1019f0 = c4599p0.f22652m;
                            float f11 = c4599p0.f22653n;
                            C1009c c1009c = c4599p0.f22654o;
                            C1552b c1552b = c4599p0.f22655p;
                            C1021g c1021g = c4599p0.f22656q;
                            int i17 = c4599p0.f22657r;
                            boolean z12 = c4599p0.f22658s;
                            boolean z13 = c4599p0.f22659t;
                            int i18 = c4599p0.f22660u;
                            boolean z14 = c4599p0.f22661v;
                            boolean z15 = c4599p0.f22662w;
                            int i19 = c4599p0.f22663x;
                            int i21 = c4599p0.f22664y;
                            C1019f0 c1019f1 = c4599p0.f22665z;
                            long j13 = c4599p0.f22635A;
                            long j14 = c4599p0.f22636B;
                            long j15 = c4599p0.f22637C;
                            C1017e1 c1017e1 = c4599p0.f22638D;
                            C1011c1 c1011c1 = c4599p0.f22639E;
                            AbstractC3927a.m11354e(abstractC1054w0.m2600h() || c1036n0.f4622a < abstractC1054w0.mo2591g());
                            c4610v.f22707n = new C4599p0(c1030k0, i13, c4613w0, c1036n2, c1036n3, i14, c1032l0, i15, z11, c1020f1, abstractC1054w0, i16, c1019f0, f11, c1009c, c1552b, c1021g, i17, z12, z13, i18, i19, i21, z14, z15, c1019f1, j13, j14, j15, c1017e1, c1011c1);
                            break;
                        }
                    }
                }
                break;
            case 23:
                C1034m0 c1034m0 = (C1034m0) obj;
                if (c4610v.mo12064a()) {
                    C1034m0 c1034m1 = c4610v.f22713t;
                    int i22 = AbstractC3933g.f20530a;
                    if (!Objects.equals(c1034m1, c1034m0)) {
                        c4610v.f22713t = c1034m0;
                        C1034m0 c1034m2 = c4610v.f22714u;
                        C1034m0 c1034m0M12062g = C4610v.m12062g(c4610v.f22712s, c1034m0);
                        c4610v.f22714u = c1034m0M12062g;
                        if (c1034m0M12062g.equals(c1034m2)) {
                            z9 = false;
                        } else {
                            C0231q c0231q = c4610v.f22710q;
                            C0231q c0231qM12063i = C4610v.m12063i(c4610v.f22709p, c4610v.f22708o, c4610v.f22711r, c4610v.f22714u);
                            c4610v.f22710q = c0231qM12063i;
                            z9 = !c0231qM12063i.equals(c0231q);
                            C3929c c3929c = c4610v.f22701h;
                            c3929c.m11362d(13, new C4193a(3));
                            c3929c.m11361c();
                        }
                        if (z9) {
                            C4604s c4604s = c4610v.f22718y;
                            c4604s.getClass();
                            AbstractC3927a.m11354e(Looper.myLooper() == c4604s.f22676d.getLooper());
                            c4604s.f22675c.getClass();
                        }
                        break;
                    }
                }
                break;
            default:
                C4576e c4576e = (C4576e) obj;
                c4610v.getClass();
                InterfaceC4584i interfaceC4584i = c4576e.f22541c;
                C4619z0 c4619z0 = c4610v.f22698e;
                if (c4610v.f22715v != null) {
                    AbstractC3927a.m11355f("MCImplBase", "Cannot be notified about the connection result many times. Probably a bug or malicious app.");
                    c4610v.f22718y.m12056b();
                } else {
                    AbstractC0220f abstractC0220f = c4576e.f22550l;
                    c4610v.f22715v = interfaceC4584i;
                    c4610v.f22711r = c4576e.f22542d;
                    C1034m0 c1034m3 = c4576e.f22543e;
                    c4610v.f22712s = c1034m3;
                    C1034m0 c1034m4 = c4576e.f22544f;
                    c4610v.f22713t = c1034m4;
                    C1034m0 c1034m0M12062g2 = C4610v.m12062g(c1034m3, c1034m4);
                    c4610v.f22714u = c1034m0M12062g2;
                    AbstractC0220f abstractC0220f2 = c4576e.f22547i;
                    c4610v.f22708o = abstractC0220f2;
                    AbstractC0220f abstractC0220f3 = c4576e.f22548j;
                    c4610v.f22709p = abstractC0220f3;
                    c4610v.f22710q = C4610v.m12063i(abstractC0220f3, abstractC0220f2, c4610v.f22711r, c1034m0M12062g2);
                    C0222h c0222h = new C0222h(4);
                    for (int i23 = 0; i23 < abstractC0220f.size(); i23++) {
                        C4569b c4569b = (C4569b) abstractC0220f.get(i23);
                        C4607t0 c4607t0 = c4569b.f22493a;
                        if (c4607t0 != null && c4607t0.f22689a == 0) {
                            c0222h.m544s(c4607t0.f22690b, c4569b);
                        }
                    }
                    c0222h.m534e(true);
                    c4610v.f22707n = c4576e.f22546h;
                    MediaSession.Token tokenMo12007h = c4576e.f22549k;
                    if (tokenMo12007h == null) {
                        tokenMo12007h = c4619z0.f22775a.mo12007h();
                    }
                    MediaSession.Token token = tokenMo12007h;
                    if (token != null) {
                        new MediaController(c4610v.f22697d, token);
                    }
                    try {
                        ((C4580g) interfaceC4584i).f22557g.linkToDeath(c4610v.f22700g, 0);
                        c4610v.f22704k = new C4619z0(c4619z0.f22775a.mo12001b(), c4576e.f22539a, c4576e.f22540b, c4619z0.f22775a.mo12006g(), c4576e.f22541c, c4576e.f22545g, token);
                        c4610v.f22718y.m12055a();
                    } catch (RemoteException unused) {
                        c4610v.f22718y.m12056b();
                    }
                }
                break;
        }
    }

    @Override // p621zt.InterfaceC13184b
    /* JADX INFO: renamed from: e */
    public void mo574e(Throwable th2) {
        int i11 = this.f753a;
        Object obj = this.f754b;
        switch (i11) {
            case 7:
                List list = CouponClassifier.f17202d;
                ((C0624a0) obj).invoke(th2);
                break;
            case 8:
                int i12 = MembershipClassifier.f17217c;
                ((C0624a0) obj).invoke(th2);
                break;
            default:
                ((C1701c) obj).invoke(th2);
                break;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m575f(String str) {
        GlobalScreenshot globalScreenshot = (GlobalScreenshot) this.f754b;
        if (globalScreenshot.f15418y) {
            AbstractC0073a.m148D("Save Finished after completion, remove : ", str, "GlobalScreenshot");
            if (str == null) {
                return;
            }
            new Thread(new RunnableC1137a(str)).start();
            return;
        }
        AbstractC0073a.m148D("Save Finished: path = ", str, "GlobalScreenshot");
        globalScreenshot.f15405l = str;
        globalScreenshot.f15403j = true;
        globalScreenshot.m7511b();
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager.PrepareListener
    /* JADX INFO: renamed from: g */
    public void mo388g(BitmapEncoder.Result result, String filePathName, Bitmap bitmap) {
        ImageFileManager.PrepareListener prepareListener = (ImageFileManager.PrepareListener) this.f754b;
        CommonUtil commonUtil = CommonUtil.f12429a;
        AbstractC6405j.m14278f(filePathName, "filePathName");
        if (prepareListener != null) {
            prepareListener.mo388g(result, filePathName, bitmap);
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i11 = this.f753a;
        Object obj = this.f754b;
        switch (i11) {
            case 12:
                ((ActionParamExtraction) obj).lambda$release$0(task);
                break;
            case 13:
                ((IntentQueryGeneration) obj).lambda$release$0(task);
                break;
            case 14:
                ((CountDownLatch) obj).countDown();
                break;
            case 15:
                ((ImageEditorGenerator) obj).lambda$release$0(task);
                break;
            default:
                ((WallpaperGenerator) obj).lambda$release$0(task);
                break;
        }
    }

    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBaseFuture.OnCompletedCallback
    public void onCompleted() throws Throwable {
        int i11 = this.f753a;
        Object obj = this.f754b;
        switch (i11) {
            case 17:
                VexFwkHelperConfigurationFuture.onCompletedCallback$lambda$0((VexFwkHelperConfigurationFuture) obj);
                break;
            default:
                VexFwkHelperProcessFuture.onCompletedCallback$lambda$0((VexFwkHelperProcessFuture) obj);
                break;
        }
    }

    @Override // com.samsung.android.spen.pen.recogengine.ICoreSpenTextRecognizer.ICoreRecognitionListener
    public void onResult(int i11, ICoreSpenTextRecognizer.ICoreRecognitionResult iCoreRecognitionResult) {
        SpenTextRecognizer.requestRecognition$lambda$2((SpenTextRecognizer.RecognitionListener) this.f754b, i11, iCoreRecognitionResult);
    }

    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View v5, C3896m1 c3896m1) {
        int i11 = this.f753a;
        Object obj = this.f754b;
        switch (i11) {
            case 0:
                View view = (View) obj;
                int i12 = AiDrawingSettingsFragment.f9466D2;
                AbstractC6405j.m14278f(v5, "v");
                C7141d c7141dMo11294f = c3896m1.f20458a.mo11294f(647);
                AbstractC6405j.m14277e(c7141dMo11294f, "getInsets(...)");
                ViewGroup.LayoutParams layoutParams = v5.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
                v5.setPadding(c7141dMo11294f.f30400a, 0, c7141dMo11294f.f30402c, 0);
                int i13 = c7141dMo11294f.f30401b;
                AppBarLayout appBarLayout = (AppBarLayout) view.findViewById(R.id.app_bar);
                appBarLayout.m3622m(AbstractC11770j8.m21079a(appBarLayout.getContext()) + appBarLayout.f6865L2 + i13, true);
                appBarLayout.m3626q(i13);
                FloatingToolbarLayout floatingToolbarLayout = (FloatingToolbarLayout) view.findViewById(R.id.sesl_floating_toolbar_layout);
                if (floatingToolbarLayout != null) {
                    floatingToolbarLayout.setPadding(0, i13, 0, 0);
                    floatingToolbarLayout.setWindowBottomInset(c7141dMo11294f.f30403d);
                }
                break;
            default:
                C1543n c1543n = (C1543n) obj;
                C3890k1 c3890k1 = c3896m1.f20458a;
                int i14 = c3890k1.mo11294f(2).f30403d;
                if (i14 <= 0) {
                    c1543n.f6285q = -1;
                } else if (Settings.Secure.getInt(v5.getContext().getContentResolver(), "navigation_mode", 0) != 2) {
                    c1543n.f6285q = Resources.getSystem().getDisplayMetrics().heightPixels - i14;
                }
                c1543n.f6286r = c3890k1.mo11294f(1).f30401b;
                c1543n.m3421e();
                c1543n.m3431o(true);
                c1543n.f6261G = c1543n.m3423g();
                c1543n.f6268N.f6239b = c1543n.m3419c();
                c1543n.m3430n(true);
                break;
        }
        return c3896m1;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.ResponseCallback
    public void setResponse(Object obj) {
        ((ResponseCallback) this.f754b).setResponse(new ParameterRepresentation((String) obj, Collections.EMPTY_MAP));
    }
}
