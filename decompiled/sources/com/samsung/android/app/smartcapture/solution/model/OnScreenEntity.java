package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\t\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n¨\u0006\u000bÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "", "Lcom/samsung/android/app/smartcapture/solution/model/BoundaryEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/CategorizableScreenEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/ClippedImageEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/DocumentEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/HeroEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/IconEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/TableEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/TextEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/TranslatableTextEntity;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public interface OnScreenEntity {
    /* JADX INFO: renamed from: a */
    default boolean mo7867a() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    default boolean mo7877c() {
        return true;
    }

    Rect getRect();
}
