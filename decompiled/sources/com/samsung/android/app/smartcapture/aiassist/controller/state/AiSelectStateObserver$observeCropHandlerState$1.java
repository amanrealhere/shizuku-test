package com.samsung.android.app.smartcapture.aiassist.controller.state;

import android.graphics.RectF;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerState;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeCropHandlerState$1", m18691f = "AiSelectStateObserver.kt", m18692l = {81}, m18693m = "invokeSuspend", m18694v = 1)
final class AiSelectStateObserver$observeCropHandlerState$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f11784e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AiSelectStateObserver f11785f;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeCropHandlerState$1$1 */
    @Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "state", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeCropHandlerState$1$1", m18691f = "AiSelectStateObserver.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C22941 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f11786e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AiSelectStateObserver f11787f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22941(AiSelectStateObserver aiSelectStateObserver, Continuation continuation) {
            super(2, continuation);
            this.f11787f = aiSelectStateObserver;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            C22941 c22941 = new C22941(this.f11787f, continuation);
            c22941.f11786e = obj;
            return c22941;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C22941 c22941 = (C22941) create((CropHandlerState) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c22941.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            CropHandlerState state = (CropHandlerState) this.f11786e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            AiSelectStateHandler aiSelectStateHandler = this.f11787f.f11783j;
            if (aiSelectStateHandler != null) {
                CropBoundaryHolder cropBoundaryHolder = aiSelectStateHandler.f11767i;
                AbstractC6405j.m14278f(state, "state");
                CropHandlerViewController cropHandlerViewController = aiSelectStateHandler.f11766h;
                if (cropHandlerViewController != null) {
                    if (state instanceof CropHandlerState.Init) {
                        cropHandlerViewController.m5906j();
                        cropHandlerViewController.f11691p = false;
                        cropHandlerViewController.m5901c();
                    } else if (state instanceof CropHandlerState.ShowCropHandlerView) {
                        cropHandlerViewController.m5904h();
                    } else if (state instanceof CropHandlerState.HideCropHandlerView) {
                        cropHandlerViewController.m5901c();
                    } else if (state instanceof CropHandlerState.SetCropBoundaryArea) {
                        CropHandlerState.SetCropBoundaryArea setCropBoundaryArea = (CropHandlerState.SetCropBoundaryArea) state;
                        RectF rectF = setCropBoundaryArea.f11664a;
                        cropBoundaryHolder.getClass();
                        AbstractC6405j.m14278f(rectF, "<set-?>");
                        cropBoundaryHolder.f11652a = rectF;
                        RectF rectF2 = setCropBoundaryArea.f11665b;
                        AbstractC6405j.m14278f(rectF2, "<set-?>");
                        cropBoundaryHolder.f11653b = rectF2;
                    } else {
                        if (!(state instanceof CropHandlerState.None)) {
                            throw new C0436e0(7);
                        }
                        if (cropHandlerViewController.f11689n != 0) {
                            cropHandlerViewController.f11689n = 0;
                        }
                    }
                }
            }
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSelectStateObserver$observeCropHandlerState$1(AiSelectStateObserver aiSelectStateObserver, Continuation continuation) {
        super(2, continuation);
        this.f11785f = aiSelectStateObserver;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiSelectStateObserver$observeCropHandlerState$1(this.f11785f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AiSelectStateObserver$observeCropHandlerState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f11784e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            AiSelectStateObserver aiSelectStateObserver = this.f11785f;
            C4410q1 c4410q1 = aiSelectStateObserver.f11778e.f11704c;
            C22941 c22941 = new C22941(aiSelectStateObserver, null);
            this.f11784e = 1;
            if (AbstractC4374e1.m11842i(c4410q1, c22941, this) == enumC9174a) {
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
