package com.samsung.android.aidrawing.imagen;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.imagen.bitmap.BitmapProvider;
import com.samsung.android.aidrawing.imagen.data.factory.ControlNetFactory;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;
import p522w9.AbstractC11267qe;
import p563xu.AbstractC12102j;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.ImagenComponent$scribbleAutoBatchTestExecutor$1", m18691f = "ImagenComponent.kt", m18692l = {276}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenComponent$scribbleAutoBatchTestExecutor$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f9017H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f9018L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ImagenComponent f9019M;

    /* JADX INFO: renamed from: e */
    public ImagenComponent f9020e;

    /* JADX INFO: renamed from: f */
    public Iterator f9021f;

    /* JADX INFO: renamed from: s */
    public int f9022s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenComponent$scribbleAutoBatchTestExecutor$1(ImagenComponent imagenComponent, Continuation continuation) {
        super(2, continuation);
        this.f9019M = imagenComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ImagenComponent$scribbleAutoBatchTestExecutor$1 imagenComponent$scribbleAutoBatchTestExecutor$1 = new ImagenComponent$scribbleAutoBatchTestExecutor$1(this.f9019M, continuation);
        imagenComponent$scribbleAutoBatchTestExecutor$1.f9018L = obj;
        return imagenComponent$scribbleAutoBatchTestExecutor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImagenComponent$scribbleAutoBatchTestExecutor$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        ImagenComponent imagenComponent;
        Iterator it;
        int i11;
        CoroutineScope coroutineScope = (CoroutineScope) this.f9018L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = this.f9017H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/AutoBatchInput");
            ImagenComponent imagenComponent2 = this.f9019M;
            imagenComponent2.f8986e.m4853d("dir=" + file + " count=" + file.listFiles().length, new Object[0]);
            File[] fileArrListFiles = file.listFiles();
            AbstractC6405j.m14277e(fileArrListFiles, "listFiles(...)");
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                AbstractC6405j.m14275c(file2);
                if (AbstractC12102j.m21533c(file2).equalsIgnoreCase("jpg") || AbstractC12102j.m21533c(file2).equalsIgnoreCase("png")) {
                    arrayList.add(file2);
                }
            }
            imagenComponent = imagenComponent2;
            it = arrayList.iterator();
            i11 = 0;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = this.f9022s;
            Iterator it2 = this.f9021f;
            imagenComponent = this.f9020e;
            AbstractC11267qe.m20542b(obj);
            it = it2;
        }
        while (it.hasNext()) {
            File file3 = (File) it.next();
            ImagenComponent.m4938c(imagenComponent);
            DrawingActivity drawingActivity = imagenComponent.f8397a;
            AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = imagenComponent.f8985d;
            String name = file3.getName();
            AbstractC6405j.m14277e(name, "getName(...)");
            List listM21661P = AbstractC12165o.m21661P(name, new String[]{"."}, 6);
            imagenComponent.f8986e.m4850a(AbstractC0073a.m158j(listM21661P.get(0), "start scribbleAutoBatchTestExecutor : "), new Object[0]);
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file3.getPath());
            BitmapProvider bitmapProvider = BitmapProvider.f9156a;
            SpenDrawingView spenDrawingView = aiDrawingBodyLayoutBinding.f8783x2;
            AbstractC6405j.m14277e(spenDrawingView, "spenDrawingView");
            bitmapProvider.getClass();
            String strM4947b = BitmapProvider.m4947b(drawingActivity, spenDrawingView, bitmapDecodeFile);
            ControlNetFactory controlNetFactoryM4939d = imagenComponent.m4939d();
            SpenDrawingView spenDrawingView2 = aiDrawingBodyLayoutBinding.f8783x2;
            AbstractC6405j.m14277e(spenDrawingView2, "spenDrawingView");
            C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(coroutineScope, null, null, new ImagenComponent$scribbleAutoBatchTestExecutor$1$2$job$1(imagenComponent, strM4947b, BitmapProvider.m4946a(drawingActivity, controlNetFactoryM4939d, spenDrawingView2, bitmapDecodeFile, (String) listM21661P.get(0)), listM21661P, null), 3);
            this.f9018L = coroutineScope;
            this.f9020e = imagenComponent;
            this.f9021f = it;
            this.f9022s = i11;
            this.f9017H = 1;
            if (c0915p1M2345C.mo2426l(this) == enumC9174a) {
                return enumC9174a;
            }
        }
        return Unit.f28134a;
    }
}
