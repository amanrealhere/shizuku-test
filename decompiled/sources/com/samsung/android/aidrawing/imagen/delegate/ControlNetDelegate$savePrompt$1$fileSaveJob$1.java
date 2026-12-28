package com.samsung.android.aidrawing.imagen.delegate;

import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imageaction.FileSaveTask;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12417gd;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate$savePrompt$1$fileSaveJob$1", m18691f = "ControlNetDelegate.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ControlNetDelegate$savePrompt$1$fileSaveJob$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ FileSaveTask f9190e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f9191f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetDelegate$savePrompt$1$fileSaveJob$1(FileSaveTask fileSaveTask, String str, Continuation continuation) {
        super(2, continuation);
        this.f9190e = fileSaveTask;
        this.f9191f = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ControlNetDelegate$savePrompt$1$fileSaveJob$1(this.f9190e, this.f9191f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        ControlNetDelegate$savePrompt$1$fileSaveJob$1 controlNetDelegate$savePrompt$1$fileSaveJob$1 = (ControlNetDelegate$savePrompt$1$fileSaveJob$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        controlNetDelegate$savePrompt$1$fileSaveJob$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        FileSaveTask fileSaveTask = this.f9190e;
        LoggerBase loggerBase = fileSaveTask.f8953e;
        String targetText = this.f9191f;
        AbstractC6405j.m14278f(targetText, "targetText");
        String strM4931b = fileSaveTask.m4931b();
        String str = fileSaveTask.f8952d;
        File file = new File(String.valueOf(str != null ? (String) AbstractC12165o.m21661P(strM4931b, new String[]{str}, 6).get(0) : null));
        if (file.exists() || !file.mkdirs()) {
            String strM19442h = AbstractC10177l0.m19442h(file.getPath(), File.separator, "/Prompt.txt");
            try {
                loggerBase.m4850a("executeSavePrompt : ".concat(targetText), new Object[0]);
                String strConcat = targetText.concat("\n");
                RandomAccessFile randomAccessFile = new RandomAccessFile(strM19442h, "rw");
                try {
                    randomAccessFile.seek(randomAccessFile.length());
                    byte[] bytes = strConcat.getBytes(AbstractC12151a.f46090a);
                    AbstractC6405j.m14277e(bytes, "getBytes(...)");
                    randomAccessFile.write(bytes);
                    loggerBase.m4850a("executeSavePrompt : save complete", new Object[0]);
                    randomAccessFile.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(randomAccessFile, th2);
                        throw th3;
                    }
                }
            } catch (Exception unused) {
                loggerBase.m4850a("executeSavePrompt : error", new Object[0]);
            }
        }
        return Unit.f28134a;
    }
}
