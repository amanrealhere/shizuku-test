package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepositoryImpl;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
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
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarCopyButton$invoke$1", m18691f = "ToolbarCopyButton.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarCopyButton$invoke$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C2paProvenance f11127H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ImageFileRepositoryImpl f11128e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ToolbarCopyButton f11129f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f11130s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarCopyButton$invoke$1(ImageFileRepositoryImpl imageFileRepositoryImpl, ToolbarCopyButton toolbarCopyButton, String str, C2paProvenance c2paProvenance, Continuation continuation) {
        super(2, continuation);
        this.f11128e = imageFileRepositoryImpl;
        this.f11129f = toolbarCopyButton;
        this.f11130s = str;
        this.f11127H = c2paProvenance;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ToolbarCopyButton$invoke$1(this.f11128e, this.f11129f, this.f11130s, this.f11127H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ToolbarCopyButton$invoke$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ToolbarCopyButton toolbarCopyButton = this.f11129f;
        Bitmap bitmap = toolbarCopyButton.f11123f;
        if (bitmap == null) {
            AbstractC6405j.m14283k("cropBitmap");
            throw null;
        }
        ImageFileRepositoryImpl imageFileRepositoryImpl = this.f11128e;
        String str = this.f11130s;
        imageFileRepositoryImpl.m6016d(bitmap, str);
        return Boolean.valueOf(C2paEmbedder.m6448c(toolbarCopyButton.f11119b, str, this.f11127H));
    }
}
