package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import java.util.ArrayList;
import kotlin.Metadata;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/DocumentEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class DocumentEntity implements OnScreenEntity {

    /* JADX INFO: renamed from: a */
    public final Rect f16667a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f16668b;

    public DocumentEntity(Rect rect, ArrayList arrayList) {
        this.f16667a = rect;
        this.f16668b = arrayList;
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: c */
    public final boolean mo7877c() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DocumentEntity)) {
            return false;
        }
        DocumentEntity documentEntity = (DocumentEntity) obj;
        return this.f16667a.equals(documentEntity.f16667a) && Float.compare(1.0f, 1.0f) == 0 && this.f16668b.equals(documentEntity.f16668b);
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF16667a() {
        return this.f16667a;
    }

    public final int hashCode() {
        return this.f16668b.hashCode() + AbstractC0073a.m149a(1.0f, this.f16667a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "DocumentEntity(rect=" + this.f16667a + ", confidence=1.0, corners=" + this.f16668b + ")";
    }
}
