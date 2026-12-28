package com.samsung.android.app.smartcapture.solution.feature.context;

import android.graphics.Rect;
import android.net.Uri;
import com.samsung.android.app.smartcapture.solution.model.TranslationConfig;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import mu.C7340w;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/context/ScreenAiContext;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ScreenAiContext {

    /* JADX INFO: renamed from: a */
    public final Rect f16478a;

    /* JADX INFO: renamed from: b */
    public final Uri f16479b;

    /* JADX INFO: renamed from: c */
    public final List f16480c;

    /* JADX INFO: renamed from: d */
    public final ScreenMetaData f16481d;

    /* JADX INFO: renamed from: e */
    public final TranslationConfig f16482e;

    /* JADX INFO: renamed from: f */
    public final Map f16483f;

    /* JADX INFO: renamed from: g */
    public final boolean f16484g;

    public ScreenAiContext() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenAiContext)) {
            return false;
        }
        ScreenAiContext screenAiContext = (ScreenAiContext) obj;
        return AbstractC6405j.m14274b(this.f16478a, screenAiContext.f16478a) && AbstractC6405j.m14274b(this.f16479b, screenAiContext.f16479b) && AbstractC6405j.m14274b(this.f16480c, screenAiContext.f16480c) && AbstractC6405j.m14274b(this.f16481d, screenAiContext.f16481d) && AbstractC6405j.m14274b(this.f16482e, screenAiContext.f16482e) && AbstractC6405j.m14274b(this.f16483f, screenAiContext.f16483f) && this.f16484g == screenAiContext.f16484g;
    }

    public final int hashCode() {
        Rect rect = this.f16478a;
        int iHashCode = (rect == null ? 0 : rect.hashCode()) * 31;
        Uri uri = this.f16479b;
        int iM17541b = AbstractC8471a.m17541b((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31, 31, this.f16480c);
        ScreenMetaData screenMetaData = this.f16481d;
        int iHashCode2 = (iM17541b + (screenMetaData == null ? 0 : screenMetaData.hashCode())) * 31;
        TranslationConfig translationConfig = this.f16482e;
        return Boolean.hashCode(this.f16484g) + ((this.f16483f.hashCode() + ((iHashCode2 + (translationConfig != null ? translationConfig.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "ScreenAiContext(validRect=" + this.f16478a + ", mediaUri=" + this.f16479b + ", onScreenEntityList=" + this.f16480c + ", metadata=" + this.f16481d + ", translationConfig=" + this.f16482e + ", availableClassification=" + this.f16483f + ", isForeground=" + this.f16484g + ")";
    }

    public ScreenAiContext(Rect rect, Uri uri, List onScreenEntityList, ScreenMetaData screenMetaData, TranslationConfig translationConfig, Map availableClassification, boolean z9) {
        AbstractC6405j.m14278f(onScreenEntityList, "onScreenEntityList");
        AbstractC6405j.m14278f(availableClassification, "availableClassification");
        this.f16478a = rect;
        this.f16479b = uri;
        this.f16480c = onScreenEntityList;
        this.f16481d = screenMetaData;
        this.f16482e = translationConfig;
        this.f16483f = availableClassification;
        this.f16484g = z9;
    }

    public /* synthetic */ ScreenAiContext(int i11) {
        this(null, null, C7339v.f30921a, null, null, C7340w.f30922a, false);
    }
}
