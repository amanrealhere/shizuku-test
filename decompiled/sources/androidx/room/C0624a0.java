package androidx.room;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import aq.C0745o;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TextHandlerTouchListener;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TextSelectionChangeListener;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper$setTextExtractionDrawHelper$1$1;
import com.samsung.android.app.smartcapture.aiassist.sticker.PhotoEditorServiceManager;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateListenerImpl;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslateListenerImpl;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationOutlineWindow;
import com.samsung.android.app.smartcapture.aiassist.view.TranslateOutlineView;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingMenuController;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingWindow;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinHoverController;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinUiController$getPinResizeHoverListener$1;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.CouponClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.MembershipClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.NShotTinyVit;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paError;
import com.samsung.android.sesl.visualeffect.C3091a;
import com.samsung.android.sesl.visualeffect.RevealImageEffectView;
import com.samsung.android.sesl.visualeffect.surfaceeffects.ripple.RippleAnimation;
import com.samsung.android.sesl.visualeffect.utils.WeakViewHashSet;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperBaseFuture;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture;
import com.sec.spac.core.data.local.p075db.dao.FPTDao_Impl;
import com.sec.spac.core.infra.storage.C3410g;
import com.sec.spac.core.infra.storage.C3425v;
import java.lang.ref.WeakReference;
import java.util.function.Consumer;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p015ak.RunnableC0272g;
import p052cj.C1704a;
import p099dq.AbstractC4012c;
import p106dy.C4061j;
import p113e6.InterfaceC4197a;
import p233j4.C6042b;
import p560xr.C12079b;
import p566xx.InterfaceC12160j;

/* JADX INFO: renamed from: androidx.room.a0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0624a0 implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3124a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3125b;

    public /* synthetic */ C0624a0(int i11, Object obj) {
        this.f3124a = i11;
        this.f3125b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f3124a;
        int i12 = 2;
        Object obj2 = this.f3125b;
        switch (i11) {
            case 0:
                SupportSQLiteDatabase db2 = (SupportSQLiteDatabase) obj;
                AbstractC6405j.m14278f(db2, "db");
                ((RoomConnectionManager) obj2).f3120h = db2;
                return Unit.f28134a;
            case 1:
                DatabaseConfiguration config = (DatabaseConfiguration) obj;
                AbstractC6405j.m14278f(config, "config");
                return ((RoomDatabase) obj2).createOpenHelper(config);
            case 2:
                InterfaceC4197a it = (InterfaceC4197a) obj;
                AbstractC6405j.m14278f(it, "it");
                ((C0624a0) obj2).invoke(new C0629c(it, 0));
                return Unit.f28134a;
            case 3:
                C0683w0 c0683w0 = (C0683w0) obj2;
                InterfaceC4197a it2 = (InterfaceC4197a) obj;
                AbstractC6405j.m14278f(it2, "it");
                int i13 = c0683w0.f3310H;
                if (1 <= i13) {
                    int i14 = 1;
                    while (true) {
                        int i15 = c0683w0.f3317s[i14];
                        if (i15 == 1) {
                            it2.bindNull(i14);
                        } else if (i15 == 2) {
                            it2.bindLong(i14, c0683w0.f3313c[i14]);
                        } else if (i15 == 3) {
                            it2.bindDouble(i14, c0683w0.f3314d[i14]);
                        } else if (i15 == 4) {
                            String str = c0683w0.f3315e[i14];
                            if (str == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            it2.mo2056u(i14, str);
                        } else if (i15 == 5) {
                            byte[] bArr = c0683w0.f3316f[i14];
                            if (bArr == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            it2.bindBlob(i14, bArr);
                        }
                        if (i14 != i13) {
                            i14++;
                        }
                    }
                }
                return Unit.f28134a;
            case 4:
                C0745o c0745o = (C0745o) obj2;
                C12079b requestObserver = (C12079b) obj;
                AbstractC6405j.m14278f(requestObserver, "requestObserver");
                c0745o.f3585A = requestObserver;
                RunnableC0272g runnableC0272g = new RunnableC0272g(i12, c0745o);
                if (requestObserver.f45979a) {
                    throw new IllegalStateException("Cannot alter onReadyHandler after call started. Use ClientResponseObserver");
                }
                requestObserver.f45982d = runnableC0272g;
                C4061j c4061j = c0745o.f3608n;
                Unit unit = Unit.f28134a;
                c4061j.mo11473c(unit);
                return unit;
            case 5:
                ((CouponClassifier) obj2).f17206b.mo6510b(String.valueOf(((Throwable) obj).getMessage()), new Object[0]);
                return Unit.f28134a;
            case 6:
                ((MembershipClassifier) obj2).f17219b.mo6510b(String.valueOf(((Throwable) obj).getMessage()), new Object[0]);
                return Unit.f28134a;
            case 7:
                PhotoEditorServiceManager photoEditorServiceManager = (PhotoEditorServiceManager) obj2;
                Message msg = (Message) obj;
                int i16 = PhotoEditorServiceManager.f12237i;
                AbstractC6405j.m14278f(msg, "msg");
                LoggerBase loggerBase = photoEditorServiceManager.f12239b;
                Context context = photoEditorServiceManager.f12238a;
                loggerBase.m6514d("received from service, " + msg, new Object[0]);
                if (msg.what == 1001) {
                    Bundle data = msg.getData();
                    boolean z9 = data.getBoolean(ServiceManagerUtil.KEY_RESPONSE_DATA);
                    if (data.getBoolean(ServiceManagerUtil.KEY_IS_STICKER_LIMIT_EXCEEDED)) {
                        loggerBase.mo6510b("Stickers maximum limit reached.", new Object[0]);
                        String quantityString = context.getResources().getQuantityString(C2139R.plurals.object_capture_toast_could_not_add_more_than_n_stickers, 100, 100);
                        AbstractC6405j.m14277e(quantityString, "getQuantityString(...)");
                        Toast.makeText(context, quantityString, 0).show();
                    } else {
                        loggerBase.mo6511c(AbstractC0073a.m164p("Image insertion ", z9), new Object[0]);
                        if (z9) {
                            String string = context.getString(C2139R.string.object_capture_toast_sticker_saved);
                            AbstractC6405j.m14277e(string, "getString(...)");
                            Toast.makeText(context, string, 0).show();
                        } else {
                            String string2 = context.getString(C2139R.string.object_capture_toast_could_not_save_sticker);
                            AbstractC6405j.m14277e(string2, "getString(...)");
                            Toast.makeText(context, string2, 0).show();
                        }
                    }
                    photoEditorServiceManager.m6047a();
                }
                return Unit.f28134a;
            case 8:
                Pair it3 = (Pair) obj;
                int i17 = NShotTinyVit.f17290h;
                AbstractC6405j.m14278f(it3, "it");
                return ((NShotTinyVit) obj2).m8143c(((Number) it3.f28131a).intValue()) + "(" + it3.f28132b + ")";
            case 9:
                return com.samsung.android.app.sdk.deepsky.objectcapture.controller.PhotoEditorServiceManager.clientMessenger$lambda$0((com.samsung.android.app.sdk.deepsky.objectcapture.controller.PhotoEditorServiceManager) obj2, (Message) obj);
            case 10:
                return C2paError.Companion.fromErrorString$lambda$0((C2paError) obj2, (InterfaceC12160j) obj);
            case 11:
                return RevealImageEffectView.startCircularAnimation$lambda$4$lambda$3$lambda$2((C3091a) obj2, (ValueAnimator) obj);
            case 12:
                return RevealImageEffectView.startRoundRectAnimation$lambda$9$lambda$8$lambda$7((C3091a) obj2, (ValueAnimator) obj);
            case 13:
                return RippleAnimation.play$lambda$3((C1704a) obj2, (ValueAnimator) obj);
            case 14:
                return WeakViewHashSet.forEachAlive$lambda$2((Consumer) obj2, (WeakReference) obj);
            case 15:
                return VexFwkHelperBaseFuture._init_$lambda$0((VexFwkHelperBaseFuture) obj2, (Throwable) obj);
            case 16:
                return VexFwkHelperConfigurationFuture._init_$lambda$1((VexFwkHelperConfigurationFuture) obj2, (Throwable) obj);
            case 17:
                return ((FPTDao_Impl) obj2).lambda$getFirstInternal$1((SQLiteConnection) obj);
            case 18:
                C6042b ex2 = (C6042b) obj;
                AbstractC6405j.m14278f(ex2, "ex");
                AbstractC4012c.m11454f("SecurePreferencesStore", "Corrupt encrypted settings for " + ((C3410g) obj2).f19086a + "; resetting", ex2);
                return new C3425v();
            case 19:
                TranslateListenerImpl translateListenerImpl = (TranslateListenerImpl) obj2;
                if (((Boolean) obj).booleanValue()) {
                    LoggerBase loggerBase2 = TranslateListenerImpl.f12294o;
                    translateListenerImpl.m6057c();
                } else {
                    TranslateListenerImpl.f12294o.mo6509a("translation onboarding is not completed, turn off the translate", new Object[0]);
                    translateListenerImpl.onTranslateOff();
                }
                return Unit.f28134a;
            case 20:
                ImageOverlayHelper it4 = (ImageOverlayHelper) obj;
                AbstractC6405j.m14278f(it4, "it");
                it4.doImageOverlay((ImageOverlayHelper.ImageOverlayResultCallback) obj2);
                return Unit.f28134a;
            case 21:
                TextExtractionDrawHelper it5 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it5, "it");
                it5.setTextData((TextData) obj2);
                return Unit.f28134a;
            case 22:
                TextExtractionDrawHelper it6 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it6, "it");
                it6.setOnToolbarMenuClickListener((TextExtractionViewHelper$setTextExtractionDrawHelper$1$1) obj2);
                return Unit.f28134a;
            case 23:
                TextExtractionDrawHelper it7 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it7, "it");
                it7.setSelectionHandleListener((TextHandlerTouchListener) obj2);
                return Unit.f28134a;
            case 24:
                TextExtractionDrawHelper it8 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it8, "it");
                it8.setOnSelectedTextChangeListener((TextSelectionChangeListener) obj2);
                return Unit.f28134a;
            case 25:
                TextExtractionDrawHelper it9 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it9, "it");
                it9.init((View) obj2);
                return Unit.f28134a;
            case 26:
                ContextualTranslateListenerImpl contextualTranslateListenerImpl = (ContextualTranslateListenerImpl) obj2;
                if (((Boolean) obj).booleanValue()) {
                    LoggerBase loggerBase3 = ContextualTranslateListenerImpl.f12339k;
                    contextualTranslateListenerImpl.m6060c();
                } else {
                    ContextualTranslateListenerImpl.f12339k.mo6509a("translation onboarding is not completed, turn off the translate", new Object[0]);
                    contextualTranslateListenerImpl.onTranslateOff();
                }
                return Unit.f28134a;
            case 27:
                ContextualTranslationActivity contextualTranslationActivity = (ContextualTranslationActivity) obj2;
                if (((Boolean) obj).booleanValue()) {
                    contextualTranslationActivity.f12354B2 = true;
                    if (!contextualTranslationActivity.f12353A2) {
                        ContextualTranslationOutlineWindow contextualTranslationOutlineWindow = contextualTranslationActivity.f12356D2;
                        TranslateOutlineView translateOutlineView = contextualTranslationOutlineWindow.f12400d;
                        if (translateOutlineView == null) {
                            contextualTranslationOutlineWindow.f12402f = true;
                        } else {
                            translateOutlineView.m6180a();
                        }
                    }
                    contextualTranslationActivity.m6063F(contextualTranslationActivity.f12353A2);
                } else {
                    contextualTranslationActivity.f12376t2.mo6509a("translation onboarding is not completed, finish", new Object[0]);
                    contextualTranslationActivity.finish();
                }
                return Unit.f28134a;
            case 28:
                int iIntValue = ((Integer) obj).intValue();
                int i18 = FloatingMenuController.f13520m;
                ((FloatingMenuController) obj2).m6943f(iIntValue);
                return Unit.f28134a;
            default:
                FloatingWindow floatingWindow = (FloatingWindow) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Context context2 = floatingWindow.f13539a;
                Rect rect = floatingWindow.f13563y;
                int i19 = DeviceUtils.m6311e0(context2) ? -1 : 1;
                FrameLayout thumbFrameView = floatingWindow.m6949e().getThumbFrameView();
                if (zBooleanValue) {
                    PinHoverController pinHoverController = floatingWindow.f13552n;
                    AbstractC6405j.m14275c(pinHoverController);
                    pinHoverController.m6959a(true);
                } else {
                    ViewGroup.LayoutParams layoutParams = thumbFrameView.getLayoutParams();
                    AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.width = rect.width();
                    layoutParams2.height = rect.height();
                    thumbFrameView.setLayoutParams(layoutParams2);
                    thumbFrameView.setX(thumbFrameView.getX() - (i19 * floatingWindow.f13559u));
                    thumbFrameView.setY(thumbFrameView.getY() - floatingWindow.f13560v);
                    ThumbnailView thumbnailViewM6949e = floatingWindow.m6949e();
                    PinUiController$getPinResizeHoverListener$1 pinUiController$getPinResizeHoverListener$1 = floatingWindow.f13558t;
                    if (pinUiController$getPinResizeHoverListener$1 == null) {
                        AbstractC6405j.m14283k("pinResizeHoverListener");
                        throw null;
                    }
                    thumbnailViewM6949e.setOnHoverListener(pinUiController$getPinResizeHoverListener$1);
                }
                Message message = new Message();
                message.what = 1001;
                floatingWindow.f13535A.sendMessage(message);
                if (zBooleanValue) {
                    floatingWindow.m6949e().getThumbImageContainerView().setVisibility(4);
                    floatingWindow.f13547i.setVisibility(0);
                }
                return Unit.f28134a;
        }
    }
}
