package com.samsung.android.app.smartcapture.aiassist.translate;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslateLayoutInfo;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TranslateLayoutInfo {

    /* JADX INFO: renamed from: a */
    public final WeakReference f12259a;

    /* JADX INFO: renamed from: b */
    public final RectF f12260b;

    /* JADX INFO: renamed from: c */
    public final ScreenBoundaryInfo f12261c;

    /* JADX INFO: renamed from: d */
    public final int f12262d;

    /* JADX INFO: renamed from: e */
    public final int f12263e;

    /* JADX INFO: renamed from: f */
    public final int f12264f;

    /* JADX INFO: renamed from: g */
    public final int f12265g;

    /* JADX INFO: renamed from: h */
    public final int f12266h;

    /* JADX INFO: renamed from: i */
    public final int f12267i;

    public TranslateLayoutInfo(WeakReference weakContext, RectF boundaryRectF, ScreenBoundaryInfo screenBoundaryInfo) {
        Resources resources;
        AbstractC6405j.m14278f(weakContext, "weakContext");
        AbstractC6405j.m14278f(boundaryRectF, "boundaryRectF");
        AbstractC6405j.m14278f(screenBoundaryInfo, "screenBoundaryInfo");
        this.f12259a = weakContext;
        this.f12260b = boundaryRectF;
        this.f12261c = screenBoundaryInfo;
        Context context = (Context) weakContext.get();
        if (context == null || (resources = context.getResources()) == null) {
            return;
        }
        this.f12262d = resources.getDimensionPixelSize(R.dimen.ai_select_translate_lang_change_layout_container_height);
        this.f12263e = resources.getDimensionPixelSize(R.dimen.ai_select_translate_lang_change_layout_height);
        this.f12264f = resources.getDimensionPixelSize(R.dimen.ai_select_translate_lang_change_layout_container_margin_to_boundary_rect);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ai_select_toolbar_layout_container_height);
        this.f12265g = dimensionPixelSize;
        int dimensionPixelSize2 = (dimensionPixelSize - resources.getDimensionPixelSize(R.dimen.ai_select_toolbar_layout_basic_height)) / 2;
        this.f12266h = resources.getDimensionPixelSize(R.dimen.ai_select_capsule_inside_layout_margin);
        this.f12267i = (int) (resources.getDimension(R.dimen.ai_select_toolbar_padding_top_bottom) - dimensionPixelSize2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranslateLayoutInfo)) {
            return false;
        }
        TranslateLayoutInfo translateLayoutInfo = (TranslateLayoutInfo) obj;
        return AbstractC6405j.m14274b(this.f12259a, translateLayoutInfo.f12259a) && AbstractC6405j.m14274b(this.f12260b, translateLayoutInfo.f12260b) && AbstractC6405j.m14274b(this.f12261c, translateLayoutInfo.f12261c);
    }

    public final int hashCode() {
        return this.f12261c.hashCode() + ((this.f12260b.hashCode() + (this.f12259a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TranslateLayoutInfo(weakContext=" + this.f12259a + ", boundaryRectF=" + this.f12260b + ", screenBoundaryInfo=" + this.f12261c + ")";
    }
}
