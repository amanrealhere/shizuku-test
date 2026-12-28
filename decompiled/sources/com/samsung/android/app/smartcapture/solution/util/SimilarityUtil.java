package com.samsung.android.app.smartcapture.solution.util;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/SimilarityUtil;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SimilarityUtil {

    /* JADX INFO: renamed from: a */
    public static final SimilarityUtil f17650a = new SimilarityUtil();

    private SimilarityUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static float m8303a(float[] vec1, float[] vec2) {
        AbstractC6405j.m14278f(vec1, "vec1");
        AbstractC6405j.m14278f(vec2, "vec2");
        int iMin = Math.min(vec1.length, vec2.length);
        float f11 = 0.0f;
        float f12 = 0.0f;
        for (int i11 = 0; i11 < iMin; i11++) {
            f12 += vec1[i11] * vec2[i11];
        }
        float f13 = 0.0f;
        for (float f14 : vec1) {
            f13 += f14 * f14;
        }
        float fSqrt = (float) Math.sqrt(f13);
        for (float f15 : vec2) {
            f11 += f15 * f15;
        }
        return f12 / (((float) Math.sqrt(f11)) * fSqrt);
    }
}
