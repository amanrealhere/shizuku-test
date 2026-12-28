package com.samsung.android.app.smartcapture.solution.feature.context;

import android.graphics.Rect;
import android.net.Uri;
import com.samsung.android.app.smartcapture.solution.model.ClassificationMethod;
import com.samsung.android.app.smartcapture.solution.model.TranslationConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7340w;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/feature/context/ScreenAiContextBuilder;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenAiContextBuilder {

    /* JADX INFO: renamed from: a */
    public Rect f16485a;

    /* JADX INFO: renamed from: b */
    public Uri f16486b;

    /* JADX INFO: renamed from: d */
    public ScreenMetaData f16488d;

    /* JADX INFO: renamed from: e */
    public TranslationConfig f16489e;

    /* JADX INFO: renamed from: g */
    public boolean f16491g;

    /* JADX INFO: renamed from: c */
    public List f16487c = C7339v.f30921a;

    /* JADX INFO: renamed from: f */
    public Map f16490f = C7340w.f30922a;

    /* JADX INFO: renamed from: a */
    public final void m7839a(ScreenAiContext screenAiContext) {
        this.f16485a = screenAiContext.f16478a;
        this.f16486b = screenAiContext.f16479b;
        this.f16488d = screenAiContext.f16481d;
        this.f16489e = screenAiContext.f16482e;
        this.f16490f = screenAiContext.f16483f;
        this.f16487c = screenAiContext.f16480c;
        this.f16491g = screenAiContext.f16484g;
    }

    /* JADX INFO: renamed from: b */
    public final void m7840b(ArrayList arrayList) {
        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList, 10));
        if (iM15647a < 16) {
            iM15647a = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
        for (Object obj : arrayList) {
            linkedHashMap.put(obj, ClassificationMethod.RULE_AND_SMALL_MODEL);
        }
        this.f16490f = linkedHashMap;
    }
}
