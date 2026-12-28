package com.samsung.android.aidrawing.imagen.delegate;

import com.google.common.util.concurrent.EnumC1736k;
import com.samsung.android.aidrawing.imagen.data.contentdto.ImageToTextDto;
import com.samsung.android.aidrawing.imagen.data.factory.GeminiFactory;
import com.samsung.android.aidrawing.imagen.gemini.GeminiServiceImpl;
import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.aidrawing.imagen.token.GoogleAuthTokenGetter;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import p580yb.AbstractC12787o;
import p580yb.AbstractC12798z;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/aidrawing/imagen/data/resultdto/GeminiResultDto;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate$getSketchDescription$deferred$1", m18691f = "GeminiDelegate.kt", m18692l = {33}, m18693m = "invokeSuspend", m18694v = 1)
final class GeminiDelegate$getSketchDescription$deferred$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ImageToTextDto f9205H;

    /* JADX INFO: renamed from: e */
    public int f9206e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ServerLogger f9207f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ GeminiDelegate f9208s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeminiDelegate$getSketchDescription$deferred$1(ServerLogger serverLogger, GeminiDelegate geminiDelegate, ImageToTextDto imageToTextDto, Continuation continuation) {
        super(2, continuation);
        this.f9207f = serverLogger;
        this.f9208s = geminiDelegate;
        this.f9205H = imageToTextDto;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new GeminiDelegate$getSketchDescription$deferred$1(this.f9207f, this.f9208s, this.f9205H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GeminiDelegate$getSketchDescription$deferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        String str;
        Object objM4965a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9206e;
        GeminiDelegate geminiDelegate = this.f9208s;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            ServerLogger serverLogger = this.f9207f;
            serverLogger.f9294d = "Gemini :: request Captioning..";
            serverLogger.f9293c = System.currentTimeMillis();
            GeminiServiceImpl geminiServiceImpl = geminiDelegate.f9199c;
            GeminiFactory geminiFactory = (GeminiFactory) geminiDelegate.f9198b.getValue();
            geminiFactory.getClass();
            GoogleAuthTokenGetter googleAuthTokenGetter = new GoogleAuthTokenGetter();
            try {
                AbstractC12787o abstractC12787oMo22276k = AbstractC12787o.m22290l(geminiFactory.f9173a.getAssets().open("palmauth/frameworkai-dev-78b16f0af267.json")).mo22276k(AbstractC7333p.m15779i("https://www.googleapis.com/auth/cloud-platform"));
                AbstractC12798z.m22295i(abstractC12787oMo22276k.m22296c(EnumC1736k.INSTANCE));
                str = abstractC12787oMo22276k.m22297d().f47197a;
                AbstractC6405j.m14275c(str);
            } catch (IOException e2) {
                googleAuthTokenGetter.f9314a.m4852c(AbstractC2834b.m8492i("credential fail : ", e2.getMessage()), new Object[0]);
                str = "";
            }
            this.f9206e = 1;
            objM4965a = geminiServiceImpl.m4965a(str, this.f9205H, this);
            if (objM4965a == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            objM4965a = ((Result) obj).f28133a;
        }
        Throwable thM14262a = Result.m14262a(objM4965a);
        if (thM14262a == null) {
            return objM4965a;
        }
        geminiDelegate.f9200d.m4852c(AbstractC2834b.m8492i("Fail: ", thM14262a.getMessage()), new Object[0]);
        return null;
    }
}
