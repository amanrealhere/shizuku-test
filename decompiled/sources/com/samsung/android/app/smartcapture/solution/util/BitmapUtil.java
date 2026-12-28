package com.samsung.android.app.smartcapture.solution.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Environment;
import androidx.core.content.FileProvider;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/BitmapUtil;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BitmapUtil {

    /* JADX INFO: renamed from: a */
    public static final BitmapUtil f17630a = new BitmapUtil();

    /* JADX INFO: renamed from: b */
    public static final List f17631b = AbstractC7333p.m15780j("com.samsung.android.spay", "com.samsung.android.smartsuggestions");

    private BitmapUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m8290a(Bitmap bitmap) {
        int width = bitmap.getWidth() + 200;
        int height = bitmap.getHeight() + 200;
        Bitmap.Config config = bitmap.getConfig();
        AbstractC6405j.m14275c(config);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        float f11 = 100;
        canvas.drawBitmap(bitmap, f11, f11, (Paint) null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static String m8291b(Context context) {
        AbstractC6405j.m14278f(context, "context");
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            Log.m6502b("BitmapUtil", "Cache directory is unavailable (context.cacheDir is null). Cannot create image path.");
            throw new IllegalStateException("Cache directory is not available, cannot proceed to create image path.");
        }
        String absolutePath = cacheDir.getAbsolutePath();
        String str = File.separator;
        String strM19442h = AbstractC10177l0.m19442h(absolutePath, str, Environment.DIRECTORY_SCREENSHOTS);
        File file = new File(strM19442h);
        if (file.exists() || file.mkdirs()) {
            return AbstractC10177l0.m19442h(strM19442h, str, "ai_select_share_temp.jpg");
        }
        throw new IllegalArgumentException("Default Save Path Creation Error");
    }

    /* JADX INFO: renamed from: c */
    public static Bitmap m8292c(int i11, Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "<this>");
        float f11 = i11;
        float width = f11 / bitmap.getWidth();
        float height = f11 / bitmap.getHeight();
        if (width < 1.0f || height < 1.0f) {
            return bitmap;
        }
        if (width >= height) {
            width = height;
        }
        try {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * width), (int) (bitmap.getHeight() * width), true);
            Log.m6501a("BitmapUtil", "resizedBitmap bitmap:: height:: " + bitmapCreateScaledBitmap.getHeight() + " width:: " + bitmapCreateScaledBitmap.getWidth());
            return bitmapCreateScaledBitmap;
        } catch (Throwable th2) {
            AbstractC11267qe.m20541a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Uri m8293d(Context context, Bitmap bitmap) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        String strM8291b = m8291b(context);
        if (!ImageUtils.m6479p(bitmap, strM8291b)) {
            Log.m6502b("BitmapUtil", "saveWindowBitmap failed");
            Uri uri = Uri.EMPTY;
            AbstractC6405j.m14275c(uri);
            return uri;
        }
        Uri uriM814d = FileProvider.m814d(context, new File(strM8291b), context.getApplicationContext().getPackageName() + ".fileprovider");
        if (uriM814d == null) {
            Uri uri2 = Uri.EMPTY;
            AbstractC6405j.m14275c(uri2);
            return uri2;
        }
        for (String str : f17631b) {
            f17630a.getClass();
            context.grantUriPermission(str, uriM814d, 1);
        }
        Log.m6501a("BitmapUtil", "getUri() Granted URI permission");
        return uriM814d;
    }
}
