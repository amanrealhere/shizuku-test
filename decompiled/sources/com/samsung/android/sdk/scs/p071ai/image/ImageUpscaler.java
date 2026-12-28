package com.samsung.android.sdk.scs.p071ai.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SharedMemory;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.feature.FeatureStatusCache;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class ImageUpscaler {
    private static final int RGBA_CHANNEL = 4;
    private static final int SEP_VERSION_ONEUI_610 = 150100;
    private static final String TAG = "ScsApi@ImageUpscale";
    private final Context mContext;
    private ImageServiceExecutor mImageServiceExecutor;
    private boolean mIsSessionCreated;
    private Bundle mMetaBundle;
    private ByteBuffer mReadBuffer;
    private final Uri mUri = Uri.parse("content://com.samsung.android.scs.ai.image");
    private ByteBuffer mWriteBuffer;

    public static class BindRunnable extends TaskRunnable<Void> {
        public /* synthetic */ BindRunnable(int i11) {
            this();
        }

        @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
        public void execute() {
            Log.m9289d(ImageUpscaler.TAG, "Connection Successful");
        }

        @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
        public String getFeatureName() {
            return "FEATURE_IMAGE_UPSCALE";
        }

        private BindRunnable() {
        }
    }

    public ImageUpscaler(Context context) {
        this.mContext = context;
        this.mImageServiceExecutor = new ImageServiceExecutor(context);
        this.mImageServiceExecutor.execute(new BindRunnable(0));
    }

    private void clearAllBuffer() {
        this.mWriteBuffer.clear();
        this.mReadBuffer.clear();
        this.mMetaBundle.clear();
    }

    private void configureBuffer(Bitmap bitmap, int i11, Rect rect) {
        this.mMetaBundle.putInt("imageWidth", bitmap.getWidth());
        this.mMetaBundle.putInt("imageHeight", bitmap.getHeight());
        this.mMetaBundle.putInt(ImageConst.ImageUpscaleConst.KEY_IMAGE_SIZE, bitmap.getByteCount());
        this.mMetaBundle.putInt(ImageConst.ImageUpscaleConst.KEY_SCALE_FACTOR, i11);
        if (rect != null) {
            this.mMetaBundle.putIntArray(ImageConst.ImageUpscaleConst.KEY_IMAGE_PADDING, new int[]{rect.top, rect.bottom, rect.right, rect.left});
        }
    }

    public boolean createSession(int i11, String str) {
        Log.m9289d(TAG, " createSession, requested capacity: " + i11);
        if (this.mContext == null) {
            Log.m9289d(TAG, "createSession: Context is Null");
            return false;
        }
        int status = FeatureStatusCache.getStatus("FEATURE_IMAGE_UPSCALE");
        if (status == -1000) {
            status = Feature.checkFeature(this.mContext, "FEATURE_IMAGE_UPSCALE");
        }
        if (status != 0) {
            Log.m9289d(TAG, "createSession: Status is not Success : " + status);
            return false;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt(ImageConst.ImageUpscaleConst.SHARED_MEM_CAPACITY, i11);
            bundle.putString(ImageConst.ImageUpscaleConst.KEY_APPLICATION_ID, this.mContext.getPackageName());
            bundle.putString(ImageConst.ImageUpscaleConst.KEY_ENGINE_TYPE, str);
            Bundle bundleCall = this.mContext.getContentResolver().call(this.mUri, ImageConst.METHOD_UPSCALE_IMAGE, ImageConst.ImageUpscaleConst.ARG_CREATE_SESSION, bundle);
            this.mMetaBundle = new Bundle();
            if (bundleCall == null) {
                Log.m9293i(TAG, "createSession :: Failed to create buffer");
                return false;
            }
            this.mWriteBuffer = ((SharedMemory) bundleCall.getParcelable(ImageConst.ImageUpscaleConst.SHARED_MEM_READ)).mapReadWrite();
            this.mReadBuffer = ((SharedMemory) bundleCall.getParcelable(ImageConst.ImageUpscaleConst.SHARED_MEM_WRITE)).mapReadWrite();
            this.mIsSessionCreated = true;
            return true;
        } catch (Exception e2) {
            Log.m9292e(TAG, " createSession failed", e2);
            e2.printStackTrace();
            return false;
        }
    }

    public int detectScene(Bitmap bitmap) {
        Log.m9289d(TAG, "detectScene");
        if (this.mContext == null || bitmap == null) {
            Log.m9291e(TAG, " detectScene Error :: Context is null or bitmap is null");
            return -1;
        }
        if (!this.mIsSessionCreated) {
            Log.m9291e(TAG, " detectScene Error :: Call createSession() before calling detectScene");
            return -1;
        }
        try {
            clearAllBuffer();
            configureBuffer(bitmap, -1, null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            bitmap.copyPixelsToBuffer(this.mWriteBuffer);
            Bundle bundleCall = this.mContext.getContentResolver().call(this.mUri, ImageConst.METHOD_UPSCALE_IMAGE, ImageConst.ImageUpscaleConst.ARG_PERFORM_UPSCALE, this.mMetaBundle);
            clearAllBuffer();
            int i11 = bundleCall.getInt(ImageConst.ImageUpscaleConst.KEY_SCENE_TYPE);
            Log.m9289d(TAG, "detectScene, time taken, scene is " + (System.currentTimeMillis() - jCurrentTimeMillis) + " , " + i11);
            return i11;
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception :: detectScene", e2);
            return -1;
        }
    }

    public void endSession() {
        try {
            Bundle bundle = new Bundle();
            bundle.putString(ImageConst.ImageUpscaleConst.KEY_APPLICATION_ID, this.mContext.getPackageName());
            this.mContext.getContentResolver().call(this.mUri, ImageConst.METHOD_UPSCALE_IMAGE, ImageConst.ImageUpscaleConst.ARG_END_SESSION, bundle);
            ByteBuffer byteBuffer = this.mWriteBuffer;
            if (byteBuffer != null) {
                SharedMemory.unmap(byteBuffer);
                this.mWriteBuffer = null;
            }
            ByteBuffer byteBuffer2 = this.mReadBuffer;
            if (byteBuffer2 != null) {
                SharedMemory.unmap(byteBuffer2);
                this.mReadBuffer = null;
            }
            ImageServiceExecutor imageServiceExecutor = this.mImageServiceExecutor;
            if (imageServiceExecutor != null) {
                imageServiceExecutor.deInit();
            }
            Log.m9289d(TAG, " endSession");
        } catch (Exception e2) {
            Log.m9292e(TAG, " Exception endSession ", e2);
        }
        this.mIsSessionCreated = false;
    }

    public Bitmap upscaleImage(Bitmap bitmap, int i11, Rect rect, int i12) {
        Log.m9289d(TAG, ImageConst.METHOD_UPSCALE_IMAGE + i11);
        if (this.mContext == null || bitmap == null) {
            Log.m9291e(TAG, " upscaleImage Error :: Context is null or bitmap is null");
            return null;
        }
        if (!this.mIsSessionCreated) {
            Log.m9291e(TAG, " upscaleImage Error :: Please call createSession() before calling upscaleImage");
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            clearAllBuffer();
            configureBuffer(bitmap, i11, rect);
            this.mMetaBundle.putInt(ImageConst.ImageUpscaleConst.KEY_SCENE_TYPE, i12);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            bitmap.copyPixelsToBuffer(this.mWriteBuffer);
            Log.m9289d(TAG, " input copyPixelsToBuffer TIME TAKEN " + (System.currentTimeMillis() - jCurrentTimeMillis2));
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            Bundle bundleCall = this.mContext.getContentResolver().call(this.mUri, ImageConst.METHOD_UPSCALE_IMAGE, ImageConst.ImageUpscaleConst.ARG_PERFORM_UPSCALE, this.mMetaBundle);
            Log.m9289d(TAG, " perform upscale SDK TIME TAKEN " + (System.currentTimeMillis() - jCurrentTimeMillis3));
            clearAllBuffer();
            int i13 = bundleCall.getInt("imageWidth");
            int i14 = bundleCall.getInt("imageHeight");
            int i15 = bundleCall.getInt(ImageConst.ImageUpscaleConst.KEY_IMAGE_SIZE);
            if (i15 == 0) {
                Log.m9289d(TAG, " received empty buffer");
                return null;
            }
            Log.m9289d(TAG, " received buffer" + i15);
            this.mReadBuffer.limit(i13 * i14 * 4);
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i13, i14, bitmap.getConfig(), true, bitmap.getColorSpace());
            Log.m9289d(TAG, " create scaled bitmap TIME TAKEN " + (System.currentTimeMillis() - jCurrentTimeMillis4));
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            bitmapCreateBitmap.copyPixelsFromBuffer(this.mReadBuffer);
            if (Build.VERSION.SEM_PLATFORM_INT >= SEP_VERSION_ONEUI_610) {
                try {
                    Log.m9289d(TAG, " GainMap change, SDK above 34 and OneUI6.1 (version doing scale-linear -> crop -> copy gainmap only)");
                    if (!bitmap.hasGainmap()) {
                        Log.m9289d(TAG, " GainMap change: Base bitmap doesn't have GainMap");
                        Log.m9289d(TAG, " output copyPixelsFromBuffer TIME TAKEN " + (System.currentTimeMillis() - jCurrentTimeMillis5));
                        Log.m9289d(TAG, " total time by upscaleImage at SDK " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        return bitmapCreateBitmap;
                    }
                    Log.m9289d(TAG, " GainMap change, bitmap has gain map true");
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    int i16 = (width - rect.right) - rect.left;
                    int i17 = (height - rect.top) - rect.bottom;
                    Log.m9289d(TAG, " GainMap change: input bmap w " + Integer.toString(width) + " & h " + Integer.toString(height));
                    Log.m9289d(TAG, " GainMap change: input bmap gainmap w " + Integer.toString(bitmap.getGainmap().getGainmapContents().getWidth()) + " & h " + Integer.toString(bitmap.getGainmap().getGainmapContents().getHeight()));
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width * i11, height * i11, true);
                    Log.m9289d(TAG, " GainMap change: s_bitmap scaled w " + Integer.toString(bitmapCreateScaledBitmap.getWidth()) + " & h " + Integer.toString(bitmapCreateScaledBitmap.getHeight()));
                    if (!bitmapCreateScaledBitmap.hasGainmap()) {
                        Log.m9289d(TAG, " GainMap change: s_bitmap doesn't have GainMap");
                        Log.m9289d(TAG, " output copyPixelsFromBuffer TIME TAKEN " + (System.currentTimeMillis() - jCurrentTimeMillis5));
                        Log.m9289d(TAG, " total time by upscaleImage at SDK " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        return bitmapCreateBitmap;
                    }
                    Log.m9289d(TAG, " GainMap change: s_bitmap gainmap scaled w " + Integer.toString(bitmapCreateScaledBitmap.getGainmap().getGainmapContents().getWidth()) + " & h " + Integer.toString(bitmapCreateScaledBitmap.getGainmap().getGainmapContents().getHeight()));
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateScaledBitmap, rect.left * i11, rect.top * i11, i16 * i11, i17 * i11);
                    Log.m9289d(TAG, " GainMap change: c_bitmap w " + Integer.toString(bitmapCreateBitmap2.getWidth()) + " & h " + Integer.toString(bitmapCreateBitmap2.getHeight()));
                    if (!bitmapCreateBitmap2.hasGainmap()) {
                        Log.m9289d(TAG, " GainMap change: c_bitmap doesn't have GainMap");
                        Log.m9289d(TAG, " output copyPixelsFromBuffer TIME TAKEN " + (System.currentTimeMillis() - jCurrentTimeMillis5));
                        Log.m9289d(TAG, " total time by upscaleImage at SDK " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        return bitmapCreateBitmap;
                    }
                    Log.m9289d(TAG, " GainMap change: c_bitmap gainmap w " + Integer.toString(bitmapCreateBitmap2.getGainmap().getGainmapContents().getWidth()) + " & h " + Integer.toString(bitmapCreateBitmap2.getGainmap().getGainmapContents().getHeight()));
                    Log.m9289d(TAG, " GainMap change: result bitmap w " + Integer.toString(bitmapCreateBitmap.getWidth()) + " & h " + Integer.toString(bitmapCreateBitmap.getHeight()));
                    Log.m9289d(TAG, " GainMap change, c_bitmap has gain map true");
                    bitmapCreateBitmap.setGainmap(bitmapCreateBitmap2.getGainmap());
                } catch (Exception e2) {
                    Log.m9289d(TAG, " GainMap change error : " + e2.getMessage());
                }
            } else {
                Log.m9289d(TAG, " Gainmap change SDK version < 34");
            }
            Log.m9289d(TAG, " output copyPixelsFromBuffer TIME TAKEN " + (System.currentTimeMillis() - jCurrentTimeMillis5));
            Log.m9289d(TAG, " total time by upscaleImage at SDK " + (System.currentTimeMillis() - jCurrentTimeMillis));
            return bitmapCreateBitmap;
        } catch (Exception e11) {
            Log.m9292e(TAG, " Exception :: upscale ", e11);
            return null;
        }
    }

    public boolean createSession(int i11) {
        return createSession(i11, null);
    }
}
