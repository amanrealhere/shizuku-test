package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarCopyButton$invoke$2", m18691f = "ToolbarCopyButton.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarCopyButton$invoke$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ToolbarCopyButton f11131e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f11132f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarCopyButton$invoke$2(ToolbarCopyButton toolbarCopyButton, String str, Continuation continuation) {
        super(2, continuation);
        this.f11131e = toolbarCopyButton;
        this.f11132f = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ToolbarCopyButton$invoke$2(this.f11131e, this.f11132f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        ToolbarCopyButton$invoke$2 toolbarCopyButton$invoke$2 = (ToolbarCopyButton$invoke$2) create(bool, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        toolbarCopyButton$invoke$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        CaptureUtils.m6722g(this.f11131e.f11119b, this.f11132f, false);
        return Unit.f28134a;
    }
}
