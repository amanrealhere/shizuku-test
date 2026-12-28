package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.smartcapture.aiassist.repository.image.Response;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", Contract.RESPONSE, "Lcom/samsung/android/app/smartcapture/aiassist/repository/image/Response;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarPinButton$invoke$2", m18691f = "ToolbarPinButton.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarPinButton$invoke$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ float f11165H;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f11166e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ToolbarPinButton f11167f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f11168s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarPinButton$invoke$2(ToolbarPinButton toolbarPinButton, String str, float f11, Continuation continuation) {
        super(2, continuation);
        this.f11167f = toolbarPinButton;
        this.f11168s = str;
        this.f11165H = f11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ToolbarPinButton$invoke$2 toolbarPinButton$invoke$2 = new ToolbarPinButton$invoke$2(this.f11167f, this.f11168s, this.f11165H, continuation);
        toolbarPinButton$invoke$2.f11166e = obj;
        return toolbarPinButton$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ToolbarPinButton$invoke$2 toolbarPinButton$invoke$2 = (ToolbarPinButton$invoke$2) create((Response) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        toolbarPinButton$invoke$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        String packageName;
        String strM6281F;
        ToolbarPinButton toolbarPinButton = this.f11167f;
        LoggerBase loggerBase = toolbarPinButton.f11159l;
        Response response = (Response) this.f11166e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        boolean z9 = response.f12159a;
        Unit unit = Unit.f28134a;
        if (!z9) {
            loggerBase.mo6510b(AbstractC2834b.m8492i("Failed to saveBitmapAsFile, message: ", response.f12160b), new Object[0]);
            return unit;
        }
        boolean z11 = toolbarPinButton.f11155h;
        SmartClipDataExtractor.WebData webData = toolbarPinButton.f11161n;
        Context context = toolbarPinButton.f11149b;
        Bundle bundle = new Bundle();
        Intent intent = new Intent();
        if (z11) {
            Rect rect = toolbarPinButton.f11157j;
            if (rect == null) {
                AbstractC6405j.m14283k("objectCaptureItemBoundary");
                throw null;
            }
            rect.left += AbstractC10177l0.m19436b(toolbarPinButton.m5793i()).left;
            rect.top += AbstractC10177l0.m19436b(toolbarPinButton.m5793i()).top;
            rect.right += AbstractC10177l0.m19436b(toolbarPinButton.m5793i()).left;
            rect.bottom += AbstractC10177l0.m19436b(toolbarPinButton.m5793i()).top;
            bundle.putParcelable("cropRect", rect);
            intent.putExtra("startX", rect.left);
            intent.putExtra("startY", rect.top);
        } else {
            RectF rectFM5793i = toolbarPinButton.m5793i();
            Rect rect2 = new Rect();
            rectFM5793i.roundOut(rect2);
            bundle.putParcelable("cropRect", rect2);
            intent.putExtra("startX", toolbarPinButton.m5793i().left);
            intent.putExtra("startY", toolbarPinButton.m5793i().top);
        }
        if (webData != null) {
            bundle.putParcelable("webData", webData);
        }
        intent.putExtra("savedFilePath", this.f11168s);
        intent.putExtra("fromPreview", false);
        intent.putExtra("resizeScaleRate", this.f11165H);
        intent.putExtra("isGif", false);
        ComponentName componentNameM6278C = DeviceUtils.m6278C(context);
        if (componentNameM6278C != null && (packageName = componentNameM6278C.getPackageName()) != null && (strM6281F = DeviceUtils.m6281F(context, packageName)) != null) {
            bundle.putString("topApplication", strM6281F);
        }
        bundle.putInt("displayId", context.getDisplay().getDisplayId());
        intent.putExtra("isMultiWindow", new MultiWindowManagerReflection().m6590t() || MultiWindowManagerReflection.m6580s());
        intent.putExtras(bundle);
        intent.setClassName(context.getPackageName(), "com.samsung.android.app.smartcapture.pinscreen.pin.PinUiService");
        int iM6330o = DeviceUtils.m6330o(context);
        loggerBase.mo6511c(AbstractC8471a.m17545f(iM6330o, "focusedUserId : "), new Object[0]);
        SepWrapper.Context.m6648b(context, intent, SepWrapper.UserHandle.m6673b(iM6330o));
        Function0 function0 = toolbarPinButton.f11158k;
        if (function0 != null) {
            function0.invoke();
            return unit;
        }
        AbstractC6405j.m14283k("finishToolbarOperationCallback");
        throw null;
    }
}
