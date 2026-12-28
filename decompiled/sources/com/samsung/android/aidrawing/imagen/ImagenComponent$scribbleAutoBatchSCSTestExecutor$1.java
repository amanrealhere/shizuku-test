package com.samsung.android.aidrawing.imagen;

import android.graphics.BitmapFactory;
import android.os.Environment;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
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
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.ImagenComponent$scribbleAutoBatchSCSTestExecutor$1", m18691f = "ImagenComponent.kt", m18692l = {306}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenComponent$scribbleAutoBatchSCSTestExecutor$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f9007H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f9008L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ImagenComponent f9009M;

    /* JADX INFO: renamed from: e */
    public ImagenComponent f9010e;

    /* JADX INFO: renamed from: f */
    public Iterator f9011f;

    /* JADX INFO: renamed from: s */
    public int f9012s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenComponent$scribbleAutoBatchSCSTestExecutor$1(ImagenComponent imagenComponent, Continuation continuation) {
        super(2, continuation);
        this.f9009M = imagenComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ImagenComponent$scribbleAutoBatchSCSTestExecutor$1 imagenComponent$scribbleAutoBatchSCSTestExecutor$1 = new ImagenComponent$scribbleAutoBatchSCSTestExecutor$1(this.f9009M, continuation);
        imagenComponent$scribbleAutoBatchSCSTestExecutor$1.f9008L = obj;
        return imagenComponent$scribbleAutoBatchSCSTestExecutor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImagenComponent$scribbleAutoBatchSCSTestExecutor$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        ImagenComponent imagenComponent;
        Iterator it;
        int i11;
        CoroutineScope coroutineScope = (CoroutineScope) this.f9008L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = this.f9007H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/AutoBatchInput");
            ImagenComponent imagenComponent2 = this.f9009M;
            LoggerBase loggerBase = imagenComponent2.f8986e;
            File[] fileArrListFiles = file.listFiles();
            loggerBase.m4853d("dir=" + file + " count=" + (fileArrListFiles != null ? new Integer(fileArrListFiles.length) : null), new Object[0]);
            File[] fileArrListFiles2 = file.listFiles();
            if (fileArrListFiles2 != null) {
                ArrayList arrayList = new ArrayList();
                for (File file2 : fileArrListFiles2) {
                    AbstractC6405j.m14275c(file2);
                    if (AbstractC12102j.m21533c(file2).equalsIgnoreCase("jpg") || AbstractC12102j.m21533c(file2).equalsIgnoreCase("png")) {
                        arrayList.add(file2);
                    }
                }
                imagenComponent = imagenComponent2;
                it = arrayList.iterator();
                i11 = 0;
            }
            FlowFactory.f8474a.getClass();
            FlowFactory.f8476c.f8552d.m4809a(FlowEvent.FinishBatchTest.f8487a, "");
            return Unit.f28134a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i11 = this.f9012s;
        it = this.f9011f;
        imagenComponent = this.f9010e;
        AbstractC11267qe.m20542b(obj);
        while (it.hasNext()) {
            File file3 = (File) it.next();
            ImagenComponent.m4938c(imagenComponent);
            String name = file3.getName();
            AbstractC6405j.m14277e(name, "getName(...)");
            List listM21661P = AbstractC12165o.m21661P(name, new String[]{"."}, 6);
            imagenComponent.f8986e.m4850a(AbstractC0073a.m158j(listM21661P.get(0), "start scribbleAutoBatchTestExecutor : "), new Object[0]);
            C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(coroutineScope, null, null, new ImagenComponent$scribbleAutoBatchSCSTestExecutor$1$2$job$1(imagenComponent, BitmapFactory.decodeFile(file3.getPath()), listM21661P, null), 3);
            this.f9008L = coroutineScope;
            this.f9010e = imagenComponent;
            this.f9011f = it;
            this.f9012s = i11;
            this.f9007H = 1;
            if (c0915p1M2345C.mo2426l(this) == enumC9174a) {
                return enumC9174a;
            }
        }
        FlowFactory.f8474a.getClass();
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.FinishBatchTest.f8487a, "");
        return Unit.f28134a;
    }
}
