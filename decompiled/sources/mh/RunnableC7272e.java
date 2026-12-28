package mh;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Property;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.recyclerview.widget.RecyclerView;
import aq.C0726b0;
import com.google.protobuf.C1832g6;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.settings.SettingsFragment;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualActionController;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewController;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialResizableCropView;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.StorageChecker;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.core.BaseAudioRecorder;
import com.samsung.android.app.smartcapture.screenshot.DragCancelForMainUiService;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureUiAnimation;
import com.samsung.android.app.smartcapture.screenshot.ServiceFragmentForScreenWrite;
import com.samsung.android.app.smartcapture.screenshot.ServiceFragmentForStandAlone;
import com.samsung.android.app.smartcapture.screenshot.SplitAnimationLayout;
import com.samsung.android.app.smartcapture.screenshot.core.ScreenshotRemoteService;
import com.samsung.android.app.smartcapture.smartselect.view.LassoSelectableCropView;
import com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView;
import com.samsung.android.app.smartcapture.smartselect.view.aspectratio.SelectableAspectRatioTextController;
import com.samsung.android.app.smartcapture.solution.util.BitmapUtil;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler;
import com.samsung.android.app.smartcapture.toolbar.view.textextraction.FloatingWindowTextExtractionCustomView;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.ChoreographerFrameCallbackC3094b;
import io.grpc.Metadata;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p005a4.C0100l;
import p083d4.C3899n1;
import p271kx.C6455o;
import p301m3.AbstractC7144g;
import p315n4.C7471b;
import p315n4.C7472c;
import p315n4.InterfaceC7470a;
import p336o4.C7807n;
import p363p0.C8088n;
import p403qr.AbstractC8618d;
import p403qr.C8668t1;
import p403qr.RunnableC8683y1;
import p430rr.C9028i;
import p430rr.C9123v3;
import p430rr.C9147z3;
import p457t9.C9781v;
import p522w9.AbstractC11060ff;
import p545x9.AbstractC11797m;
import p545x9.AbstractC11809n;
import p600z.C12938f0;
import q00.C8473c;
import sj.RunnableC9456c;
import ua.C10331c;

/* JADX INFO: renamed from: mh.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7272e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30769a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f30770b;

    public /* synthetic */ RunnableC7272e(int i11, Object obj) {
        this.f30769a = i11;
        this.f30770b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x032f  */
    /* JADX WARN: Code duplicated, block: B:160:0x0337  */
    /* JADX WARN: Code duplicated, block: B:162:0x0347  */
    /* JADX WARN: Code duplicated, block: B:163:0x034b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0369  */
    /* JADX WARN: Code duplicated, block: B:210:0x036c A[SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        DynamicAnimation dynamicAnimation;
        long j11;
        long j12;
        float f11;
        long j13;
        boolean zMo1241i;
        int i11 = this.f30769a;
        int i12 = 1;
        int i13 = 2;
        int i14 = 0;
        Object obj = this.f30770b;
        switch (i11) {
            case 0:
                int i15 = LiveScrollWindow.f11408V;
                ((C7271d) obj).invoke();
                return;
            case 1:
                ((AbstractC8618d) obj).mo12320y(C8668t1.f36457m.m17841h("Channel is shutdown"), new Metadata());
                return;
            case 2:
                ((C1832g6) obj).m4045a();
                return;
            case 3:
                C7472c c7472c = (C7472c) ((C7472c) obj).f31272c.f33b;
                long jUptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = c7472c.f31271b;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                for (int i16 = 0; i16 < arrayList.size(); i16++) {
                    InterfaceC7470a interfaceC7470a = (InterfaceC7470a) arrayList.get(i16);
                    if (interfaceC7470a != null) {
                        C12938f0 c12938f0 = c7472c.f31270a;
                        Long l11 = (Long) c12938f0.get(interfaceC7470a);
                        if (l11 == null) {
                            dynamicAnimation = (DynamicAnimation) interfaceC7470a;
                            j11 = dynamicAnimation.f1770i;
                            if (j11 == 0) {
                                dynamicAnimation.f1770i = jUptimeMillis;
                                dynamicAnimation.m1239g(dynamicAnimation.f1763b);
                            } else {
                                j12 = jUptimeMillis - j11;
                                dynamicAnimation.f1770i = jUptimeMillis;
                                f11 = DynamicAnimation.m1233e().f31276g;
                                if (f11 == 0.0f) {
                                    j13 = 2147483647L;
                                } else {
                                    j13 = (long) (j12 / f11);
                                }
                                zMo1241i = dynamicAnimation.mo1241i(j13);
                                float fMin = Math.min(dynamicAnimation.f1763b, dynamicAnimation.f1768g);
                                dynamicAnimation.f1763b = fMin;
                                float fMax = Math.max(fMin, dynamicAnimation.f1769h);
                                dynamicAnimation.f1763b = fMax;
                                dynamicAnimation.m1239g(fMax);
                                if (zMo1241i) {
                                    dynamicAnimation.m1237d(false);
                                }
                            }
                        } else if (l11.longValue() < jUptimeMillis2) {
                            c12938f0.remove(interfaceC7470a);
                            dynamicAnimation = (DynamicAnimation) interfaceC7470a;
                            j11 = dynamicAnimation.f1770i;
                            if (j11 == 0) {
                                dynamicAnimation.f1770i = jUptimeMillis;
                                dynamicAnimation.m1239g(dynamicAnimation.f1763b);
                            } else {
                                j12 = jUptimeMillis - j11;
                                dynamicAnimation.f1770i = jUptimeMillis;
                                f11 = DynamicAnimation.m1233e().f31276g;
                                if (f11 == 0.0f) {
                                    j13 = 2147483647L;
                                } else {
                                    j13 = (long) (j12 / f11);
                                }
                                zMo1241i = dynamicAnimation.mo1241i(j13);
                                float fMin2 = Math.min(dynamicAnimation.f1763b, dynamicAnimation.f1768g);
                                dynamicAnimation.f1763b = fMin2;
                                float fMax2 = Math.max(fMin2, dynamicAnimation.f1769h);
                                dynamicAnimation.f1763b = fMax2;
                                dynamicAnimation.m1239g(fMax2);
                                if (zMo1241i) {
                                    dynamicAnimation.m1237d(false);
                                }
                            }
                        }
                    }
                }
                if (c7472c.f31275f) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    if (arrayList.size() == 0) {
                        C6455o c6455o = c7472c.f31277h;
                        ValueAnimator.unregisterDurationScaleChangeListener((C7471b) c6455o.f28242b);
                        c6455o.f28242b = null;
                    }
                    c7472c.f31275f = false;
                }
                if (arrayList.size() > 0) {
                    ((Choreographer) c7472c.f31274e.f28242b).postFrameCallback(new ChoreographerFrameCallbackC3094b(i12, c7472c.f31273d));
                    return;
                }
                return;
            case 4:
                int i17 = PartialResizableCropView.f14028L2;
                ((PartialResizableCropView) obj).invalidate();
                return;
            case 5:
                LassoSelectableCropView lassoSelectableCropView = (LassoSelectableCropView) obj;
                int i18 = LassoSelectableCropView.f16203v3;
                lassoSelectableCropView.f16298d.mo7636a(lassoSelectableCropView.f16299e, lassoSelectableCropView.f16249t3, lassoSelectableCropView.getResources().getInteger(R.integer.gif_down_scale_high_rate));
                return;
            case 6:
                int i19 = ResizableCropView.f16256F2;
                ((ResizableCropView) obj).invalidate();
                return;
            case 7:
                C7807n c7807n = (C7807n) obj;
                synchronized (c7807n.f32610d) {
                    try {
                        if (c7807n.f32614h == null) {
                            return;
                        }
                        try {
                            C0100l c0100lM16542c = c7807n.m16542c();
                            int i21 = c0100lM16542c.f274f;
                            if (i21 == 2) {
                                synchronized (c7807n.f32610d) {
                                }
                            }
                            if (i21 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i21 + ")");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                C9781v c9781v = c7807n.f32609c;
                                Context context = c7807n.f32607a;
                                c9781v.getClass();
                                Typeface typefaceM15482a = AbstractC7144g.m15482a(context, new C0100l[]{c0100lM16542c}, 0);
                                MappedByteBuffer mappedByteBufferM20384a = AbstractC11060ff.m20384a(c7807n.f32607a, c0100lM16542c.f269a);
                                if (mappedByteBufferM20384a == null || typefaceM15482a == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                    C0726b0 c0726b0 = new C0726b0(typefaceM15482a, AbstractC11809n.m21116a(mappedByteBufferM20384a));
                                    Trace.endSection();
                                    Trace.endSection();
                                    synchronized (c7807n.f32610d) {
                                        try {
                                            AbstractC11797m abstractC11797m = c7807n.f32614h;
                                            if (abstractC11797m != null) {
                                                abstractC11797m.mo16529b(c0726b0);
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                        break;
                                    }
                                    c7807n.m16541b();
                                    return;
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            } catch (Throwable th4) {
                                Trace.endSection();
                                throw th4;
                            }
                            break;
                        } catch (Throwable th5) {
                            synchronized (c7807n.f32610d) {
                                try {
                                    AbstractC11797m abstractC11797m2 = c7807n.f32614h;
                                    if (abstractC11797m2 != null) {
                                        abstractC11797m2.mo16528a(th5);
                                    }
                                    c7807n.m16541b();
                                    return;
                                } catch (Throwable th6) {
                                    throw th6;
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 8:
                ((SelectableAspectRatioTextController) obj).f16353k = 2;
                return;
            case 9:
                C8088n.setRippleState$lambda$2((C8088n) obj);
                return;
            case 10:
                ((RecyclerView) obj).invalidate();
                return;
            case 11:
                ((SettingsFragment) obj).f10021N2 = 0;
                return;
            case 12:
                ((StorageChecker) obj).f14265b.m7117h(-60000);
                return;
            case 13:
                ((ObjectCaptureHandler) obj).m8332j(Boolean.TRUE);
                return;
            case 14:
                ((C3899n1) ((CropHandlerViewController) obj).f11694s.f40245b).f20465a.show(1);
                return;
            case 15:
                ((BaseAudioRecorder) obj).f14285b.m7151p(1101);
                return;
            case 16:
                FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView = (FloatingWindowTextExtractionCustomView) obj;
                floatingWindowTextExtractionCustomView.f17789b.updateTextSelection(floatingWindowTextExtractionCustomView.f17791d);
                return;
            case 17:
                C9028i c9028i = (C9028i) obj;
                C8473c c8473c = c9028i.f37471d;
                if (c8473c != null) {
                    RunnableC8683y1 runnableC8683y1 = (RunnableC8683y1) c8473c.f35952c;
                    if (!runnableC8683y1.f36490c && !runnableC8683y1.f36489b) {
                        c8473c.m17574i();
                    }
                }
                c9028i.f37470c = null;
                return;
            case 18:
                ((C9123v3) obj).mo17701G();
                return;
            case 19:
                ((C9147z3) obj).mo17701G();
                return;
            case 20:
                DragCancelForMainUiService.m7276a((DragCancelForMainUiService) obj);
                return;
            case 21:
                MainUiViewForScreenWrite mainUiViewForScreenWrite = (MainUiViewForScreenWrite) obj;
                int i22 = MainUiViewForScreenWrite.f14706P2;
                mainUiViewForScreenWrite.getClass();
                Log.m6504d("MainUiViewForScreenWrite", "showUi");
                mainUiViewForScreenWrite.f14708I2.setVisibility(0);
                Resources resources = mainUiViewForScreenWrite.getContext().getResources();
                ViewHelper.m6760g(mainUiViewForScreenWrite.f14708I2, resources.getDimensionPixelSize(R.dimen.screen_write_scroll_capture_radius), resources.getColor(R.color.flashannotate_toolbar_scroll_bg_color));
                return;
            case 22:
                ((ScrollCaptureUiAnimation.AnimationHandler) obj).onAnimationEnd();
                return;
            case 23:
                SplitAnimationLayout splitAnimationLayout = (SplitAnimationLayout) obj;
                PathInterpolator imageInterpolator = ScrollCaptureUiAnimation.f14824b;
                PathInterpolator borderInterpolator = ScrollCaptureUiAnimation.f14825c;
                splitAnimationLayout.getClass();
                Property property = ViewGroup.SCALE_Y;
                Property property2 = ViewGroup.SCALE_X;
                AbstractC6405j.m14278f(imageInterpolator, "imageInterpolator");
                AbstractC6405j.m14278f(borderInterpolator, "borderInterpolator");
                while (i14 < splitAnimationLayout.getChildCount()) {
                    int i23 = i14 + 1;
                    final View childAt = splitAnimationLayout.getChildAt(i14);
                    if (childAt == null) {
                        throw new IndexOutOfBoundsException();
                    }
                    Object tag = childAt.getTag();
                    AbstractC6405j.m14276d(tag, "null cannot be cast to non-null type kotlin.Pair<*, *>");
                    if (AbstractC6405j.m14274b(((Pair) tag).f28132b, "Image")) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property2, 0.0f, 1.0f), ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property, 0.0f, 1.0f));
                        animatorSet.setInterpolator(imageInterpolator);
                        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.screenshot.SplitAnimationLayout$getScaleAnimation$1$1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                AbstractC6405j.m14278f(animation, "animation");
                                childAt.setVisibility(0);
                            }
                        });
                        animatorSet.setDuration(350L);
                        splitAnimationLayout.postDelayed(new RunnableC9456c(animatorSet, i12), 0L);
                    } else {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property2, 1.15f, 1.0f), ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property, 1.15f, 1.0f));
                        animatorSet2.setInterpolator(borderInterpolator);
                        animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.screenshot.SplitAnimationLayout$getZoomAnimation$1$1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                AbstractC6405j.m14278f(animation, "animation");
                                childAt.setVisibility(0);
                            }
                        });
                        animatorSet2.setDuration(50L);
                        splitAnimationLayout.postDelayed(new RunnableC9456c(animatorSet2, i13), 300L);
                    }
                    i14 = i23;
                }
                return;
            case 24:
                ServiceFragmentForScreenWrite serviceFragmentForScreenWrite = (ServiceFragmentForScreenWrite) obj;
                serviceFragmentForScreenWrite.m7367e(serviceFragmentForScreenWrite.f14829j, "ScrollCapture");
                return;
            case 25:
                ServiceFragmentForStandAlone serviceFragmentForStandAlone = (ServiceFragmentForStandAlone) obj;
                if (serviceFragmentForStandAlone.f14831k.f13393g != null) {
                    new File(serviceFragmentForStandAlone.f14831k.f13393g).delete();
                    return;
                }
                return;
            case 26:
                C10331c c10331c = (C10331c) obj;
                Iterator it = c10331c.f41446h.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(c10331c.f41440b);
                }
                c10331c.f41448j = false;
                return;
            case 27:
                ContextualActionController contextualActionController = (ContextualActionController) obj;
                Bitmap bitmap = contextualActionController.f10229g;
                Context context2 = contextualActionController.f10223a;
                if (bitmap != null) {
                    BitmapUtil.f17630a.getClass();
                    Uri uriM8293d = BitmapUtil.m8293d(context2, bitmap);
                    Intent intent = new Intent(context2, (Class<?>) ContextualTranslationActivity.class);
                    intent.putExtra("image_uri", uriM8293d);
                    TextData textData = contextualActionController.f10230h;
                    intent.putExtra("ocr_result", textData != null ? textData.toOcrResult() : null);
                    intent.addFlags(268435456);
                    contextualActionController.f10226d.mo6511c("request nudge translation - starting ContextualTranslationActivity", new Object[0]);
                    context2.startActivity(intent);
                    contextualActionController.f10225c.invoke(Boolean.TRUE);
                    return;
                }
                return;
            case 28:
                int i24 = ContextualCapsuleAdaptor.f10240o;
                ((ContextualCapsuleAdaptor) obj).mo5718u();
                return;
            default:
                int i25 = ScreenshotRemoteService.f14858f;
                Log.m6504d("ScreenshotRemoteService", "delete thumbnail image file : " + new File(((GlobalScreenshotParams) obj).f13393g).delete());
                return;
        }
    }
}
