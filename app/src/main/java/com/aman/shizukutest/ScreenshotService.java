package com.aman.shizukutest;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.view.WindowManager;

import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ScreenshotService extends Service {

    public static final String EXTRA_RESULT_CODE = "result_code";
    public static final String EXTRA_RESULT_DATA = "result_data";

    private static final String CHANNEL_ID = "screenshot_capture";
    private static final int NOTIFICATION_ID = 1001;

    private HandlerThread captureThread;
    private Handler captureHandler;

    private ImageReader imageReader;
    private VirtualDisplay virtualDisplay;
    private MediaProjection mediaProjection;
    private MediaProjection.Callback projectionCallback;

    private boolean captured;
    private boolean finishing;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null) {
            stopSelf();
            return START_NOT_STICKY;
        }

        int resultCode =
                intent.getIntExtra(EXTRA_RESULT_CODE, 0);

        Intent resultData;

        if (Build.VERSION.SDK_INT >= 33) {
            resultData = intent.getParcelableExtra(
                    EXTRA_RESULT_DATA,
                    Intent.class
            );
        } else {
            resultData = intent.getParcelableExtra(
                    EXTRA_RESULT_DATA
            );
        }

        if (resultData == null) {
            stopSelf();
            return START_NOT_STICKY;
        }

        createNotificationChannel();

        startForeground(
                NOTIFICATION_ID,
                buildNotification()
        );

        captureThread =
                new HandlerThread("ScreenshotCapture");

        captureThread.start();

        captureHandler =
                new Handler(captureThread.getLooper());

        captureHandler.post(
                () -> startCapture(resultCode, resultData)
        );

        return START_NOT_STICKY;
    }

    private void startCapture(
            int resultCode,
            Intent resultData) {

        try {
            MediaProjectionManager manager =
                    (MediaProjectionManager)
                            getSystemService(MEDIA_PROJECTION_SERVICE);

            mediaProjection =
                    manager.getMediaProjection(
                            resultCode,
                            resultData
                    );

            if (mediaProjection == null) {
                finishCapture();
                return;
            }

            projectionCallback =
                    new MediaProjection.Callback() {
                        @Override
                        public void onStop() {
                            finishCapture();
                        }
                    };

            mediaProjection.registerCallback(
                    projectionCallback,
                    captureHandler
            );

            DisplayMetrics metrics =
                    new DisplayMetrics();

            WindowManager windowManager =
                    (WindowManager)
                            getSystemService(WINDOW_SERVICE);

            windowManager
                    .getDefaultDisplay()
                    .getRealMetrics(metrics);

            int width = metrics.widthPixels;
            int height = metrics.heightPixels;
            int density = metrics.densityDpi;

            imageReader =
                    ImageReader.newInstance(
                            width,
                            height,
                            android.graphics.PixelFormat.RGBA_8888,
                            2
                    );

            imageReader.setOnImageAvailableListener(
                    reader -> {

                        if (captured) {
                            return;
                        }

                        Image image = null;

                        try {
                            image =
                                    reader.acquireLatestImage();

                            if (image == null) {
                                return;
                            }

                            captured = true;

                            saveImage(image);

                        } catch (Exception e) {
                            e.printStackTrace();
                            finishCapture();

                        } finally {
                            if (image != null) {
                                image.close();
                            }
                        }
                    },
                    captureHandler
            );

            virtualDisplay =
                    mediaProjection.createVirtualDisplay(
                            "ScreenshotTest",
                            width,
                            height,
                            density,
                            DisplayManager
                                    .VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,
                            imageReader.getSurface(),
                            null,
                            captureHandler
                    );

        } catch (Exception e) {
            e.printStackTrace();
            finishCapture();
        }
    }

    private void saveImage(Image image) throws Exception {

        Image.Plane plane =
                image.getPlanes()[0];

        int pixelStride =
                plane.getPixelStride();

        int rowStride =
                plane.getRowStride();

        int rowPadding =
                rowStride
                        - pixelStride * image.getWidth();

        if (pixelStride != 4) {
            throw new IllegalStateException(
                    "Unexpected pixel stride: "
                            + pixelStride
            );
        }

        int bitmapWidth =
                image.getWidth()
                        + rowPadding / pixelStride;

        Bitmap paddedBitmap =
                Bitmap.createBitmap(
                        bitmapWidth,
                        image.getHeight(),
                        Bitmap.Config.ARGB_8888
                );

        plane.getBuffer().rewind();

        paddedBitmap.copyPixelsFromBuffer(
                plane.getBuffer()
        );

        Bitmap bitmap;

        if (bitmapWidth == image.getWidth()) {
            bitmap = paddedBitmap;
        } else {
            bitmap =
                    Bitmap.createBitmap(
                            paddedBitmap,
                            0,
                            0,
                            image.getWidth(),
                            image.getHeight()
                    );

            paddedBitmap.recycle();
        }

        ContentValues values =
                new ContentValues();

        String name =
                "Screenshot_"
                        + new SimpleDateFormat(
                                "yyyyMMdd_HHmmss_SSS",
                                Locale.US
                        ).format(new Date())
                        + ".png";

        values.put(
                MediaStore.Images.Media.DISPLAY_NAME,
                name
        );

        values.put(
                MediaStore.Images.Media.MIME_TYPE,
                "image/png"
        );

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {

            values.put(
                    MediaStore.Images.Media.RELATIVE_PATH,
                    Environment.DIRECTORY_PICTURES
                            + "/Screenshot Test"
            );

            values.put(
                    MediaStore.Images.Media.IS_PENDING,
                    1
            );
        }

        Uri uri =
                getContentResolver().insert(
                        MediaStore.Images.Media
                                .EXTERNAL_CONTENT_URI,
                        values
                );

        if (uri == null) {
            bitmap.recycle();

            throw new IllegalStateException(
                    "MediaStore insert returned null"
            );
        }

        try (
                OutputStream outputStream =
                        getContentResolver()
                                .openOutputStream(uri)
        ) {

            if (outputStream == null) {
                throw new IllegalStateException(
                        "Could not open output stream"
                );
            }

            // PNG is lossless. Android ignores the
            // quality value for PNG.
            if (!bitmap.compress(
                    Bitmap.CompressFormat.PNG,
                    0,
                    outputStream
            )) {
                throw new IllegalStateException(
                        "PNG compression failed"
                );
            }

        } catch (Exception e) {

            getContentResolver()
                    .delete(uri, null, null);

            throw e;

        } finally {
            bitmap.recycle();
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {

            ContentValues ready =
                    new ContentValues();

            ready.put(
                    MediaStore.Images.Media.IS_PENDING,
                    0
            );

            getContentResolver().update(
                    uri,
                    ready,
                    null,
                    null
            );
        }

        finishCapture();
    }

    private Notification buildNotification() {

        return new Notification.Builder(
                this,
                CHANNEL_ID
        )
                .setContentTitle("Taking screenshot")
                .setContentText(
                        "Capturing the current screen"
                )
                .setSmallIcon(
                        android.R.drawable.ic_menu_camera
                )
                .setOngoing(true)
                .build();
    }

    private void createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel =
                    new NotificationChannel(
                            CHANNEL_ID,
                            "Screenshot capture",
                            NotificationManager
                                    .IMPORTANCE_LOW
                    );

            NotificationManager manager =
                    getSystemService(
                            NotificationManager.class
                    );

            manager.createNotificationChannel(
                    channel
            );
        }
    }

    private synchronized void finishCapture() {

        if (finishing) {
            return;
        }

        finishing = true;

        if (virtualDisplay != null) {
            virtualDisplay.release();
            virtualDisplay = null;
        }

        if (imageReader != null) {
            imageReader.close();
            imageReader = null;
        }

        if (mediaProjection != null) {

            if (projectionCallback != null) {
                mediaProjection.unregisterCallback(
                        projectionCallback
                );

                projectionCallback = null;
            }

            mediaProjection.stop();
            mediaProjection = null;
        }

        if (captureThread != null) {
            captureThread.quitSafely();
            captureThread = null;
            captureHandler = null;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            stopForeground(
                    STOP_FOREGROUND_REMOVE
            );
        } else {
            stopForeground(true);
        }

        stopSelf();
    }

    @Override
    public void onDestroy() {

        if (virtualDisplay != null) {
            virtualDisplay.release();
            virtualDisplay = null;
        }

        if (imageReader != null) {
            imageReader.close();
            imageReader = null;
        }

        if (mediaProjection != null) {
            mediaProjection.stop();
            mediaProjection = null;
        }

        if (captureThread != null) {
            captureThread.quitSafely();
            captureThread = null;
            captureHandler = null;
        }

        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
