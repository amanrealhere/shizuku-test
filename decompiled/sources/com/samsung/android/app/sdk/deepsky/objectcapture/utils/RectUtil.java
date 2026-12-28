package com.samsung.android.app.sdk.deepsky.objectcapture.utils;

import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ&\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/utils/RectUtil;", "", "<init>", "()V", "getScaledRect", "Landroid/graphics/RectF;", ImageConst.KEY_RECT, ImageConst.ImageUpscaleConst.KEY_SCALE_FACTOR, "", "offsetX", "offsetY", "Landroid/graphics/Rect;", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class RectUtil {
    public static final RectUtil INSTANCE = new RectUtil();

    private RectUtil() {
    }

    public final RectF getScaledRect(RectF rect, float scaleFactor, float offsetX, float offsetY) {
        AbstractC6405j.m14278f(rect, "rect");
        return new RectF((rect.left * scaleFactor) + offsetX, (rect.top * scaleFactor) + offsetY, (rect.right * scaleFactor) + offsetX, (rect.bottom * scaleFactor) + offsetY);
    }

    public final Rect getScaledRect(Rect rect, float scaleFactor, float offsetX, float offsetY) {
        AbstractC6405j.m14278f(rect, "rect");
        return new Rect((int) ((rect.left * scaleFactor) + offsetX), (int) ((rect.top * scaleFactor) + offsetY), (int) ((rect.right * scaleFactor) + offsetX), (int) ((rect.bottom * scaleFactor) + offsetY));
    }
}
