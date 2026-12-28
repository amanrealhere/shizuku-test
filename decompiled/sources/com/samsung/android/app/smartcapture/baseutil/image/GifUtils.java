package com.samsung.android.app.smartcapture.baseutil.image;

import android.graphics.ImageDecoder;
import android.graphics.Point;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/image/GifUtils;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GifUtils {

    /* JADX INFO: renamed from: a */
    public static final String f13142a;

    static {
        new GifUtils();
        f13142a = "GifUtils";
    }

    private GifUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static final Point m6462a(String str) {
        String str2 = f13142a;
        Point point = new Point();
        try {
            ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(new File(str));
            AbstractC6405j.m14277e(sourceCreateSource, "createSource(...)");
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(sourceCreateSource);
            AbstractC6405j.m14276d(drawableDecodeDrawable, "null cannot be cast to non-null type android.graphics.drawable.AnimatedImageDrawable");
            AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) drawableDecodeDrawable;
            point.set(animatedImageDrawable.getIntrinsicWidth(), animatedImageDrawable.getIntrinsicHeight());
        } catch (IOException e2) {
            Log.m6502b(str2, e2.toString());
        } catch (UnsupportedOperationException e11) {
            Log.m6502b(str2, e11.toString());
        }
        Log.m6501a(str2, "getSizeOfGif movie width is : " + point.x + " and height is : " + point.y);
        return point;
    }
}
