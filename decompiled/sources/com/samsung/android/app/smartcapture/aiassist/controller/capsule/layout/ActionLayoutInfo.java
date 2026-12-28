package com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/layout/ActionLayoutInfo;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ActionLayoutInfo {

    /* JADX INFO: renamed from: a */
    public final WeakReference f11051a;

    /* JADX INFO: renamed from: b */
    public final int f11052b;

    /* JADX INFO: renamed from: c */
    public final int f11053c;

    /* JADX INFO: renamed from: d */
    public final RectF f11054d;

    /* JADX INFO: renamed from: e */
    public final ScreenBoundaryInfo f11055e;

    /* JADX INFO: renamed from: f */
    public final int f11056f;

    /* JADX INFO: renamed from: g */
    public final int f11057g;

    /* JADX INFO: renamed from: h */
    public final int f11058h;

    /* JADX INFO: renamed from: i */
    public final int f11059i;

    /* JADX INFO: renamed from: j */
    public final int f11060j;

    /* JADX INFO: renamed from: k */
    public final int f11061k;

    /* JADX INFO: renamed from: l */
    public final int f11062l;

    public ActionLayoutInfo(WeakReference weakContext, int i11, int i12, RectF rectF, ScreenBoundaryInfo screenBoundaryInfo) {
        Resources resources;
        AbstractC6405j.m14278f(weakContext, "weakContext");
        AbstractC6405j.m14278f(screenBoundaryInfo, "screenBoundaryInfo");
        this.f11051a = weakContext;
        this.f11052b = i11;
        this.f11053c = i12;
        this.f11054d = rectF;
        this.f11055e = screenBoundaryInfo;
        Context context = (Context) weakContext.get();
        if (context == null || (resources = context.getResources()) == null) {
            return;
        }
        this.f11056f = resources.getDimensionPixelSize(R.dimen.ai_select_capsule_height_width);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ai_select_toolbar_layout_container_height);
        this.f11058h = dimensionPixelSize;
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.ai_select_toolbar_layout_basic_height);
        this.f11057g = dimensionPixelSize2;
        this.f11059i = resources.getDimensionPixelSize(R.dimen.ai_select_toolbar_layout_bottom_margin);
        this.f11060j = resources.getDimensionPixelSize(R.dimen.ai_select_capsule_crop_handler_margin);
        this.f11061k = resources.getDimensionPixelSize(R.dimen.ai_select_capsule_inside_layout_margin);
        this.f11062l = (int) (resources.getDimension(R.dimen.ai_select_toolbar_padding_top_bottom) - ((dimensionPixelSize - dimensionPixelSize2) / 2));
    }

    /* JADX INFO: renamed from: a */
    public final float m5773a() {
        ScreenBoundaryInfo screenBoundaryInfo = this.f11055e;
        return (((screenBoundaryInfo.m5977g().y - screenBoundaryInfo.m5973c().bottom) - this.f11054d.bottom) - this.f11062l) - this.f11059i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionLayoutInfo)) {
            return false;
        }
        ActionLayoutInfo actionLayoutInfo = (ActionLayoutInfo) obj;
        return AbstractC6405j.m14274b(this.f11051a, actionLayoutInfo.f11051a) && this.f11052b == actionLayoutInfo.f11052b && this.f11053c == actionLayoutInfo.f11053c && AbstractC6405j.m14274b(this.f11054d, actionLayoutInfo.f11054d) && AbstractC6405j.m14274b(this.f11055e, actionLayoutInfo.f11055e);
    }

    public final int hashCode() {
        return this.f11055e.hashCode() + ((this.f11054d.hashCode() + AbstractC2834b.m8485b(this.f11053c, AbstractC2834b.m8485b(this.f11052b, this.f11051a.hashCode() * 31, 31), 31)) * 31);
    }

    public final String toString() {
        return "ActionLayoutInfo(weakContext=" + this.f11051a + ", capsuleLayoutWithGlowHeight=" + this.f11052b + ", capsuleLayoutPadding=" + this.f11053c + ", boundaryRectF=" + this.f11054d + ", screenBoundaryInfo=" + this.f11055e + ")";
    }
}
