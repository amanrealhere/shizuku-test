package com.samsung.android.aidrawing.imagen.vertex;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.contentdto.GenerateEventDto;
import com.samsung.android.aidrawing.imagen.data.param.GenerationParams;
import com.samsung.android.aidrawing.imagen.data.param.Prompt;
import com.samsung.android.aidrawing.imagen.data.resultdto.GenerationImageDto;
import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.aidrawing.imagen.prompt.PromptGenerator;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.app.smartcapture.R;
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
import p004a3.AbstractC0073a;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/aidrawing/imagen/data/resultdto/GenerationImageDto;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.vertex.ImagenDelegate$generateImage$1$deferred$1", m18691f = "ImagenDelegate.kt", m18692l = {52}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenDelegate$generateImage$1$deferred$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f9365H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9366L;

    /* JADX INFO: renamed from: e */
    public int f9367e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ServerLogger f9368f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ImagenDelegate f9369s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenDelegate$generateImage$1$deferred$1(ServerLogger serverLogger, ImagenDelegate imagenDelegate, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f9368f = serverLogger;
        this.f9369s = imagenDelegate;
        this.f9365H = str;
        this.f9366L = str2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ImagenDelegate$generateImage$1$deferred$1(this.f9368f, this.f9369s, this.f9365H, this.f9366L, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImagenDelegate$generateImage$1$deferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        String str;
        Object objM4989b;
        ImagenDelegate imagenDelegate = this.f9369s;
        LoggerBase loggerBase = imagenDelegate.f9342b;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9367e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            ServerLogger serverLogger = this.f9368f;
            serverLogger.f9294d = "Imagen :: GenerateImage";
            serverLogger.f9293c = System.currentTimeMillis();
            ImagenService006 imagenService006 = (ImagenService006) imagenDelegate.f9344d.getValue();
            String str2 = this.f9366L;
            if (str2.length() == 0) {
                AiDrawingSettingsProvider aiDrawingSettingsProvider = imagenDelegate.f9343c;
                str = aiDrawingSettingsProvider.f9480a.getResources().getStringArray(R.array.image_style_array)[aiDrawingSettingsProvider.f9482c.getInt("IMAGE_STYLE_KEY", aiDrawingSettingsProvider.m5036b())];
                AbstractC6405j.m14277e(str, "get(...)");
            } else {
                str = str2;
            }
            PromptGenerator.Companion companion = PromptGenerator.f9301b;
            DrawingActivity drawingActivity = imagenDelegate.f9341a;
            companion.getClass();
            PromptGenerator promptGeneratorM4972a = PromptGenerator.Companion.m4972a(drawingActivity);
            String descriptionOfImage = this.f9365H;
            AbstractC6405j.m14278f(descriptionOfImage, "descriptionOfImage");
            String strM4971d = promptGeneratorM4972a.m4971d(str);
            if (descriptionOfImage.length() == 0) {
                descriptionOfImage = "pasta";
            }
            GenerateEventDto generateEventDto = new GenerateEventDto(AbstractC7333p.m15779i(new Prompt(AbstractC0073a.m162n("###Instruction\nYou should draw the Description in a given Style.\n\n##Description\n", descriptionOfImage, "\n\n##Style\n", strM4971d))), new GenerationParams(1, str2));
            this.f9367e = 1;
            imagenService006.getClass();
            objM4989b = AbsImagenService.m4989b(imagenService006, generateEventDto, this);
            if (objM4989b == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            objM4989b = ((Result) obj).f28133a;
        }
        Throwable thM14262a = Result.m14262a(objM4989b);
        if (thM14262a != null) {
            loggerBase.m4852c(AbstractC2834b.m8492i("Fail: ", thM14262a.getMessage()), new Object[0]);
            objM4989b = null;
        }
        GenerationImageDto generationImageDto = (GenerationImageDto) objM4989b;
        if (generationImageDto == null) {
            return null;
        }
        loggerBase.m4850a(AbstractC8471a.m17545f(generationImageDto.getPredictions().size(), "success: "), new Object[0]);
        return generationImageDto;
    }
}
