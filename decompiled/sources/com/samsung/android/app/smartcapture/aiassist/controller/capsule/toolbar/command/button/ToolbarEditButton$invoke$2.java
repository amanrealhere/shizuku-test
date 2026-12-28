package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.Pair;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.smartcapture.aiassist.repository.image.Response;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", Contract.RESPONSE, "Lcom/samsung/android/app/smartcapture/aiassist/repository/image/Response;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarEditButton$invoke$2", m18691f = "ToolbarEditButton.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarEditButton$invoke$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f11146e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ToolbarEditButton f11147f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f11148s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarEditButton$invoke$2(ToolbarEditButton toolbarEditButton, String str, Continuation continuation) {
        super(2, continuation);
        this.f11147f = toolbarEditButton;
        this.f11148s = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ToolbarEditButton$invoke$2 toolbarEditButton$invoke$2 = new ToolbarEditButton$invoke$2(this.f11147f, this.f11148s, continuation);
        toolbarEditButton$invoke$2.f11146e = obj;
        return toolbarEditButton$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ToolbarEditButton$invoke$2 toolbarEditButton$invoke$2 = (ToolbarEditButton$invoke$2) create((Response) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        toolbarEditButton$invoke$2.invokeSuspend(unit);
        return unit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.Serializable, java.lang.Integer[]] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        ToolbarEditButton toolbarEditButton = this.f11147f;
        LoggerBase loggerBase = toolbarEditButton.f11138g;
        Response response = (Response) this.f11146e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        boolean z9 = response.f12159a;
        Unit unit = Unit.f28134a;
        if (!z9) {
            loggerBase.mo6510b(AbstractC2834b.m8492i("Failed to saveBitmapAsFile, message: ", response.f12160b), new Object[0]);
            return unit;
        }
        Context context = toolbarEditButton.f11133b;
        RectF rectF = toolbarEditButton.f11140i;
        if (rectF == null) {
            AbstractC6405j.m14283k(ImageConst.KEY_BOUNDARY_RECT);
            throw null;
        }
        Rect rectM19436b = AbstractC10177l0.m19436b(rectF);
        Point pointM6350y = DeviceUtils.m6350y(context);
        ?? r11 = {Integer.valueOf(pointM6350y.x), Integer.valueOf(pointM6350y.y)};
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), "com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity");
        intent.setFlags(335544320);
        intent.putExtra("savepath", this.f11148s);
        intent.putExtra("from", "aiselect");
        intent.putExtra("tooltype", "edge");
        intent.putExtra("smartselect_type", "lasso");
        intent.putExtra("startFromEdge", true);
        intent.putExtra("revealBounds", (Serializable) r11);
        intent.putExtra("thumbnailBounds", rectM19436b);
        if (new MultiWindowManagerReflection().m6588q()) {
            Pair pairM6583j = new MultiWindowManagerReflection().m6583j();
            intent.putExtra("windowSize", (Parcelable) pairM6583j.second);
            Object first = pairM6583j.first;
            AbstractC6405j.m14277e(first, "first");
            int iIntValue = ((Number) first).intValue();
            if (iIntValue != -10000) {
                SepWrapper.Intent.m6653a(iIntValue, intent);
            }
        }
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e2) {
            loggerBase.mo6510b(" ScreenWriterActivity ActivityNotFoundException " + e2, new Object[0]);
        }
        Function0 function0 = toolbarEditButton.f11141j;
        if (function0 != null) {
            function0.invoke();
            return unit;
        }
        AbstractC6405j.m14283k("finishToolbarOperationCallback");
        throw null;
    }
}
