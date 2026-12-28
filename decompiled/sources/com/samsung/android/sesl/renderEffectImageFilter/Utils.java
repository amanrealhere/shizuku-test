package com.samsung.android.sesl.renderEffectImageFilter;

import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.graphics.RenderNode;
import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J \u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/sesl/renderEffectImageFilter/Utils;", "", "()V", "TAG", "", "captureRenderNodeWithImageReader", "Landroid/graphics/Bitmap;", "renderNode", "Landroid/graphics/RenderNode;", "imageToBitmap", "image", "Landroid/media/Image;", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class Utils {
    public static final Utils INSTANCE = new Utils();
    private static final String TAG = "Utils";

    private Utils() {
    }

    private final Bitmap imageToBitmap(Image image, int width, int height) {
        Image.Plane plane = image.getPlanes()[0];
        ByteBuffer buffer = plane.getBuffer();
        int pixelStride = plane.getPixelStride();
        int rowStride = plane.getRowStride() - (pixelStride * width);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((rowStride / pixelStride) + width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(buffer);
        if (rowStride == 0) {
            return bitmapCreateBitmap;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, width, height);
        AbstractC6405j.m14277e(bitmapCreateBitmap2, "createBitmap(...)");
        return bitmapCreateBitmap2;
    }

    public final Bitmap captureRenderNodeWithImageReader(RenderNode renderNode) {
        Bitmap bitmapImageToBitmap;
        AbstractC6405j.m14278f(renderNode, "renderNode");
        try {
            int width = renderNode.getWidth();
            int height = renderNode.getHeight();
            if (width > 0 && height > 0) {
                ImageReader imageReaderNewInstance = ImageReader.newInstance(width, height, 1, 3);
                AbstractC6405j.m14277e(imageReaderNewInstance, "newInstance(...)");
                Surface surface = imageReaderNewInstance.getSurface();
                HardwareRenderer hardwareRenderer = new HardwareRenderer();
                hardwareRenderer.setSurface(surface);
                hardwareRenderer.setContentRoot(renderNode);
                HardwareRenderer.FrameRenderRequest frameRenderRequestCreateRenderRequest = hardwareRenderer.createRenderRequest();
                AbstractC6405j.m14277e(frameRenderRequestCreateRenderRequest, "createRenderRequest(...)");
                frameRenderRequestCreateRenderRequest.setWaitForPresent(true);
                frameRenderRequestCreateRenderRequest.syncAndDraw();
                Image imageAcquireLatestImage = imageReaderNewInstance.acquireLatestImage();
                if (imageAcquireLatestImage != null) {
                    bitmapImageToBitmap = imageToBitmap(imageAcquireLatestImage, width, height);
                    imageAcquireLatestImage.close();
                } else {
                    bitmapImageToBitmap = null;
                }
                imageReaderNewInstance.close();
                surface.release();
                hardwareRenderer.destroy();
                return bitmapImageToBitmap;
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
