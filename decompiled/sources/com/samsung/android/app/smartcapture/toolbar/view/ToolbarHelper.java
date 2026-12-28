package com.samsung.android.app.smartcapture.toolbar.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/toolbar/view/ToolbarHelper;", "", "<init>", "()V", "toolbar_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarHelper {
    static {
        new ToolbarHelper();
    }

    private ToolbarHelper() {
    }

    /* JADX INFO: renamed from: a */
    public static final int m8322a(Context context, Point point) {
        AbstractC6405j.m14278f(context, "context");
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.main_toolbar_width);
        if (!resources.getBoolean(R.bool.screen_size_large)) {
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.main_toolbar_margin_horizontal);
            if (resources.getConfiguration().orientation == 1 || dimensionPixelSize > point.x - (dimensionPixelSize2 * 2)) {
                return point.x - (dimensionPixelSize2 * 2);
            }
        }
        return dimensionPixelSize;
    }
}
