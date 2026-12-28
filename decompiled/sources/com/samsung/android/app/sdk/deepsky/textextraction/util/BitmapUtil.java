package com.samsung.android.app.sdk.deepsky.textextraction.util;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/BitmapUtil;", "", "<init>", "()V", "getCroppedBitmap", "Landroid/graphics/Bitmap;", "validRect", "Landroid/graphics/Rect;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class BitmapUtil {
    public static final BitmapUtil INSTANCE = new BitmapUtil();

    private BitmapUtil() {
    }

    public final Bitmap getCroppedBitmap(Bitmap bitmap, Rect validRect) {
        AbstractC6405j.m14278f(bitmap, "<this>");
        AbstractC6405j.m14278f(validRect, "validRect");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, validRect.left, validRect.top, validRect.width(), validRect.height());
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }
}
