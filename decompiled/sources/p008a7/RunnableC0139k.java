package p008a7;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Insets;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.room.C0633d0;
import androidx.work.Configuration;
import androidx.work.WorkerExceptionInfo;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.samsung.android.app.sdk.deepsky.textextraction.action.ActionManager;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityIconStyle;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScreenStabilizer;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.pinscreen.repository.ImageFileSaveFactory;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenshot.toolbar.ToolbarAnimator;
import com.samsung.android.app.smartcapture.screenshot.toolbar.ToolbarAnimator$showCapsule$1;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.scheduling.OnDemandScreenshotWorker;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import eg.ViewOnClickListenerC4263a;
import io.grpc.Metadata;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6412q;
import mq.C7293b;
import p033bk.RunnableC1137a;
import p044c4.InterfaceC1530a;
import p187h7.C5342k;
import p213i7.AbstractC5653g;
import p271kx.C6455o;
import p305m7.BinderC7221j;
import p324nn.AbstractC7563a;
import p324nn.C7569g;
import p348on.C7884b;
import p403qr.AbstractC8618d;
import p403qr.C8668t1;
import p403qr.C8671u1;
import p403qr.C8676w0;
import p403qr.InterfaceC8620d1;
import p427rn.AbstractC8960c;
import p427rn.C8959b;
import p427rn.C8961d;
import p522w9.AbstractC11267qe;
import p563xu.AbstractC12102j;
import p610zc.C13113q;
import tj.RunnableC9803h;

/* JADX INFO: renamed from: a7.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0139k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f393a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f394b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f395c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f396d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f397e;

    public /* synthetic */ RunnableC0139k(Object obj, Object obj2, Object obj3, Object obj4, int i11) {
        this.f393a = i11;
        this.f394b = obj;
        this.f395c = obj2;
        this.f396d = obj3;
        this.f397e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7569g c7569gM16099a;
        CapsuleActionType capsuleActionType;
        int i11;
        int i12;
        Object objM20541a;
        boolean zM5857a = false;
        switch (this.f393a) {
            case 0:
                List list = (List) this.f394b;
                C5342k c5342k = (C5342k) this.f395c;
                Configuration configuration = (Configuration) this.f396d;
                WorkDatabase workDatabase = (WorkDatabase) this.f397e;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0135i) it.next()).cancel(c5342k.f24739a);
                }
                AbstractC0141l.m372b(configuration, workDatabase, list);
                return;
            case 1:
                ContentValues contentValues = (ContentValues) this.f394b;
                String str = (String) this.f395c;
                Context context = (Context) this.f396d;
                ImageFileSaveFactory imageFileSaveFactory = (ImageFileSaveFactory) this.f397e;
                int i13 = ImageFileSaveFactory.f13812d;
                contentValues.put(IParameterKey.SIZE, Long.valueOf(new File(str).length()));
                MediaSaveUtil.m6425h(context, context.getContentResolver(), contentValues, imageFileSaveFactory.f13814b.f13772e, str);
                OnDemandScreenshotWorker.f16944g.getClass();
                OnDemandScreenshotWorker.Companion.m8033a(context);
                if (str == null) {
                    imageFileSaveFactory.f13815c.mo6511c("addImageToClipboard imageFilePath is null.", new Object[0]);
                    return;
                } else {
                    CaptureUtils.m6722g(imageFileSaveFactory.f13813a, str, true);
                    return;
                }
            case 2:
                InterfaceC1530a interfaceC1530a = (InterfaceC1530a) this.f394b;
                WorkerExceptionInfo workerExceptionInfo = new WorkerExceptionInfo((String) this.f395c, (WorkerParameters) this.f396d, (Throwable) this.f397e);
                String TAG = BinderC7221j.f30646n;
                AbstractC6405j.m14277e(TAG, "TAG");
                AbstractC5653g.m13181e(interfaceC1530a, workerExceptionInfo, TAG);
                return;
            case 3:
                ScreenStabilizer screenStabilizer = (ScreenStabilizer) this.f394b;
                Context context2 = (Context) this.f395c;
                Function0 function0 = (Function0) this.f396d;
                Function0 function1 = (Function0) this.f397e;
                int i14 = ScreenStabilizer.f11465b;
                try {
                    zM5857a = screenStabilizer.m5857a(context2, function0);
                    break;
                } catch (Throwable th2) {
                    screenStabilizer.f11466a.mo6510b(AbstractC2834b.m8492i("waitUntilStable failed: ", th2.getMessage()), new Object[0]);
                }
                if (zM5857a) {
                    return;
                }
                function1.invoke();
                return;
            case 4:
                AbstractC8618d abstractC8618d = (AbstractC8618d) this.f394b;
                String str2 = (String) this.f395c;
                Throwable th3 = (Throwable) this.f396d;
                C7293b c7293b = (C7293b) this.f397e;
                try {
                    abstractC8618d.mo12320y(C8668t1.f36450f.m17841h(str2).m17840g(th3), new Metadata());
                    return;
                } finally {
                    c7293b.m15615O();
                }
            case 5:
                Exception exc = (Exception) this.f394b;
                AbstractC8618d abstractC8618d2 = (AbstractC8618d) this.f395c;
                C8668t1 c8668t1 = (C8668t1) this.f396d;
                C7293b c7293b2 = (C7293b) this.f397e;
                try {
                    if (exc instanceof C8671u1) {
                        abstractC8618d2.mo12320y(c8668t1, ((C8671u1) exc).f36464b);
                    } else {
                        abstractC8618d2.mo12320y(c8668t1, new Metadata());
                    }
                    return;
                } finally {
                    C8676w0 c8676w0 = C7293b.f30836w;
                    c7293b2.m15615O();
                }
            case 6:
                C7293b c7293b3 = (C7293b) this.f394b;
                byte[] bArr = (byte[]) this.f395c;
                AbstractC8618d abstractC8618d3 = (AbstractC8618d) this.f396d;
                C6455o c6455o = (C6455o) this.f397e;
                try {
                    abstractC8618d3.mo12318A(((InterfaceC8620d1) c7293b3.f30838j.f31300g).mo12325a(new ByteArrayInputStream(bArr)));
                    return;
                } catch (Exception e2) {
                    c6455o.m14352g(e2);
                    return;
                }
            case 7:
                C8959b c8959b = (C8959b) this.f394b;
                Context context3 = (Context) this.f395c;
                C7884b c7884b = (C7884b) this.f396d;
                String str3 = (String) this.f397e;
                c8959b.getClass();
                synchronized (C8959b.f37275b) {
                    try {
                        C8961d c8961d = AbstractC8960c.f37277a;
                        if (((Long) c8961d.f37281f.get()).longValue() < System.currentTimeMillis()) {
                            try {
                                c8959b.m18252a(context3, c7884b, str3, "https://ers.samsungcloud.com/ers/v1/endpoints");
                                c7569gM16099a = new C7569g();
                            } catch (Throwable th4) {
                                th4.printStackTrace();
                                c7569gM16099a = AbstractC7563a.m16099a(th4);
                            }
                            if (!c7569gM16099a.f31667a) {
                                Log.e(c8959b.f37276a.f4934b, "Cannot get ers url from server, So use backup server url");
                                try {
                                    c8959b.m18252a(context3, c7884b, str3, "https://ers.samsungcloudplatform.com/ers/v1/endpoints");
                                    c7569gM16099a = new C7569g();
                                } catch (Throwable th5) {
                                    th5.printStackTrace();
                                    c7569gM16099a = AbstractC7563a.m16099a(th5);
                                }
                            }
                            if (!c7569gM16099a.f31667a) {
                                c8961d.f37281f.accept(Long.valueOf(System.currentTimeMillis() + 7200000));
                            }
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                    break;
                }
                return;
            case 8:
                MainUiViewForStandAlone mainUiViewForStandAlone = (MainUiViewForStandAlone) this.f394b;
                Uri uri = (Uri) this.f395c;
                C13113q c13113q = (C13113q) this.f396d;
                Classification classification = (Classification) this.f397e;
                if (mainUiViewForStandAlone.f14734Q2.f15113f) {
                    return;
                }
                ActionManager actionManager = new ActionManager(mainUiViewForStandAlone.f14789c, uri, c13113q);
                if (!actionManager.isSupportAction()) {
                    com.samsung.android.app.smartcapture.baseutil.log.Log.m6504d("MainUiViewForStandAlone", "Skip add ondevice capsule : " + classification.getKey());
                    return;
                }
                String classification2 = actionManager.getClassification();
                classification2.getClass();
                switch (classification2) {
                    case "Membership":
                        capsuleActionType = CapsuleActionType.WALLET_MEMBERSHIP;
                        break;
                    case "Boardingpass":
                        capsuleActionType = CapsuleActionType.WALLET_BOARDING_PASS;
                        break;
                    case "Coupon":
                        capsuleActionType = CapsuleActionType.WALLET_COUPON;
                        break;
                    default:
                        capsuleActionType = null;
                        break;
                }
                if (capsuleActionType != null) {
                    SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3412", (String) SamsungAnalyticsUtils.f13370a.get(capsuleActionType));
                }
                ScreenshotToolbarContainerController screenshotToolbarContainerController = mainUiViewForStandAlone.f14732O2;
                RunnableC1137a runnableC1137a = new RunnableC1137a(mainUiViewForStandAlone, classification2);
                screenshotToolbarContainerController.f15258v.setVisibility(0);
                FrameLayout frameLayout = (FrameLayout) screenshotToolbarContainerController.f15258v.findViewById(R.id.capture_ai_action_button_container);
                View viewFindViewById = screenshotToolbarContainerController.f15258v.findViewById(R.id.capture_ai_action_button);
                viewFindViewById.setVisibility(0);
                TextView textView = (TextView) screenshotToolbarContainerController.f15258v.findViewById(R.id.capture_ai_action_button_title);
                textView.setText(actionManager.getTitle());
                textView.setContentDescription("");
                textView.setTooltipText("");
                Context context4 = screenshotToolbarContainerController.f15237a;
                textView.setTextSize(0, context4.getResources().getDimensionPixelOffset(R.dimen.screenshot_capture_ai_capture_main_content_dialog_tag_font_size) / context4.getResources().getConfiguration().fontScale);
                int dimensionPixelSize = context4.getResources().getDimensionPixelSize(R.dimen.screenshot_vision_text_layout_size);
                int i15 = DeviceUtils.m6332p(context4, null).x;
                int dimensionPixelSize2 = context4.getResources().getDimensionPixelSize(R.dimen.screenshot_vision_text_layout_margin_end);
                if (screenshotToolbarContainerController.f15242f) {
                    i11 = screenshotToolbarContainerController.f15243g;
                    i12 = screenshotToolbarContainerController.f15244h;
                } else {
                    int dimensionPixelSize3 = context4.getResources().getDimensionPixelSize(R.dimen.capture_main_ui_thumbnail_margin_start);
                    int dimensionPixelSize4 = context4.getResources().getDimensionPixelSize(R.dimen.stand_alone_thumbnail_width);
                    Insets insetsM6284I = DeviceUtils.m6284I(context4, WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout(), true);
                    int i16 = dimensionPixelSize4 + dimensionPixelSize3;
                    i11 = (((((i15 - screenshotToolbarContainerController.f15244h) - dimensionPixelSize) - i16) - dimensionPixelSize2) - insetsM6284I.right) - insetsM6284I.left;
                    i12 = i16;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                layoutParams.width = i11;
                layoutParams.setMarginStart(i12);
                frameLayout.setLayoutParams(layoutParams);
                frameLayout.requestLayout();
                viewFindViewById.requestLayout();
                viewFindViewById.setContentDescription(textView.getText());
                AppCompatImageView appCompatImageView = (AppCompatImageView) screenshotToolbarContainerController.f15258v.findViewById(R.id.capture_ai_action_button_icon);
                Rune.f13043a.getClass();
                boolean zM6398q = Rune.m6398q();
                appCompatImageView.setImageURI(actionManager.getIconUri(zM6398q ? EntityIconStyle.APP_ICON : EntityIconStyle.DEFAULT));
                if (zM6398q) {
                    appCompatImageView.setImageTintList(null);
                }
                screenshotToolbarContainerController.f15258v.invalidate();
                View toolbarContainer = screenshotToolbarContainerController.f15253q;
                PathInterpolator pathInterpolator = ToolbarAnimator.f15208a;
                AbstractC6405j.m14278f(toolbarContainer, "toolbarContainer");
                viewFindViewById.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                textView.setWidth((int) textView.getPaint().measureText(textView.getText().toString()));
                ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                if (layoutParams2 != null) {
                    int i17 = layoutParams2.width;
                    int dimensionPixelSize5 = context4.getResources().getDimensionPixelSize(R.dimen.capsule_extract_text_action_margin_between_image_text);
                    int dimensionPixelSize6 = context4.getResources().getDimensionPixelSize(R.dimen.capsule_extract_text_action_margin_end);
                    C6412q c6412q = new C6412q();
                    float fMeasureText = textView.getPaint().measureText(textView.getText().toString()) + i17 + dimensionPixelSize5 + dimensionPixelSize6 + 1;
                    c6412q.f28152a = fMeasureText;
                    float f11 = i11 - (dimensionPixelSize6 * 2);
                    if (fMeasureText >= f11) {
                        c6412q.f28152a = f11;
                    }
                    viewFindViewById.animate().alpha(1.0f).setInterpolator(new LinearInterpolator()).setDuration(200L).setListener(new ToolbarAnimator$showCapsule$1(viewFindViewById, toolbarContainer, i17, c6412q, textView)).start();
                }
                viewFindViewById.setOnClickListener(new ViewOnClickListenerC4263a(screenshotToolbarContainerController, runnableC1137a, actionManager, 5));
                if (mainUiViewForStandAlone.f14732O2.f15260x == null) {
                    com.samsung.android.app.smartcapture.baseutil.log.Log.m6501a("MainUiViewForStandAlone", "Add extra time to close");
                    Handler handler = mainUiViewForStandAlone.f14790d;
                    RunnableC9803h runnableC9803h = mainUiViewForStandAlone.f14741X2;
                    handler.removeCallbacks(runnableC9803h);
                    handler.postDelayed(runnableC9803h, 5000L);
                    return;
                }
                return;
            default:
                String str4 = (String) this.f394b;
                C0633d0 c0633d0 = (C0633d0) this.f395c;
                Context context5 = (Context) this.f396d;
                C2paProvenance c2paProvenance = (C2paProvenance) this.f397e;
                C2paEmbedder c2paEmbedder = C2paEmbedder.f13120a;
                File file = new File(new File(str4).getParentFile(), ".c2pa_tmp");
                File file2 = new File(file, new File(str4).getName());
                try {
                    try {
                        file.mkdirs();
                        AbstractC12102j.m21531a(new File(str4), file2);
                        if (!C2paEmbedder.m6448c(context5, file2.getPath(), c2paProvenance) || !new File(str4).exists() || !file2.renameTo(new File(str4))) {
                            objM20541a = Unit.f28134a;
                            Throwable thM14262a = Result.m14262a(objM20541a);
                            if (thM14262a != null) {
                                C2paEmbedder.f13121b.mo6509a("C2PA atomic embed error (" + c2paProvenance + "): " + thM14262a.getMessage(), new Object[0]);
                            }
                            file2.delete();
                        }
                        break;
                    } catch (Throwable th7) {
                        objM20541a = AbstractC11267qe.m20541a(th7);
                    }
                    return;
                } finally {
                    file.delete();
                    c0633d0.invoke();
                }
        }
    }
}
