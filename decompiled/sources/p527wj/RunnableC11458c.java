package p527wj;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SeslProgressBar;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.LanguageItemView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.LanguageSelectDialogManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.EntityCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.popupview.PopupCapsuleListDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.PopupCapsuleData;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.baseutil.notification.BaseNotification;
import com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotDeleteActivity;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ComposeResult;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p315n4.C7476g;
import p546xa.C11964a;
import p546xa.C11994p;
import p546xa.C12000s;
import p546xa.C12006v;
import ua.C10334f;

/* JADX INFO: renamed from: wj.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC11458c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44384a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f44385b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f44386c;

    public /* synthetic */ RunnableC11458c(int i11, Object obj, Object obj2) {
        this.f44384a = i11;
        this.f44385b = obj;
        this.f44386c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        FrameLayout frameLayout;
        int i11 = this.f44384a;
        Object obj = this.f44386c;
        Object obj2 = this.f44385b;
        switch (i11) {
            case 0:
                ScrollCaptureManager.OnScrollFinishListener onScrollFinishListener = (ScrollCaptureManager.OnScrollFinishListener) obj2;
                ComposeResult composeResult = (ComposeResult) obj;
                ScrollCaptureManager.Companion companion = ScrollCaptureManager.f14940G;
                if (onScrollFinishListener != null) {
                    onScrollFinishListener.mo7342a(composeResult);
                    return;
                }
                return;
            case 1:
                C12000s c12000s = (C12000s) obj2;
                c12000s.f45683q = null;
                C10334f c10334f = c12000s.f45664D;
                c10334f.m19597d(Float.valueOf(1.0f), Float.valueOf(420.0f));
                c10334f.m19594a(1.0f, 1.0f);
                ((C12006v) obj).m21455v(c12000s);
                return;
            case 2:
                C11994p c11994p = (C11994p) obj2;
                C11964a c11964a = (C11964a) obj;
                c11994p.f45629i2 = null;
                C7476g c7476g = new C7476g(1.0f);
                c7476g.m16001a(c11964a.f45518l);
                c7476g.m16002b(c11964a.f45519m);
                SpringAnimation springAnimation = c11994p.f45630j2;
                springAnimation.f1774u = c7476g;
                SpringAnimation springAnimation2 = c11994p.f45631k2;
                springAnimation2.f1774u = c7476g;
                springAnimation.m1243k();
                springAnimation2.m1243k();
                return;
            case 3:
                CapsuleAnimationHandler capsuleAnimationHandler = (CapsuleAnimationHandler) obj2;
                LinearLayout linearLayout3 = (LinearLayout) obj;
                AnimatorSet animatorSet = capsuleAnimationHandler.f10733d;
                if (animatorSet == null) {
                    AbstractC6405j.m14283k("animationSet");
                    throw null;
                }
                AiSelectAnimator aiSelectAnimator = AiSelectAnimator.f12476a;
                PathInterpolator pathInterpolator = CapsuleAnimationHandler.f10729h;
                aiSelectAnimator.getClass();
                animatorSet.play(AiSelectAnimator.m6108a(linearLayout3, pathInterpolator));
                AnimatorSet animatorSet2 = capsuleAnimationHandler.f10733d;
                if (animatorSet2 == null) {
                    AbstractC6405j.m14283k("animationSet");
                    throw null;
                }
                animatorSet2.play(AiSelectAnimator.m6108a(linearLayout3, pathInterpolator));
                AnimatorSet animatorSet3 = capsuleAnimationHandler.f10733d;
                if (animatorSet3 == null) {
                    AbstractC6405j.m14283k("animationSet");
                    throw null;
                }
                animatorSet3.play(CapsuleAnimationHandler.m5665a(linearLayout3));
                AnimatorSet animatorSet4 = capsuleAnimationHandler.f10733d;
                if (animatorSet4 != null) {
                    animatorSet4.start();
                    return;
                } else {
                    AbstractC6405j.m14283k("animationSet");
                    throw null;
                }
            case 4:
                CapsuleController capsuleController = (CapsuleController) obj2;
                SeslProgressBar seslProgressBar = (SeslProgressBar) obj;
                RectF rectF = !capsuleController.f10769A.isEmpty() ? capsuleController.f10769A : new RectF(0.0f, 0.0f, seslProgressBar.getRootView().getWidth(), seslProgressBar.getRootView().getHeight());
                seslProgressBar.setX(rectF.centerX() - (seslProgressBar.getWidth() / 2.0f));
                seslProgressBar.setY(rectF.centerY() - (seslProgressBar.getHeight() / 2.0f));
                return;
            case 5:
                LanguageSelectDialogManager languageSelectDialogManager = (LanguageSelectDialogManager) obj2;
                LanguageItemView languageItemView = (LanguageItemView) obj;
                languageSelectDialogManager.f10842k.removeView(languageItemView);
                languageSelectDialogManager.f10843l.removeView(languageItemView);
                return;
            case 6:
                EntityCapsuleAdaptor entityCapsuleAdaptor = (EntityCapsuleAdaptor) obj2;
                EntityCapsule entityCapsule = (EntityCapsule) obj;
                int i12 = EntityCapsuleAdaptor.f10879r;
                entityCapsuleAdaptor.mo5718u();
                entityCapsule.f12036l.invoke();
                entityCapsuleAdaptor.f10865f.m5808a(entityCapsule.f12024a, entityCapsule.f12030f);
                entityCapsuleAdaptor.f10862c.invoke(entityCapsule.f12031g);
                entityCapsuleAdaptor.m5729A();
                return;
            case 7:
                EntityCapsuleAdaptor entityCapsuleAdaptor2 = (EntityCapsuleAdaptor) obj2;
                View view = (View) obj;
                if (entityCapsuleAdaptor2.f10882n != null) {
                    entityCapsuleAdaptor2.mo5730b();
                }
                ArrayList arrayList = new ArrayList();
                for (EntityCapsule entityCapsule2 : entityCapsuleAdaptor2.f10885q) {
                    PopupCapsuleData popupCapsuleData = new PopupCapsuleData();
                    String str = entityCapsule2.f12032h;
                    AbstractC6405j.m14278f(str, "<set-?>");
                    popupCapsuleData.f12058a = str;
                    AbstractC6405j.m14278f(entityCapsule2.f12029e, "<set-?>");
                    popupCapsuleData.f12059b = entityCapsule2.f12035k;
                    popupCapsuleData.f12061d = entityCapsule2.f12037m;
                    CommonUtil commonUtil = CommonUtil.f12429a;
                    String str2 = entityCapsule2.f12033i;
                    commonUtil.getClass();
                    popupCapsuleData.f12062e = true ^ CommonUtil.m6083d(str2);
                    popupCapsuleData.f12060c = new RunnableC11458c(6, entityCapsuleAdaptor2, entityCapsule2);
                    arrayList.add(popupCapsuleData);
                }
                entityCapsuleAdaptor2.f10883o = true;
                BasicCapsuleView basicCapsuleView = entityCapsuleAdaptor2.f10868i;
                if (basicCapsuleView != null && (frameLayout = (FrameLayout) basicCapsuleView.findViewById(R.id.capture_ai_padding_end)) != null) {
                    frameLayout.setVisibility(8);
                }
                BasicCapsuleView basicCapsuleView2 = entityCapsuleAdaptor2.f10868i;
                if (basicCapsuleView2 != null && (linearLayout2 = (LinearLayout) basicCapsuleView2.findViewById(R.id.capture_ai_capsule_expand_layout)) != null) {
                    linearLayout2.setVisibility(8);
                }
                BasicCapsuleView basicCapsuleView3 = entityCapsuleAdaptor2.f10868i;
                int i13 = 0;
                if (basicCapsuleView3 != null && (linearLayout = (LinearLayout) basicCapsuleView3.findViewById(R.id.capture_ai_capsule_collapse_layout)) != null) {
                    linearLayout.setVisibility(0);
                }
                BasicCapsuleView basicCapsuleView4 = entityCapsuleAdaptor2.f10868i;
                AbstractC6405j.m14275c(basicCapsuleView4);
                View viewFindViewById = basicCapsuleView4.findViewById(R.id.vi_capsule_container);
                AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
                Runnable runnable = entityCapsuleAdaptor2.f10861b;
                Context context = entityCapsuleAdaptor2.f10860a;
                AbstractC6405j.m14276d(context, "null cannot be cast to non-null type android.app.Activity");
                View viewFindViewById2 = ((Activity) context).findViewById(R.id.main_root_view);
                AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
                PopupCapsuleListDrawHelper popupCapsuleListDrawHelper = new PopupCapsuleListDrawHelper(viewFindViewById, arrayList, runnable, (ViewGroup) viewFindViewById2, view);
                popupCapsuleListDrawHelper.m5770j();
                BasicCapsuleView basicCapsuleView5 = entityCapsuleAdaptor2.f10868i;
                if (basicCapsuleView5 != null && (view = (LinearLayout) basicCapsuleView5.findViewById(R.id.capture_ai_bottom_collapse_button)) != null) {
                    LinearLayout linearLayout4 = (LinearLayout) popupCapsuleListDrawHelper.m5764d().findViewById(R.id.entity_layout);
                    AbstractC6405j.m14275c(linearLayout4);
                    while (i13 < linearLayout4.getChildCount()) {
                        int i14 = i13 + 1;
                        View childAt = linearLayout4.getChildAt(i13);
                        if (childAt == null) {
                            throw new IndexOutOfBoundsException();
                        }
                        childAt.setAccessibilityTraversalAfter(view.getId());
                        View view2 = childAt;
                        i13 = i14;
                    }
                }
                entityCapsuleAdaptor2.f10882n = popupCapsuleListDrawHelper;
                entityCapsuleAdaptor2.f10881m.invoke(entityCapsuleAdaptor2);
                return;
            case 8:
                ScreenshotDeleteActivity screenshotDeleteActivity = (ScreenshotDeleteActivity) obj2;
                int i15 = ScreenshotDeleteActivity.f13296H;
                screenshotDeleteActivity.getClass();
                BaseNotification.m6546b(screenshotDeleteActivity);
                ((DialogInterface) obj).dismiss();
                return;
            case 9:
                ViewTableResultViewDialog.createTableView$lambda$27$lambda$26((ViewTableResultViewDialog) obj2, (C6415t) obj);
                return;
            case 10:
                ((ScreenshotToolbarContainerController) obj2).m7456f((RevealImageView) obj);
                return;
            default:
                ((ScreenshotToolbarContainerController) obj2).m7456f((View) obj);
                return;
        }
    }
}
