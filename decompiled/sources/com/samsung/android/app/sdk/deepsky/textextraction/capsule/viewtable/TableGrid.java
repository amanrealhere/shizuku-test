package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p200hv.C5478g;
import p200hv.C5479h;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000 '2\u00020\u0001:\u0002('B/\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u0005¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00162\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00162\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b \u0010\u001fR\"\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0011\u0010$\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010&\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b%\u0010#¨\u0006)"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid;", "", "", "rowCount", "columnCount", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid$Slot;", "slots", "<init>", "(IILjava/util/List;)V", "row", "col", "slotAt", "(II)Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid$Slot;", "", "isAnchor", "(II)Z", "Lhv/h;", "rowRange", "colRange", "isAnchorWithin", "(IILhv/h;Lhv/h;)Z", "Lkotlin/Pair;", "spanWithin", "(IILhv/h;Lhv/h;)Lkotlin/Pair;", "clamp", "(Lhv/h;Lhv/h;)Lkotlin/Pair;", "cellBounds", "(II)Lkotlin/Pair;", "I", "getRowCount", "()I", "getColumnCount", "Ljava/util/List;", "getRowIndices", "()Lhv/h;", "rowIndices", "getColumnIndices", "columnIndices", "Companion", "Slot", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TableGrid {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int columnCount;
    private final int rowCount;
    private final List<List<Slot>> slots;

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid$Companion;", "", "<init>", "()V", "MAX_SPAN", "", "from", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid;", "table", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TableGrid from(OcrData.TableInfo table) {
            Integer numValueOf;
            AbstractC6405j.m14278f(table, "table");
            int size = table.getRowList().size();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i11 = 0;
            while (true) {
                int i12 = 1;
                if (i11 >= size) {
                    break;
                }
                int i13 = 0;
                for (OcrData.TableCellInfo tableCellInfo : table.getRowList().get(i11).getCellList()) {
                    while (linkedHashMap.containsKey(new Pair(Integer.valueOf(i11), Integer.valueOf(i13)))) {
                        i13++;
                    }
                    int iM20596c = AbstractC11346v1.m20596c(tableCellInfo.getRowSpan(), i12, 100);
                    int i14 = size - i11;
                    if (iM20596c > i14) {
                        iM20596c = i14;
                    }
                    int iM20596c2 = AbstractC11346v1.m20596c(tableCellInfo.getColSpan(), i12, 100);
                    Slot slot = new Slot(tableCellInfo, i11, i13);
                    for (int i15 = 0; i15 < iM20596c; i15++) {
                        int i16 = 0;
                        while (i16 < iM20596c2) {
                            int i17 = i11 + i15;
                            int i18 = i13 + i16;
                            int i19 = i12;
                            if (!linkedHashMap.containsKey(new Pair(Integer.valueOf(i17), Integer.valueOf(i18)))) {
                                linkedHashMap.put(new Pair(Integer.valueOf(i17), Integer.valueOf(i18)), slot);
                            }
                            i16++;
                            i12 = i19;
                        }
                    }
                    i13 += iM20596c2;
                }
                i11++;
            }
            Iterator it = linkedHashMap.keySet().iterator();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (it.hasNext()) {
                numValueOf = Integer.valueOf(((Number) ((Pair) it.next()).f28132b).intValue());
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((Number) ((Pair) it.next()).f28132b).intValue());
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            } else {
                numValueOf = null;
            }
            int iIntValue = (numValueOf != null ? numValueOf.intValue() : -1) + 1;
            int i21 = iIntValue < 1 ? 1 : iIntValue;
            C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, size);
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
            C5478g it2 = c5479hM20600g.iterator();
            while (it2.f25227c) {
                int iNextInt = it2.nextInt();
                C5479h c5479hM20600g2 = AbstractC11346v1.m20600g(0, i21);
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g2, 10));
                C5478g it3 = c5479hM20600g2.iterator();
                while (it3.f25227c) {
                    arrayList2.add((Slot) linkedHashMap.get(new Pair(Integer.valueOf(iNextInt), Integer.valueOf(it3.nextInt()))));
                }
                arrayList.add(arrayList2);
            }
            return new TableGrid(size, i21, arrayList, defaultConstructorMarker);
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0017\u0010\r¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid$Slot;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableCellInfo;", "cell", "", "anchorRow", "anchorCol", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableCellInfo;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableCellInfo;", "getCell", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableCellInfo;", "I", "getAnchorRow", "getAnchorCol", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class Slot {
        private final int anchorCol;
        private final int anchorRow;
        private final OcrData.TableCellInfo cell;

        public Slot(OcrData.TableCellInfo cell, int i11, int i12) {
            AbstractC6405j.m14278f(cell, "cell");
            this.cell = cell;
            this.anchorRow = i11;
            this.anchorCol = i12;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Slot)) {
                return false;
            }
            Slot slot = (Slot) other;
            return AbstractC6405j.m14274b(this.cell, slot.cell) && this.anchorRow == slot.anchorRow && this.anchorCol == slot.anchorCol;
        }

        public final int getAnchorCol() {
            return this.anchorCol;
        }

        public final int getAnchorRow() {
            return this.anchorRow;
        }

        public final OcrData.TableCellInfo getCell() {
            return this.cell;
        }

        public int hashCode() {
            return Integer.hashCode(this.anchorCol) + AbstractC2834b.m8485b(this.anchorRow, this.cell.hashCode() * 31, 31);
        }

        public String toString() {
            OcrData.TableCellInfo tableCellInfo = this.cell;
            int i11 = this.anchorRow;
            int i12 = this.anchorCol;
            StringBuilder sb2 = new StringBuilder("Slot(cell=");
            sb2.append(tableCellInfo);
            sb2.append(", anchorRow=");
            sb2.append(i11);
            sb2.append(", anchorCol=");
            return AbstractC6317a.m14169m(sb2, i12, ")");
        }
    }

    public /* synthetic */ TableGrid(int i11, int i12, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, list);
    }

    public final Pair cellBounds(int row, int col) {
        Slot slotSlotAt = slotAt(row, col);
        if (slotSlotAt == null) {
            return null;
        }
        Pair pairSpanWithin = spanWithin(slotSlotAt.getAnchorRow(), slotSlotAt.getAnchorCol(), getRowIndices(), getColumnIndices());
        return new Pair(AbstractC11346v1.m20600g(slotSlotAt.getAnchorRow(), slotSlotAt.getAnchorRow() + ((Number) pairSpanWithin.f28131a).intValue()), AbstractC11346v1.m20600g(slotSlotAt.getAnchorCol(), slotSlotAt.getAnchorCol() + ((Number) pairSpanWithin.f28132b).intValue()));
    }

    public final Pair clamp(C5479h rowRange, C5479h colRange) {
        AbstractC6405j.m14278f(rowRange, "rowRange");
        AbstractC6405j.m14278f(colRange, "colRange");
        C5479h c5479h = new C5479h(Math.max(rowRange.f25222a, 0), Math.min(rowRange.f25223b, this.rowCount - 1), 1);
        C5479h c5479h2 = new C5479h(Math.max(colRange.f25222a, 0), Math.min(colRange.f25223b, this.columnCount - 1), 1);
        if (c5479h.isEmpty() || c5479h2.isEmpty()) {
            return null;
        }
        return new Pair(c5479h, c5479h2);
    }

    public final int getColumnCount() {
        return this.columnCount;
    }

    public final C5479h getColumnIndices() {
        return AbstractC11346v1.m20600g(0, this.columnCount);
    }

    public final int getRowCount() {
        return this.rowCount;
    }

    public final C5479h getRowIndices() {
        return AbstractC11346v1.m20600g(0, this.rowCount);
    }

    public final boolean isAnchor(int row, int col) {
        return isAnchorWithin(row, col, getRowIndices(), getColumnIndices());
    }

    public final boolean isAnchorWithin(int row, int col, C5479h rowRange, C5479h colRange) {
        AbstractC6405j.m14278f(rowRange, "rowRange");
        int i11 = rowRange.f25222a;
        AbstractC6405j.m14278f(colRange, "colRange");
        int i12 = colRange.f25222a;
        Slot slotSlotAt = slotAt(row, col);
        return slotSlotAt != null && row <= rowRange.f25223b && i11 <= row && col <= colRange.f25223b && i12 <= col && row == Math.max(slotSlotAt.getAnchorRow(), i11) && col == Math.max(slotSlotAt.getAnchorCol(), i12);
    }

    public final Slot slotAt(int row, int col) {
        List list = (List) AbstractC7332o.m15723K(row, this.slots);
        if (list != null) {
            return (Slot) AbstractC7332o.m15723K(col, list);
        }
        return null;
    }

    public final Pair spanWithin(int row, int col, C5479h rowRange, C5479h colRange) {
        AbstractC6405j.m14278f(rowRange, "rowRange");
        AbstractC6405j.m14278f(colRange, "colRange");
        Slot slotSlotAt = slotAt(row, col);
        if (slotSlotAt == null) {
            return new Pair(1, 1);
        }
        int i11 = row;
        while (true) {
            int i12 = rowRange.f25222a;
            if (i11 > rowRange.f25223b || i12 > i11 || slotAt(i11, col) != slotSlotAt) {
                break;
            }
            i11++;
        }
        int i13 = col;
        while (true) {
            int i14 = colRange.f25222a;
            if (i13 > colRange.f25223b || i14 > i13 || slotAt(row, i13) != slotSlotAt) {
                break;
            }
            i13++;
        }
        return new Pair(Integer.valueOf(i11 - row), Integer.valueOf(i13 - col));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TableGrid(int i11, int i12, List<? extends List<Slot>> list) {
        this.rowCount = i11;
        this.columnCount = i12;
        this.slots = list;
    }
}
