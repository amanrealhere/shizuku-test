package com.samsung.android.app.smartcapture.baseutil.notification;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseNotification {

    /* JADX INFO: renamed from: a */
    public final Context f13278a;

    public class DecodeImageTask {

        /* JADX INFO: renamed from: a */
        public final ExecutorService f13279a = Executors.newSingleThreadExecutor();

        /* JADX INFO: renamed from: b */
        public final Handler f13280b = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: c */
        public Future f13281c;

        /* JADX INFO: renamed from: d */
        public final Bitmap f13282d;

        /* JADX INFO: renamed from: e */
        public final String f13283e;

        /* JADX INFO: renamed from: f */
        public final String f13284f;

        /* JADX INFO: renamed from: g */
        public final int f13285g;

        /* JADX INFO: renamed from: h */
        public final boolean f13286h;

        /* JADX INFO: renamed from: i */
        public final List f13287i;

        public static final class DecodeResult extends Record {

            /* JADX INFO: renamed from: a */
            public final Bitmap f13292a;

            /* JADX INFO: renamed from: b */
            public final Bitmap f13293b;

            public DecodeResult(Bitmap bitmap, Bitmap bitmap2) {
                this.f13292a = bitmap;
                this.f13293b = bitmap2;
            }

            @Override // java.lang.Record
            public final boolean equals(Object obj) {
                if (!(obj instanceof DecodeResult)) {
                    return false;
                }
                DecodeResult decodeResult = (DecodeResult) obj;
                return Objects.equals(this.f13292a, decodeResult.f13292a) && Objects.equals(this.f13293b, decodeResult.f13293b);
            }

            @Override // java.lang.Record
            public final int hashCode() {
                return Objects.hashCode(this.f13293b) + (Objects.hashCode(this.f13292a) * 31);
            }

            @Override // java.lang.Record
            public final String toString() {
                Object[] objArr = {this.f13292a, this.f13293b};
                String[] strArrSplit = "a;b".length() == 0 ? new String[0] : "a;b".split(";");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(DecodeResult.class.getSimpleName());
                sb2.append("[");
                for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                    sb2.append(strArrSplit[i11]);
                    sb2.append("=");
                    sb2.append(objArr[i11]);
                    if (i11 != strArrSplit.length - 1) {
                        sb2.append(ArcCommonLog.TAG_COMMA);
                    }
                }
                sb2.append("]");
                return sb2.toString();
            }
        }

        public DecodeImageTask(Bitmap bitmap, String str, String str2, int i11, boolean z9, List list) {
            this.f13282d = bitmap;
            this.f13283e = str;
            this.f13284f = str2;
            this.f13285g = i11;
            this.f13286h = z9;
            this.f13287i = list;
        }

        /* JADX INFO: renamed from: b */
        public static void m6548b(Bitmap... bitmapArr) {
            for (Bitmap bitmap : bitmapArr) {
                if (bitmap != null && !bitmap.isRecycled()) {
                    try {
                        bitmap.recycle();
                    } catch (Exception e2) {
                        Log.m6503c("DecodeImageTask", "Error recycling bitmap", e2);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final DecodeResult m6549a() {
            Context context = BaseNotification.this.f13278a;
            String str = this.f13283e;
            if (str == null) {
                Log.m6502b("DecodeImageTask", "decodeImage() filePath is null");
                return null;
            }
            Thread.currentThread().setName("DecodeImageTask");
            Bitmap bitmapDecodeFile = this.f13282d;
            if (bitmapDecodeFile == null || bitmapDecodeFile.isRecycled()) {
                bitmapDecodeFile = BitmapFactory.decodeFile(str);
            }
            if (bitmapDecodeFile == null) {
                Log.m6502b("DecodeImageTask", "decodeImage() Could not decode the image file: ".concat(str));
                return null;
            }
            Bitmap bitmapM6550a = NotificationUtils.m6550a(context, bitmapDecodeFile);
            int width = bitmapDecodeFile.getWidth();
            int height = bitmapDecodeFile.getHeight();
            Resources resources = context.getResources();
            Matrix matrix = new Matrix();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_large_icon_height);
            float f11 = dimensionPixelSize;
            float fMin = f11 / Math.min(width, height);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, bitmapDecodeFile.getConfig());
            matrix.setScale(fMin, fMin);
            matrix.postTranslate((f11 - (width * fMin)) / 2.0f, (f11 - (fMin * height)) / 2.0f);
            Canvas canvas = new Canvas();
            canvas.setBitmap(bitmapCreateBitmap);
            canvas.drawBitmap(bitmapDecodeFile, matrix, null);
            return new DecodeResult(bitmapM6550a, bitmapCreateBitmap);
        }
    }

    public BaseNotification(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f13278a = applicationContext;
        ((NotificationManager) applicationContext.getSystemService("notification")).createNotificationChannel(new NotificationChannel("samsung_capture", FeatureUtils.m6377a(applicationContext), 2));
    }

    /* JADX INFO: renamed from: a */
    public static void m6545a(BaseNotification baseNotification, Bitmap bitmap, Bitmap bitmap2, String str, String str2, int i11, boolean z9, List list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = baseNotification.f13278a;
        Notification.Builder smallIcon = new Notification.Builder(context, "samsung_capture").setSmallIcon(com.samsung.android.app.smartcapture.R.drawable.stat_sys_capture);
        if (bitmap != null) {
            Notification.BigPictureStyle bigPictureStyleBigPicture = new Notification.BigPictureStyle().bigPicture(bitmap);
            bigPictureStyleBigPicture.bigLargeIcon((Bitmap) null);
            smallIcon.setStyle(bigPictureStyleBigPicture);
        }
        Notification.Builder category = new Notification.Builder(context, "samsung_capture").setSmallIcon(com.samsung.android.app.smartcapture.R.drawable.stat_sys_capture).setCategory("progress");
        smallIcon.setPublicVersion(category.build());
        if (bitmap2 != null) {
            smallIcon.setLargeIcon(bitmap2);
        }
        Uri uriM6432b = MediaUtils.m6432b(context, str2);
        if (uriM6432b == null) {
            Log.m6502b("BaseNotification", "showNotification() Failed to get media provider URI : " + str2);
            m6546b(context);
            return;
        }
        Resources resources = context.getResources();
        Intent intent = new Intent();
        intent.setClass(context, ScreenshotShareActivity.class);
        intent.addFlags(268730368);
        intent.putExtra("AbsolutePath", str2);
        intent.putExtra("uri", uriM6432b);
        intent.putExtra("originId", i11);
        intent.putExtra("mimeType", str);
        int i12 = i11 * 10;
        smallIcon.addAction(new Notification.Action.Builder((Icon) null, context.getResources().getString(com.samsung.android.app.smartcapture.R.string.share), PendingIntent.getActivity(context, i12 + 2, intent, 335544320)).build());
        boolean zEquals = "image/gif".equals(MediaUtils.m6431a(str2));
        ArrayList arrayList = new ArrayList();
        if (zEquals) {
            arrayList.add(new ComponentName(ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME, "com.sec.android.mimage.photoretouching.agif.MotionPhotoActivity"));
        } else {
            arrayList.add(new ComponentName(ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME, ServiceManagerUtil.PHOTO_EDIT_ACTIVITY_CLASS_NAME));
            arrayList.add(new ComponentName("com.dama.paperartist", "com.dama.paperartist.PaperArtistActivity"));
            arrayList.add(new ComponentName("air.com.adobe.pstouch.oem1", "air.com.adobe.pstouch.oem1.AppEntry"));
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                Intent intent2 = new Intent();
                intent2.setClass(context, ScreenshotEditorDownloadActivity.class);
                context.grantUriPermission(ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME, uriM6432b, 3);
                intent2.putExtra("originId", i11);
                smallIcon.addAction(new Notification.Action.Builder((Icon) null, context.getResources().getString(com.samsung.android.app.smartcapture.R.string.notification_edit), PendingIntent.getActivity(context, i12 + 3, intent2, 335544320)).build());
                break;
            }
            ComponentName componentName = (ComponentName) it.next();
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                try {
                    if (packageManager.getActivityInfo(componentName, 128) != null) {
                        Intent intent3 = new Intent();
                        if (zEquals) {
                            intent3.setClass(context, ScreenshotGifEditResolveActivity.class);
                        } else {
                            intent3.setClass(context, ScreenshotEditResolveActivity.class);
                        }
                        intent3.addFlags(268730368);
                        intent3.putExtra("AbsolutePath", str2);
                        intent3.putExtra("uri", uriM6432b);
                        intent3.putExtra("originId", i11);
                        intent3.putExtra("mimeType", str);
                        smallIcon.addAction(new Notification.Action.Builder((Icon) null, context.getResources().getString(com.samsung.android.app.smartcapture.R.string.notification_edit), PendingIntent.getActivity(context, i12 + 3, intent3, 335544320)).build());
                        break;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    continue;
                }
            }
        }
        Intent intent4 = new Intent();
        intent4.setClass(context, ScreenshotDeleteActivity.class);
        intent4.addFlags(268730368);
        intent4.putExtra("AbsolutePath", str2);
        intent4.putExtra("uri", uriM6432b);
        intent4.putExtra("originId", i11);
        intent4.putExtra("mimeType", str);
        smallIcon.addAction(new Notification.Action.Builder((Icon) null, context.getResources().getString(com.samsung.android.app.smartcapture.R.string.notification_delete), PendingIntent.getActivity(context, i12 + 4, intent4, 335544320)).build());
        Intent intent5 = new Intent();
        intent5.setClass(context, ScreenshotViewActivity.class);
        intent5.addFlags(268468224);
        intent5.putExtra("AbsolutePath", str2);
        intent5.putExtra("uri", uriM6432b);
        intent5.putExtra("originId", i11);
        intent5.putExtra("mimeType", str);
        String string = resources.getString(com.samsung.android.app.smartcapture.R.string.screenshot_notification_title);
        String string2 = resources.getString(com.samsung.android.app.smartcapture.R.string.save_in_gallery_noti_content_title);
        int size = list.size();
        if (size > 0) {
            int i13 = size > 1 ? com.samsung.android.app.smartcapture.R.string.screenshot_detected_multiple_template : com.samsung.android.app.smartcapture.R.string.screenshot_detected_template;
            StringBuilder sbM8500q = AbstractC2834b.m8500q(string2, "\n");
            sbM8500q.append(String.format(resources.getString(i13), list.get(0)));
            string2 = sbM8500q.toString();
            String string3 = ((CharSequence) list.get(0)).toString();
            HashMap map = SamsungAnalyticsUtils.f12841a;
            SmartCaptureSamsungAnalyticsUtils.m6196b("900", "9003", string3);
        }
        smallIcon.setContentTitle(string).setContentIntent(PendingIntent.getActivity(context, 57550, intent5, 335544320)).setShowWhen(true).setAutoCancel(true).setOnlyAlertOnce(z9).setGroup("samsung_capture_group_key").setWhen(jCurrentTimeMillis);
        category.setContentTitle(string).setContentIntent(PendingIntent.getActivity(context, 57551, intent5, 335544320)).setShowWhen(true).setWhen(jCurrentTimeMillis);
        HashMap map2 = DeviceUtils.f12964a;
        if (!Rune.f13071l && !DeviceUtils.m6289N(context)) {
            smallIcon.setContentText(string2);
            category.setContentText(string2);
        }
        smallIcon.setPublicVersion(category.build());
        Notification notificationBuild = smallIcon.build();
        Context applicationContext = context.getApplicationContext();
        notificationBuild.flags &= -33;
        notificationBuild.extras.putCharSequence("android.substName", FeatureUtils.m6377a(context));
        ((NotificationManager) applicationContext.getSystemService("notification")).notify(5755, notificationBuild);
        Log.m6504d("BaseNotification", "showNotification, duration: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    /* JADX INFO: renamed from: b */
    public static void m6546b(Context context) {
        ((NotificationManager) context.getApplicationContext().getSystemService("notification")).cancel(5755);
    }

    /* JADX INFO: renamed from: c */
    public final void m6547c(Bitmap bitmap, String str, String str2, int i11, boolean z9, List list) {
        Log.m6501a("BaseNotification", "showNotification() mimeType : " + str + ", filePath : " + str2);
        DecodeImageTask decodeImageTask = new DecodeImageTask(bitmap, str2, str, i11, z9, list);
        decodeImageTask.f13281c = decodeImageTask.f13279a.submit(new RunnableC2349b(0, decodeImageTask, new AtomicReference()));
    }
}
