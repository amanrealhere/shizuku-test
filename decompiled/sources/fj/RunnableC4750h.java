package fj;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.picker.eyeDropper.SeslEyeDropperActivity;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import cm.C1707a;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.HandleWindowHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.event.DeferredActionDownHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.LongPressGestureHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.CircleRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.shader.CircleShader;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.aiassist.view.TranslateOutlineView;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ContextualIAManager;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.IntelligentAnalyticsHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ScreenAiEngineIAManager;
import com.samsung.android.app.smartcapture.baseutil.aspectratio.AspectRatioTextController;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinHoverController;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinScreenController;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinScreenController$handlePinRequest$onUiActionListener$1;
import com.samsung.android.app.smartcapture.pinscreen.controller.TrashBoxHelper;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;
import com.samsung.android.app.smartcapture.pinscreen.view.TrashBoxLayout;
import com.samsung.android.app.smartcapture.smartselect.collector.GifClipDataCollector;
import com.samsung.android.app.smartcapture.smartselect.preview.PreviewToolbarController;
import com.samsung.android.lvmmanager.utils.logger.C2829a;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.p064ia.support.IaLog;
import fk.RunnableC4753b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import ki.C6362a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import la.C6666d;
import lb.C6671d;
import lb.C6676i;
import mu.AbstractC7332o;
import p004a3.C0080h;
import p008a7.C0153r;
import p008a7.RunnableC0129f;
import p012ab.C0204p;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p081d2.C3790r;
import p081d2.C3800t1;
import p081d2.C3804u1;
import p083d4.C3912u;
import p083d4.C3914v;
import p083d4.C3918x;
import p083d4.C3922z;
import p136f2.AbstractC4526a;
import p136f2.AbstractC4528c;
import p143f9.C4678k;
import p144fa.C4700g;
import p181h1.ViewOnAttachStateChangeListenerC5271d;
import p184h4.C5313e;
import p195hi.C5421a;
import p208i2.C5612i;
import p208i2.C5616m;
import p208i2.C5619p;
import p208i2.C5622s;
import p256k2.C6285c;
import p278l5.C6595i0;
import p287lh.C6739a;
import p578y9.AbstractC12687ve;
import p600z.C12949p;

/* JADX INFO: renamed from: fj.h */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4750h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23118a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23119b;

    public /* synthetic */ RunnableC4750h(int i11, Object obj) {
        this.f23118a = i11;
        this.f23119b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C3790r c3790r;
        char c11;
        long j11;
        long j12;
        C12949p c12949p;
        Throwable th2;
        int[] iArr;
        C12949p c12949p2;
        C3790r c3790r2;
        int i11;
        Throwable th3;
        long j13;
        char c12;
        C3918x c3918xM11347a;
        int i12 = this.f23118a;
        int i13 = 8;
        Throwable th4 = null;
        C0080h c0080h = null;
        final int i14 = 0;
        int i15 = 2;
        final int i16 = 1;
        Object obj = this.f23119b;
        switch (i12) {
            case 0:
                PinHoverController pinHoverController = (PinHoverController) obj;
                pinHoverController.f13573b.removeView(pinHoverController.f13578g);
                ViewGroup viewGroup = pinHoverController.f13578g;
                if (viewGroup != null) {
                    viewGroup.setOnHoverListener(null);
                    return;
                }
                return;
            case 1:
                PinScreenController pinScreenController = (PinScreenController) obj;
                if (PinScreenController.f13591i2) {
                    return;
                }
                pinScreenController.m6965e();
                return;
            case 2:
                TrashBoxHelper trashBoxHelper = (TrashBoxHelper) obj;
                Window window = trashBoxHelper.f13661b;
                TrashBoxLayout trashBoxLayout = trashBoxHelper.f13664e;
                if (trashBoxLayout != null) {
                    window.addContentView(trashBoxLayout, new ViewGroup.LayoutParams(-1, -1));
                    return;
                } else {
                    AbstractC6405j.m14283k("trashBoxLayout");
                    throw null;
                }
            case 3:
                ViewOnAttachStateChangeListenerC5271d viewOnAttachStateChangeListenerC5271d = (ViewOnAttachStateChangeListenerC5271d) obj;
                boolean zM12739c = viewOnAttachStateChangeListenerC5271d.m12739c();
                C12949p c12949p3 = viewOnAttachStateChangeListenerC5271d.f24457Z;
                C3790r c3790r3 = viewOnAttachStateChangeListenerC5271d.f24458a;
                if (zM12739c) {
                    c3790r3.m11136n(true);
                    viewOnAttachStateChangeListenerC5271d.m12742g(c3790r3.getSemanticsOwner().m13139a(), viewOnAttachStateChangeListenerC5271d.f24454V1);
                    viewOnAttachStateChangeListenerC5271d.m12741f(c3790r3.getSemanticsOwner().m13139a(), viewOnAttachStateChangeListenerC5271d.f24454V1);
                    C12949p c12949pM12738b = viewOnAttachStateChangeListenerC5271d.m12738b();
                    int[] iArr2 = c12949pM12738b.f47880b;
                    long[] jArr = c12949pM12738b.f47879a;
                    int length = jArr.length - 2;
                    char c13 = 7;
                    if (length >= 0) {
                        j11 = 128;
                        int i17 = 0;
                        while (true) {
                            long j14 = jArr[i17];
                            j12 = 255;
                            if ((((~j14) << c13) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i18 = 8 - ((~(i17 - length)) >>> 31);
                                int i19 = i14;
                                while (i19 < i18) {
                                    if ((j14 & 255) < 128) {
                                        c12 = c13;
                                        int i21 = iArr2[(i17 << 3) + i19];
                                        th3 = th4;
                                        C3800t1 c3800t1 = (C3800t1) c12949p3.m22453d(i21);
                                        C3804u1 c3804u1 = (C3804u1) c12949pM12738b.m22453d(i21);
                                        C5616m c5616m = c3804u1 != null ? c3804u1.f20287a : th3;
                                        if (c5616m == 0) {
                                            AbstractC12687ve.m22204c("no value for specified key");
                                            throw th3;
                                        }
                                        int i22 = c5616m.f25628g;
                                        C5612i c5612i = c5616m.f25625d;
                                        i11 = i13;
                                        LinkedHashMap linkedHashMap = c5612i.f25615a;
                                        if (c3800t1 == null) {
                                            Iterator it = c5612i.iterator();
                                            while (it.hasNext()) {
                                                Object key = ((Map.Entry) it.next()).getKey();
                                                c12949pM12738b = c12949pM12738b;
                                                C5622s c5622s = C5619p.f25667t;
                                                if (AbstractC6405j.m14274b(key, c5622s)) {
                                                    Object obj2 = linkedHashMap.get(c5622s);
                                                    if (obj2 == null) {
                                                        obj2 = th3;
                                                    }
                                                    List list = (List) obj2;
                                                    String strValueOf = String.valueOf(list != null ? (C6285c) AbstractC7332o.m15722J(list) : th3);
                                                    C0080h c0080h2 = viewOnAttachStateChangeListenerC5271d.f24460c;
                                                    C3790r c3790r4 = c3790r3;
                                                    if (c0080h2 != null) {
                                                        ContentCaptureSession contentCaptureSession = (ContentCaptureSession) c0080h2.f202b;
                                                        AutofillId autofillIdM11947a = AbstractC4526a.m11947a(contentCaptureSession, AbstractC4528c.m11954a((View) c0080h2.f203c), i22);
                                                        if (autofillIdM11947a == null) {
                                                            AbstractC12687ve.m22204c("Invalid content capture ID");
                                                            throw th3;
                                                        }
                                                        AbstractC4526a.m11951e(contentCaptureSession, autofillIdM11947a, strValueOf);
                                                    }
                                                    c3790r3 = c3790r4;
                                                    j14 = j14;
                                                }
                                            }
                                            c12949p2 = c12949pM12738b;
                                            c3790r2 = c3790r3;
                                            j13 = j14;
                                        } else {
                                            c12949p2 = c12949pM12738b;
                                            c3790r2 = c3790r3;
                                            j13 = j14;
                                            Iterator it2 = c5612i.iterator();
                                            while (it2.hasNext()) {
                                                C5622s c5622s2 = (C5622s) ((Map.Entry) it2.next()).getKey();
                                                C5622s c5622s3 = C5619p.f25667t;
                                                if (AbstractC6405j.m14274b(c5622s2, c5622s3)) {
                                                    Object obj3 = c3800t1.f20279a.f25615a.get(c5622s3);
                                                    if (obj3 == null) {
                                                        obj3 = th3;
                                                    }
                                                    List list2 = (List) obj3;
                                                    Object obj4 = list2 != null ? (C6285c) AbstractC7332o.m15722J(list2) : th3;
                                                    Object obj5 = linkedHashMap.get(c5622s3);
                                                    if (obj5 == null) {
                                                        obj5 = th3;
                                                    }
                                                    List list3 = (List) obj5;
                                                    Object obj6 = list3 != null ? (C6285c) AbstractC7332o.m15722J(list3) : th3;
                                                    if (AbstractC6405j.m14274b(obj4, obj6)) {
                                                        continue;
                                                    } else {
                                                        String strValueOf2 = String.valueOf(obj6);
                                                        C0080h c0080h3 = viewOnAttachStateChangeListenerC5271d.f24460c;
                                                        if (c0080h3 != null) {
                                                            ContentCaptureSession contentCaptureSession2 = (ContentCaptureSession) c0080h3.f202b;
                                                            AutofillId autofillIdM11947a2 = AbstractC4526a.m11947a(contentCaptureSession2, AbstractC4528c.m11954a((View) c0080h3.f203c), i22);
                                                            if (autofillIdM11947a2 == null) {
                                                                AbstractC12687ve.m22204c("Invalid content capture ID");
                                                                throw th3;
                                                            }
                                                            AbstractC4526a.m11951e(contentCaptureSession2, autofillIdM11947a2, strValueOf2);
                                                        }
                                                        iArr2 = iArr2;
                                                        linkedHashMap = linkedHashMap;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        c12949p2 = c12949pM12738b;
                                        c3790r2 = c3790r3;
                                        i11 = i13;
                                        th3 = th4;
                                        j13 = j14;
                                        c12 = c13;
                                    }
                                    j14 = j13 >> i11;
                                    i19++;
                                    iArr2 = iArr2;
                                    th4 = th3;
                                    i13 = i11;
                                    c12949pM12738b = c12949p2;
                                    c3790r3 = c3790r2;
                                    c13 = c12;
                                }
                                c12949p = c12949pM12738b;
                                c3790r = c3790r3;
                                th2 = th4;
                                c11 = c13;
                                iArr = iArr2;
                                if (i18 == i13) {
                                }
                            } else {
                                c12949p = c12949pM12738b;
                                c3790r = c3790r3;
                                th2 = th4;
                                c11 = c13;
                                iArr = iArr2;
                            }
                            if (i17 != length) {
                                i17++;
                                iArr2 = iArr;
                                th4 = th2;
                                c12949pM12738b = c12949p;
                                c3790r3 = c3790r;
                                i13 = 8;
                                i14 = 0;
                                c13 = c11;
                            }
                        }
                    } else {
                        c3790r = c3790r3;
                        c11 = 7;
                        j11 = 128;
                        j12 = 255;
                    }
                    c12949p3.m22450a();
                    C12949p c12949pM12738b2 = viewOnAttachStateChangeListenerC5271d.m12738b();
                    int[] iArr3 = c12949pM12738b2.f47880b;
                    Object[] objArr = c12949pM12738b2.f47881c;
                    long[] jArr2 = c12949pM12738b2.f47879a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i23 = 0;
                        while (true) {
                            long j15 = jArr2[i23];
                            if ((((~j15) << c11) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i24 = 8 - ((~(i23 - length2)) >>> 31);
                                for (int i25 = 0; i25 < i24; i25++) {
                                    if ((j15 & j12) < j11) {
                                        int i26 = (i23 << 3) + i25;
                                        c12949p3.m22456g(iArr3[i26], new C3800t1(((C3804u1) objArr[i26]).f20287a, viewOnAttachStateChangeListenerC5271d.m12738b()));
                                    }
                                    j15 >>= 8;
                                }
                                if (i24 == 8) {
                                }
                            }
                            if (i23 != length2) {
                                i23++;
                            }
                        }
                    }
                    viewOnAttachStateChangeListenerC5271d.f24454V1 = new C3800t1(c3790r.getSemanticsOwner().m13139a(), viewOnAttachStateChangeListenerC5271d.m12738b());
                    viewOnAttachStateChangeListenerC5271d.f24464h2 = false;
                    return;
                }
                return;
            case 4:
                ((HandleWindowHelper) obj).refreshPosition();
                return;
            case 5:
                C4678k c4678k = (C4678k) obj;
                c4678k.f22893c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) c4678k.f22892b;
                C5313e c5313e = sideSheetBehavior.f7146L;
                if (c5313e != null && c5313e.m12777f()) {
                    c4678k.m12127b(c4678k.f22894d);
                    return;
                } else {
                    if (sideSheetBehavior.f7145H == 2) {
                        sideSheetBehavior.m3724t(c4678k.f22894d);
                        return;
                    }
                    return;
                }
            case 6:
                final OverlayViewController overlayViewController = (OverlayViewController) obj;
                Point point = overlayViewController.f12740f;
                OverlayView overlayView = overlayViewController.f12735a;
                if (point.x == -1 || point.y == -1) {
                    Point point2 = new Point(overlayView.getWidth() / 2, overlayView.getHeight() / 2);
                    Function0 function0 = new Function0() { // from class: com.samsung.android.app.smartcapture.aiassist.view.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i27 = i16;
                            Unit unit = Unit.f28134a;
                            OverlayViewController overlayViewController2 = overlayViewController;
                            switch (i27) {
                                case 0:
                                    int i28 = OverlayViewController.f12734l;
                                    AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new OverlayViewController$startBackgroundAnimation$1$1$1(overlayViewController2, null), 3);
                                    break;
                                default:
                                    int i29 = OverlayViewController.f12734l;
                                    AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new OverlayViewController$startBackgroundAnimation$1$2$1(overlayViewController2, null), 3);
                                    break;
                            }
                            return unit;
                        }
                    };
                    CircleRenderer circleRenderer = overlayView.f12712b;
                    circleRenderer.f12560k = true;
                    circleRenderer.m6122c(point2, overlayView.f12713c, function0);
                    overlayView.f12715e.m6131g();
                    return;
                }
                Function0 function1 = new Function0() { // from class: com.samsung.android.app.smartcapture.aiassist.view.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i27 = i14;
                        Unit unit = Unit.f28134a;
                        OverlayViewController overlayViewController2 = overlayViewController;
                        switch (i27) {
                            case 0:
                                int i28 = OverlayViewController.f12734l;
                                AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new OverlayViewController$startBackgroundAnimation$1$1$1(overlayViewController2, null), 3);
                                break;
                            default:
                                int i29 = OverlayViewController.f12734l;
                                AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new OverlayViewController$startBackgroundAnimation$1$2$1(overlayViewController2, null), 3);
                                break;
                        }
                        return unit;
                    }
                };
                overlayView.getClass();
                CircleRenderer circleRenderer2 = overlayView.f12712b;
                circleRenderer2.f12560k = true;
                circleRenderer2.m6122c(point, overlayView.f12713c, function1);
                overlayView.f12715e.m6131g();
                return;
            case 7:
                TranslateOutlineView translateOutlineView = (TranslateOutlineView) obj;
                CircleRenderer circleRenderer3 = translateOutlineView.f12801b;
                if (!translateOutlineView.f12802c || translateOutlineView.getWidth() == 0 || translateOutlineView.getHeight() == 0) {
                    return;
                }
                AnimatorSet animatorSet = circleRenderer3.f12555f;
                CircleShader circleShader = circleRenderer3.f12551b;
                animatorSet.cancel();
                circleShader.setFloatUniform("uOpacity", 1.0f);
                circleShader.setFloatUniform("uScale", 0.1f);
                circleRenderer3.f12560k = true;
                Point point3 = new Point(translateOutlineView.getWidth() / 2, -((int) (translateOutlineView.getHeight() * 0.1f)));
                Point point4 = new Point(translateOutlineView.getWidth() / 2, (int) (translateOutlineView.getHeight() * 0.33333334f));
                final C0153r c0153r = new C0153r(29, translateOutlineView);
                circleShader.setFloatUniform("uStartPoint", point3.x, point3.y);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(850L);
                valueAnimatorOfFloat.addUpdateListener(new C5421a(circleRenderer3, i14));
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.1f, 2.0f);
                valueAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.1f, 1.0f));
                valueAnimatorOfFloat2.setDuration(400L);
                valueAnimatorOfFloat2.addUpdateListener(new C5421a(circleRenderer3, i16));
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.1f, 1.0f));
                valueAnimatorOfFloat3.setDuration(400L);
                valueAnimatorOfFloat3.addUpdateListener(new C1707a(circleRenderer3, point3, point4, i16));
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat4.setStartDelay(150L);
                valueAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat4.setDuration(700L);
                valueAnimatorOfFloat4.addUpdateListener(new C5421a(circleRenderer3, i15));
                valueAnimatorOfFloat4.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.renderer.CircleRenderer$startTravellingAnimation$lambda$3$$inlined$doOnEnd$1
                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        c0153r.invoke();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }
                });
                AnimatorSet animatorSet2 = circleRenderer3.f12555f;
                animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                animatorSet2.start();
                translateOutlineView.invalidate();
                translateOutlineView.postDelayed(translateOutlineView.f12803d, 1500L);
                return;
            case 8:
                LinearLayout linearLayout = (LinearLayout) obj;
                ArrayList arrayList = new ArrayList();
                int childCount = linearLayout.getChildCount();
                for (int i27 = 0; i27 < childCount; i27++) {
                    View childAt = linearLayout.getChildAt(i27);
                    if ((childAt instanceof Button) && childAt.getVisibility() != 8) {
                        arrayList.add(childAt);
                    }
                }
                if (linearLayout.getLayoutDirection() == 1 && linearLayout.getOrientation() == 0) {
                    Collections.reverse(arrayList);
                }
                if (arrayList.size() != 0) {
                    int height = linearLayout.getHeight();
                    int width = linearLayout.getWidth();
                    Rect rect = new Rect(0, 0, width, height);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(C3922z.m11348b(linearLayout, (View) it3.next()));
                    }
                    C3912u c3912u = linearLayout.getOrientation() == 0 ? new C3912u(0, rect) : new C3912u(1, rect);
                    Rect rect2 = (Rect) AbstractC2834b.m8491h(1, arrayList2);
                    arrayList2.add(new Rect(Math.max(0, width - rect2.right) + width, Math.max(0, height - rect2.bottom) + height, width, height));
                    Rect rect3 = new Rect(0, 0, 0, 0);
                    C0080h c0080h4 = new C0080h(linearLayout);
                    int i28 = 0;
                    while (i28 < arrayList.size()) {
                        Rect rect4 = (Rect) arrayList2.get(i28);
                        int i29 = i28 + 1;
                        Rect rect5 = (Rect) arrayList2.get(i29);
                        int i31 = c3912u.f20491a;
                        Rect rect6 = c3912u.f20492b;
                        switch (i31) {
                            case 0:
                                c3918xM11347a = C3918x.m11347a(rect4.left - rect3.right, rect4.top - rect6.top, Math.max(0, rect5.left - rect4.right) / 2, rect6.bottom - rect4.bottom);
                                break;
                            default:
                                c3918xM11347a = C3918x.m11347a(rect4.left - rect6.left, rect4.top - rect3.bottom, rect6.right - rect4.right, Math.max(0, rect5.top - rect4.bottom) / 2);
                                break;
                        }
                        ((LinkedList) c0080h4.f203c).add(new C3914v(i14, (View) arrayList.get(i28), c3918xM11347a));
                        rect3 = rect4;
                        i28 = i29;
                    }
                    c0080h = c0080h4;
                }
                if (c0080h != null) {
                    View view = (View) c0080h.f202b;
                    Objects.requireNonNull(view);
                    view.post(new RunnableC0129f(12, c0080h, new C0204p(i16, view)));
                    return;
                }
                return;
            case 9:
                SeslEyeDropperActivity seslEyeDropperActivity = (SeslEyeDropperActivity) obj;
                if (seslEyeDropperActivity.f2292s2 != null || seslEyeDropperActivity.isFinishing() || seslEyeDropperActivity.isDestroyed()) {
                    return;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(seslEyeDropperActivity.f2293t2.getWidth(), seslEyeDropperActivity.f2293t2.getHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(bitmapCreateBitmap).drawColor(-16777216);
                seslEyeDropperActivity.f2292s2 = bitmapCreateBitmap;
                int width2 = bitmapCreateBitmap.getWidth() / 2;
                int height2 = seslEyeDropperActivity.f2292s2.getHeight() / 2;
                seslEyeDropperActivity.f2297x2 = seslEyeDropperActivity.f2292s2.getPixel(width2, height2);
                seslEyeDropperActivity.f2293t2.post(new RunnableC4753b(seslEyeDropperActivity, width2, height2, i16));
                return;
            case 10:
                int i32 = DeferredActionDownHandler.f11309f;
                ((DeferredActionDownHandler) obj).m5818b();
                return;
            case 11:
                ((C4744b) obj).invoke();
                return;
            case 12:
                GifClipDataCollector gifClipDataCollector = (GifClipDataCollector) obj;
                while (!Thread.currentThread().isInterrupted()) {
                    try {
                        Thread.sleep(50L);
                        gifClipDataCollector.f15795g.add(CaptureUtils.m6718c(gifClipDataCollector.f15789a, gifClipDataCollector.f15804p, gifClipDataCollector.f15791c, gifClipDataCollector.f15799k, gifClipDataCollector.f15800l, gifClipDataCollector.f15803o, 2440));
                    } catch (InterruptedException e2) {
                        Log.m6502b("GifClipDataCollector", e2.toString());
                        return;
                    }
                }
                return;
            case 13:
                ContextualIAManager contextualIAManager = (ContextualIAManager) obj;
                if (contextualIAManager.f12847g) {
                    return;
                }
                contextualIAManager.f12847g = true;
                IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a = contextualIAManager.m6206a();
                IaLog.Builder builder = new IaLog.Builder("screen_ai_ui_extract");
                contextualIAManager.f12848h.forEach(new C2829a(5, new C6362a(builder, i14)));
                builder.putLog("hero_rect_operated", String.valueOf(contextualIAManager.f12846f));
                IaLog iaLogBuild = builder.build();
                AbstractC6405j.m14277e(iaLogBuild, "build(...)");
                intelligentAnalyticsHelperWrapperM6206a.mo6205b(iaLogBuild);
                return;
            case 14:
                ScreenAiEngineIAManager screenAiEngineIAManager = (ScreenAiEngineIAManager) obj;
                if (screenAiEngineIAManager.f12862h) {
                    return;
                }
                screenAiEngineIAManager.f12862h = true;
                IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a2 = screenAiEngineIAManager.m6206a();
                IaLog.Builder builder2 = new IaLog.Builder("screen_ai_engine_pipeline_duration");
                screenAiEngineIAManager.f12861g.forEach(new C2829a(6, new C6362a(builder2, i16)));
                IaLog iaLogBuild2 = builder2.build();
                AbstractC6405j.m14277e(iaLogBuild2, "build(...)");
                intelligentAnalyticsHelperWrapperM6206a2.mo6205b(iaLogBuild2);
                return;
            case 15:
                TrashBoxLayout.TrashBoxAnimationListener trashBoxAnimationListener = ((TrashBoxLayout) obj).f13869f;
                if (trashBoxAnimationListener == null) {
                    AbstractC6405j.m14283k("trashBoxAnimationListener");
                    throw null;
                }
                TrashBoxHelper trashBoxHelper2 = (TrashBoxHelper) trashBoxAnimationListener;
                TrashBoxLayout trashBoxLayout2 = trashBoxHelper2.f13664e;
                if (trashBoxLayout2 == null) {
                    AbstractC6405j.m14283k("trashBoxLayout");
                    throw null;
                }
                trashBoxLayout2.setTrashboxVisibility(false);
                PinData pinData = trashBoxHelper2.f13662c;
                PinScreenController$handlePinRequest$onUiActionListener$1 pinScreenController$handlePinRequest$onUiActionListener$1 = pinData.f13779l;
                String uniqueId = pinData.f13777j;
                pinScreenController$handlePinRequest$onUiActionListener$1.getClass();
                AbstractC6405j.m14278f(uniqueId, "uniqueId");
                PinScreenController pinScreenController2 = pinScreenController$handlePinRequest$onUiActionListener$1.f13610a;
                boolean z9 = PinScreenController.f13591i2;
                pinScreenController2.m6964d(uniqueId);
                return;
            case 16:
                ((PreviewToolbarController) obj).f15983b.setVisibility(8);
                return;
            case 17:
                ((C6595i0) obj).requestFocus();
                return;
            case 18:
                C6666d.m14749a((C6666d) obj);
                return;
            case 19:
                ((C6671d) obj).m14773s(true);
                return;
            case 20:
                C6676i c6676i = (C6676i) obj;
                boolean zIsPopupShowing = c6676i.f29134h.isPopupShowing();
                c6676i.m14781s(zIsPopupShowing);
                c6676i.f29139m = zIsPopupShowing;
                return;
            case 21:
                ((TextInputLayout) obj).f7294e.requestLayout();
                return;
            case 22:
                int i33 = LongPressGestureHandler.f11342p;
                ((C6739a) obj).invoke();
                return;
            case 23:
                int i34 = LongPressGestureHandler.f11342p;
                ((C6739a) obj).invoke();
                return;
            case 24:
                int i35 = LongPressGestureHandler.f11342p;
                ((C6739a) obj).invoke();
                return;
            case 25:
                AspectRatioTextController aspectRatioTextController = (AspectRatioTextController) obj;
                aspectRatioTextController.f12873e = true;
                aspectRatioTextController.f12870b.setVisibility(4);
                return;
            case 26:
                RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) obj;
                ((Handler) remoteWorkManagerClient.f3486h.f40245b).postDelayed(remoteWorkManagerClient.f3487i, remoteWorkManagerClient.f3485g);
                return;
            case 27:
                ((CarouselLayoutManager) obj).m1989x0();
                return;
            case 28:
                int i36 = LiveScrollWindow.f11408V;
                ((C4700g) obj).invoke();
                return;
            default:
                int i37 = LiveScrollWindow.f11408V;
                ((LiveScrollWindow) obj).m5849s();
                return;
        }
    }
}
