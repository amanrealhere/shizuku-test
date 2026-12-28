package p491v;

import android.content.Context;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.CellSelectionTouchListener;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.ActionLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.EntityCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarButtonEnum;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarContainer;
import com.samsung.android.app.smartcapture.aiassist.logging.DelayedSALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.IntelligentAnalyticsHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.magnifier.MagnifierViewController;
import com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotViewActivity;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import com.samsung.android.p064ia.support.IaLog;
import com.sec.spac.core.infra.storage.C3409f;
import com.sec.spac.core.infra.storage.C3417n;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p087d8.C3959e;
import p099dq.AbstractC4012c;
import p188h8.AbstractC5364g;
import p233j4.C6054f;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p484uq.C10397c;
import p498v7.C10692c0;
import p498v7.C10718w;
import p522w9.AbstractC11267qe;
import p546xa.C12000s;
import p559xq.C12077q;
import p566xx.AbstractC12165o;
import p593yq.C12831k;
import p593yq.C12832l;
import p602z2.C12975k;
import p606z6.C13033e0;

/* JADX INFO: renamed from: v.f1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC10523f1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42047a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42048b;

    public /* synthetic */ RunnableC10523f1(int i11, Object obj) {
        this.f42047a = i11;
        this.f42048b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Object next;
        String strM5801a;
        Object objM20541a;
        int i11 = this.f42047a;
        int i12 = 0;
        Continuation continuation = null;
        Object obj = this.f42048b;
        switch (i11) {
            case 0:
                ((C10553l1) obj).f42154i2 = false;
                return;
            case 1:
                AbstractC5364g.m12855b((ByteArrayInputStream) obj);
                return;
            case 2:
                C10718w c10718w = (C10718w) obj;
                Semaphore semaphore = c10718w.f42752D2;
                C3959e c3959e = c10718w.f42769h2;
                if (c3959e == null) {
                    return;
                }
                try {
                    semaphore.acquire();
                    c3959e.mo11396r(c10718w.f42764b.m12839a());
                    break;
                } catch (InterruptedException unused) {
                } finally {
                    semaphore.release();
                }
                return;
            case 3:
                ((C10692c0) obj).m20024c();
                return;
            case 4:
                DelayedSALoggingHelper delayedSALoggingHelper = (DelayedSALoggingHelper) obj;
                if (delayedSALoggingHelper.f11972e) {
                    return;
                }
                delayedSALoggingHelper.f11972e = true;
                Context context = delayedSALoggingHelper.f11968a;
                ConcurrentHashMap concurrentHashMap = delayedSALoggingHelper.f11971d;
                String str = (String) concurrentHashMap.get("Combined action");
                if (str != null) {
                    List<String> listM21661P = AbstractC12165o.m21661P(str, new String[]{"¶"}, 6);
                    if (listM21661P.size() >= 2) {
                        HashMap map = SamsungAnalyticsUtils.f12841a;
                        HashMap map2 = new HashMap();
                        map2.put("Combined action", str);
                        SmartCaptureSamsungAnalyticsUtils.m6197c(SamsungAnalyticsUtils.m6194a(context, 901), "9054", map2);
                    }
                    String str2 = (String) concurrentHashMap.get("action name");
                    for (String str3 : listM21661P) {
                        if (AbstractC6405j.m14274b(str3, str2)) {
                            String str4 = ((String) concurrentHashMap.get("type")) + "¶" + ((String) concurrentHashMap.get("language")) + "¶" + ((String) concurrentHashMap.get("solution"));
                            HashMap map3 = SamsungAnalyticsUtils.f12841a;
                            HashMap map4 = new HashMap();
                            map4.put("det", str3);
                            if (str4 != null) {
                                map4.put("Solution", str4);
                            }
                            SmartCaptureSamsungAnalyticsUtils.m6197c(SamsungAnalyticsUtils.m6194a(context, 901), "9045", map4);
                        } else {
                            HashMap map5 = SamsungAnalyticsUtils.f12841a;
                            HashMap map6 = new HashMap();
                            map6.put("det", str3);
                            SmartCaptureSamsungAnalyticsUtils.m6197c(SamsungAnalyticsUtils.m6194a(context, 901), "9045", map6);
                        }
                    }
                    return;
                }
                return;
            case 5:
                MagnifierViewController magnifierViewController = (MagnifierViewController) obj;
                magnifierViewController.f13225j = false;
                magnifierViewController.m6525f();
                return;
            case 6:
                C12000s c12000s = (C12000s) obj;
                c12000s.f45681o = false;
                c12000s.m21415g(true);
                return;
            case 7:
                FloatingToolbarLayout floatingToolbarLayout = (FloatingToolbarLayout) obj;
                int i13 = FloatingToolbarLayout.f7093w3;
                AppBarLayout appBarLayout$material_release = floatingToolbarLayout.getAppBarLayout$material_release();
                if (appBarLayout$material_release != null) {
                    floatingToolbarLayout.m3710C(appBarLayout$material_release, true);
                    return;
                }
                return;
            case 8:
                int i14 = CapsuleController.f10768B;
                ((CapsuleController) obj).m5675e(null);
                return;
            case 9:
                CapsuleUiViewModel capsuleUiViewModel = (CapsuleUiViewModel) obj;
                int i15 = CapsuleUiViewModel.f10813V1;
                WeakReference weakReference = capsuleUiViewModel.f10820Z;
                if (weakReference == null) {
                    AbstractC6405j.m14283k("weakContext");
                    throw null;
                }
                Context context2 = (Context) weakReference.get();
                if (context2 != null) {
                    CapsuleController capsuleController = capsuleUiViewModel.f10823d;
                    if (capsuleController == null) {
                        AbstractC6405j.m14283k("capsuleController");
                        throw null;
                    }
                    ArrayList<Capsule> arrayList = new ArrayList();
                    arrayList.addAll(capsuleController.f10789t);
                    arrayList.addAll(capsuleController.f10784o.f10852c);
                    ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                    for (Capsule capsule : arrayList) {
                        arrayList2.add(capsule.getF12021g().isEmpty() ? "OTHERS" : AbstractC7332o.m15727O(capsule.getF12021g(), ",", null, null, new C10397c(26), 30));
                    }
                    ToolbarContainer toolbarContainer = capsuleUiViewModel.f10826s;
                    if (toolbarContainer == null) {
                        AbstractC6405j.m14283k("toolbarContainer");
                        throw null;
                    }
                    Set setEntrySet = toolbarContainer.f11259d.entrySet();
                    AbstractC6405j.m14277e(setEntrySet, "<get-entries>(...)");
                    ArrayList<Map.Entry> arrayList3 = new ArrayList();
                    for (Object obj2 : setEntrySet) {
                        if (((BasicButton) ((Map.Entry) obj2).getValue()).f11102a) {
                            arrayList3.add(obj2);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList3, 10));
                    for (Map.Entry entry : arrayList3) {
                        Iterator<E> it = ToolbarButtonEnum.m5800b().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                int iM5802c = ((ToolbarButtonEnum) next).getPosition();
                                Integer num = (Integer) entry.getKey();
                                if (num != null && iM5802c == num.intValue()) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        ToolbarButtonEnum toolbarButtonEnum = (ToolbarButtonEnum) next;
                        if (toolbarButtonEnum == null || (strM5801a = toolbarButtonEnum.getButtonName()) == null) {
                            strM5801a = "";
                        }
                        arrayList4.add(strM5801a);
                    }
                    ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(arrayList2, arrayList4);
                    CapsuleController capsuleController2 = capsuleUiViewModel.f10823d;
                    if (capsuleController2 == null) {
                        AbstractC6405j.m14283k("capsuleController");
                        throw null;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    ActionLayoutManager actionLayoutManager = capsuleController2.f10780k;
                    if (actionLayoutManager.f10727m.f11073i.getVisibility() == 0) {
                        arrayList5.add(CapsuleAction.MORE.getLoggingDetail());
                    }
                    if (actionLayoutManager.f10727m.f11075k.getVisibility() == 0) {
                        arrayList5.add(CapsuleAction.EXTERNAL_SEARCH.getLoggingDetail());
                    }
                    ArrayList arrayListM15744f1 = AbstractC7332o.m15744f0(arrayListM15744f0, arrayList5);
                    String capsuleListLog = !arrayListM15744f1.isEmpty() ? AbstractC7332o.m15727O(arrayListM15744f1, ",", null, null, null, 62) : "(EMPTY)";
                    UserInteractionIAManager.f12865g.getClass();
                    UserInteractionIAManager userInteractionIAManagerM6210a = UserInteractionIAManager.Companion.m6210a(context2);
                    AbstractC6405j.m14278f(capsuleListLog, "capsuleListLog");
                    IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a = userInteractionIAManagerM6210a.m6206a();
                    IaLog iaLogBuild = new IaLog.Builder("screen_ai_ui_select_boundary").putLog("capsule_extracted_list", capsuleListLog).build();
                    AbstractC6405j.m14277e(iaLogBuild, "build(...)");
                    intelligentAnalyticsHelperWrapperM6206a.mo6205b(iaLogBuild);
                    return;
                }
                return;
            case 10:
                BasicCapsuleAdaptor basicCapsuleAdaptor = (BasicCapsuleAdaptor) obj;
                int i16 = BasicCapsuleAdaptor.f10871p;
                basicCapsuleAdaptor.f10862c.invoke(basicCapsuleAdaptor.mo5727z());
                basicCapsuleAdaptor.mo5721A().invoke();
                return;
            case 11:
                EntityCapsuleAdaptor entityCapsuleAdaptor = (EntityCapsuleAdaptor) obj;
                int i17 = EntityCapsuleAdaptor.f10879r;
                entityCapsuleAdaptor.m5733z(entityCapsuleAdaptor.getF10880l());
                return;
            case 12:
                int i18 = ScreenshotViewActivity.f13306s;
                ((ScreenshotViewActivity) obj).m6553e();
                return;
            case 13:
                try {
                    objM20541a = (C13033e0) ((C12975k) obj).f47979b.get();
                    break;
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                if (objM20541a instanceof C6864m) {
                    return;
                }
                C12077q c12077q = C12832l.f47468f;
                if (c12077q == null) {
                    AbstractC6405j.m14283k("userManager");
                    throw null;
                }
                C3417n c3417n = c12077q.f45976b;
                c3417n.m10403l();
                C3409f c3409f = new C3409f();
                c3409f.m10391d("tiled_log_consistency_migration_applied", true);
                c3417n.m10397f(c3409f);
                c3417n.m10400i("edit(commit=true)");
                C6237f c6237f = AbstractC0899k0.f3948a;
                AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C0154r0(c3417n, continuation, 5));
                AbstractC4012c.m11453e("SpacRuntime", "TiledLogConsistencyWorker scheduling migration applied successfully");
                return;
            case 14:
                C6237f c6237f2 = AbstractC0899k0.f3948a;
                AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C12831k((C6054f) obj, continuation, i12));
                return;
            case 15:
                Job job = (Job) obj;
                if (job != null) {
                    job.mo2419e(null);
                    return;
                }
                return;
            case 16:
                CellSelectionTouchListener.longPressRunnable$lambda$0((CellSelectionTouchListener) obj);
                return;
            default:
                ((ScreenshotToolbarContainerController) obj).f15254r.animate().alpha(1.0f).setStartDelay(400L).setDuration(200L).start();
                return;
        }
    }
}
