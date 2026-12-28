package com.samsung.android.aidrawing.imagen.vertex;

import android.graphics.Bitmap;
import android.widget.Toast;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.job.ImagenJobController;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.delegate.ImageExecutor;
import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.aidrawing.imagen.utils.FileUtils;
import com.samsung.android.aidrawing.imagen.utils.ImageDecoder;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.aidrawing.view.SpenNoteDocSizeInfo;
import com.samsung.android.aidrawing.widget.DebugToast;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import lu.C6866o;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p203hy.AbstractC5528m;
import p233j4.C6078q0;
import p252jy.C6237f;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/vertex/ImagenDelegate;", "Lcom/samsung/android/aidrawing/imagen/delegate/ImageExecutor;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ImagenDelegate extends ImageExecutor {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9341a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f9342b;

    /* JADX INFO: renamed from: c */
    public final AiDrawingSettingsProvider f9343c;

    /* JADX INFO: renamed from: d */
    public final C6866o f9344d;

    public ImagenDelegate(DrawingActivity drawingActivity) {
        this.f9341a = drawingActivity;
        Logger.f8663a.getClass();
        this.f9342b = Logger.Companion.m4849a("ImagenDelegate");
        this.f9343c = new AiDrawingSettingsProvider(drawingActivity);
        this.f9344d = AbstractC11248pe.m20529b(new C6078q0(20, this));
    }

    /* JADX INFO: renamed from: b */
    public final void m4990b(String targetText, Bitmap bitmap, Bitmap bitmap2) throws IOException {
        Bitmap bitmapCreateScaledBitmap;
        AbstractC6405j.m14278f(targetText, "targetText");
        DebugToast debugToast = DebugToast.f9881a;
        String strConcat = "editImage string : ".concat(targetText);
        debugToast.getClass();
        DrawingActivity drawingActivity = this.f9341a;
        DebugToast.m5176a(drawingActivity, strConcat);
        ServerLogger serverLogger = new ServerLogger(drawingActivity);
        if (bitmap != null) {
            FlowFactory.f8474a.getClass();
            FlowFactory.f8475b.f8631P.m4841v(bitmap);
        }
        ImageDecoder imageDecoder = ImageDecoder.f9331a;
        LoggerBase loggerBase = this.f9342b;
        loggerBase.m4853d("***getSizedBitmap()", new Object[0]);
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        Bitmap bitmap3 = (Bitmap) stateFlowDelegate.f8632Q.f8594e.f21943a.getValue();
        if (bitmap3 == null) {
            bitmapCreateScaledBitmap = null;
        } else {
            SpenNoteDocSizeInfo spenNoteDocSizeInfo = (SpenNoteDocSizeInfo) stateFlowDelegate.f8632Q.f8609t.f21943a.getValue();
            int i11 = spenNoteDocSizeInfo.f9530a;
            int height = spenNoteDocSizeInfo.f9531b;
            loggerBase.m4853d(AbstractC6317a.m14163g(i11, height, "from binding -> w=", " h="), new Object[0]);
            loggerBase.m4853d("from stateFlow -> w=" + (bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null) + " h=" + (bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null), new Object[0]);
            float height2 = ((float) bitmap3.getHeight()) / ((float) bitmap3.getWidth());
            float f11 = (float) height;
            int width = spenNoteDocSizeInfo.f9530a;
            float f12 = (float) width;
            if (height2 < f11 / f12) {
                height = (int) ((bitmap3.getHeight() / bitmap3.getWidth()) * f12);
            } else {
                width = (int) ((bitmap3.getWidth() / bitmap3.getHeight()) * f11);
            }
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap3, width, height, false);
            AbstractC6405j.m14277e(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            loggerBase.m4850a(AbstractC6317a.m14163g(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight(), "targetBitmap size : ", "/"), new Object[0]);
            FileUtils.f9329a.getClass();
            FileUtils.m4984a(drawingActivity, bitmapCreateScaledBitmap, "image/jpg", "sketch_to_image_targetBitmap.jpg");
        }
        if (bitmapCreateScaledBitmap == null) {
            loggerBase.m4854f("editImage - getSizedBitmap is null", new Object[0]);
            return;
        }
        imageDecoder.getClass();
        String strM4986b = ImageDecoder.m4986b(bitmapCreateScaledBitmap);
        C6415t c6415t = new C6415t();
        c6415t.f28155a = "";
        if (bitmap2 != null) {
            c6415t.f28155a = ImageDecoder.m4986b(bitmap2);
        }
        if (((CharSequence) c6415t.f28155a).length() == 0) {
            loggerBase.m4854f("editImage - maskImage is empty", new Object[0]);
            return;
        }
        C6237f c6237f = AbstractC0899k0.f3948a;
        C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new ImagenDelegate$editImage$editImageJob$1(serverLogger, this, targetText, strM4986b, null, c6415t), 3);
        ImagenJobController.f8661a.getClass();
        ImagenJobController.m4847a(c0915p1M2345C);
    }

    /* JADX INFO: renamed from: c */
    public final void m4991c(CoroutineScope scope, String targetText, String imageStyle) {
        AbstractC6405j.m14278f(scope, "scope");
        AbstractC6405j.m14278f(targetText, "targetText");
        AbstractC6405j.m14278f(imageStyle, "imageStyle");
        DrawingActivity drawingActivity = this.f9341a;
        ServerLogger serverLogger = new ServerLogger(drawingActivity);
        Toast.makeText(drawingActivity, "generateImage string : ".concat(targetText), 0).show();
        AbstractC0878d0.m2345C(scope, null, null, new ImagenDelegate$generateImage$1(serverLogger, this, targetText, imageStyle, null), 3);
    }
}
