package com.samsung.android.app.sdk.deepsky.textextraction.capsule;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleManager;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.Prioritized;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.event.CapsuleEvent;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.event.CapsuleUpdateListener;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.event.UnifiedCapsuleListener;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.state.ExpandState;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.state.ToggleState;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.Capsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.CompositeCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.CopyAllCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ShareCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.SimpleCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.SingleActionCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ToggleCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.TranslateCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationOnboarding;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.LockScreenHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.ClipboardUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.SamsungAccountLauncher;
import com.samsung.android.ocr.MOCRLang;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import mu.C7341x;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11726g0;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u0080\u00012\u00020\u0001:\u0002\u0080\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u0015J\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010\u0015J\u000f\u0010,\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010\u0015J\u000f\u0010-\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010\u0015J\u0017\u00100\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\u0006\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020\u000e2\u0006\u00109\u001a\u0002082\u0006\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010>R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\f0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00160B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR$\u0010F\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010M\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010T\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010[\u001a\u0004\u0018\u00010Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R(\u0010c\u001a\b\u0012\u0004\u0012\u00020b0a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR$\u0010i\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR$\u0010o\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010j\u001a\u0004\bp\u0010l\"\u0004\bq\u0010nR$\u0010s\u001a\u0004\u0018\u00010r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010y\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\by\u0010\u000b\"\u0004\b{\u0010|R\u0018\u0010~\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007f¨\u0006\u0081\u0001"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleManager;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getSize", "()I", "", "isEmpty", "()Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/Capsule;", "capsule", "", "addCapsule", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/Capsule;)V", "", "getArrangedCapsuleList", "()Ljava/util/List;", "clearAllCapsules", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/CapsuleUpdateListener;", "listener", "registerListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/CapsuleUpdateListener;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/CapsuleEvent;", "event", "onCapsuleEvent", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/CapsuleEvent;)V", "turnOffTranslateCapsule", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/CapsuleEvent$OnClick;", "onClickEvent", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/CapsuleEvent$OnClick;)V", "", "text", "Landroid/content/Intent;", "createShareIntent", "(Ljava/lang/String;)Landroid/content/Intent;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/CapsuleEvent$OnToggled;", "onToggleEvent", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/CapsuleEvent$OnToggled;)V", "onTranslateEvent", "startTranslateWithOnboarding", "cancelOnboarding", "notifyTranslateOn", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ToggleCapsule;", "turnedOnCapsule", "turnOffOtherCapsules", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ToggleCapsule;)V", "other", "turnOffIfToggleOn", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ToggleCapsule;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/Capsule;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/CapsuleEvent$OnExpanded;", "onExpandedEvent", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/CapsuleEvent$OnExpanded;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ExpandableCapsule;", "expandedCapsule", "collapseOtherCapsules", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ExpandableCapsule;)V", "collapseIfExpanded", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ExpandableCapsule;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/Capsule;)V", "Landroid/content/Context;", "", "capsuleMap", "Ljava/util/Map;", "", "updateListeners", "Ljava/util/List;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelper$CapsuleListener;", "capsuleListener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelper$CapsuleListener;", "getCapsuleListener", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelper$CapsuleListener;", "setCapsuleListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelper$CapsuleListener;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/TranslateCapsuleListener;", "translateCapsuleListener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/TranslateCapsuleListener;", "getTranslateCapsuleListener", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/TranslateCapsuleListener;", "setTranslateCapsuleListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/TranslateCapsuleListener;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl$TranslateCapsuleDelegate;", "translateCapsuleDelegate", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl$TranslateCapsuleDelegate;", "getTranslateCapsuleDelegate", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl$TranslateCapsuleDelegate;", "setTranslateCapsuleDelegate", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl$TranslateCapsuleDelegate;)V", "Landroid/app/PendingIntent;", "sharePendingIntent", "Landroid/app/PendingIntent;", "getSharePendingIntent", "()Landroid/app/PendingIntent;", "setSharePendingIntent", "(Landroid/app/PendingIntent;)V", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "ignoredActionTypes", "Ljava/util/Set;", "getIgnoredActionTypes", "()Ljava/util/Set;", "setIgnoredActionTypes", "(Ljava/util/Set;)V", "samsungAccountClientId", "Ljava/lang/String;", "getSamsungAccountClientId", "()Ljava/lang/String;", "setSamsungAccountClientId", "(Ljava/lang/String;)V", "onboardingAppName", "getOnboardingAppName", "setOnboardingAppName", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;", "samsungAccountLauncher", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;", "getSamsungAccountLauncher", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;", "setSamsungAccountLauncher", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;)V", "isDefaultOnboardingEnabled", "Z", "setDefaultOnboardingEnabled", "(Z)V", "Lkotlinx/coroutines/Job;", "onboardingJob", "Lkotlinx/coroutines/Job;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class CapsuleManager implements UnifiedCapsuleListener {
    private CapsuleHelper.CapsuleListener capsuleListener;
    private final Map<String, Capsule> capsuleMap;
    private final Context context;
    private Set<? extends CapsuleActionType> ignoredActionTypes;
    private boolean isDefaultOnboardingEnabled;
    private String onboardingAppName;
    private Job onboardingJob;
    private String samsungAccountClientId;
    private SamsungAccountLauncher samsungAccountLauncher;
    private PendingIntent sharePendingIntent;
    private CapsuleHelperImpl.TranslateCapsuleDelegate translateCapsuleDelegate;
    private TranslateCapsuleListener translateCapsuleListener;
    private final List<CapsuleUpdateListener> updateListeners;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleManager$startTranslateWithOnboarding$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleManager$startTranslateWithOnboarding$1", m18691f = "CapsuleManager.kt", m18692l = {MOCRLang.ARMENIAN}, m18693m = "invokeSuspend")
    public static final class C21681 extends AbstractC9534h implements Function2 {
        final /* synthetic */ String $appName;
        final /* synthetic */ String $clientId;
        final /* synthetic */ SamsungAccountLauncher $launcher;
        int label;
        final /* synthetic */ CapsuleManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21681(String str, String str2, SamsungAccountLauncher samsungAccountLauncher, CapsuleManager capsuleManager, Continuation<? super C21681> continuation) {
            super(2, continuation);
            this.$clientId = str;
            this.$appName = str2;
            this.$launcher = samsungAccountLauncher;
            this.this$0 = capsuleManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(CapsuleManager capsuleManager, boolean z9) {
            CapsuleHelperImpl.TranslateCapsuleDelegate translateCapsuleDelegate = capsuleManager.getTranslateCapsuleDelegate();
            if (translateCapsuleDelegate != null) {
                translateCapsuleDelegate.onOnboardingWaiting(z9);
            }
            return Unit.f28134a;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21681(this.$clientId, this.$appName, this.$launcher, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005d  */
        /* JADX WARN: Code duplicated, block: B:23:0x0068  */
        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C21681 c21681;
            boolean zBooleanValue;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                if (this.$clientId == null || this.$appName == null || this.$launcher == null) {
                    c21681 = this;
                    LibLogger.m5342e("CapsuleManager", "translation is not allowed: setTranslationOnboarding is not called");
                    zBooleanValue = false;
                } else {
                    TranslationOnboarding translationOnboarding = TranslationOnboarding.INSTANCE;
                    Context context = this.this$0.context;
                    String str = this.$clientId;
                    String str2 = this.$appName;
                    SamsungAccountLauncher samsungAccountLauncher = this.$launcher;
                    final CapsuleManager capsuleManager = this.this$0;
                    Function1 function1 = new Function1() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.capsule.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return CapsuleManager.C21681.invokeSuspend$lambda$0(capsuleManager, ((Boolean) obj2).booleanValue());
                        }
                    };
                    this.label = 1;
                    c21681 = this;
                    obj = translationOnboarding.run(context, str, str2, samsungAccountLauncher, function1, c21681);
                    if (obj == enumC9174a) {
                        return enumC9174a;
                    }
                }
                c21681.this$0.onboardingJob = null;
                if (zBooleanValue) {
                    LibLogger.m5344i("CapsuleManager", "translation onboarding is completed");
                    c21681.this$0.notifyTranslateOn();
                } else {
                    LibLogger.m5344i("CapsuleManager", "translation onboarding is not completed, turn off the translate capsule");
                    c21681.this$0.turnOffTranslateCapsule();
                }
                return Unit.f28134a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            c21681 = this;
            zBooleanValue = ((Boolean) obj).booleanValue();
            c21681.this$0.onboardingJob = null;
            if (zBooleanValue) {
                LibLogger.m5344i("CapsuleManager", "translation onboarding is completed");
                c21681.this$0.notifyTranslateOn();
            } else {
                LibLogger.m5344i("CapsuleManager", "translation onboarding is not completed, turn off the translate capsule");
                c21681.this$0.turnOffTranslateCapsule();
            }
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21681) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    public CapsuleManager(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        this.capsuleMap = new LinkedHashMap();
        this.updateListeners = new ArrayList();
        this.ignoredActionTypes = C7341x.f30923a;
        this.isDefaultOnboardingEnabled = true;
    }

    private final void cancelOnboarding() {
        Job job = this.onboardingJob;
        if (job != null) {
            LibLogger.m5344i("CapsuleManager", "translation onboarding is cancelled");
            job.mo2419e(null);
        }
        this.onboardingJob = null;
    }

    private final void collapseIfExpanded(ExpandableCapsule expandedCapsule, Capsule other) {
        if (other instanceof ExpandableCapsule) {
            ExpandableCapsule expandableCapsule = (ExpandableCapsule) other;
            if (AbstractC6405j.m14274b(expandableCapsule.getId(), expandedCapsule.getId()) || !AbstractC6405j.m14274b(expandableCapsule.getCurrentState(), ExpandState.Expanded.INSTANCE)) {
                return;
            }
            expandableCapsule.collapse();
        }
    }

    private final void collapseOtherCapsules(ExpandableCapsule expandedCapsule) {
        Iterator<T> it = this.capsuleMap.values().iterator();
        while (it.hasNext()) {
            collapseIfExpanded(expandedCapsule, (Capsule) it.next());
        }
    }

    private final Intent createShareIntent(String text) {
        Intent intentCreateChooser;
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.removeExtra("android.intent.extra.TEXT");
        intent.putExtra("android.intent.extra.TEXT", text);
        PendingIntent pendingIntent = this.sharePendingIntent;
        if (pendingIntent == null || !(this.context instanceof Activity)) {
            intentCreateChooser = Intent.createChooser(intent, null);
        } else {
            intentCreateChooser = Intent.createChooser(intent, null, pendingIntent != null ? pendingIntent.getIntentSender() : null);
        }
        intentCreateChooser.setFlags(268435456);
        return intentCreateChooser;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyTranslateOn() {
        CapsuleHelperImpl.TranslateCapsuleDelegate translateCapsuleDelegate = this.translateCapsuleDelegate;
        if (translateCapsuleDelegate != null) {
            translateCapsuleDelegate.onTranslateOn();
        }
        TranslateCapsuleListener translateCapsuleListener = this.translateCapsuleListener;
        if (translateCapsuleListener != null) {
            translateCapsuleListener.onTranslateOn();
        }
    }

    private final void onClickEvent(final CapsuleEvent.OnClick event) {
        CapsuleHelper.CapsuleListener capsuleListener = this.capsuleListener;
        if (capsuleListener != null) {
            capsuleListener.onClick(event.getCapsule().getActionType());
        }
        LibLogger.m5344i("CapsuleManager", "onClick " + event.getCapsule().getActionType());
        SimpleCapsule capsule = event.getCapsule();
        if (capsule instanceof CopyAllCapsule) {
            final int i11 = 0;
            LockScreenHelper.requestDismissKeyguard$default(LockScreenHelper.INSTANCE, this.context, new Function0(this) { // from class: xf.d

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ CapsuleManager f45801b;

                {
                    this.f45801b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i11) {
                        case 0:
                            return CapsuleManager.onClickEvent$lambda$8(this.f45801b, event);
                        default:
                            return CapsuleManager.onClickEvent$lambda$10(this.f45801b, event);
                    }
                }
            }, null, 4, null);
        } else if (capsule instanceof ShareCapsule) {
            final int i12 = 1;
            LockScreenHelper.requestDismissKeyguard$default(LockScreenHelper.INSTANCE, this.context, new Function0(this) { // from class: xf.d

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ CapsuleManager f45801b;

                {
                    this.f45801b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i12) {
                        case 0:
                            return CapsuleManager.onClickEvent$lambda$8(this.f45801b, event);
                        default:
                            return CapsuleManager.onClickEvent$lambda$10(this.f45801b, event);
                    }
                }
            }, null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClickEvent$lambda$10(CapsuleManager capsuleManager, CapsuleEvent.OnClick onClick) {
        Intent intentCreateShareIntent = capsuleManager.createShareIntent(((ShareCapsule) onClick.getCapsule()).getText());
        intentCreateShareIntent.setFlags(capsuleManager.context instanceof Activity ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 268435456);
        capsuleManager.context.startActivity(intentCreateShareIntent);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClickEvent$lambda$8(CapsuleManager capsuleManager, CapsuleEvent.OnClick onClick) {
        ClipboardUtil.INSTANCE.copyClipboard(capsuleManager.context, ((CopyAllCapsule) onClick.getCapsule()).getText());
        return Unit.f28134a;
    }

    private final void onExpandedEvent(CapsuleEvent.OnExpanded event) {
        event.getCapsule().setCurrentState(event.getState());
        ExpandState state = event.getState();
        if (state instanceof ExpandState.Expanded) {
            collapseOtherCapsules(event.getCapsule());
        } else if (!(state instanceof ExpandState.Collapsed)) {
            throw new C0436e0(7);
        }
    }

    private final void onToggleEvent(CapsuleEvent.OnToggled event) {
        event.getCapsule().setCurrentState(event.getState());
        ToggleState state = event.getState();
        if (state instanceof ToggleState.C2170On) {
            CapsuleHelper.CapsuleListener capsuleListener = this.capsuleListener;
            if (capsuleListener != null) {
                capsuleListener.onClick(event.getCapsule().getActionType());
            }
            LibLogger.m5344i("CapsuleManager", "onToggleOn " + event.getCapsule().getActionType());
            turnOffOtherCapsules(event.getCapsule());
        } else {
            if (!(state instanceof ToggleState.Off)) {
                throw new C0436e0(7);
            }
            LibLogger.m5344i("CapsuleManager", "onToggleOff " + event.getCapsule().getActionType());
        }
        if (event.getCapsule() instanceof TranslateCapsule) {
            onTranslateEvent(event);
        }
    }

    private final void onTranslateEvent(CapsuleEvent.OnToggled event) {
        ToggleState state = event.getState();
        if (state instanceof ToggleState.C2170On) {
            final int i11 = 0;
            final int i12 = 1;
            LockScreenHelper.INSTANCE.requestDismissKeyguard(this.context, new Function0(this) { // from class: xf.e

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ CapsuleManager f45804b;

                {
                    this.f45804b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i13 = i11;
                    CapsuleManager capsuleManager = this.f45804b;
                    switch (i13) {
                        case 0:
                            return CapsuleManager.onTranslateEvent$lambda$13(capsuleManager);
                        default:
                            return CapsuleManager.onTranslateEvent$lambda$14(capsuleManager);
                    }
                }
            }, new Function0(this) { // from class: xf.e

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ CapsuleManager f45804b;

                {
                    this.f45804b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i13 = i12;
                    CapsuleManager capsuleManager = this.f45804b;
                    switch (i13) {
                        case 0:
                            return CapsuleManager.onTranslateEvent$lambda$13(capsuleManager);
                        default:
                            return CapsuleManager.onTranslateEvent$lambda$14(capsuleManager);
                    }
                }
            });
        } else {
            if (!(state instanceof ToggleState.Off)) {
                throw new C0436e0(7);
            }
            cancelOnboarding();
            CapsuleHelperImpl.TranslateCapsuleDelegate translateCapsuleDelegate = this.translateCapsuleDelegate;
            if (translateCapsuleDelegate != null) {
                translateCapsuleDelegate.onTranslateOff();
            }
            TranslateCapsuleListener translateCapsuleListener = this.translateCapsuleListener;
            if (translateCapsuleListener != null) {
                translateCapsuleListener.onTranslateOff();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onTranslateEvent$lambda$13(CapsuleManager capsuleManager) {
        capsuleManager.startTranslateWithOnboarding();
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onTranslateEvent$lambda$14(CapsuleManager capsuleManager) {
        capsuleManager.turnOffTranslateCapsule();
        return Unit.f28134a;
    }

    private final void startTranslateWithOnboarding() {
        if (!TranslationOnboarding.INSTANCE.isRequired()) {
            notifyTranslateOn();
            return;
        }
        if (!this.isDefaultOnboardingEnabled) {
            LibLogger.m5344i("CapsuleManager", "translation starts without the default onboarding, the application handles it");
            notifyTranslateOn();
            return;
        }
        cancelOnboarding();
        String str = this.samsungAccountClientId;
        String str2 = this.onboardingAppName;
        SamsungAccountLauncher samsungAccountLauncher = this.samsungAccountLauncher;
        C6237f c6237f = AbstractC0899k0.f3948a;
        this.onboardingJob = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new C21681(str, str2, samsungAccountLauncher, this, null), 3);
    }

    private final void turnOffIfToggleOn(ToggleCapsule turnedOnCapsule, Capsule other) {
        if (other instanceof ToggleCapsule) {
            ToggleCapsule toggleCapsule = (ToggleCapsule) other;
            if (AbstractC6405j.m14274b(toggleCapsule.getId(), turnedOnCapsule.getId()) || !AbstractC6405j.m14274b(toggleCapsule.getCurrentState(), ToggleState.C2170On.INSTANCE)) {
                return;
            }
            toggleCapsule.toggle();
        }
    }

    private final void turnOffOtherCapsules(ToggleCapsule turnedOnCapsule) {
        Iterator<T> it = this.capsuleMap.values().iterator();
        while (it.hasNext()) {
            turnOffIfToggleOn(turnedOnCapsule, (Capsule) it.next());
        }
    }

    public final void addCapsule(Capsule capsule) {
        AbstractC6405j.m14278f(capsule, "capsule");
        if (this.capsuleMap.containsKey(capsule.getId())) {
            LibLogger.m5345w("CapsuleManager", "addCapsule capsule with same id(" + capsule.getId() + ") already exists");
            return;
        }
        if (this.ignoredActionTypes.contains(capsule.getActionType())) {
            LibLogger.m5345w("CapsuleManager", "addCapsule capsuleActionType " + capsule.getActionType() + " is ignored");
            return;
        }
        this.capsuleMap.put(capsule.getId(), capsule);
        LibLogger.m5344i("CapsuleManager", "addCapsule " + capsule.getActionType() + " is added");
        if (!(capsule instanceof ExpandableCapsule)) {
            CapsuleHelper.CapsuleListener capsuleListener = this.capsuleListener;
            if (capsuleListener != null) {
                capsuleListener.onAdd(capsule.getActionType());
                return;
            }
            return;
        }
        CapsuleHelper.CapsuleListener capsuleListener2 = this.capsuleListener;
        if (capsuleListener2 != null) {
            ExpandableCapsule expandableCapsule = (ExpandableCapsule) capsule;
            capsuleListener2.onAddEntity(expandableCapsule.getActionType(), expandableCapsule.getContents().size());
        }
    }

    public final void clearAllCapsules() {
        this.capsuleMap.clear();
    }

    public final List<Capsule> getArrangedCapsuleList() {
        Object next;
        LinkedHashMap linkedHashMapM15646m = AbstractC7313b0.m15646m(this.capsuleMap);
        Collection collectionValues = linkedHashMapM15646m.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Capsule capsule = (Capsule) it.next();
            SingleActionCapsule singleActionCapsule = capsule instanceof SingleActionCapsule ? (SingleActionCapsule) capsule : null;
            if (singleActionCapsule != null) {
                arrayList.add(singleActionCapsule);
            }
        }
        CompositeCapsule compositeCapsule = new CompositeCapsule(null, null, null, null, null, 0, AbstractC7332o.m15754p0(arrayList, new Comparator() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleManager$getArrangedCapsuleList$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t5, T t8) {
                Object obj = (SingleActionCapsule) t8;
                Prioritized prioritized = obj instanceof Prioritized ? (Prioritized) obj : null;
                Integer numValueOf = Integer.valueOf(prioritized != null ? prioritized.getPriority() : 0);
                Object obj2 = (SingleActionCapsule) t5;
                Prioritized prioritized2 = obj2 instanceof Prioritized ? (Prioritized) obj2 : null;
                return AbstractC11726g0.m21021b(numValueOf, Integer.valueOf(prioritized2 != null ? prioritized2.getPriority() : 0));
            }
        }), 63, null);
        linkedHashMapM15646m.put(compositeCapsule.getId(), compositeCapsule);
        Iterator<T> it2 = compositeCapsule.getChildren().iterator();
        while (it2.hasNext()) {
            linkedHashMapM15646m.remove(((Capsule) it2.next()).getId());
        }
        List<Capsule> listM15754p0 = AbstractC7332o.m15754p0(linkedHashMapM15646m.values(), new Comparator() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleManager$getArrangedCapsuleList$$inlined$sortedByDescending$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t5, T t8) {
                Object obj = (Capsule) t8;
                Prioritized prioritized = obj instanceof Prioritized ? (Prioritized) obj : null;
                Integer numValueOf = Integer.valueOf(prioritized != null ? prioritized.getPriority() : 0);
                Object obj2 = (Capsule) t5;
                Prioritized prioritized2 = obj2 instanceof Prioritized ? (Prioritized) obj2 : null;
                return AbstractC11726g0.m21021b(numValueOf, Integer.valueOf(prioritized2 != null ? prioritized2.getPriority() : 0));
            }
        });
        for (Capsule capsule2 : listM15754p0) {
            ExpandableCapsule expandableCapsule = capsule2 instanceof ExpandableCapsule ? (ExpandableCapsule) capsule2 : null;
            if (expandableCapsule != null) {
                expandableCapsule.setCurrentState(ExpandState.Collapsed.INSTANCE);
            }
        }
        Iterator<T> it3 = listM15754p0.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (!(((Capsule) next) instanceof ExpandableCapsule));
        Capsule capsule3 = (Capsule) next;
        ExpandableCapsule expandableCapsule2 = capsule3 instanceof ExpandableCapsule ? (ExpandableCapsule) capsule3 : null;
        if (expandableCapsule2 != null) {
            expandableCapsule2.setCurrentState(ExpandState.Expanded.INSTANCE);
        }
        return listM15754p0;
    }

    public final CapsuleHelper.CapsuleListener getCapsuleListener() {
        return this.capsuleListener;
    }

    public final int getSize() {
        return this.capsuleMap.size();
    }

    public final CapsuleHelperImpl.TranslateCapsuleDelegate getTranslateCapsuleDelegate() {
        return this.translateCapsuleDelegate;
    }

    public final boolean isEmpty() {
        return this.capsuleMap.isEmpty();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.event.UnifiedCapsuleListener
    public void onCapsuleEvent(CapsuleEvent event) {
        AbstractC6405j.m14278f(event, "event");
        if (event instanceof CapsuleEvent.OnClick) {
            onClickEvent((CapsuleEvent.OnClick) event);
        } else if (event instanceof CapsuleEvent.OnToggled) {
            onToggleEvent((CapsuleEvent.OnToggled) event);
        } else {
            if (!(event instanceof CapsuleEvent.OnExpanded)) {
                throw new C0436e0(7);
            }
            onExpandedEvent((CapsuleEvent.OnExpanded) event);
        }
        Iterator<T> it = this.updateListeners.iterator();
        while (it.hasNext()) {
            ((CapsuleUpdateListener) it.next()).onCapsuleUpdate(event);
        }
    }

    public final void registerListener(CapsuleUpdateListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        if (this.updateListeners.contains(listener)) {
            return;
        }
        this.updateListeners.add(listener);
    }

    public final void setCapsuleListener(CapsuleHelper.CapsuleListener capsuleListener) {
        this.capsuleListener = capsuleListener;
    }

    public final void setOnboardingAppName(String str) {
        this.onboardingAppName = str;
    }

    public final void setSamsungAccountClientId(String str) {
        this.samsungAccountClientId = str;
    }

    public final void setSamsungAccountLauncher(SamsungAccountLauncher samsungAccountLauncher) {
        this.samsungAccountLauncher = samsungAccountLauncher;
    }

    public final void setSharePendingIntent(PendingIntent pendingIntent) {
        this.sharePendingIntent = pendingIntent;
    }

    public final void setTranslateCapsuleDelegate(CapsuleHelperImpl.TranslateCapsuleDelegate translateCapsuleDelegate) {
        this.translateCapsuleDelegate = translateCapsuleDelegate;
    }

    public final void setTranslateCapsuleListener(TranslateCapsuleListener translateCapsuleListener) {
        this.translateCapsuleListener = translateCapsuleListener;
    }

    public final void turnOffTranslateCapsule() {
        for (Capsule capsule : this.capsuleMap.values()) {
            if (capsule instanceof TranslateCapsule) {
                TranslateCapsule translateCapsule = (TranslateCapsule) capsule;
                if (AbstractC6405j.m14274b(translateCapsule.getCurrentState(), ToggleState.C2170On.INSTANCE)) {
                    translateCapsule.toggle();
                }
            }
        }
    }
}
