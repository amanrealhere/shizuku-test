package com.samsung.android.aidrawing.sketchedit;

import android.widget.Toast;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.saccount.SAccountTokenManager;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.sketchedit.SGEComponent$handleRequestAIDrawing$1$1", m18691f = "SGEComponent.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class SGEComponent$handleRequestAIDrawing$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AIDelegate.ResponseResult f9495e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SGEComponent f9496f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SGEComponent$handleRequestAIDrawing$1$1(AIDelegate.ResponseResult responseResult, SGEComponent sGEComponent, Continuation continuation) {
        super(2, continuation);
        this.f9495e = responseResult;
        this.f9496f = sGEComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SGEComponent$handleRequestAIDrawing$1$1(this.f9495e, this.f9496f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SGEComponent$handleRequestAIDrawing$1$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        String string;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        AIDelegate.ResponseResult responseResult = this.f9495e;
        if (responseResult == null) {
            return null;
        }
        DrawingActivity drawingActivity = this.f9496f.f8397a;
        AIDelegate.ERROR_TYPE error_type = responseResult.errorType;
        switch (error_type == null ? -1 : SGEComponent.WhenMappings.f9494a[error_type.ordinal()]) {
            case 1:
            case 2:
            case 3:
                string = drawingActivity.getString(R.string.ai_drawing_couldnt_complete_toast);
                AbstractC6405j.m14277e(string, "getString(...)");
                break;
            case 4:
                string = drawingActivity.getString(R.string.ai_drawing_couldnt_complete_toast);
                AbstractC6405j.m14277e(string, "getString(...)");
                SAccountTokenManager.f9392a.getClass();
                SAccountTokenManager.m5014t();
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                string = drawingActivity.getString(R.string.ai_drawing_cant_generate_with_this_content_toast);
                AbstractC6405j.m14277e(string, "getString(...)");
                break;
            default:
                string = "";
                break;
        }
        Toast.makeText(drawingActivity, string, 0).show();
        return Unit.f28134a;
    }
}
