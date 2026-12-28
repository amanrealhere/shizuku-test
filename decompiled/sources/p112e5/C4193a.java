package p112e5;

import android.os.Looper;
import android.view.View;
import androidx.core.util.Supplier;
import androidx.work.multiprocess.RemoteListenableWorker;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import com.google.common.util.concurrent.C1744s;
import com.google.common.util.concurrent.InterfaceExecutorServiceC1743r;
import com.google.common.util.concurrent.ScheduledExecutorServiceC1747v;
import com.samsung.android.aidrawing.view.body.BodyLayout;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.BarcodeDialogListener;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.MoreButtonLayout;
import com.samsung.android.app.smartcapture.setupwizardpermission.SetupWizardPermissionActivity;
import com.samsung.android.vexfwk.sdk.bokeheffect.VexFwkPortraitBokehEffect;
import com.samsung.android.vexfwk.sdk.depthmap.VexFwkDepthMapProcessor;
import com.samsung.android.vexfwk.sdk.focallength.VexFwkFocalLengthProcessor;
import com.samsung.android.vexfwk.sdk.frcrunner.VexFwkFrcRunner;
import com.samsung.android.vexfwk.sdk.imageeffect.VexFwkImageEffectProcessor;
import com.samsung.android.vexfwk.sdk.imageenhancer.VexFwkImageEnhancer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.AbstractC6405j;
import lb.InterfaceC6691x;
import mu.AbstractC7333p;
import mu.C7339v;
import p015ak.RunnableC0272g;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p084d5.AbstractC3927a;
import p084d5.C3929c;
import p139f5.C4604s;
import p139f5.C4610v;
import p139f5.InterfaceC4589k0;
import p187h7.C5348q;
import p187h7.C5349r;
import p279l6.AbstractC6651u;
import p279l6.InterfaceC6649s;
import p279l6.InterfaceC6650t;
import p301m3.C7141d;
import p416r6.InterfaceC8909o;
import p522w9.AbstractC11084h1;
import p569y.InterfaceC12187a;
import p602z2.C12972h;
import p602z2.InterfaceC12973i;
import p606z6.C13032e;
import p606z6.C13038h;
import p606z6.C13045k0;
import p606z6.C13049m0;
import p606z6.C13066y;
import p606z6.EnumC13047l0;
import p609zb.InterfaceC13084k;

/* JADX INFO: renamed from: e5.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4193a implements InterfaceC13084k, InterfaceC3894m, InterfaceC4589k0, InterfaceC8909o, InterfaceC12187a, Supplier, BarcodeDialogListener, InterfaceC6650t, InterfaceC6691x, InterfaceC12973i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21303a;

    public /* synthetic */ C4193a(int i11) {
        this.f21303a = i11;
    }

    @Override // p416r6.InterfaceC8909o
    /* JADX INFO: renamed from: a */
    public void mo5071a(View view, float f11) {
        int i11 = BodyLayout.f9660y2;
        view.setTranslationX(0.0f);
    }

    @Override // p569y.InterfaceC12187a
    public Object apply(Object obj) {
        long j11;
        long jM20395a;
        switch (this.f21303a) {
            case 10:
                List list = (List) obj;
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
                for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                    C5348q c5348q = (C5348q) it.next();
                    List list2 = c5348q.f24767q;
                    C13038h c13038h = !list2.isEmpty() ? (C13038h) list2.get(0) : C13038h.f48185b;
                    UUID uuidFromString = UUID.fromString(c5348q.f24751a);
                    AbstractC6405j.m14277e(uuidFromString, "fromString(...)");
                    EnumC13047l0 enumC13047l0 = c5348q.f24752b;
                    HashSet hashSet = new HashSet(c5348q.f24766p);
                    C13038h c13038h2 = c5348q.f24753c;
                    int i11 = c5348q.f24758h;
                    int i12 = c5348q.f24763m;
                    C13032e c13032e = c5348q.f24757g;
                    long j12 = c5348q.f24754d;
                    ArrayList arrayList2 = arrayList;
                    long j13 = c5348q.f24755e;
                    C13045k0 c13045k0 = j13 != 0 ? new C13045k0(j13, c5348q.f24756f) : null;
                    EnumC13047l0 enumC13047l1 = c5348q.f24752b;
                    EnumC13047l0 enumC13047l2 = EnumC13047l0.ENQUEUED;
                    if (enumC13047l1 == enumC13047l2) {
                        String str = C5349r.f24769z;
                        jM20395a = AbstractC11084h1.m20395a(enumC13047l1 == enumC13047l2 && i11 > 0, i11, c5348q.f24759i, c5348q.f24760j, c5348q.f24761k, c5348q.f24762l, j13 != 0, j12, c5348q.f24756f, j13, c5348q.f24764n);
                        j11 = j12;
                    } else {
                        j11 = j12;
                        jM20395a = Long.MAX_VALUE;
                    }
                    arrayList2.add(new C13049m0(uuidFromString, enumC13047l0, hashSet, c13038h2, c13038h, i11, i12, c13032e, j11, c13045k0, jM20395a, c5348q.f24765o));
                    arrayList = arrayList2;
                }
                return arrayList;
            default:
                String str2 = RemoteWorkManagerClient.f3477j;
                return null;
        }
    }

    @Override // p279l6.InterfaceC6650t
    /* JADX INFO: renamed from: b */
    public void mo11588b(InterfaceC6649s interfaceC6649s, AbstractC6651u abstractC6651u, boolean z9) {
        switch (this.f21303a) {
            case 20:
                interfaceC6649s.mo14713d(abstractC6651u);
                break;
            case 21:
                interfaceC6649s.mo5667b(abstractC6651u);
                break;
            case 22:
                interfaceC6649s.mo5670g(abstractC6651u);
                break;
            case 23:
                interfaceC6649s.mo5669f(abstractC6651u);
                break;
            default:
                interfaceC6649s.mo5668c(abstractC6651u);
                break;
        }
    }

    @Override // p602z2.InterfaceC12973i
    /* JADX INFO: renamed from: c */
    public Object mo2799c(C12972h c12972h) {
        String str = RemoteListenableWorker.f3476e;
        C13066y.m22547e().m22551c(RemoteListenableWorker.f3476e, "startWork() shouldn't never be called on RemoteListenableWorker");
        c12972h.m22515b(new IllegalArgumentException("startWork() shouldn't never be called on RemoteListenableWorker"));
        return "RemoteListenableWorker Failed Future";
    }

    @Override // p139f5.InterfaceC4589k0
    /* JADX INFO: renamed from: d */
    public void mo573d(C4610v c4610v) {
        switch (this.f21303a) {
            case 4:
                if (c4610v.mo12064a()) {
                    C4604s c4604s = c4610v.f22718y;
                    c4604s.getClass();
                    AbstractC3927a.m11354e(Looper.myLooper() == c4604s.f22676d.getLooper());
                    c4604s.f22675c.getClass();
                    break;
                }
                break;
            case 5:
                C3929c c3929c = c4610v.f22701h;
                c3929c.m11362d(26, new C4193a(3));
                c3929c.m11361c();
                break;
            case 6:
                C4604s c4604s2 = c4610v.f22718y;
                Objects.requireNonNull(c4604s2);
                c4604s2.m12057c(new RunnableC0272g(25, c4604s2));
                break;
            case 7:
                if (c4610v.mo12064a()) {
                    C4604s c4604s3 = c4610v.f22718y;
                    c4604s3.getClass();
                    AbstractC3927a.m11354e(Looper.myLooper() == c4604s3.f22676d.getLooper());
                    c4604s3.f22675c.getClass();
                    break;
                }
                break;
            default:
                if (c4610v.mo12064a()) {
                    C4604s c4604s4 = c4610v.f22718y;
                    c4604s4.getClass();
                    AbstractC3927a.m11354e(Looper.myLooper() == c4604s4.f22676d.getLooper());
                    c4604s4.f22675c.getClass();
                    break;
                }
                break;
        }
    }

    @Override // p609zb.InterfaceC13084k, androidx.core.util.Supplier
    public Object get() {
        switch (this.f21303a) {
            case 0:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (executorServiceNewSingleThreadExecutor instanceof InterfaceExecutorServiceC1743r) {
                    return (InterfaceExecutorServiceC1743r) executorServiceNewSingleThreadExecutor;
                }
                return executorServiceNewSingleThreadExecutor instanceof ScheduledExecutorService ? new ScheduledExecutorServiceC1747v((ScheduledExecutorService) executorServiceNewSingleThreadExecutor) : new C1744s(executorServiceNewSingleThreadExecutor);
            case 12:
                return C7339v.f30921a;
            case 13:
                return VexFwkPortraitBokehEffect.bokehEffectVersion_delegate$lambda$18$lambda$17();
            case 15:
                return VexFwkDepthMapProcessor.Companion.getSupportedFeatures$lambda$1$lambda$0();
            case 16:
                int i11 = MoreButtonLayout.f12811s;
                return new ArrayList();
            case 17:
                return VexFwkFocalLengthProcessor.Companion.getSupportedFeatures$lambda$1$lambda$0();
            case 18:
                return VexFwkFrcRunner.availableUpsampleFactors_delegate$lambda$10$lambda$9();
            case 26:
                return VexFwkImageEffectProcessor.Companion.getSupportedFilters$lambda$1$lambda$0();
            default:
                return VexFwkImageEnhancer.Companion.capabilities$lambda$1$lambda$0();
        }
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.BarcodeDialogListener
    public void onDismiss() {
        int i11 = PreInteractionView.f12752v2;
    }

    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View v5, C3896m1 c3896m1) {
        switch (this.f21303a) {
            case 1:
                ContextualTranslationActivity.Companion companion = ContextualTranslationActivity.f12351W2;
                AbstractC6405j.m14278f(v5, "<unused var>");
                return C3896m1.f20457b;
            default:
                int i11 = SetupWizardPermissionActivity.f15699t2;
                AbstractC6405j.m14278f(v5, "v");
                C7141d c7141dMo11294f = c3896m1.f20458a.mo11294f(647);
                AbstractC6405j.m14277e(c7141dMo11294f, "getInsets(...)");
                v5.setPadding(c7141dMo11294f.f30400a, c7141dMo11294f.f30401b, c7141dMo11294f.f30402c, c7141dMo11294f.f30403d);
                return c3896m1;
        }
    }
}
