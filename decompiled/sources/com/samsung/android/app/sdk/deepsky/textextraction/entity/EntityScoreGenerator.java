package com.samsung.android.app.sdk.deepsky.textextraction.entity;

import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.util.EntityUtils;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0014\u0010\r\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\f\u0010\u0011\u001a\u00020\u000e*\u00020\u000bH\u0002J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityScoreGenerator;", "", "<init>", "()V", "measureEntityScore", "", "text", "", "entityType", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "imageRect", "distance", "", "Landroid/graphics/Point;", "to", "maxDistance", "normalize", "value", "maxValue", "checkRect", "", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class EntityScoreGenerator {

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EntityType.values().length];
            try {
                iArr[EntityType.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntityType.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntityType.URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void checkRect(Rect rect) {
        if (rect.width() < 1) {
            throw new IllegalArgumentException("width < 1");
        }
        if (rect.height() < 1) {
            throw new IllegalArgumentException("height < 1");
        }
        if (rect.left > rect.right) {
            throw new IllegalArgumentException("left > right");
        }
        if (rect.top > rect.bottom) {
            throw new IllegalArgumentException("top > bottom");
        }
    }

    private final double distance(Point point, Point point2) {
        return Math.sqrt(Math.pow(((double) point.y) - ((double) point2.y), 2.0d) + Math.pow(((double) point.x) - ((double) point2.x), 2.0d));
    }

    private final double maxDistance(Rect rect) {
        return Math.max(rect.width(), rect.height());
    }

    private final float normalize(double value, double maxValue) {
        return (float) (Math.abs(maxValue - value) / maxValue);
    }

    public final float measureEntityScore(String text, EntityType entityType, Rect rect, Rect imageRect) {
        Object objM20541a;
        AbstractC6405j.m14278f(text, "text");
        AbstractC6405j.m14278f(entityType, "entityType");
        AbstractC6405j.m14278f(rect, "rect");
        float fNormalize = 0.0f;
        if (EntityUtils.INSTANCE.isDateTimeEntity(entityType)) {
            return 0.0f;
        }
        if (imageRect != null) {
            try {
                checkRect(imageRect);
                objM20541a = Unit.f28134a;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            if (objM20541a instanceof C6864m) {
                objM20541a = null;
            }
            if (((Unit) objM20541a) != null) {
                if (rect.contains(imageRect.centerX(), imageRect.centerY())) {
                    return 1.0f;
                }
                fNormalize = normalize(distance(new Point(imageRect.centerX(), imageRect.centerY()), new Point(rect.centerX(), rect.centerY())), maxDistance(imageRect));
            }
        }
        float f11 = 0.8f;
        if (WhenMappings.$EnumSwitchMapping$0[entityType.ordinal()] == 1 && text.length() <= 4) {
            f11 = 0.7f;
        }
        return (fNormalize * 0.1f) + (f11 * 0.9f);
    }
}
