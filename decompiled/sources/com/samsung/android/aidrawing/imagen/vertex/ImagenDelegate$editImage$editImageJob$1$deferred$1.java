package com.samsung.android.aidrawing.imagen.vertex;

import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.data.contentdto.MaskingEditEventDto;
import com.samsung.android.aidrawing.imagen.data.param.EditParams;
import com.samsung.android.aidrawing.imagen.data.param.EditingInstance;
import com.samsung.android.aidrawing.imagen.data.param.Image;
import com.samsung.android.aidrawing.imagen.data.param.Mask;
import com.samsung.android.aidrawing.imagen.data.param.imagen.EditConfig;
import com.samsung.android.aidrawing.imagen.data.resultdto.GenerationImageDto;
import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/aidrawing/imagen/data/resultdto/GenerationImageDto;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.vertex.ImagenDelegate$editImage$editImageJob$1$deferred$1", m18691f = "ImagenDelegate.kt", m18692l = {121}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenDelegate$editImage$editImageJob$1$deferred$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ String f9353H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9354L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C6415t f9355M;

    /* JADX INFO: renamed from: e */
    public int f9356e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ServerLogger f9357f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ImagenDelegate f9358s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenDelegate$editImage$editImageJob$1$deferred$1(ServerLogger serverLogger, ImagenDelegate imagenDelegate, String str, String str2, Continuation continuation, C6415t c6415t) {
        super(2, continuation);
        this.f9357f = serverLogger;
        this.f9358s = imagenDelegate;
        this.f9353H = str;
        this.f9354L = str2;
        this.f9355M = c6415t;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ImagenDelegate$editImage$editImageJob$1$deferred$1(this.f9357f, this.f9358s, this.f9353H, this.f9354L, continuation, this.f9355M);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImagenDelegate$editImage$editImageJob$1$deferred$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        int i11;
        Object objM4988a;
        ImagenDelegate imagenDelegate = this.f9358s;
        LoggerBase loggerBase = imagenDelegate.f9342b;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = this.f9356e;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            ServerLogger serverLogger = this.f9357f;
            serverLogger.f9294d = "Imagen :: Edit Image with Mask";
            serverLogger.f9293c = System.currentTimeMillis();
            List listM15779i = AbstractC7333p.m15779i(new EditingInstance(this.f9353H, new Image(this.f9354L), new Mask(new Image((String) this.f9355M.f28155a))));
            int i13 = imagenDelegate.f9343c.f9482c.getInt("GUIDANCE_SCALE_ARRAY", 3);
            if (i13 == 0) {
                i11 = 5;
            } else if (i13 == 1) {
                i11 = 15;
            } else if (i13 != 2) {
                i11 = 60;
                if (i13 != 3 && i13 == 4) {
                    i11 = 500;
                }
            } else {
                i11 = 25;
            }
            MaskingEditEventDto maskingEditEventDto = new MaskingEditEventDto(listM15779i, new EditParams(0, null, 0, new EditConfig("inpainting-insert", i11), 7, null));
            ImagenService006 imagenService006 = (ImagenService006) imagenDelegate.f9344d.getValue();
            this.f9356e = 1;
            imagenService006.getClass();
            objM4988a = AbsImagenService.m4988a(imagenService006, maskingEditEventDto, this);
            if (objM4988a == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            objM4988a = ((Result) obj).f28133a;
        }
        Throwable thM14262a = Result.m14262a(objM4988a);
        if (thM14262a != null) {
            loggerBase.m4852c(AbstractC2834b.m8492i("Fail: ", thM14262a.getMessage()), new Object[0]);
            objM4988a = null;
        }
        GenerationImageDto generationImageDto = (GenerationImageDto) objM4988a;
        if (generationImageDto == null) {
            return null;
        }
        if (generationImageDto.getPredictions() == null) {
            loggerBase.m4852c("prediction is null.. fail.", new Object[0]);
            return null;
        }
        loggerBase.m4850a(AbstractC8471a.m17545f(generationImageDto.getPredictions().size(), "success: "), new Object[0]);
        return generationImageDto;
    }
}
