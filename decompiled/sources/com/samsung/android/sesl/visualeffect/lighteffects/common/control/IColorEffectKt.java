package com.samsung.android.sesl.visualeffect.lighteffects.common.control;

import android.graphics.PointF;
import android.util.Size;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m14256d2 = {"toPointF", "Landroid/graphics/PointF;", "Landroid/util/Size;", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class IColorEffectKt {
    public static final PointF toPointF(Size size) {
        AbstractC6405j.m14278f(size, "<this>");
        return new PointF(size.getWidth(), size.getHeight());
    }
}
