package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepositoryImpl;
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
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/app/smartcapture/aiassist/repository/image/Response;", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarPinButton$invoke$1", m18691f = "ToolbarPinButton.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarPinButton$invoke$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ImageFileRepositoryImpl f11162e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ToolbarPinButton f11163f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f11164s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarPinButton$invoke$1(ImageFileRepositoryImpl imageFileRepositoryImpl, ToolbarPinButton toolbarPinButton, String str, Continuation continuation) {
        super(2, continuation);
        this.f11162e = imageFileRepositoryImpl;
        this.f11163f = toolbarPinButton;
        this.f11164s = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ToolbarPinButton$invoke$1(this.f11162e, this.f11163f, this.f11164s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ToolbarPinButton$invoke$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        Bitmap bitmap = this.f11163f.f11156i;
        if (bitmap != null) {
            return this.f11162e.m6016d(bitmap, this.f11164s);
        }
        AbstractC6405j.m14283k("targetBitmap");
        throw null;
    }
}
