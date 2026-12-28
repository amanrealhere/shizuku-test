package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container;

import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarAddToMyCollectionButton;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.TaskParameter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", TaskParameter.FIELD_COMPLETED, ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarContainer$initToolbarContainer$3", m18691f = "ToolbarContainer.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarContainer$initToolbarContainer$3 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ boolean f11264e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ToolbarContainer f11265f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarContainer$initToolbarContainer$3(ToolbarContainer toolbarContainer, Continuation continuation) {
        super(2, continuation);
        this.f11265f = toolbarContainer;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ToolbarContainer$initToolbarContainer$3 toolbarContainer$initToolbarContainer$3 = new ToolbarContainer$initToolbarContainer$3(this.f11265f, continuation);
        toolbarContainer$initToolbarContainer$3.f11264e = ((Boolean) obj).booleanValue();
        return toolbarContainer$initToolbarContainer$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        ToolbarContainer$initToolbarContainer$3 toolbarContainer$initToolbarContainer$3 = (ToolbarContainer$initToolbarContainer$3) create(bool, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        toolbarContainer$initToolbarContainer$3.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        boolean z9 = this.f11264e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        if (z9) {
            ToolbarContainer toolbarContainer = this.f11265f;
            toolbarContainer.f11259d.put(new Integer(ToolbarButtonEnum.ADD_TO_MY_COLLECTION_BUTTON.getPosition()), new ToolbarAddToMyCollectionButton(toolbarContainer.f11256a));
        }
        return Unit.f28134a;
    }
}
