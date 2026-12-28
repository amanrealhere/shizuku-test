package com.samsung.android.app.smartcapture.aiassist.controller;

import android.content.Context;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.state.GuideViewUiState;
import com.samsung.android.app.smartcapture.aiassist.util.PreferenceUtil;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.ocr.MOCRLang;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p131ey.C4410q1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.AiSelectUiViewModel$showGuideText$1", m18691f = "AiSelectUiViewModel.kt", m18692l = {MOCRLang.TELUGU, 113}, m18693m = "invokeSuspend", m18694v = 1)
final class AiSelectUiViewModel$showGuideText$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f10461e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Context f10462f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ AiSelectUiViewModel f10463s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSelectUiViewModel$showGuideText$1(Context context, AiSelectUiViewModel aiSelectUiViewModel, Continuation continuation) {
        super(2, continuation);
        this.f10462f = context;
        this.f10463s = aiSelectUiViewModel;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiSelectUiViewModel$showGuideText$1(this.f10462f, this.f10463s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AiSelectUiViewModel$showGuideText$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008b A[RETURN] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        int i11;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = this.f10461e;
        Unit unit = Unit.f28134a;
        if (i12 != 0) {
            if (i12 == 1) {
                AbstractC11267qe.m20542b(obj);
                return unit;
            }
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return unit;
        }
        AbstractC11267qe.m20542b(obj);
        PreferenceUtil.f12448a.getClass();
        Context context = this.f10462f;
        boolean zM6102c = PreferenceUtil.m6102c(context);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.ai_select_first_guide_text_margin_start_end);
        AiSelectUiViewModel aiSelectUiViewModel = this.f10463s;
        if (zM6102c) {
            if (Rune.f12996C0) {
                this.f10461e = 2;
                HashMap map = DeviceUtils.f12964a;
                if (!Rune.f13075n) {
                    aiSelectUiViewModel.f10448b.mo6511c("Skip edge tips because this device doesn't support edge.", new Object[0]);
                }
                if (unit == enumC9174a) {
                    return enumC9174a;
                }
            }
            return unit;
        }
        this.f10461e = 1;
        if (DeviceUtils.m6291P()) {
            i11 = R.string.ai_select_guide_text_desktop_first_time;
        } else {
            Rune.f13043a.getClass();
            i11 = Rune.m6387f() ? R.string.ai_select_guide_text_first_time : R.string.ai_select_guide_text_first_time_no_scroll;
        }
        String string = context.getString(i11);
        AbstractC6405j.m14277e(string, "getString(...)");
        C4410q1 c4410q1 = aiSelectUiViewModel.f10450d;
        GuideViewUiState.UpdateText updateText = new GuideViewUiState.UpdateText(string, dimensionPixelSize);
        c4410q1.getClass();
        c4410q1.m11857m(null, updateText);
        if (unit == enumC9174a) {
            return enumC9174a;
        }
        return unit;
    }
}
