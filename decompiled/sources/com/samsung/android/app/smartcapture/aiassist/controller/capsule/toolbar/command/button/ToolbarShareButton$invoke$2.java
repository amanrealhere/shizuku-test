package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.Context;
import com.samsung.android.app.smartcapture.aiassist.repository.image.Response;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "it", "Lcom/samsung/android/app/smartcapture/aiassist/repository/image/Response;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarShareButton$invoke$2", m18691f = "ToolbarShareButton.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarShareButton$invoke$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ToolbarShareButton f11203e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f11204f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C2paProvenance f11205s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarShareButton$invoke$2(ToolbarShareButton toolbarShareButton, String str, C2paProvenance c2paProvenance, Continuation continuation) {
        super(2, continuation);
        this.f11203e = toolbarShareButton;
        this.f11204f = str;
        this.f11205s = c2paProvenance;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ToolbarShareButton$invoke$2(this.f11203e, this.f11204f, this.f11205s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ToolbarShareButton$invoke$2 toolbarShareButton$invoke$2 = (ToolbarShareButton$invoke$2) create((Response) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        toolbarShareButton$invoke$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        final ToolbarShareButton toolbarShareButton = this.f11203e;
        Context context = toolbarShareButton.f11191b;
        final String str = this.f11204f;
        C2paEmbedder.m6449e(context, str, this.f11205s, new Runnable() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.b
            @Override // java.lang.Runnable
            public final void run() {
                CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new ToolbarShareButton$invoke$2$1$1(toolbarShareButton, str, null)), null, null, 15);
            }
        });
        return Unit.f28134a;
    }
}
