package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12417gd;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm.ChnLMM$inference$1$data$1", m18691f = "ChnLMM.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ChnLMM$inference$1$data$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bitmap f17499e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChnLMM$inference$1$data$1(Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f17499e = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ChnLMM$inference$1$data$1(this.f17499e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ChnLMM$inference$1$data$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ChnLMM.f17489a.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iMax = 100;
        do {
            try {
                byteArrayOutputStream.reset();
                Bitmap bitmap = this.f17499e;
                if (bitmap != null) {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, iMax, byteArrayOutputStream);
                }
                iMax = Math.max(iMax - 3, 0);
                ChnLMM.f17490b.mo6511c("outputStream " + byteArrayOutputStream.size(), new Object[0]);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(byteArrayOutputStream, th2);
                    throw th3;
                }
            }
        } while (byteArrayOutputStream.size() > 1048576);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        AbstractC6405j.m14277e(byteArray, "use(...)");
        return byteArray;
    }
}
