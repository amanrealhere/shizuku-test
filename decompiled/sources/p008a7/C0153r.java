package p008a7;

import android.content.Context;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.C0436e0;
import androidx.room.AbstractC0685x0;
import androidx.room.InvalidationTracker;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.aidrawing.databinding.ActivityDrawingBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.view.ViewComponent;
import com.samsung.android.aidrawing.view.anim.FtuAnimator;
import com.samsung.android.aidrawing.view.anim.PanelAnimator;
import com.samsung.android.aidrawing.view.body.BodyLayout;
import com.samsung.android.aidrawing.view.ftu.FtuController;
import com.samsung.android.app.sdk.deepsky.objectcapture.impl.ArcSoftObjectCaptureImpl;
import com.samsung.android.app.sdk.deepsky.objectcapture.impl.SribObjectCaptureImpl;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.capsule.GenerateStickersCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.TextExtractionActionModeHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.barcode.BarcodeHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.AskBixbyCapsuleCommand;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.ToolbarLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.popupview.PopupCapsuleListDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.usage.CapsuleUsageManager;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindImageView;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationOutlineWindow;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.aiassist.view.TranslateOutlineView;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtractionDelegate;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import com.samsung.android.spen.view.SpenPdfViewer;
import com.samsung.android.vexfwk.param.VexFwkParamBaseParcelable;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase;
import com.sec.spac.core.infra.storage.C3423t;
import com.sec.spac.core.infra.storage.C3424u;
import java.io.File;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.Ref$BooleanRef;
import mu.AbstractC7313b0;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import p015ak.C0270e;
import p099dq.AbstractC4012c;
import p115e8.C4206c;
import p169g6.C5085h;
import p169g6.C5086i;
import p213i7.AbstractC5649c;
import p522w9.AbstractC11428zb;
import p557xo.AbstractC12055s;
import p557xo.C12050n;
import p557xo.C12053q;
import p557xo.C12054r;

/* JADX INFO: renamed from: a7.r */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0153r implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f423a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f424b;

    public /* synthetic */ C0153r(int i11, Object obj) {
        this.f423a = i11;
        this.f424b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte[] bArr;
        int i11 = this.f423a;
        Object obj = this.f424b;
        switch (i11) {
            case 0:
                C0155s c0155s = (C0155s) obj;
                c0155s.getClass();
                AbstractC5649c.m13173a(c0155s);
                return Unit.f28134a;
            case 1:
                ((AskBixbyCapsuleCommand) obj).m5748a().invoke(Boolean.FALSE);
                return Unit.f28134a;
            case 2:
                return RewindImageView.m6024a((RewindImageView) obj);
            case 3:
                InvalidationTracker invalidationTracker = (InvalidationTracker) obj;
                return Boolean.valueOf(!invalidationTracker.f3101a.inCompatibilityMode() || invalidationTracker.f3101a.isOpenInternal$room_runtime());
            case 4:
                return ((Callable) obj).call();
            case 5:
                return ((AbstractC0685x0) obj).m2097a();
            case 6:
                C12050n params = (C12050n) obj;
                AbstractC6405j.m14278f(params, "params");
                ArrayList<AbstractC12055s> arrayList = params.f45890b;
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                for (AbstractC12055s abstractC12055s : arrayList) {
                    LinkedHashMap linkedHashMapM15639f = AbstractC7313b0.m15639f(new Pair("role", abstractC12055s.mo21478a().m21479a()));
                    if (abstractC12055s instanceof C12053q) {
                        linkedHashMapM15639f.put("content", AbstractC11428zb.m20688a(((C12053q) abstractC12055s).f45897a));
                    } else {
                        if (!(abstractC12055s instanceof C12054r)) {
                            throw new C0436e0(7);
                        }
                        linkedHashMapM15639f.put("content", AbstractC11428zb.m20688a(((C12054r) abstractC12055s).f45899a));
                    }
                    arrayList2.add(linkedHashMapM15639f);
                }
                return AbstractC7313b0.m15639f(new Pair("messages", arrayList2));
            case 7:
                ((ViewComponent) obj).f9536h.f9845c.m5156h();
                return Unit.f28134a;
            case 8:
                return ((ToolbarLayoutManager) obj).f11087g;
            case 9:
                return ArcSoftObjectCaptureImpl.instance_delegate$lambda$2((ArcSoftObjectCaptureImpl) obj);
            case 10:
                return SribObjectCaptureImpl.instance_delegate$lambda$2((SribObjectCaptureImpl) obj);
            case 11:
                return GenerateStickersCapsule.dismiss$lambda$5((GenerateStickersCapsule) obj);
            case 12:
                return ((SpenPdfViewer) obj).corePdfView;
            case 13:
                return VexFwkParamBaseParcelable.creator_delegate$lambda$0((VexFwkParamBaseParcelable) obj);
            case 14:
                return VexFwkHelperBase.impl_delegate$lambda$0((VexFwkHelperBase) obj);
            case 15:
                C3424u c3424u = (C3424u) obj;
                SecretKeySpec secretKeySpec = c3424u.f19145d;
                if (secretKeySpec == null) {
                    synchronized (c3424u.f19144c) {
                        try {
                            secretKeySpec = c3424u.f19145d;
                            if (secretKeySpec == null) {
                                File parentFile = c3424u.m10411d().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                }
                                if (c3424u.m10411d().exists()) {
                                    try {
                                        byte[] bArrM10410c = c3424u.m10410c(c3424u.m10411d());
                                        try {
                                            secretKeySpec = new SecretKeySpec(bArrM10410c, "AES");
                                            c3424u.f19145d = secretKeySpec;
                                            AbstractC7329l.m15701r(bArrM10410c);
                                        } catch (Throwable th2) {
                                            AbstractC7329l.m15701r(bArrM10410c);
                                            throw th2;
                                        }
                                    } catch (Exception e2) {
                                        if (!(e2 instanceof AEADBadTagException) && !(e2 instanceof BadPaddingException) && !(e2 instanceof C3423t) && !(e2 instanceof UnrecoverableKeyException) && !(e2 instanceof KeyPermanentlyInvalidatedException)) {
                                            AbstractC4012c.m11452d("SettingsKeyStore", "Unexpected failure unwrapping settings key; propagating", e2);
                                            throw e2;
                                        }
                                        AbstractC4012c.m11454f("SettingsKeyStore", "Failed to unwrap settings key; recreating key material and wiping settings stores", e2);
                                        c3424u.m10412e();
                                        bArr = new byte[32];
                                        try {
                                            new SecureRandom().nextBytes(bArr);
                                            c3424u.m10409b(c3424u.m10411d(), bArr);
                                            secretKeySpec = new SecretKeySpec(bArr, "AES");
                                            AbstractC7329l.m15701r(bArr);
                                            c3424u.f19145d = secretKeySpec;
                                            return secretKeySpec;
                                        } catch (Throwable th3) {
                                            AbstractC7329l.m15701r(bArr);
                                            throw th3;
                                        }
                                    }
                                } else {
                                    bArr = new byte[32];
                                    new SecureRandom().nextBytes(bArr);
                                    c3424u.m10409b(c3424u.m10411d(), bArr);
                                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                                    AbstractC7329l.m15701r(bArr);
                                    c3424u.f19145d = secretKeySpec;
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                return secretKeySpec;
            case 16:
                ((C0270e) obj).invoke();
                return Unit.f28134a;
            case 17:
                PopupCapsuleListDrawHelper popupCapsuleListDrawHelper = (PopupCapsuleListDrawHelper) obj;
                popupCapsuleListDrawHelper.f11091q.removeView(popupCapsuleListDrawHelper.m5764d());
                return Unit.f28134a;
            case 18:
                int i12 = FtuAnimator.f9581w;
                ((TextView) obj).setVisibility(4);
                return Unit.f28134a;
            case 19:
                int i13 = PanelAnimator.f9613j;
                AiDrawingBodyLayoutBinding bodyLayout = ((ActivityDrawingBinding) obj).f8760l2.getBinding().f8889j2;
                AbstractC6405j.m14277e(bodyLayout, "bodyLayout");
                bodyLayout.f8785z2.setVisibility(0);
                return Unit.f28134a;
            case 20:
                return TextExtractionActionModeHelper.textActionModeCallback$lambda$1$lambda$0((TextExtractionActionModeHelper) obj);
            case 21:
                return (WindowManager) ((ContextualTranslationOutlineWindow) obj).f12397a.getSystemService(WindowManager.class);
            case 22:
                int i14 = BodyLayout.f9660y2;
                ((BodyLayout) obj).m5067i();
                return Unit.f28134a;
            case 23:
                return BarcodeHelper.showBarcodeDialog$lambda$1((Ref$BooleanRef) obj);
            case 24:
                C5086i c5086i = (C5086i) obj;
                String str = c5086i.f23919b;
                C5085h c5085h = (str == null || !c5086i.f23921d) ? new C5085h(c5086i.f23918a, c5086i.f23919b, new C4206c((byte) 0, 9), c5086i.f23920c, c5086i.f23922e) : new C5085h(c5086i.f23918a, new File(c5086i.f23918a.getNoBackupFilesDir(), str).getAbsolutePath(), new C4206c((byte) 0, 9), c5086i.f23920c, c5086i.f23922e);
                c5085h.setWriteAheadLoggingEnabled(c5086i.f23924s);
                return c5085h;
            case 25:
                FtuController ftuController = (FtuController) obj;
                LottieAnimationView lottieAnimationView = ftuController.f9730f;
                if (lottieAnimationView == null) {
                    AbstractC6405j.m14283k("ftuLottie");
                    throw null;
                }
                lottieAnimationView.setVisibility(8);
                ((TextView) ftuController.f9732h.get(2)).setVisibility(8);
                FrameLayout frameLayout = ftuController.f9733i;
                if (frameLayout == null) {
                    AbstractC6405j.m14283k("ftuStartButton");
                    throw null;
                }
                frameLayout.setVisibility(8);
                ConstraintLayout constraintLayout = ftuController.f9726b.f8758j2;
                View view = ftuController.f9729e;
                if (view != null) {
                    constraintLayout.removeView(view);
                    return Unit.f28134a;
                }
                AbstractC6405j.m14283k("ftuView");
                throw null;
            case 26:
                return ((CapsuleUsageManager) obj).f11275a.getSharedPreferences("capsule_usage_preferences", 0);
            case 27:
                int i15 = FloatingWindowTextExtractionDelegate.f13678g;
                ScreenAiEngine screenAiEngine = ScreenAiEngine.f16395a;
                Context context = ((FloatingWindowTextExtractionDelegate) obj).f13679a;
                screenAiEngine.getClass();
                return ScreenAiEngine.m7818c(context);
            case 28:
                int i16 = OverlayView.f12705s2;
                ((OverlayView) obj).invalidate();
                return Unit.f28134a;
            default:
                TranslateOutlineView translateOutlineView = (TranslateOutlineView) obj;
                translateOutlineView.f12801b.f12560k = false;
                translateOutlineView.invalidate();
                return Unit.f28134a;
        }
    }
}
