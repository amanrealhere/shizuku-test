package p015ak;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.MediaScannerConnection;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.imagecropper.CropLayerView;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import java.util.ArrayList;

/* JADX INFO: renamed from: ak.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0268c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f790a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ScreenWriterActivity f791b;

    public /* synthetic */ RunnableC0268c(ScreenWriterActivity screenWriterActivity, int i11) {
        this.f790a = i11;
        this.f791b = screenWriterActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f790a;
        Bitmap objBitmap = null;
        int i12 = 8;
        ScreenWriterActivity screenWriterActivity = this.f791b;
        switch (i11) {
            case 0:
                ObjectCaptureHandler objectCaptureHandler = screenWriterActivity.f15346q3;
                ObjectResult objectResult = objectCaptureHandler.f17750m;
                if (objectResult != null && objectResult.getOutput() != null) {
                    objBitmap = objectCaptureHandler.f17750m.getOutput().getObjBitmap();
                }
                screenWriterActivity.m7466D(objBitmap, true);
                break;
            case 1:
                screenWriterActivity.f15365z3 = true;
                break;
            case 2:
                boolean z9 = ScreenWriterActivity.f15264M3;
                screenWriterActivity.m7484f("ScreenWrite is finished because foreground app was changed");
                break;
            case 3:
                if (!screenWriterActivity.f15292L2) {
                    screenWriterActivity.m7484f("ScreenWrite is finished because foreground app is changed as launcher without recent mode");
                }
                break;
            case 4:
                if (!screenWriterActivity.f15347r2) {
                    Log.m6502b("ScreenWriterActivity", "Long screenshot image file is not found.");
                    screenWriterActivity.m7489k();
                    screenWriterActivity.finish();
                }
                break;
            case 5:
                ArrayList<String> arrayList = screenWriterActivity.f15308X;
                if (arrayList != null) {
                    for (String str : arrayList) {
                        if (!screenWriterActivity.f15283H2 || !str.equals(screenWriterActivity.f15352t2)) {
                            Log.m6501a("ScreenWriterActivity", "removeTempFile() filePath : " + str);
                            FileUtils.m6404f(str);
                            Context context = screenWriterActivity.f15316b;
                            Uri uri = MediaUtils.f13108a;
                            MediaScannerConnection.scanFile(context, new String[]{str}, null, null);
                        }
                    }
                }
                break;
            case 6:
                screenWriterActivity.f15315a3.m6743c(0, 500, new RunnableC0268c(screenWriterActivity, 10), false, false, true);
                break;
            case 7:
                CropLayerView cropLayerView = screenWriterActivity.f15304U2;
                if (cropLayerView != null) {
                    cropLayerView.animate().alpha(1.0f).setDuration(400L).start();
                }
                SpenWritingView spenWritingView = screenWriterActivity.f15282H;
                if (spenWritingView != null) {
                    spenWritingView.setAlpha(0.0f);
                    screenWriterActivity.f15282H.setVisibility(0);
                    screenWriterActivity.f15282H.animate().alpha(1.0f).setDuration(10L).withEndAction(new RunnableC0268c(screenWriterActivity, i12)).start();
                    screenWriterActivity.f15324f.m7578u();
                    screenWriterActivity.f15324f.f15625n2.animate().alpha(1.0f).setDuration(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular).start();
                }
                screenWriterActivity.findViewById(R.id.spenLayout).setVisibility(0);
                screenWriterActivity.f15315a3.animate().alpha(0.0f).setDuration(400L).withEndAction(new RunnableC0268c(screenWriterActivity, 9)).start();
                screenWriterActivity.m7494p(0);
                break;
            case 8:
                boolean z11 = ScreenWriterActivity.f15264M3;
                screenWriterActivity.m7471I();
                break;
            case 9:
                screenWriterActivity.f15315a3.setVisibility(8);
                break;
            case 10:
                screenWriterActivity.f15304U2.animate().alpha(1.0f).setDuration(10L).start();
                SpenWritingView spenWritingView2 = screenWriterActivity.f15282H;
                if (spenWritingView2 != null) {
                    spenWritingView2.setAlpha(0.0f);
                    screenWriterActivity.f15282H.setVisibility(0);
                    screenWriterActivity.f15282H.animate().alpha(1.0f).setDuration(10L).withEndAction(new RunnableC0268c(screenWriterActivity, 11)).start();
                }
                screenWriterActivity.findViewById(R.id.spenLayout).setVisibility(0);
                screenWriterActivity.f15315a3.animate().alpha(0.0f).setDuration(400L).withEndAction(new RunnableC0268c(screenWriterActivity, 12)).start();
                screenWriterActivity.m7494p(0);
                break;
            case 11:
                boolean z12 = ScreenWriterActivity.f15264M3;
                screenWriterActivity.m7471I();
                break;
            case 12:
                screenWriterActivity.f15315a3.setVisibility(8);
                break;
            case 13:
                SpenWritingView spenWritingView3 = screenWriterActivity.f15282H;
                if (spenWritingView3 != null) {
                    RectF rectFM7472J = screenWriterActivity.m7472J(spenWritingView3.getZoomScale());
                    CropLayerView cropLayerView2 = screenWriterActivity.f15304U2;
                    float f11 = rectFM7472J.left;
                    float f12 = rectFM7472J.top;
                    float f13 = rectFM7472J.right;
                    cropLayerView2.m7539p(f11, f12, f13, rectFM7472J.bottom, -1);
                    float f14 = f13 - f11;
                    if (cropLayerView2.f15551m2 > f14) {
                        cropLayerView2.f15551m2 = f14;
                    }
                    screenWriterActivity.f15304U2.setCropBoundary(rectFM7472J);
                    Log.m6504d("ScreenWriterActivity", "initCropView : " + rectFM7472J);
                }
                break;
            case 14:
                screenWriterActivity.f15315a3.m6743c(0, 500, new RunnableC0268c(screenWriterActivity, 7), false, false, true);
                break;
            case 15:
                boolean z13 = ScreenWriterActivity.f15264M3;
                screenWriterActivity.getClass();
                Intent intent = new Intent();
                intent.setClassName("com.samsung.android.app.smartcapture", "com.samsung.android.app.smartcapture.screenshot.singlescreenshot.SingleScreenshotService");
                intent.putExtra("origin", "screenWrite");
                intent.putExtra("capturedFilePath", screenWriterActivity.f15352t2);
                intent.putExtra("bottomToolbarHeight", 0);
                intent.putExtra("bottomToolbarTextLineCount", 1);
                GlobalScreenshotParams globalScreenshotParams = screenWriterActivity.f15302S2;
                if (globalScreenshotParams != null) {
                    intent.putExtra("globalScreenshotParams", globalScreenshotParams.m6688i());
                }
                screenWriterActivity.startService(intent);
                break;
            default:
                boolean z14 = ScreenWriterActivity.f15264M3;
                screenWriterActivity.m7471I();
                break;
        }
    }
}
