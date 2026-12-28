package com.samsung.android.app.smartcapture.solution.solutionadapter.table.pipeline;

import android.graphics.Rect;
import kotlin.Metadata;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/pipeline/TableRegion;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TableRegion {

    /* JADX INFO: renamed from: a */
    public final Rect f17566a;

    /* JADX INFO: renamed from: b */
    public final TableStructure f17567b;

    public TableRegion(Rect rect, TableStructure tableStructure) {
        this.f17566a = rect;
        this.f17567b = tableStructure;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableRegion)) {
            return false;
        }
        TableRegion tableRegion = (TableRegion) obj;
        return this.f17566a.equals(tableRegion.f17566a) && Float.compare(1.0f, 1.0f) == 0 && this.f17567b.equals(tableRegion.f17567b);
    }

    public final int hashCode() {
        return this.f17567b.hashCode() + AbstractC0073a.m149a(1.0f, this.f17566a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "TableRegion(rect=" + this.f17566a + ", confidence=1.0, provisional=" + this.f17567b + ")";
    }
}
