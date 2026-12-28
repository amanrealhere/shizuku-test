package com.samsung.android.app.smartcapture.solution.solutionadapter.table.pipeline;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/pipeline/TableCellLayout;", "", "<init>", "()V", "PlacedCell", "Result", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TableCellLayout {

    /* JADX INFO: renamed from: a */
    public static final TableCellLayout f17557a = new TableCellLayout();

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/pipeline/TableCellLayout$PlacedCell;", "T", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class PlacedCell<T> {

        /* JADX INFO: renamed from: a */
        public final Object f17558a;

        /* JADX INFO: renamed from: b */
        public final int f17559b;

        /* JADX INFO: renamed from: c */
        public final int f17560c;

        /* JADX INFO: renamed from: d */
        public final int f17561d;

        /* JADX INFO: renamed from: e */
        public final int f17562e;

        public PlacedCell(Object obj, int i11, int i12, int i13, int i14) {
            this.f17558a = obj;
            this.f17559b = i11;
            this.f17560c = i12;
            this.f17561d = i13;
            this.f17562e = i14;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlacedCell)) {
                return false;
            }
            PlacedCell placedCell = (PlacedCell) obj;
            return AbstractC6405j.m14274b(this.f17558a, placedCell.f17558a) && this.f17559b == placedCell.f17559b && this.f17560c == placedCell.f17560c && this.f17561d == placedCell.f17561d && this.f17562e == placedCell.f17562e;
        }

        public final int hashCode() {
            Object obj = this.f17558a;
            return Integer.hashCode(this.f17562e) + AbstractC2834b.m8485b(this.f17561d, AbstractC2834b.m8485b(this.f17560c, AbstractC2834b.m8485b(this.f17559b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PlacedCell(item=");
            sb2.append(this.f17558a);
            sb2.append(", rowIndex=");
            sb2.append(this.f17559b);
            sb2.append(", columnIndex=");
            AbstractC6317a.m14178v(sb2, this.f17560c, ", rowSpan=", this.f17561d, ", columnSpan=");
            return AbstractC6317a.m14169m(sb2, this.f17562e, ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/table/pipeline/TableCellLayout$Result;", "T", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Result<T> {

        /* JADX INFO: renamed from: a */
        public final ArrayList f17563a;

        /* JADX INFO: renamed from: b */
        public final int f17564b;

        /* JADX INFO: renamed from: c */
        public final int f17565c;

        public Result(ArrayList arrayList, int i11, int i12) {
            this.f17563a = arrayList;
            this.f17564b = i11;
            this.f17565c = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Result)) {
                return false;
            }
            Result result = (Result) obj;
            return this.f17563a.equals(result.f17563a) && this.f17564b == result.f17564b && this.f17565c == result.f17565c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f17565c) + AbstractC2834b.m8485b(this.f17564b, this.f17563a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Result(cells=");
            sb2.append(this.f17563a);
            sb2.append(", rowCount=");
            sb2.append(this.f17564b);
            sb2.append(", columnCount=");
            return AbstractC6317a.m14169m(sb2, this.f17565c, ")");
        }
    }

    private TableCellLayout() {
    }

    /* JADX INFO: renamed from: a */
    public static Result m8253a(ArrayList arrayList, Function1 function1) {
        Object obj;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int iMax = 0;
        int i11 = 0;
        for (Object obj2 : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            int i13 = 0;
            for (Object obj3 : (List) obj2) {
                Pair pair = (Pair) function1.invoke(obj3);
                int iIntValue = ((Number) pair.f28131a).intValue();
                int iIntValue2 = ((Number) pair.f28132b).intValue();
                int iM20596c = AbstractC11346v1.m20596c(iIntValue, 1, arrayList.size() - i11);
                int iM20596c2 = AbstractC11346v1.m20596c(iIntValue2, 1, 64);
                int i14 = i13;
                while (true) {
                    f17557a.getClass();
                    obj = obj3;
                    if (!hashSet.contains(Long.valueOf((((long) i14) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) i11) << 32)))) {
                        break;
                    }
                    i14++;
                    obj3 = obj;
                }
                for (int i15 = 0; i15 < iM20596c; i15++) {
                    int i16 = 0;
                    while (i16 < iM20596c2) {
                        hashSet.add(Long.valueOf((((long) (i11 + i15)) << 32) | (((long) (i14 + i16)) & SeslTokenColorPrimitives.basic_token_gray_white)));
                        i16++;
                        iMax = iMax;
                    }
                }
                arrayList2.add(new PlacedCell(obj, i11, i14, iM20596c, iM20596c2));
                i13 = i14 + iM20596c2;
                iMax = Math.max(iMax, i13);
            }
            i11 = i12;
        }
        return new Result(arrayList2, arrayList.size(), iMax);
    }
}
