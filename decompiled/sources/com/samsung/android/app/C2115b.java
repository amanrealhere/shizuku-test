package com.samsung.android.app;

import ac.C0231q;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import bd.C1106b;
import com.google.android.material.appbar.AppBarLayout;
import com.samsung.android.app.routine.CaptureRoutineConditionHandler;
import com.samsung.android.app.settings.PreferenceSettingsActivity;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.capture.ScreenshotCaptureEventNotifier;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder;
import com.samsung.android.app.smartcapture.baseutil.image.FileSaveTask;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.setting.SettingsLargeScreenModeHelper;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenshot.core.ScreenshotRemoteService;
import com.samsung.android.app.smartcapture.screenshot.toolbar.ImagePreparer;
import com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity;
import com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.OnCompleteListener;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.SpacServiceRunnable;
import com.samsung.android.spen.pen.setting.SpenSettingPenLayout;
import com.samsung.android.spen.pen.setting.colorpicker.SpenColorPickerPopup;
import java.io.File;
import java.io.InputStream;
import java.math.BigInteger;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import mn.AbstractC7286a;
import p004a3.AbstractC0073a;
import p028b5.C1010c0;
import p028b5.C1030k0;
import p028b5.C1034m0;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;
import p084d5.C3929c;
import p112e5.C4193a;
import p139f5.C4595n0;
import p139f5.C4599p0;
import p139f5.C4604s;
import p139f5.C4609u0;
import p139f5.C4610v;
import p139f5.InterfaceC4589k0;
import p141f7.AbstractC4628f;
import p162g.C4938a;
import p183h3.C5302f;
import p191hb.C5374f;
import p271kx.C6455o;
import p301m3.C7141d;
import p306m8.C7238b;
import p324nn.InterfaceC7564b;
import p324nn.InterfaceC7565c;
import p348on.C7884b;
import p348on.C7886d;
import p399qn.C8598d;
import p427rn.AbstractC8963f;
import p474u9.AbstractC10174k8;
import p522w9.AbstractC11099hg;
import p556xn.AbstractC12035a;
import p556xn.AbstractC12036b;
import p602z2.C12972h;
import p602z2.C12977m;
import p602z2.InterfaceC12973i;
import p606z6.EnumC13044k;
import p606z6.RunnableC13056q;
import p606z6.RunnableC13058r;
import p610zc.C13113q;
import p621zt.InterfaceC13183a;
import sn.AbstractC9469j;
import sn.C9462c;
import sn.C9463d;
import sn.C9465f;
import sn.C9467h;
import sn.C9470k;
import tn.C9810a;
import tn.C9811b;
import tn.InterfaceC9812c;
import tn.InterfaceC9813d;

/* JADX INFO: renamed from: com.samsung.android.app.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2115b implements OnCompleteListener, InterfaceC4589k0, SpenColorPickerPopup.PickerEyedropperButtonListener, PreviewActivity.PostExecutor, InterfaceC3894m, InterfaceC13183a, InterfaceC7565c, InterfaceC9812c, ImageFileManager.PrepareListener, InterfaceC7564b, InterfaceC12973i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9888a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9889b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9890c;

    public /* synthetic */ C2115b(int i11, Object obj, Object obj2) {
        this.f9888a = i11;
        this.f9889b = obj;
        this.f9890c = obj2;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity.PostExecutor
    /* JADX INFO: renamed from: a */
    public void mo5191a() {
        GifPreviewActivity gifPreviewActivity = (GifPreviewActivity) this.f9889b;
        C2115b c2115b = (C2115b) this.f9890c;
        int i11 = GifPreviewActivity.f15862C3;
        c2115b.m5193e(MediaUtils.m6435e(gifPreviewActivity, new File(gifPreviewActivity.f15952s)));
        gifPreviewActivity.m7699z();
    }

    @Override // tn.InterfaceC9812c
    /* JADX INFO: renamed from: b */
    public void mo5192b(TreeMap treeMap, InputStream inputStream) throws C7886d {
        switch (this.f9888a) {
            case 11:
                AbstractC4628f abstractC4628f = (AbstractC4628f) this.f9889b;
                C4938a c4938a = (C4938a) this.f9890c;
                abstractC4628f.getClass();
                C13113q c13113q = (C13113q) new C6455o(inputStream).m14355l(C13113q.class);
                ((C1106b) abstractC4628f.f22784b).m2768c(new C8598d(c13113q, 2));
                String strMo3828t = c13113q.m22587A("accessToken").mo3828t();
                if (AbstractC12036b.m21477d(strMo3828t)) {
                    throw new C7886d(60000000, "token is null or empty.");
                }
                c4938a.f23426a = AbstractC2834b.m8492i("Bearer ", strMo3828t);
                abstractC4628f.mo12088g((c13113q.m22587A("expiresIn").mo3827s() * 1000) + System.currentTimeMillis(), (String) c4938a.f23426a);
                return;
            case 12:
            default:
                C9467h c9467h = (C9467h) this.f9889b;
                C9462c c9462c = (C9462c) this.f9890c;
                c9467h.getClass();
                if (Integer.parseInt((String) ((List) treeMap.get("HTTP_STATUS")).get(0)) == 200) {
                    AbstractC4628f.m12084f(c9462c);
                    ((C1106b) c9467h.f22784b).m2770e("Success to update property");
                    return;
                }
                return;
            case 13:
                C9467h c9467h2 = (C9467h) this.f9889b;
                C9462c c9462c2 = (C9462c) this.f9890c;
                if (Integer.parseInt((String) ((List) treeMap.get("HTTP_STATUS")).get(0)) == 200) {
                    AbstractC4628f.m12084f(c9462c2);
                    ((C1106b) c9467h2.f22784b).m2770e("Success to update property");
                    return;
                }
                return;
        }
    }

    @Override // p602z2.InterfaceC12973i
    /* JADX INFO: renamed from: c */
    public Object mo2799c(C12972h c12972h) {
        Executor executor = (Executor) this.f9889b;
        Function0 function0 = (Function0) this.f9890c;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        RunnableC13056q runnableC13056q = new RunnableC13056q(atomicBoolean, 1);
        EnumC13044k enumC13044k = EnumC13044k.INSTANCE;
        C12977m c12977m = c12972h.f47975c;
        if (c12977m != null) {
            c12977m.addListener(runnableC13056q, enumC13044k);
        }
        executor.execute(new RunnableC13058r(atomicBoolean, c12972h, function0, 1));
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c5  */
    @Override // p139f5.InterfaceC4589k0
    /* JADX INFO: renamed from: d */
    public void mo573d(C4610v c4610v) {
        C4595n0 c4595n0;
        boolean z9;
        boolean z11;
        int i11 = this.f9888a;
        Object obj = this.f9890c;
        Object obj2 = this.f9889b;
        int i12 = 3;
        switch (i11) {
            case 2:
                C4599p0 c4599p0 = (C4599p0) obj2;
                C4595n0 c4595n1 = (C4595n0) obj;
                if (c4610v.mo12064a()) {
                    C4599p0 c4599p1 = c4610v.f22716w;
                    if (c4599p1 != null && (c4595n0 = c4610v.f22717x) != null) {
                        Pair pairM19431a = AbstractC10174k8.m19431a(c4599p1, c4595n0, c4599p0, c4595n1, c4610v.f22714u);
                        C4599p0 c4599p2 = (C4599p0) pairM19431a.first;
                        c4595n1 = (C4595n0) pairM19431a.second;
                        c4599p0 = c4599p2;
                    }
                    c4610v.f22716w = null;
                    c4610v.f22717x = null;
                    if (!c4610v.f22703j.isEmpty()) {
                        c4610v.f22716w = c4599p0;
                        c4610v.f22717x = c4595n1;
                    } else {
                        C4599p0 c4599p3 = c4610v.f22707n;
                        C4599p0 c4599p4 = (C4599p0) AbstractC10174k8.m19431a(c4599p3, C4595n0.f22586c, c4599p0, c4595n1, c4610v.f22714u).first;
                        c4610v.f22707n = c4599p4;
                        Integer numValueOf = (c4599p3.f22643d.equals(c4599p0.f22643d) && c4599p3.f22644e.equals(c4599p0.f22644e)) ? null : Integer.valueOf(c4599p4.f22645f);
                        C1010c0 c1010c0M12049c = c4599p3.m12049c();
                        C1010c0 c1010c0M12049c2 = c4599p4.m12049c();
                        int i13 = AbstractC3933g.f20530a;
                        Integer numValueOf2 = !Objects.equals(c1010c0M12049c, c1010c0M12049c2) ? Integer.valueOf(c4599p4.f22641b) : null;
                        Integer numValueOf3 = !c4599p3.f22649j.equals(c4599p4.f22649j) ? Integer.valueOf(c4599p4.f22650k) : null;
                        int i14 = c4599p3.f22660u;
                        int i15 = c4599p4.f22660u;
                        Integer numValueOf4 = (i14 == i15 && c4599p3.f22659t == c4599p4.f22659t) ? null : Integer.valueOf(i15);
                        C3929c c3929c = c4610v.f22701h;
                        if (numValueOf3 != null) {
                            c3929c.m11362d(0, new C4193a(i12));
                        }
                        if (numValueOf != null) {
                            c3929c.m11362d(11, new C4193a(i12));
                        }
                        c4599p4.m12049c();
                        if (numValueOf2 != null) {
                            c3929c.m11362d(1, new C4193a(i12));
                        }
                        C1030k0 c1030k0 = c4599p3.f22640a;
                        C1030k0 c1030k1 = c4599p4.f22640a;
                        if (c1030k0 != c1030k1) {
                            if (c1030k0 == null) {
                                c3929c.m11362d(10, new C4193a(i12));
                                if (c1030k1 != null) {
                                    c3929c.m11362d(10, new C4193a(i12));
                                }
                            } else if (c1030k0 != c1030k1) {
                                if (c1030k1 != null) {
                                    Throwable cause = c1030k0.getCause();
                                    Throwable cause2 = c1030k1.getCause();
                                    if (cause == null || cause2 == null ? !(cause == null && cause2 == null) : !(Objects.equals(cause.getMessage(), cause2.getMessage()) && cause.getClass().equals(cause2.getClass()))) {
                                        c3929c.m11362d(10, new C4193a(i12));
                                        if (c1030k1 != null) {
                                            c3929c.m11362d(10, new C4193a(i12));
                                        }
                                    } else if (c1030k0.f4496a != c1030k1.f4496a || !Objects.equals(c1030k0.getMessage(), c1030k1.getMessage()) || c1030k0.f4497b != c1030k1.f4497b) {
                                        c3929c.m11362d(10, new C4193a(i12));
                                        if (c1030k1 != null) {
                                            c3929c.m11362d(10, new C4193a(i12));
                                        }
                                    }
                                } else {
                                    c3929c.m11362d(10, new C4193a(i12));
                                    if (c1030k1 != null) {
                                        c3929c.m11362d(10, new C4193a(i12));
                                    }
                                }
                            }
                        }
                        if (!c4599p3.f22638D.equals(c4599p4.f22638D)) {
                            c3929c.m11362d(2, new C4193a(i12));
                        }
                        if (!c4599p3.f22665z.equals(c4599p4.f22665z)) {
                            c3929c.m11362d(14, new C4193a(i12));
                        }
                        if (c4599p3.f22662w != c4599p4.f22662w) {
                            c3929c.m11362d(3, new C4193a(i12));
                        }
                        if (c4599p3.f22664y != c4599p4.f22664y) {
                            c3929c.m11362d(4, new C4193a(i12));
                        }
                        if (numValueOf4 != null) {
                            c3929c.m11362d(5, new C4193a(i12));
                        }
                        if (c4599p3.f22663x != c4599p4.f22663x) {
                            c3929c.m11362d(6, new C4193a(i12));
                        }
                        if (c4599p3.f22661v != c4599p4.f22661v) {
                            c3929c.m11362d(7, new C4193a(i12));
                        }
                        if (!c4599p3.f22646g.equals(c4599p4.f22646g)) {
                            c3929c.m11362d(12, new C4193a(i12));
                        }
                        if (c4599p3.f22647h != c4599p4.f22647h) {
                            c3929c.m11362d(8, new C4193a(i12));
                        }
                        if (c4599p3.f22648i != c4599p4.f22648i) {
                            c3929c.m11362d(9, new C4193a(i12));
                        }
                        if (!c4599p3.f22652m.equals(c4599p4.f22652m)) {
                            c3929c.m11362d(15, new C4193a(i12));
                        }
                        if (c4599p3.f22653n != c4599p4.f22653n) {
                            c3929c.m11362d(22, new C4193a(i12));
                        }
                        if (!c4599p3.f22654o.equals(c4599p4.f22654o)) {
                            c3929c.m11362d(20, new C4193a(i12));
                        }
                        if (!c4599p3.f22655p.f6354a.equals(c4599p4.f22655p.f6354a)) {
                            c3929c.m11362d(27, new C4193a(i12));
                            c3929c.m11362d(27, new C4193a(i12));
                        }
                        if (!c4599p3.f22656q.equals(c4599p4.f22656q)) {
                            c3929c.m11362d(29, new C4193a(i12));
                        }
                        if (c4599p3.f22657r != c4599p4.f22657r || c4599p3.f22658s != c4599p4.f22658s) {
                            c3929c.m11362d(30, new C4193a(i12));
                        }
                        if (!c4599p3.f22651l.equals(c4599p4.f22651l)) {
                            c3929c.m11362d(25, new C4193a(i12));
                        }
                        if (c4599p3.f22635A != c4599p4.f22635A) {
                            c3929c.m11362d(16, new C4193a(i12));
                        }
                        if (c4599p3.f22636B != c4599p4.f22636B) {
                            c3929c.m11362d(17, new C4193a(i12));
                        }
                        if (c4599p3.f22637C != c4599p4.f22637C) {
                            c3929c.m11362d(18, new C4193a(i12));
                        }
                        if (!c4599p3.f22639E.equals(c4599p4.f22639E)) {
                            c3929c.m11362d(19, new C4193a(i12));
                        }
                        c3929c.m11361c();
                    }
                    break;
                }
                break;
            default:
                C4609u0 c4609u0 = (C4609u0) obj2;
                C1034m0 c1034m0 = (C1034m0) obj;
                if (c4610v.mo12064a()) {
                    C1034m0 c1034m1 = c4610v.f22712s;
                    int i16 = AbstractC3933g.f20530a;
                    boolean zEquals = Objects.equals(c1034m1, c1034m0);
                    boolean zEquals2 = Objects.equals(c4610v.f22711r, c4609u0);
                    if (!zEquals || !zEquals2) {
                        c4610v.f22711r = c4609u0;
                        if (zEquals) {
                            z9 = false;
                        } else {
                            c4610v.f22712s = c1034m0;
                            C1034m0 c1034m2 = c4610v.f22714u;
                            C1034m0 c1034m0M12062g = C4610v.m12062g(c1034m0, c4610v.f22713t);
                            c4610v.f22714u = c1034m0M12062g;
                            z9 = !c1034m0M12062g.equals(c1034m2);
                        }
                        if (!zEquals2 || z9) {
                            C0231q c0231q = c4610v.f22710q;
                            C0231q c0231qM12063i = C4610v.m12063i(c4610v.f22709p, c4610v.f22708o, c4609u0, c4610v.f22714u);
                            c4610v.f22710q = c0231qM12063i;
                            z11 = !c0231qM12063i.equals(c0231q);
                        } else {
                            z11 = false;
                        }
                        if (z9) {
                            C3929c c3929c2 = c4610v.f22701h;
                            c3929c2.m11362d(13, new C4193a(i12));
                            c3929c2.m11361c();
                        }
                        if (!zEquals2) {
                            C4604s c4604s = c4610v.f22718y;
                            c4604s.getClass();
                            AbstractC3927a.m11354e(Looper.myLooper() == c4604s.f22676d.getLooper());
                            c4604s.f22675c.getClass();
                        }
                        if (z11) {
                            C4604s c4604s2 = c4610v.f22718y;
                            c4604s2.getClass();
                            AbstractC3927a.m11354e(Looper.myLooper() == c4604s2.f22676d.getLooper());
                            c4604s2.f22675c.getClass();
                        }
                    }
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m5193e(Uri uri) {
        PreviewActivity previewActivity = (PreviewActivity) this.f9889b;
        String str = (String) this.f9890c;
        PreviewActivity previewActivity2 = PreviewActivity.f15897b3;
        Log.m6504d("PreviewActivity", "onComplete() uri = " + uri + ", packageName = " + str);
        Uri uri2 = Uri.parse(uri.toString().replace("%20", " "));
        previewActivity.f15934a.grantUriPermission(str, uri2, 1);
        SmartClipMainService smartClipMainService = (SmartClipMainService) PreviewActivity.f15898c3;
        smartClipMainService.getClass();
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = uri2;
        try {
            smartClipMainService.f15721i2.send(messageObtain);
        } catch (RemoteException e2) {
            Log.m6503c("SmartClipMainService", "bixbyResponse RemoteException occurred:", e2);
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager.PrepareListener
    /* JADX INFO: renamed from: g */
    public void mo388g(BitmapEncoder.Result result, String str, Bitmap bitmap) {
        int i11 = this.f9888a;
        Object obj = this.f9890c;
        Object obj2 = this.f9889b;
        switch (i11) {
            case 15:
                MainUiViewForStandAlone mainUiViewForStandAlone = (MainUiViewForStandAlone) obj2;
                Runnable runnable = (Runnable) obj;
                int i12 = MainUiViewForStandAlone.f14724b3;
                mainUiViewForStandAlone.getClass();
                Log.m6504d("MainUiViewForStandAlone", "saveUpdatedImageFile : Saving finished");
                mainUiViewForStandAlone.m7301D(bitmap, str);
                if (runnable != null) {
                    runnable.run();
                }
                break;
            default:
                ImagePreparer imagePreparer = (ImagePreparer) obj2;
                ImageFileManager.PrepareListener prepareListener = (ImageFileManager.PrepareListener) obj;
                AbstractC0073a.m148D("prepareImageFile : Contents ready. ", str, "ImagePreparer");
                ImageFileManager imageFileManager = imagePreparer.f15204a;
                Context context = imagePreparer.f15206c;
                ArrayList arrayList = imageFileManager.f13143a;
                if (arrayList.size() >= 2) {
                    FileSaveTask fileSaveTask = (FileSaveTask) arrayList.get(0);
                    if (fileSaveTask.f13131d != 2) {
                        Log.m6502b("ImageFileManager", "deleteAllImageFileExceptLastSavedFile : Last task is not completed");
                    } else {
                        String strMo6459b = fileSaveTask.getF14700h();
                        for (int size = arrayList.size() - 1; size > 0; size--) {
                            FileSaveTask fileSaveTask2 = (FileSaveTask) arrayList.get(size);
                            if (!strMo6459b.equals(fileSaveTask2.getF14700h())) {
                                fileSaveTask2.mo6458a(context);
                            }
                        }
                    }
                }
                prepareListener.mo388g(result, str, bitmap);
                break;
        }
    }

    @Override // p324nn.InterfaceC7565c
    public Object get() {
        switch (this.f9888a) {
            case 9:
                C9463d c9463d = (C9463d) this.f9889b;
                C7884b c7884b = (C7884b) this.f9890c;
                C5374f c5374f = c9463d.f38898f;
                ((C7238b) c7884b.f32792c).getClass();
                c5374f.getClass();
                C9470k c9470k = AbstractC9469j.f38908a;
                String str = (String) c9470k.f38909H.get();
                if (AbstractC12036b.m21477d(str)) {
                    str = (String) AbstractC11099hg.m20404a(new C2115b(12, c5374f, AbstractC12035a.m21467c(AbstractC7286a.m15613a())), null, false).f31666d;
                    if (!AbstractC12036b.m21477d(str)) {
                        c9470k.f38909H.accept(str);
                    }
                }
                return str;
            case 10:
                C9465f c9465f = (C9465f) this.f9889b;
                String strSubstring = (String) this.f9890c;
                AbstractC4628f abstractC4628f = c9465f.f38903b;
                C7884b c7884b2 = (C7884b) abstractC4628f.f22785c;
                String str2 = AbstractC8963f.m18253a(c7884b2).f37273b + "/identity/v2/" + ((String) abstractC4628f.f22787e) + "/token/renew?deviceCurrentTime=" + System.currentTimeMillis();
                Map mapMo12087d = abstractC4628f.mo12087d(c7884b2);
                C13113q c13113q = new C13113q();
                if (strSubstring.startsWith("Bearer ")) {
                    strSubstring = strSubstring.substring(7);
                }
                c13113q.m22593y("previousToken", strSubstring);
                String string = c13113q.toString();
                C9810a c9810a = new C9810a(mapMo12087d, str2, EternalContract.ONEUI_6_0_0, c7884b2.f32790a);
                c9810a.f40252g = (String) abstractC4628f.f22783a;
                c9810a.m19048a(string);
                C9811b c9811b = new C9811b(c9810a);
                C4938a c4938a = new C4938a();
                ((InterfaceC9813d) c7884b2.f32795f).mo19050g(c9811b, new C2115b(11, abstractC4628f, c4938a));
                return (String) c4938a.f23426a;
            default:
                C5374f c5374f2 = (C5374f) this.f9889b;
                String str3 = (String) this.f9890c;
                c5374f2.getClass();
                byte[] encoded = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(str3.toCharArray(), "LINDOR".getBytes(StandardCharsets.UTF_8), 30, 128)).getEncoded();
                String string2 = new BigInteger(1, encoded).toString(16);
                int length = (encoded.length * 2) - string2.length();
                if (length <= 0) {
                    return string2;
                }
                StringBuilder sb2 = new StringBuilder();
                for (int i11 = 0; i11 < length; i11++) {
                    sb2.append("0");
                }
                return ((Object) sb2) + string2;
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((SpacServiceRunnable) this.f9889b).lambda$new$1((LanguageServiceExecutor) this.f9890c, task);
    }

    @Override // com.samsung.android.spen.pen.setting.colorpicker.SpenColorPickerPopup.PickerEyedropperButtonListener
    public void onEyedropperButtonClicked() {
        ((DrawSettingView) this.f9889b).m7606p((SpenSettingPenLayout) this.f9890c);
    }

    @Override // p621zt.InterfaceC13183a, p324nn.InterfaceC7564b
    public void run() {
        switch (this.f9888a) {
            case 8:
                ScreenRecorderUtils.m7195a((Context) this.f9889b, (ScreenRecorderUtils.SoundType) this.f9890c);
                break;
            case 16:
                C9810a c9810a = (C9810a) this.f9889b;
                if (new URL((String) this.f9890c).getHost().contains("samsungcloud")) {
                    HashMap map = c9810a.f40254i;
                    Context contextM15613a = AbstractC7286a.m15613a();
                    HashMap map2 = new HashMap();
                    StringBuilder sb2 = new StringBuilder();
                    if (AbstractC12036b.m21476c(contextM15613a, 1) || AbstractC12036b.m21476c(contextM15613a, 3)) {
                        sb2.append("wifi");
                    } else if (AbstractC12036b.m21476c(contextM15613a, 0)) {
                        sb2.append("mobile,mcc=");
                        sb2.append(AbstractC12035a.m21470f(contextM15613a));
                        sb2.append(",mnc=");
                        sb2.append(AbstractC12035a.m21471g(contextM15613a));
                    } else {
                        sb2.append(ModelDownloader.MODEL_FEATURE_UNKNOWN);
                    }
                    map2.put("x-sc-network", sb2.toString());
                    map.putAll(map2);
                }
                break;
            default:
                String str = (String) this.f9889b;
                Context context = (Context) this.f9890c;
                int i11 = ScreenshotRemoteService.f14858f;
                File file = new File(str);
                if (file.exists() && file.length() > 0) {
                    C2115b c2115b = ScreenshotCaptureEventNotifier.f12882d;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    boolean z9 = jElapsedRealtime <= ScreenshotCaptureEventNotifier.f12881c;
                    if (z9) {
                        ScreenshotCaptureEventNotifier.f12881c = 0L;
                        if (jElapsedRealtime - ScreenshotCaptureEventNotifier.f12880b <= 10000) {
                            Log.m6504d("ScreenshotCaptureEventNotifier", "dispatchScreenshotCaptured: capture caused by our own event, skipped");
                        }
                    }
                    ScreenshotCaptureEventNotifier.f12879a = jElapsedRealtime;
                    ScreenshotCaptureEventNotifier.f12880b = jElapsedRealtime;
                    Log.m6504d("ScreenshotCaptureEventNotifier", "dispatchScreenshotCaptured: reporting event (routineRequested=" + z9 + ", hasListener=" + (ScreenshotCaptureEventNotifier.f12882d != null) + ")");
                    C2115b c2115b2 = ScreenshotCaptureEventNotifier.f12882d;
                    if (c2115b2 != null) {
                        SmartCaptureApplication.init$lambda$2((CaptureRoutineConditionHandler) c2115b2.f9889b, (SmartCaptureApplication) c2115b2.f9890c, context);
                    }
                } else {
                    Log.m6502b("ScreenshotRemoteService", "onGlobalScreenshotFinished : saved file missing or empty, skipping capture event");
                    ScreenshotCaptureEventNotifier.f12881c = 0L;
                }
                break;
        }
    }

    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View view, C3896m1 c3896m1) {
        PreferenceSettingsActivity preferenceSettingsActivity = (PreferenceSettingsActivity) this.f9889b;
        NestedScrollView nestedScrollView = (NestedScrollView) this.f9890c;
        int i11 = PreferenceSettingsActivity.f9967C2;
        C7141d c7141dMo11294f = c3896m1.f20458a.mo11294f(655);
        int i12 = c7141dMo11294f.f30400a;
        int i13 = c7141dMo11294f.f30402c;
        if (i12 > 0) {
            View view2 = preferenceSettingsActivity.f9972y2;
            view2.setVisibility(0);
            view2.getLayoutParams().width = i12;
            view2.requestLayout();
        }
        if (i13 > 0) {
            View view3 = preferenceSettingsActivity.f9973z2;
            view3.setVisibility(0);
            view3.getLayoutParams().width = i13;
            view3.requestLayout();
        }
        int iM6694a = SettingsLargeScreenModeHelper.m6694a(preferenceSettingsActivity);
        C5302f c5302f = (C5302f) nestedScrollView.getLayoutParams();
        int i14 = i12 + iM6694a;
        ((ViewGroup.MarginLayoutParams) c5302f).leftMargin = i14;
        int i15 = i13 + iM6694a;
        ((ViewGroup.MarginLayoutParams) c5302f).rightMargin = i15;
        ((ViewGroup.MarginLayoutParams) c5302f).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) c5302f).bottomMargin = 0;
        nestedScrollView.setLayoutParams(c5302f);
        AppBarLayout appBarLayout = (AppBarLayout) preferenceSettingsActivity.findViewById(R.id.app_bar);
        C5302f c5302f2 = (C5302f) appBarLayout.getLayoutParams();
        c5302f2.setMargins(i14, 0, i15, 0);
        appBarLayout.setLayoutParams(c5302f2);
        preferenceSettingsActivity.m5471D(appBarLayout, preferenceSettingsActivity.f9968A2, c7141dMo11294f);
        view.invalidate();
        return C3896m1.f20457b;
    }
}
