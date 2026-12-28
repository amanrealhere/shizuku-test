package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import android.widget.LinearLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.smartcapture.baseutil.textextraction.LanguageUtil;
import com.samsung.android.ocr.MOCRLang;
import cy.C3583d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import mu.C7339v;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p405qu.C8703g;
import p474u9.AbstractC10315y5;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.LanguageSelectDialogManager$updateDialog$1", m18691f = "LanguageSelectDialogManager.kt", m18692l = {MOCRLang.KANNADA}, m18693m = "invokeSuspend", m18694v = 1)
final class LanguageSelectDialogManager$updateDialog$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f10845e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ LanguageSelectDialogManager f10846f;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.capsule.LanguageSelectDialogManager$updateDialog$1$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.LanguageSelectDialogManager$updateDialog$1$1", m18691f = "LanguageSelectDialogManager.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C22781 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LanguageSelectDialogManager f10847e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22781(LanguageSelectDialogManager languageSelectDialogManager, Continuation continuation) {
            super(2, continuation);
            this.f10847e = languageSelectDialogManager;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return new C22781(this.f10847e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C22781 c22781 = (C22781) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c22781.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            List<String> allInstalledOnDeviceLangList;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            LanguageSelectDialogManager languageSelectDialogManager = this.f10847e;
            synchronized (languageSelectDialogManager.f10841j) {
                ImageOverlayHelper imageOverlayHelper = (ImageOverlayHelper) AbstractC10315y5.m19571a(languageSelectDialogManager.f10833b.f13436a);
                if (imageOverlayHelper == null || (allInstalledOnDeviceLangList = imageOverlayHelper.getAllInstalledOnDeviceLangList()) == null) {
                    allInstalledOnDeviceLangList = C7339v.f30921a;
                }
                languageSelectDialogManager.f10840i = allInstalledOnDeviceLangList;
                languageSelectDialogManager.m5703d();
            }
            return Unit.f28134a;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.capsule.LanguageSelectDialogManager$updateDialog$1$2 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.LanguageSelectDialogManager$updateDialog$1$2", m18691f = "LanguageSelectDialogManager.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C22792 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LanguageSelectDialogManager f10848e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22792(LanguageSelectDialogManager languageSelectDialogManager, Continuation continuation) {
            super(2, continuation);
            this.f10848e = languageSelectDialogManager;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return new C22792(this.f10848e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C22792 c22792 = (C22792) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c22792.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            List<String> detectedLanguageList;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            LanguageSelectDialogManager languageSelectDialogManager = this.f10848e;
            synchronized (languageSelectDialogManager.f10841j) {
                try {
                    languageSelectDialogManager.f10842k.removeAllViews();
                    languageSelectDialogManager.f10843l.removeAllViews();
                    LanguageUtil languageUtil = LanguageUtil.f13438a;
                    String strM5700a = languageSelectDialogManager.m5700a();
                    languageUtil.getClass();
                    if (LanguageUtil.m6706c(strM5700a)) {
                        ImageOverlayHelper imageOverlayHelper = (ImageOverlayHelper) AbstractC10315y5.m19571a(languageSelectDialogManager.f10833b.f13436a);
                        if (imageOverlayHelper == null || (detectedLanguageList = imageOverlayHelper.getDetectedLanguageList()) == null) {
                            detectedLanguageList = C7339v.f30921a;
                        }
                        String str = (detectedLanguageList.isEmpty() || detectedLanguageList.size() >= 2) ? "Auto" : (String) AbstractC7332o.m15720H(detectedLanguageList);
                        AbstractC6405j.m14278f(str, "<set-?>");
                        languageSelectDialogManager.f10839h = str;
                    }
                    int id2 = languageSelectDialogManager.f10836e;
                    LanguageItemView languageItemView = (LanguageItemView) languageSelectDialogManager.f10841j.get(languageSelectDialogManager.m5700a());
                    if (languageItemView != null) {
                        LinearLayout linearLayout = languageSelectDialogManager.f10842k;
                        AbstractC6405j.m14277e(linearLayout, "access$getCurOrRecentLangGroupLayout$p(...)");
                        linearLayout.addView(languageItemView);
                        languageItemView.setLanguageItemSelected(true);
                        languageItemView.setAccessibilityTraversalAfter(id2);
                        id2 = languageItemView.getId();
                    }
                    int i11 = LanguageUtil.m6706c(languageSelectDialogManager.m5700a()) ? 2 : 3;
                    TranslateRecentlyUsedLanguageManager translateRecentlyUsedLanguageManager = languageSelectDialogManager.f10835d;
                    List listM15755q0 = AbstractC7332o.m15755q0(languageSelectDialogManager.f10834c ? translateRecentlyUsedLanguageManager.f10857b : translateRecentlyUsedLanguageManager.f10858c, i11);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listM15755q0) {
                        if (!AbstractC6405j.m14274b((String) obj2, languageSelectDialogManager.m5700a())) {
                            arrayList.add(obj2);
                        }
                    }
                    languageSelectDialogManager.f10838g.m6514d("recent " + i11 + " languages: " + arrayList, new Object[0]);
                    List list = languageSelectDialogManager.f10840i;
                    if (list == null) {
                        AbstractC6405j.m14283k("availableLanguages");
                        throw null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list) {
                        String str2 = (String) obj3;
                        if (!arrayList.contains(str2) && !AbstractC6405j.m14274b(str2, languageSelectDialogManager.m5700a())) {
                            arrayList2.add(obj3);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        LanguageItemView languageItemView2 = (LanguageItemView) languageSelectDialogManager.f10841j.get((String) it.next());
                        if (languageItemView2 != null) {
                            LinearLayout linearLayout2 = languageSelectDialogManager.f10842k;
                            AbstractC6405j.m14277e(linearLayout2, "access$getCurOrRecentLangGroupLayout$p(...)");
                            linearLayout2.addView(languageItemView2);
                            languageItemView2.setLanguageItemSelected(false);
                            languageItemView2.setAccessibilityTraversalAfter(id2);
                            id2 = languageItemView2.getId();
                        }
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        LanguageItemView languageItemView3 = (LanguageItemView) languageSelectDialogManager.f10841j.get((String) it2.next());
                        if (languageItemView3 != null) {
                            LinearLayout linearLayout3 = languageSelectDialogManager.f10843l;
                            AbstractC6405j.m14277e(linearLayout3, "access$getOtherInstalledLangGroupLayout$p(...)");
                            linearLayout3.addView(languageItemView3);
                            languageItemView3.setLanguageItemSelected(false);
                            languageItemView3.setAccessibilityTraversalAfter(id2);
                            id2 = languageItemView3.getId();
                        }
                    }
                    languageSelectDialogManager.f10844m.setAccessibilityTraversalAfter(id2);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguageSelectDialogManager$updateDialog$1(LanguageSelectDialogManager languageSelectDialogManager, Continuation continuation) {
        super(2, continuation);
        this.f10846f = languageSelectDialogManager;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new LanguageSelectDialogManager$updateDialog$1(this.f10846f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LanguageSelectDialogManager$updateDialog$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10845e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            LanguageSelectDialogManager languageSelectDialogManager = this.f10846f;
            AbstractC0878d0.m2349G(C8703g.f36530a, new C22781(languageSelectDialogManager, null));
            C6237f c6237f = AbstractC0899k0.f3948a;
            C3583d c3583d = AbstractC5528m.f25392a;
            C22792 c22792 = new C22792(languageSelectDialogManager, null);
            this.f10845e = 1;
            if (AbstractC0878d0.m2355M(c3583d, c22792, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
