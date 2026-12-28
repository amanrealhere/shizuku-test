package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.Context;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngineExtKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarSaveButton$classifyAndSaveScreenshot$1", m18691f = "ToolbarSaveButton.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarSaveButton$classifyAndSaveScreenshot$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ToolbarSaveButton f11178e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f11179f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarSaveButton$classifyAndSaveScreenshot$1(ToolbarSaveButton toolbarSaveButton, String str, Continuation continuation) {
        super(2, continuation);
        this.f11178e = toolbarSaveButton;
        this.f11179f = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ToolbarSaveButton$classifyAndSaveScreenshot$1(this.f11178e, this.f11179f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ToolbarSaveButton$classifyAndSaveScreenshot$1 toolbarSaveButton$classifyAndSaveScreenshot$1 = (ToolbarSaveButton$classifyAndSaveScreenshot$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        toolbarSaveButton$classifyAndSaveScreenshot$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ToolbarSaveButton toolbarSaveButton = this.f11178e;
        Uri uriM6432b = MediaUtils.m6432b(toolbarSaveButton.f11169b, this.f11179f);
        ScreenAiEngine screenAiEngine = ScreenAiEngine.f16395a;
        Context context = toolbarSaveButton.f11169b;
        AbstractC6405j.m14275c(uriM6432b);
        ScreenAiEngineExtKt.m7823c(screenAiEngine, toolbarSaveButton.f11169b, uriM6432b, ScreenAiEngineExtKt.m7821a(screenAiEngine, context, uriM6432b, null, true));
        return Unit.f28134a;
    }
}
