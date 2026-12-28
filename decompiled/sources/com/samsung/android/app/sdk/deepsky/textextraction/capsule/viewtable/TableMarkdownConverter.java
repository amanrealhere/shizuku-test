package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p200hv.C5478g;
import p200hv.C5479h;
import p554xk.C12033a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b¢\u0006\u0004\b\u0014\u0010\u000eJ\u0015\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0016J%\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableMarkdownConverter;", "", "<init>", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid;", "Lhv/h;", "rows", "cols", "", "", "textsWithin", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid;Lhv/h;Lhv/h;)Ljava/util/List;", "grid", "gridToMarkdown", "(Ljava/util/List;)Ljava/lang/String;", "text", "escapeCell", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "tableList", "toMarkdown", "table", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;)Ljava/lang/String;", "rowRange", "colRange", "selectionToMarkdown", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;Lhv/h;Lhv/h;)Ljava/lang/String;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TableMarkdownConverter {
    public static final TableMarkdownConverter INSTANCE = new TableMarkdownConverter();

    private TableMarkdownConverter() {
    }

    private final String escapeCell(String text) {
        return AbstractC12165o.m21669X(AbstractC12172v.m21691l(AbstractC12172v.m21691l(AbstractC12172v.m21691l(text, "\\", "\\\\", false), "|", "\\|", false), "\n", " ", false)).toString();
    }

    private final String gridToMarkdown(List<? extends List<String>> grid) {
        if (grid.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(grid, 10));
        Iterator<T> it = grid.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(INSTANCE.escapeCell((String) it2.next()));
            }
            arrayList.add(arrayList2);
        }
        int size = ((List) AbstractC7332o.m15720H(arrayList)).size();
        String strM8493j = AbstractC2834b.m8493j("| ", AbstractC7332o.m15727O((Iterable) AbstractC7332o.m15720H(arrayList), " | ", null, null, null, 62), " |");
        ArrayList arrayList3 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList3.add("---");
        }
        String strM8493j2 = AbstractC2834b.m8493j("| ", AbstractC7332o.m15727O(arrayList3, " | ", null, null, null, 62), " |");
        List listM15714C = AbstractC7332o.m15714C(arrayList, 1);
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(listM15714C, 10));
        Iterator it3 = listM15714C.iterator();
        while (it3.hasNext()) {
            arrayList4.add("| " + AbstractC7332o.m15727O((List) it3.next(), " | ", null, null, null, 62) + " |");
        }
        return AbstractC7332o.m15727O(AbstractC7332o.m15744f0(AbstractC7333p.m15780j(strM8493j, strM8493j2), arrayList4), "\n", null, null, null, 62);
    }

    private final List<List<String>> textsWithin(TableGrid tableGrid, C5479h c5479h, C5479h c5479h2) {
        OcrData.TableCellInfo cell;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479h, 10));
        Iterator it = c5479h.iterator();
        while (it.hasNext()) {
            int iNextInt = ((C5478g) it).nextInt();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(c5479h2, 10));
            Iterator it2 = c5479h2.iterator();
            while (it2.hasNext()) {
                int iNextInt2 = ((C5478g) it2).nextInt();
                String str = "";
                if (tableGrid.isAnchorWithin(iNextInt, iNextInt2, c5479h, c5479h2)) {
                    TableGrid.Slot slotSlotAt = tableGrid.slotAt(iNextInt, iNextInt2);
                    String text = (slotSlotAt == null || (cell = slotSlotAt.getCell()) == null) ? null : cell.getText();
                    if (text != null) {
                        str = text;
                    }
                }
                arrayList2.add(str);
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toMarkdown$lambda$0(OcrData.TableInfo it) {
        AbstractC6405j.m14278f(it, "it");
        return INSTANCE.toMarkdown(it);
    }

    public final String selectionToMarkdown(OcrData.TableInfo table, C5479h rowRange, C5479h colRange) {
        AbstractC6405j.m14278f(table, "table");
        AbstractC6405j.m14278f(rowRange, "rowRange");
        AbstractC6405j.m14278f(colRange, "colRange");
        TableGrid tableGridFrom = TableGrid.INSTANCE.from(table);
        Pair pairClamp = tableGridFrom.clamp(rowRange, colRange);
        return pairClamp == null ? "" : gridToMarkdown(textsWithin(tableGridFrom, (C5479h) pairClamp.f28131a, (C5479h) pairClamp.f28132b));
    }

    public final String toMarkdown(List<OcrData.TableInfo> tableList) {
        AbstractC6405j.m14278f(tableList, "tableList");
        return AbstractC7332o.m15727O(tableList, "\n\n", null, null, new C12033a(13), 30);
    }

    public final String toMarkdown(OcrData.TableInfo table) {
        AbstractC6405j.m14278f(table, "table");
        TableGrid tableGridFrom = TableGrid.INSTANCE.from(table);
        return gridToMarkdown(textsWithin(tableGridFrom, tableGridFrom.getRowIndices(), tableGridFrom.getColumnIndices()));
    }
}
