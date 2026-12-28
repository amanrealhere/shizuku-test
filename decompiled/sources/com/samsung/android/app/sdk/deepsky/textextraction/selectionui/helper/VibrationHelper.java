package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper;

import android.content.Context;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.VibratorManager;
import android.provider.Settings;
import android.view.HapticFeedbackConstants;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\"\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/VibrationHelper;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "isVibrationEnabled", "()Z", "Landroid/os/VibrationEffect;", "createVibrationEffect", "()Landroid/os/VibrationEffect;", "", "hapticFeedback", "()V", "Landroid/content/Context;", "isLongPress", "Z", "setLongPress", "(Z)V", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class VibrationHelper {
    private static final VibrationAttributes BACKGROUND_VIBRATION_ATTRIBUTES;
    private final Context context;
    private boolean isLongPress;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.VibrationHelper$hapticFeedback$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.VibrationHelper$hapticFeedback$1", m18691f = "VibrationHelper.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C21991 extends AbstractC9534h implements Function2 {
        int label;

        public C21991(Continuation<? super C21991> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VibrationHelper.this.new C21991(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            if (VibrationHelper.this.isVibrationEnabled()) {
                Object systemService = VibrationHelper.this.context.getSystemService("vibrator_manager");
                AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
                ((VibratorManager) systemService).getDefaultVibrator().vibrate(VibrationHelper.this.createVibrationEffect(), VibrationHelper.BACKGROUND_VIBRATION_ATTRIBUTES);
            }
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21991) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    static {
        VibrationAttributes vibrationAttributesBuild = new VibrationAttributes.Builder().setUsage(18).semAddTag("ALLOWED_IN_BACKGROUND_PROCESS").build();
        AbstractC6405j.m14277e(vibrationAttributesBuild, "build(...)");
        BACKGROUND_VIBRATION_ATTRIBUTES = vibrationAttributesBuild;
    }

    public VibrationHelper(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        if (isVibrationEnabled()) {
            return;
        }
        LibLogger.m5345w("VibrationHelper", "Vibration is not enabled");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VibrationEffect createVibrationEffect() {
        VibrationEffect vibrationEffectSemCreateWaveform = VibrationEffect.semCreateWaveform(HapticFeedbackConstants.semGetVibrationIndex(this.isLongPress ? 1 : 41), -1, VibrationEffect.SemMagnitudeType.TYPE_TOUCH);
        AbstractC6405j.m14277e(vibrationEffectSemCreateWaveform, "semCreateWaveform(...)");
        return vibrationEffectSemCreateWaveform;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isVibrationEnabled() {
        return Settings.System.getInt(this.context.getContentResolver(), "haptic_feedback_enabled", 1) == 1;
    }

    public final void hapticFeedback() {
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new C21991(null), 3);
    }

    public final void setLongPress(boolean z9) {
        this.isLongPress = z9;
    }
}
