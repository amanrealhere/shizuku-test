package com.samsung.android.aidrawing.scs;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.aidrawing.imagen.prompt.StyleRepository;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.visual.ImageEditorParam;
import com.samsung.android.sdk.scs.p071ai.visual.ImageEditorResult;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageEditorConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import ng.C7548a;
import p021ay.C0884f0;
import p522w9.AbstractC11267qe;
import p546xa.C11991n0;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.scs.ScsService$sketchToImage$1", m18691f = "ScsService.kt", m18692l = {HeicXMPComposer.HEIC_SEF_XMP_PADDING}, m18693m = "invokeSuspend", m18694v = 1)
final class ScsService$sketchToImage$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f9421H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ ScsService f9422L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C0884f0 f9423M;

    /* JADX INFO: renamed from: e */
    public ServerLogger f9424e;

    /* JADX INFO: renamed from: f */
    public String f9425f;

    /* JADX INFO: renamed from: s */
    public ImageEditorParam.BitmapBuilder f9426s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScsService$sketchToImage$1(ScsService scsService, C0884f0 c0884f0, Continuation continuation) {
        super(2, continuation);
        this.f9422L = scsService;
        this.f9423M = c0884f0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScsService$sketchToImage$1(this.f9422L, this.f9423M, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScsService$sketchToImage$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ServerLogger serverLogger;
        String str;
        ImageEditorParam.BitmapBuilder bitmapBuilder;
        ScsService scsService = this.f9422L;
        LoggerBase loggerBase = scsService.f9415b;
        StyleRepository styleRepository = scsService.f9417d;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9421H;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            ServerLogger serverLogger2 = new ServerLogger(scsService.f9414a);
            serverLogger2.f9294d = "SCS :: Request Sketch To Image";
            serverLogger2.f9293c = System.currentTimeMillis();
            int iM5037c = scsService.f9416c.m5037c();
            AiDrawingRune.f8676a.getClass();
            String str2 = AiDrawingRune.f8678c ? (String) styleRepository.f9312c.get(iM5037c) : (String) styleRepository.f9311b.get(iM5037c);
            loggerBase.m4853d("styleIndex=" + iM5037c + ", style=" + str2, new Object[0]);
            ImageEditorParam.BitmapBuilder bitmapBuilderAsBitmap = new ImageEditorParam.ParamBuilder().asBitmap();
            this.f9424e = serverLogger2;
            this.f9425f = str2;
            this.f9426s = bitmapBuilderAsBitmap;
            this.f9421H = 1;
            Object objM2433u = this.f9423M.m2433u(this);
            if (objM2433u == enumC9174a) {
                return enumC9174a;
            }
            obj = objM2433u;
            serverLogger = serverLogger2;
            str = str2;
            bitmapBuilder = bitmapBuilderAsBitmap;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmapBuilder = this.f9426s;
            str = this.f9425f;
            serverLogger = this.f9424e;
            AbstractC11267qe.m20542b(obj);
        }
        Bundle bundleBuild = bitmapBuilder.input((Bitmap) obj).sampleCount2(4).build();
        bundleBuild.putString(ImageEditorConst.KEY_PARAM_STYLE, str);
        Task<ImageEditorResult> taskGenerate = scsService.f9418e.generate(ScsService.m5023c(scsService), bundleBuild);
        taskGenerate.addOnCompleteListener(new C11991n0(4, new C7548a(11, serverLogger, scsService)));
        scsService.f9419f = taskGenerate;
        loggerBase.m4853d(AbstractC2834b.m8492i("ScsService Request Job id=", taskGenerate.getTaskId()), new Object[0]);
        return Unit.f28134a;
    }
}
