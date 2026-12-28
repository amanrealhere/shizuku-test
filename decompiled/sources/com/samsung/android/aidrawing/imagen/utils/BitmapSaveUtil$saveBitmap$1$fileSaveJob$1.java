package com.samsung.android.aidrawing.imagen.utils;

import android.graphics.Bitmap;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imageaction.FileSaveTask;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.utils.BitmapSaveUtil$saveBitmap$1$fileSaveJob$1", m18691f = "BitmapSaveUtil.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class BitmapSaveUtil$saveBitmap$1$fileSaveJob$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f9324H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Bitmap f9325e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f9326f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ FileSaveTask f9327s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BitmapSaveUtil$saveBitmap$1$fileSaveJob$1(Bitmap bitmap, String str, FileSaveTask fileSaveTask, boolean z9, Continuation continuation) {
        super(2, continuation);
        this.f9325e = bitmap;
        this.f9326f = str;
        this.f9327s = fileSaveTask;
        this.f9324H = z9;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new BitmapSaveUtil$saveBitmap$1$fileSaveJob$1(this.f9325e, this.f9326f, this.f9327s, this.f9324H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Exception {
        BitmapSaveUtil$saveBitmap$1$fileSaveJob$1 bitmapSaveUtil$saveBitmap$1$fileSaveJob$1 = (BitmapSaveUtil$saveBitmap$1$fileSaveJob$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        bitmapSaveUtil$saveBitmap$1$fileSaveJob$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Exception {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        LoggerBase loggerBase = BitmapSaveUtil.f9317b;
        Bitmap bitmap = this.f9325e;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean zHasAlpha = bitmap.hasAlpha();
        StringBuilder sbM8502s = AbstractC2834b.m8502s("saveBitmap (", ArcCommonLog.TAG_COMMA, ") fileName=", width, height);
        sbM8502s.append(this.f9326f);
        sbM8502s.append(" hasAlpha=");
        sbM8502s.append(zHasAlpha);
        loggerBase.m4853d(sbM8502s.toString(), new Object[0]);
        this.f9327s.m4930a(this.f9324H);
        return Unit.f28134a;
    }
}
