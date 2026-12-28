package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepositoryImpl;
import com.samsung.android.app.smartcapture.aiassist.util.InvisibleWatermarkEmbedder;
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
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarShareButton$invoke$1", m18691f = "ToolbarShareButton.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarShareButton$invoke$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f11199H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bitmap f11200e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ToolbarShareButton f11201f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ImageFileRepositoryImpl f11202s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarShareButton$invoke$1(Bitmap bitmap, ToolbarShareButton toolbarShareButton, ImageFileRepositoryImpl imageFileRepositoryImpl, String str, Continuation continuation) {
        super(2, continuation);
        this.f11200e = bitmap;
        this.f11201f = toolbarShareButton;
        this.f11202s = imageFileRepositoryImpl;
        this.f11199H = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ToolbarShareButton$invoke$1(this.f11200e, this.f11201f, this.f11202s, this.f11199H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ToolbarShareButton$invoke$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ToolbarShareButton toolbarShareButton = this.f11201f;
        Bitmap bitmap = this.f11200e;
        if (bitmap != null) {
            Bitmap bitmapM6093a = InvisibleWatermarkEmbedder.f12438a.m6093a(toolbarShareButton.f11191b, bitmap);
            if (bitmapM6093a != null) {
                bitmap = bitmapM6093a;
            }
        } else {
            bitmap = toolbarShareButton.f11196g;
            if (bitmap == null) {
                AbstractC6405j.m14283k("cropBitmap");
                throw null;
            }
        }
        return this.f11202s.m6016d(bitmap, this.f11199H);
    }
}
