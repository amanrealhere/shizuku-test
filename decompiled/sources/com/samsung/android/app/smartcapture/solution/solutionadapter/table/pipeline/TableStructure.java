package com.samsung.android.app.smartcapture.solution.solutionadapter.table.pipeline;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/pipeline/TableStructure;", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TableStructure {

    /* JADX INFO: renamed from: a */
    public final int f17568a;

    /* JADX INFO: renamed from: b */
    public final int f17569b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f17570c;

    public TableStructure(ArrayList arrayList, int i11, int i12) {
        this.f17568a = i11;
        this.f17569b = i12;
        this.f17570c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TableStructure)) {
            return false;
        }
        TableStructure tableStructure = (TableStructure) obj;
        return this.f17568a == tableStructure.f17568a && this.f17569b == tableStructure.f17569b && this.f17570c.equals(tableStructure.f17570c);
    }

    public final int hashCode() {
        return this.f17570c.hashCode() + AbstractC2834b.m8485b(this.f17569b, Integer.hashCode(this.f17568a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM8502s = AbstractC2834b.m8502s("TableStructure(rowCount=", ", columnCount=", ", cells=", this.f17568a, this.f17569b);
        sbM8502s.append(this.f17570c);
        sbM8502s.append(")");
        return sbM8502s.toString();
    }
}
