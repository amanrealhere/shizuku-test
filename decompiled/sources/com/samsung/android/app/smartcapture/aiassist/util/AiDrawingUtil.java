package com.samsung.android.app.smartcapture.aiassist.util;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.aiassist.repository.RepositoryInjector;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/AiDrawingUtil;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingUtil {

    /* JADX INFO: renamed from: a */
    public static final AiDrawingUtil f12420a = new AiDrawingUtil();

    private AiDrawingUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static String m6069a(Context context, Bitmap bitmap) {
        String strM6015c = RepositoryInjector.m6012a(context).m6015c(true);
        if (bitmap != null) {
            ImageUtils.m6471h(bitmap, strM6015c, Bitmap.CompressFormat.JPEG);
            return strM6015c;
        }
        Log.m6502b("AiDrawing", "saveImageFile : bitmap is null!");
        return "";
    }
}
