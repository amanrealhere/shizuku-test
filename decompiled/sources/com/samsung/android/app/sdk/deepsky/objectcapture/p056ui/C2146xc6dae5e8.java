package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCaptureDrawHelperImpl$createSourceImageUriForDesignStudio$filePath$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.objectcapture.ui.ObjectCaptureDrawHelperImpl$createSourceImageUriForDesignStudio$filePath$1", m18691f = "ObjectCaptureDrawHelperImpl.kt", m18692l = {}, m18693m = "invokeSuspend")
public final class C2146xc6dae5e8 extends AbstractC9534h implements Function2 {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ ToolbarMenuManager $manager;
    final /* synthetic */ Uri $sourceUri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2146xc6dae5e8(ToolbarMenuManager toolbarMenuManager, Bitmap bitmap, Uri uri, Continuation<? super C2146xc6dae5e8> continuation) {
        super(2, continuation);
        this.$manager = toolbarMenuManager;
        this.$bitmap = bitmap;
        this.$sourceUri = uri;
    }

    @Override // su.AbstractC9527a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2146xc6dae5e8(this.$manager, this.$bitmap, this.$sourceUri, continuation);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC11267qe.m20542b(obj);
        return this.$manager.writeClippedImage(this.$bitmap, this.$sourceUri);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((C2146xc6dae5e8) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }
}
