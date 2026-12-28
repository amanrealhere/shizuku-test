package com.samsung.android.aidrawing.imagen;

import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate;
import com.samsung.android.aidrawing.imagen.executor.ScribbleAutoBatchTestExecutor;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.C0884f0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.ImagenComponent$scribbleAutoBatchTestExecutor$1$2$job$1", m18691f = "ImagenComponent.kt", m18692l = {274}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenComponent$scribbleAutoBatchTestExecutor$1$2$job$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ImagenComponent f9023H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f9024L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C0884f0 f9025M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ List f9026Q;

    /* JADX INFO: renamed from: e */
    public ScribbleAutoBatchTestExecutor f9027e;

    /* JADX INFO: renamed from: f */
    public String f9028f;

    /* JADX INFO: renamed from: s */
    public int f9029s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenComponent$scribbleAutoBatchTestExecutor$1$2$job$1(ImagenComponent imagenComponent, String str, C0884f0 c0884f0, List list, Continuation continuation) {
        super(2, continuation);
        this.f9023H = imagenComponent;
        this.f9024L = str;
        this.f9025M = c0884f0;
        this.f9026Q = list;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ImagenComponent$scribbleAutoBatchTestExecutor$1$2$job$1(this.f9023H, this.f9024L, this.f9025M, this.f9026Q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImagenComponent$scribbleAutoBatchTestExecutor$1$2$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ScribbleAutoBatchTestExecutor scribbleAutoBatchTestExecutor;
        String str;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9029s;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            ImagenComponent imagenComponent = this.f9023H;
            scribbleAutoBatchTestExecutor = new ScribbleAutoBatchTestExecutor(imagenComponent.f8397a, (ControlNetDelegate) imagenComponent.f8992k.getValue(), (GeminiDelegate) imagenComponent.f8990i.getValue());
            this.f9027e = scribbleAutoBatchTestExecutor;
            String str2 = this.f9024L;
            this.f9028f = str2;
            this.f9029s = 1;
            Object objM2433u = this.f9025M.m2433u(this);
            if (objM2433u == enumC9174a) {
                return enumC9174a;
            }
            str = str2;
            obj = objM2433u;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.f9028f;
            scribbleAutoBatchTestExecutor = this.f9027e;
            AbstractC11267qe.m20542b(obj);
        }
        scribbleAutoBatchTestExecutor.m4959c(str, (String) obj, (String) this.f9026Q.get(0));
        return Unit.f28134a;
    }
}
