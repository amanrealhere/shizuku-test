package p008a7;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.AbstractC0489r1;
import androidx.fragment.app.C0435e;
import androidx.fragment.app.C0470m2;
import androidx.fragment.app.C0471n;
import androidx.fragment.app.C0507w1;
import androidx.fragment.app.Fragment;
import ca.ExecutorC1614l;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.CustomMaxHeightScrollView;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.GlobalScreenshotFileManager;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.lvmmanager.p065ai.direct.RpcObserverBase;
import com.samsung.android.lvmmanager.p065ai.type.ClientInfo;
import com.samsung.android.sdk.scs.p071ai.extension.lts.LongTextSummarizer;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.GuidingLightEffect;
import com.samsung.android.sesl.visualeffect.surfaceeffects.ripple.MultiRippleController;
import com.samsung.android.sesl.visualeffect.surfaceeffects.ripple.RippleAnimation;
import io.grpc.Metadata;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import mq.C7293b;
import mu.AbstractC7333p;
import p004a3.C0080h;
import p014aj.C0263a;
import p014aj.C0265c;
import p021ay.AbstractC0878d0;
import p021ay.C0873b1;
import p099dq.AbstractC4012c;
import p187h7.C5342k;
import p187h7.C5349r;
import p336o4.C7803j;
import p336o4.C7804k;
import p336o4.C7807n;
import p336o4.C7808o;
import p336o4.InterfaceC7800g;
import p403qr.AbstractC8618d;
import p403qr.C8668t1;
import p403qr.C8676w0;
import p453t3.EnumC9711a;
import p474u9.AbstractC10177l0;
import p495v3.AbstractC10659a;
import p499v8.C10725d;
import p522w9.AbstractC11103i1;
import p545x9.AbstractC11785l;
import p545x9.AbstractC11797m;
import p545x9.AbstractC11807m9;
import p545x9.AbstractC11819n9;
import p545x9.AbstractC11960z6;
import p546xa.C12000s;
import p546xa.C12006v;
import p578y9.AbstractC12383ef;
import p602z2.C12975k;
import p606z6.C13066y;
import p610zc.C13113q;
import q00.C8473c;
import r50.C8872l;
import r50.C8879o0;
import r50.InterfaceC8862g;
import tj.C9797b;

/* JADX INFO: renamed from: a7.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0127e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f340a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f341b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f342c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f343d;

    public /* synthetic */ RunnableC0127e(Object obj, Object obj2, Object obj3, int i11) {
        this.f340a = i11;
        this.f341b = obj;
        this.f342c = obj2;
        this.f343d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object, java.util.List] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Object[] objArr;
        Throwable th2;
        float width;
        Continuation continuation = null;
        boolean zBooleanValue = true;
        char c11 = 1;
        char c12 = 1;
        char c13 = 1;
        boolean z9 = false;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        switch (this.f340a) {
            case 0:
                C0131g c0131g = (C0131g) this.f341b;
                C12975k c12975k = (C12975k) this.f342c;
                C0156s0 c0156s0 = (C0156s0) this.f343d;
                c0131g.getClass();
                try {
                    zBooleanValue = ((Boolean) c12975k.f47979b.get()).booleanValue();
                    break;
                } catch (InterruptedException | ExecutionException unused) {
                }
                synchronized (c0131g.f363k) {
                    try {
                        C5342k c5342kM20407a = AbstractC11103i1.m20407a(c0156s0.f440a);
                        String str = c5342kM20407a.f24739a;
                        if (c0131g.m355c(str) == c0156s0) {
                            c0131g.m354b(str);
                        }
                        C13066y.m22547e().m22549a(C0131g.f352l, C0131g.class.getSimpleName() + " " + str + " executed; reschedule = " + zBooleanValue);
                        Iterator it = c0131g.f362j.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC0121b) it.next()).mo348a(c5342kM20407a, zBooleanValue);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            case 1:
                C0080h c0080h = (C0080h) this.f341b;
                C0143m c0143m = (C0143m) this.f342c;
                C10725d c10725d = (C10725d) this.f343d;
                C0131g c0131g2 = (C0131g) c0080h.f202b;
                c0131g2.getClass();
                C5342k c5342k = c0143m.f401a;
                String str2 = c5342k.f24739a;
                ArrayList arrayList = new ArrayList();
                C5349r c5349r = (C5349r) c0131g2.f357e.runInTransaction(new CallableC0125d((Object) c0131g2, (Serializable) arrayList, str2, (int) (objArr6 == true ? 1 : 0)));
                if (c5349r == null) {
                    C13066y.m22547e().m22554h(C0131g.f352l, "Didn't find WorkSpec for id " + c5342k);
                    ((ExecutorC1614l) c0131g2.f356d.f3522e).execute(new RunnableC0129f(objArr5 == true ? 1 : 0, c0131g2, c5342k));
                    return;
                }
                synchronized (c0131g2.f363k) {
                    try {
                        synchronized (c0131g2.f363k) {
                            objArr = c0131g2.m355c(str2) != null;
                            break;
                        }
                        if (objArr == true) {
                            Set set = (Set) c0131g2.f360h.get(str2);
                            if (((C0143m) set.iterator().next()).f401a.f24740b == c5342k.f24740b) {
                                set.add(c0143m);
                                C13066y.m22547e().m22549a(C0131g.f352l, "Work " + c5342k + " is already enqueued for processing");
                            } else {
                                ((ExecutorC1614l) c0131g2.f356d.f3522e).execute(new RunnableC0129f(objArr4 == true ? 1 : 0, c0131g2, c5342k));
                            }
                            return;
                        }
                        if (c5349r.f24789t != c5342k.f24740b) {
                            ((ExecutorC1614l) c0131g2.f356d.f3522e).execute(new RunnableC0129f(objArr3 == true ? 1 : 0, c0131g2, c5342k));
                            return;
                        }
                        C0138j0 c0138j0 = new C0138j0(c0131g2.f354b, c0131g2.f355c, c0131g2.f356d, c0131g2, c0131g2.f357e, c5349r, arrayList);
                        if (c10725d != null) {
                            c0138j0.f392i = c10725d;
                        }
                        C0156s0 c0156s1 = new C0156s0(c0138j0);
                        AbstractC6422a abstractC6422a = (AbstractC6422a) c0156s1.f444e.f3520c;
                        C0873b1 c0873b1M2362d = AbstractC0878d0.m2362d();
                        abstractC6422a.getClass();
                        C12975k c12975kM21906b = AbstractC12383ef.m21906b(AbstractC11960z6.m21366c(c0873b1M2362d, abstractC6422a), new C0150p0(c0156s1, continuation, c11 == true ? 1 : 0));
                        c12975kM21906b.f47979b.addListener(new RunnableC0127e(c0131g2, c12975kM21906b, c0156s1, objArr2 == true ? 1 : 0), (ExecutorC1614l) c0131g2.f356d.f3522e);
                        c0131g2.f359g.put(str2, c0156s1);
                        HashSet hashSet = new HashSet();
                        hashSet.add(c0143m);
                        c0131g2.f360h.put(str2, hashSet);
                        C13066y.m22547e().m22549a(C0131g.f352l, C0131g.class.getSimpleName() + ": processing " + c5342k);
                        return;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 2:
                ViewGroup viewGroup = (ViewGroup) this.f341b;
                View view = (View) this.f342c;
                C0435e c0435e = (C0435e) this.f343d;
                viewGroup.endViewTransition(view);
                c0435e.f1846c.f1916a.m1381c(c0435e);
                return;
            case 3:
                C0470m2 c0470m2 = (C0470m2) this.f341b;
                C0470m2 c0470m3 = (C0470m2) this.f342c;
                C0471n c0471n = (C0471n) this.f343d;
                Fragment inFragment = c0470m2.f1987c;
                Fragment outFragment = c0470m3.f1987c;
                boolean z11 = c0471n.f2009o;
                C0507w1 c0507w1 = AbstractC0489r1.f2061a;
                AbstractC6405j.m14278f(inFragment, "inFragment");
                AbstractC6405j.m14278f(outFragment, "outFragment");
                if (z11) {
                    outFragment.getEnterTransitionCallback();
                    return;
                } else {
                    inFragment.getEnterTransitionCallback();
                    return;
                }
            case 4:
                CustomMaxHeightScrollView customMaxHeightScrollView = (CustomMaxHeightScrollView) this.f341b;
                MoreMenuDrawHelper moreMenuDrawHelper = (MoreMenuDrawHelper) this.f342c;
                int[] iArr = (int[]) this.f343d;
                int i11 = MoreMenuDrawHelper.f11037m;
                customMaxHeightScrollView.invalidate();
                int measuredHeight = customMaxHeightScrollView.getMeasuredHeight();
                float dimension = moreMenuDrawHelper.m5762b().getResources().getDimension(R.dimen.ai_select_menu_popup_border);
                float measuredWidth = customMaxHeightScrollView.getMeasuredWidth();
                ScreenBoundaryInfo screenBoundaryInfoM5981a = ScreenBoundaryInfo.Companion.m5981a(ScreenBoundaryInfo.f11993o, moreMenuDrawHelper.m5762b());
                Point pointM5977g = screenBoundaryInfoM5981a.m5977g();
                if (screenBoundaryInfoM5981a.m5974d() == 0) {
                    moreMenuDrawHelper.f11049l = moreMenuDrawHelper.m5762b().getResources().getDimensionPixelSize(R.dimen.ai_select_toolbar_capsule_start_end_margin);
                    float f11 = iArr[0];
                    View view2 = moreMenuDrawHelper.f11047j;
                    if (view2 == null) {
                        AbstractC6405j.m14283k("parentViewLayout");
                        throw null;
                    }
                    width = (f11 + view2.getWidth()) - measuredWidth;
                    float f12 = moreMenuDrawHelper.f11049l;
                    if (width < f12) {
                        width = f12;
                    }
                    float f13 = width + measuredWidth + f12;
                    th2 = null;
                    float f14 = pointM5977g.x;
                    if (f13 >= f14) {
                        width = (f14 - measuredWidth) - f12;
                    }
                } else {
                    th2 = null;
                    int dimensionPixelSize = moreMenuDrawHelper.m5762b().getResources().getDimensionPixelSize(R.dimen.ai_select_toolbar_capsule_start_end_margin);
                    width = iArr[0];
                    float f15 = dimensionPixelSize;
                    float f16 = width + measuredWidth + f15;
                    float f17 = pointM5977g.x;
                    if (f16 >= f17) {
                        width = (f17 - measuredWidth) - f15;
                    } else if (width < f15) {
                        width = f15;
                    }
                }
                float f18 = measuredHeight;
                float height = (iArr[1] - f18) - dimension;
                if (height <= StatusBarUtils.m6748a(moreMenuDrawHelper.m5762b())) {
                    float f19 = iArr[1] + dimension;
                    View view3 = moreMenuDrawHelper.f11047j;
                    if (view3 == null) {
                        AbstractC6405j.m14283k("parentViewLayout");
                        throw th2;
                    }
                    height = f19 + view3.getHeight();
                } else {
                    z9 = true;
                }
                float dimension2 = moreMenuDrawHelper.m5762b().getResources().getDimension(R.dimen.ai_select_more_button_layout_bottom_margin);
                float f21 = f18 + height + dimension2;
                int i12 = pointM5977g.y;
                if (f21 >= i12) {
                    moreMenuDrawHelper.f11046i = true;
                    height = (i12 - measuredHeight) - dimension2;
                    z9 = true;
                }
                moreMenuDrawHelper.f11048k = z9;
                if (moreMenuDrawHelper.f11046i) {
                    float dimension3 = moreMenuDrawHelper.m5762b().getResources().getDimension(R.dimen.ai_select_more_button_layout_offsetX);
                    width = screenBoundaryInfoM5981a.m5974d() == 1 ? width + dimension3 : width - dimension3;
                }
                ViewGroup.LayoutParams layoutParams = customMaxHeightScrollView.getLayoutParams();
                AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                int i13 = (int) width;
                int i14 = moreMenuDrawHelper.f11049l;
                if (i13 < i14) {
                    i13 = i14;
                }
                layoutParams2.leftMargin = i13;
                int i15 = (int) ((screenBoundaryInfoM5981a.m5977g().x - width) - measuredWidth);
                int i16 = moreMenuDrawHelper.f11049l;
                if (i15 < i16) {
                    i15 = i16;
                }
                layoutParams2.rightMargin = i15;
                layoutParams2.topMargin = (int) height;
                customMaxHeightScrollView.setLayoutParams(layoutParams2);
                customMaxHeightScrollView.post(new RunnableC0129f(6, customMaxHeightScrollView, moreMenuDrawHelper));
                moreMenuDrawHelper.m5764d().setTooltipText("");
                moreMenuDrawHelper.m5764d().setContentDescription("");
                return;
            case 5:
                ((RpcObserverBase) this.f341b).lambda$resetAndRefreshEndpoint$0((Context) this.f342c, (ClientInfo) this.f343d);
                return;
            case 6:
                ((LongTextSummarizer) this.f341b).lambda$process$2((String) this.f342c, (AtomicReference) this.f343d);
                return;
            case 7:
                GuidingLightEffect.show$lambda$2((GuidingLightEffect.ShowAnimationType) this.f341b, (GuidingLightEffect) this.f342c, (Long) this.f343d);
                return;
            case 8:
                MultiRippleController.play$lambda$2((MultiRippleController) this.f341b, (RippleAnimation) this.f342c, (Runnable) this.f343d);
                return;
            case 9:
                com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.MultiRippleController.play$lambda$2((com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.MultiRippleController) this.f341b, (com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.RippleAnimation) this.f342c, (Runnable) this.f343d);
                return;
            case 10:
                AbstractC8618d abstractC8618d = (AbstractC8618d) this.f341b;
                C8668t1 c8668t1 = (C8668t1) this.f342c;
                C7293b c7293b = (C7293b) this.f343d;
                try {
                    abstractC8618d.mo12320y(c8668t1, new Metadata());
                    return;
                } finally {
                    c7293b.m15615O();
                }
            case 11:
                Metadata metadata = (Metadata) this.f341b;
                AbstractC8618d abstractC8618d2 = (AbstractC8618d) this.f342c;
                C7293b c7293b2 = (C7293b) this.f343d;
                try {
                    String str3 = (String) metadata.m13226c(C7293b.f30836w);
                    String str4 = (String) metadata.m13226c(C7293b.f30837x);
                    AbstractC4012c.m11453e("OhttpClientCall", "grpcStatusCode: " + str3 + " grpcMessage: " + str4);
                    C8668t1 c8668t1M17835d = str3 != null ? C8668t1.m17835d(Integer.parseInt(str3)) : C8668t1.f36451g.m17841h("Invalid gRPC status received");
                    if (str4 != null) {
                        c8668t1M17835d = c8668t1M17835d.m17841h(str4);
                    }
                    abstractC8618d2.mo12320y(c8668t1M17835d, metadata);
                    return;
                } finally {
                    C8676w0 c8676w0 = C7293b.f30836w;
                    c7293b2.m15615O();
                }
            case 12:
                C7804k c7804k = (C7804k) this.f341b;
                AbstractC11797m abstractC11797m = (AbstractC11797m) this.f342c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f343d;
                try {
                    C7808o c7808oM21097a = AbstractC11785l.m21097a(c7804k.f32606a);
                    if (c7808oM21097a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C7807n c7807n = (C7807n) ((InterfaceC7800g) c7808oM21097a.f24413b);
                    synchronized (c7807n.f32610d) {
                        c7807n.f32612f = threadPoolExecutor;
                        break;
                    }
                    ((InterfaceC7800g) c7808oM21097a.f24413b).mo16532a(new C7803j(abstractC11797m, threadPoolExecutor));
                    return;
                } catch (Throwable th5) {
                    abstractC11797m.mo16528a(th5);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 13:
                C8473c c8473c = (C8473c) this.f341b;
                InterfaceC8862g interfaceC8862g = (InterfaceC8862g) this.f342c;
                C8879o0 c8879o0 = (C8879o0) this.f343d;
                C8872l c8872l = (C8872l) c8473c.f35951b;
                if (c8872l.f36966b.isCanceled()) {
                    interfaceC8862g.mo11602H(c8872l, new IOException("Canceled"));
                    return;
                } else {
                    interfaceC8862g.mo11603I(c8872l, c8879o0);
                    return;
                }
            case 14:
                ((InterfaceC8862g) this.f342c).mo11602H((C8872l) ((C8473c) this.f341b).f35951b, (Throwable) this.f343d);
                return;
            case 15:
                ((BitmapEncoder.Listener) this.f341b).mo6443a((BitmapEncoder.Transaction) this.f342c, (BitmapEncoder.Result) this.f343d);
                return;
            case 16:
                MainUiViewForStandAlone mainUiViewForStandAlone = (MainUiViewForStandAlone) this.f341b;
                List list = (List) this.f342c;
                GlobalScreenshotFileManager.ScreenshotFileState screenshotFileState = (GlobalScreenshotFileManager.ScreenshotFileState) this.f343d;
                int i17 = MainUiViewForStandAlone.f14724b3;
                Log.m6504d("MainUiViewForStandAlone", "TextExtraction icon clicked after text extraction is completed.");
                Log.m6504d("MainUiViewForStandAlone", "cancelUiAutoCloseTimer");
                mainUiViewForStandAlone.f14790d.removeCallbacks(mainUiViewForStandAlone.f14741X2);
                mainUiViewForStandAlone.mo7287d();
                mainUiViewForStandAlone.setProgressVisibilityForTextExtraction(true);
                HashMap map = SamsungAnalyticsUtils.f13370a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("340", "3410");
                mainUiViewForStandAlone.f14734Q2.m7439b(((TextEntity) list.get(0)).f16755b, new C0263a(mainUiViewForStandAlone, list, screenshotFileState, c12 == true ? 1 : 0));
                return;
            case 17:
                MainUiViewForStandAlone mainUiViewForStandAlone2 = (MainUiViewForStandAlone) this.f341b;
                List list2 = (List) this.f342c;
                Uri uri = (Uri) this.f343d;
                int i18 = MainUiViewForStandAlone.f14724b3;
                Log.m6501a("MainUiViewForStandAlone", "operateOnDeviceSolution Start");
                if (uri == null) {
                    Log.m6502b("MainUiViewForStandAlone", "operateOnDeviceSolution : Uri is null, ignore onDevice operation");
                    return;
                }
                List list3 = Classification.m7871a().stream().filter(new C0265c(9)).toList();
                Classification classification = (Classification) list2.stream().filter(new C9797b(2, list3)).findFirst().map(new C2824b(27)).orElse(null);
                C13113q c13113q = (C13113q) list2.stream().filter(new C9797b(c13 == true ? 1 : 0, list3)).findFirst().map(new C2824b(26)).orElse(null);
                if (classification == null || c13113q == null) {
                    return;
                }
                new Handler(Looper.getMainLooper()).post(new RunnableC0139k(mainUiViewForStandAlone2, uri, c13113q, classification, 8));
                return;
            default:
                C12006v c12006v = (C12006v) this.f341b;
                String str5 = (String) this.f342c;
                List list4 = (List) this.f343d;
                EnumC9711a enumC9711a = EnumC9711a.FLOATING_SLOT;
                if (AbstractC11807m9.m21113a(enumC9711a)) {
                    StringBuilder sb2 = new StringBuilder("[");
                    StringBuilder sbM19447m = AbstractC10177l0.m19447m(enumC9711a, sb2, "] ", "finishRemoval+500ms id=", str5);
                    sbM19447m.append(" referenceViews=");
                    ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(list4, 10));
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(C12006v.m21432t((View) it2.next()));
                    }
                    sbM19447m.append(arrayList2);
                    sbM19447m.append(" inUseByLiveSlot=");
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : list4) {
                        View view4 = (View) obj;
                        Collection collectionValues = c12006v.f45752o2.values();
                        AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
                        Collection collection = collectionValues;
                        if (!(collection instanceof Collection) || !collection.isEmpty()) {
                            Iterator it3 = collection.iterator();
                            while (it3.hasNext()) {
                                if (((C12000s) it3.next()).f45673g.contains(view4)) {
                                    arrayList3.add(obj);
                                }
                                break;
                            }
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList3, 10));
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(AbstractC11819n9.m21124a((View) it4.next()));
                    }
                    sbM19447m.append(arrayList4);
                    sb2.append(sbM19447m.toString());
                    AbstractC10659a.m20000a(c12006v, sb2.toString());
                    return;
                }
                return;
        }
    }
}
