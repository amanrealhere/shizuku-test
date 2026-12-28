package com.samsung.android.app.sdk.deepsky.textextraction.capsule;

import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.R$id;
import com.samsung.android.app.sdk.deepsky.textextraction.R$layout;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.AiSuggestionCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.Capsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.CapsuleColor;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.SamsungAccountLauncher;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PackageHelper;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11664aa;
import p610zc.C13113q;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \\2\u00020\u0001:\u0003]^\\B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\fJ\u000f\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\fJ\u001f\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J!\u00103\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u000101H\u0007¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\bH\u0016¢\u0006\u0004\b5\u0010\fJ\r\u00106\u001a\u00020\b¢\u0006\u0004\b6\u0010\fJ\u0011\u0010:\u001a\u0004\u0018\u000107H\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010\nJ\u000f\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\fJ\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\fJ\u000f\u0010>\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010\fJ\u000f\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010O\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006_"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelper;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "layout", "", "initCapsuleLayout", "(Landroid/view/ViewGroup;)V", "invalidateCapsuleLayout", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/TranslateCapsuleListener;", "listener", "setTranslateCapsuleListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/TranslateCapsuleListener;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl$TranslateCapsuleDelegate;", "delegate", "setTranslateCapsuleDelegate", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl$TranslateCapsuleDelegate;)V", "", "samsungAccountClientId", "appName", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;", "launcher", "setTranslationOnboarding", "(Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelper$CapsuleListener;", "setCapsuleListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelper$CapsuleListener;)V", "Landroid/app/PendingIntent;", "pendingIntent", "setPendingIntent", "(Landroid/app/PendingIntent;)V", "", CaptureRoutineContract.Tool.PARAM_ENABLED, "setViewTableEnabled", "(Z)V", "dismissViewTable", "turnOffTranslate", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "data", "addActionCapsule", "(Landroid/net/Uri;Lzc/q;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "textData", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;", "imageTranslator", "initCapsules", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;)V", "onConfigurationChanged", "clearCapsuleLayout", "", "getCapsuleLayoutTopOnScreen$deepsky_sdk_textextraction_9_5_40_release", "()Ljava/lang/Integer;", "getCapsuleLayoutTopOnScreen", "initLayout", "drawCapsules", "setClientCapsuleLayoutVisibility", "removeAllViews", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/CapsuleColor;", "getDefaultCapsuleTheme", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/CapsuleColor;", "Landroid/content/Context;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleManager;", "capsuleManager", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleManager;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleFactory;", "capsuleFactory", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleFactory;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleViewFactory;", "capsuleViewFactory", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleViewFactory;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleRenderer;", "capsuleRenderer", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleRenderer;", "clientCapsuleLayout", "Landroid/view/ViewGroup;", "Landroid/widget/LinearLayout;", "capsuleLayout", "Landroid/widget/LinearLayout;", "isCapsuleLayoutVisible", "Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl$CapsuleState;", "capsuleState", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl$CapsuleState;", "Lkotlinx/coroutines/Job;", "drawingJob", "Lkotlinx/coroutines/Job;", "Companion", "CapsuleState", "TranslateCapsuleDelegate", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class CapsuleHelperImpl implements CapsuleHelper {
    private final CapsuleFactory capsuleFactory;
    private LinearLayout capsuleLayout;
    private final CapsuleManager capsuleManager;
    private final CapsuleRenderer capsuleRenderer;
    private CapsuleState capsuleState;
    private final CapsuleViewFactory capsuleViewFactory;
    private ViewGroup clientCapsuleLayout;
    private final Context context;
    private Job drawingJob;
    private boolean isCapsuleLayoutVisible;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl$CapsuleState;", "", "<init>", "(Ljava/lang/String;I)V", "SHOWN", "HIDDEN", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public enum CapsuleState {
        SHOWN,
        HIDDEN;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
    }

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl$TranslateCapsuleDelegate;", "", "onTranslateOn", "", "onTranslateOff", "onOnboardingWaiting", "isWaiting", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface TranslateCapsuleDelegate {
        void onOnboardingWaiting(boolean isWaiting);

        void onTranslateOff();

        void onTranslateOn();
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelperImpl$invalidateCapsuleLayout$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelperImpl$invalidateCapsuleLayout$1", m18691f = "CapsuleHelperImpl.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C21651 extends AbstractC9534h implements Function2 {
        int label;

        public C21651(Continuation<? super C21651> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CapsuleHelperImpl.this.new C21651(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            CapsuleHelperImpl.this.removeAllViews();
            CapsuleHelperImpl.this.drawCapsules();
            LibLogger.m5341d("CapsuleHelper", "capsule drawing success");
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21651) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    public CapsuleHelperImpl(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        CapsuleManager capsuleManager = new CapsuleManager(context);
        this.capsuleManager = capsuleManager;
        this.capsuleFactory = new CapsuleFactory(context, capsuleManager);
        CapsuleViewFactory capsuleViewFactory = new CapsuleViewFactory(context, getDefaultCapsuleTheme());
        this.capsuleViewFactory = capsuleViewFactory;
        CapsuleRenderer capsuleRenderer = new CapsuleRenderer(capsuleViewFactory);
        this.capsuleRenderer = capsuleRenderer;
        this.isCapsuleLayoutVisible = true;
        this.capsuleState = CapsuleState.HIDDEN;
        capsuleManager.registerListener(capsuleRenderer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawCapsules() {
        if (!this.isCapsuleLayoutVisible || this.capsuleState == CapsuleState.HIDDEN) {
            LibLogger.m5341d("CapsuleHelper", "drawCapsules - capsule layout is not visible");
            return;
        }
        LinearLayout linearLayout = this.capsuleLayout;
        if (linearLayout != null) {
            this.capsuleRenderer.drawCapsules(this.capsuleManager.getArrangedCapsuleList(), linearLayout);
            setClientCapsuleLayoutVisibility();
        }
    }

    private final CapsuleColor getDefaultCapsuleTheme() {
        return new CapsuleColor(this.context.getColor(R$color.capsule_general_background), this.context.getColor(R$color.capsule_general_tint_color), this.context.getColor(R$color.capsule_toggle_on_background), this.context.getColor(R$color.capsule_toggle_on_tint_color), this.context.getColor(R$color.capsule_entity_background), this.context.getColor(R$color.capsule_entity_tint_color), this.context.getColor(R$color.capsule_ripple_background_color));
    }

    private final void initLayout(ViewGroup layout) {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.context).inflate(R$layout.capsule_layout, layout);
        this.clientCapsuleLayout = viewGroup;
        this.capsuleLayout = viewGroup != null ? (LinearLayout) viewGroup.findViewById(R$id.capsule_parent) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeAllViews() {
        LinearLayout linearLayout = this.capsuleLayout;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
    }

    private final void setClientCapsuleLayoutVisibility() {
        if (this.capsuleManager.isEmpty()) {
            LibLogger.m5341d("CapsuleHelper", "CapsuleLayout gone, capsuleContainer empty");
            ViewGroup viewGroup = this.clientCapsuleLayout;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        LibLogger.m5341d("CapsuleHelper", "CapsuleLayout visible: total " + this.capsuleManager.getSize() + " capsules");
        ViewGroup viewGroup2 = this.clientCapsuleLayout;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
        }
    }

    public void addActionCapsule(Uri imageUri, C13113q data) {
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(data, "data");
        if (!PackageHelper.INSTANCE.isPackageExists(this.context, "com.samsung.android.spay")) {
            LibLogger.m5345w("CapsuleHelper", "addActionCapsule ignored since wallet app does not exists");
            return;
        }
        LibLogger.m5344i("CapsuleHelper", "addActionCapsule called");
        AiSuggestionCapsule aiSuggestionCapsuleCreateAiSuggestionCapsule = this.capsuleFactory.createAiSuggestionCapsule(imageUri, data);
        if (aiSuggestionCapsuleCreateAiSuggestionCapsule != null) {
            this.capsuleManager.addCapsule(aiSuggestionCapsuleCreateAiSuggestionCapsule);
            C6237f c6237f = AbstractC0899k0.f3948a;
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new CapsuleHelperImpl$addActionCapsule$1$1(this, null), 3);
        }
    }

    public final void clearCapsuleLayout() {
        removeAllViews();
        this.capsuleState = CapsuleState.HIDDEN;
    }

    public final void dismissViewTable() {
        this.capsuleFactory.dismissViewTable();
    }

    /* JADX INFO: renamed from: getCapsuleLayoutTopOnScreen$deepsky_sdk_textextraction_9_5_40_release */
    public final Integer m5301xfcd9f8cb() {
        LinearLayout linearLayout;
        ViewGroup viewGroup = this.clientCapsuleLayout;
        if (viewGroup == null || (linearLayout = this.capsuleLayout) == null || !viewGroup.isShown() || viewGroup.getHeight() == 0 || linearLayout.getChildCount() == 0) {
            return null;
        }
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        return Integer.valueOf(iArr[1]);
    }

    public void initCapsuleLayout(ViewGroup layout) {
        AbstractC6405j.m14278f(layout, "layout");
        LibLogger.m5344i("CapsuleHelper", "initCapsuleLayout called");
        initLayout(layout);
        this.capsuleManager.clearAllCapsules();
    }

    public final void initCapsules(TextData textData, ImageTranslator imageTranslator) {
        AbstractC6405j.m14278f(textData, "textData");
        if (textData.getOcrData().getBlockList().isEmpty()) {
            LibLogger.m5345w("CapsuleHelper", "initCapsules - blockList is empty");
            return;
        }
        Iterator<T> it = this.capsuleFactory.createCapsules(textData, imageTranslator, this.capsuleManager).iterator();
        while (it.hasNext()) {
            this.capsuleManager.addCapsule((Capsule) it.next());
        }
        this.capsuleState = CapsuleState.SHOWN;
    }

    public void invalidateCapsuleLayout() {
        LibLogger.m5344i("CapsuleHelper", "invalidateCapsuleLayout called");
        C6237f c6237f = AbstractC0899k0.f3948a;
        this.drawingJob = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new C21651(null), 3);
    }

    public void onConfigurationChanged() {
        LibLogger.m5344i("CapsuleHelper", "CapsuleHelper onConfigurationChanged called");
        ViewGroup viewGroup = this.clientCapsuleLayout;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            initLayout(viewGroup);
            drawCapsules();
        }
    }

    public void setCapsuleListener(CapsuleHelper.CapsuleListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.capsuleManager.setCapsuleListener(listener);
    }

    public final void setPendingIntent(PendingIntent pendingIntent) {
        AbstractC6405j.m14278f(pendingIntent, "pendingIntent");
        this.capsuleManager.setSharePendingIntent(pendingIntent);
    }

    public final void setTranslateCapsuleDelegate(TranslateCapsuleDelegate delegate) {
        AbstractC6405j.m14278f(delegate, "delegate");
        this.capsuleManager.setTranslateCapsuleDelegate(delegate);
    }

    public void setTranslateCapsuleListener(TranslateCapsuleListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.capsuleManager.setTranslateCapsuleListener(listener);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelper
    public void setTranslationOnboarding(String samsungAccountClientId, String appName, SamsungAccountLauncher launcher) {
        AbstractC6405j.m14278f(samsungAccountClientId, "samsungAccountClientId");
        AbstractC6405j.m14278f(appName, "appName");
        AbstractC6405j.m14278f(launcher, "launcher");
        this.capsuleManager.setSamsungAccountClientId(samsungAccountClientId);
        this.capsuleManager.setOnboardingAppName(appName);
        this.capsuleManager.setSamsungAccountLauncher(launcher);
    }

    public final void setViewTableEnabled(boolean enabled) {
        this.capsuleFactory.setViewTableEnabled(enabled);
    }

    public void turnOffTranslate() {
        this.capsuleManager.turnOffTranslateCapsule();
    }
}
