package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p200hv.C5478g;
import p200hv.C5479h;
import p554xk.C12033a;
import p566xx.AbstractC12172v;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0015J%\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableHtmlConverter;", "", "<init>", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid;", "grid", "Lhv/h;", "rows", "cols", "", "gridToHtml", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGrid;Lhv/h;Lhv/h;)Ljava/lang/String;", "text", "escapeHtml", "(Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "tableList", "toHtml", "(Ljava/util/List;)Ljava/lang/String;", "table", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;)Ljava/lang/String;", "rowRange", "colRange", "selectionToHtml", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;Lhv/h;Lhv/h;)Ljava/lang/String;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TableHtmlConverter {
    public static final TableHtmlConverter INSTANCE = new TableHtmlConverter();

    private TableHtmlConverter() {
    }

    private final String escapeHtml(String text) {
        return AbstractC12172v.m21691l(AbstractC12172v.m21691l(AbstractC12172v.m21691l(AbstractC12172v.m21691l(AbstractC12172v.m21691l(text, "&", "&amp;", false), "<", "&lt;", false), ">", "&gt;", false), "\"", "&quot;", false), "\n", "<br>", false);
    }

    private final String gridToHtml(TableGrid grid, C5479h rows, C5479h cols) {
        if (rows.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(rows, 10));
        C5478g it = rows.iterator();
        while (it.f25227c) {
            int iNextInt = it.nextInt();
            StringBuilder sb2 = new StringBuilder();
            int i11 = cols.f25222a;
            int i12 = cols.f25223b;
            if (i11 <= i12) {
                while (true) {
                    TableGrid.Slot slotSlotAt = grid.slotAt(iNextInt, i11);
                    if (slotSlotAt == null) {
                        sb2.append("<td style=\"border:1px solid #808080;padding:4px 8px;text-align:center;vertical-align:middle\"></td>");
                    } else if (grid.isAnchorWithin(iNextInt, i11, rows, cols)) {
                        Pair pairSpanWithin = grid.spanWithin(iNextInt, i11, rows, cols);
                        int iIntValue = ((Number) pairSpanWithin.f28131a).intValue();
                        int iIntValue2 = ((Number) pairSpanWithin.f28132b).intValue();
                        StringBuilder sbM17555p = AbstractC8471a.m17555p("<td style=\"border:1px solid #808080;padding:4px 8px;text-align:center;vertical-align:middle\"", iIntValue > 1 ? AbstractC8471a.m17546g(iIntValue, " rowspan=\"", "\"") : "", iIntValue2 > 1 ? AbstractC8471a.m17546g(iIntValue2, " colspan=\"", "\"") : "", ">", INSTANCE.escapeHtml(slotSlotAt.getCell().getText()));
                        sbM17555p.append("</td>");
                        sb2.append(sbM17555p.toString());
                    }
                    if (i11 != i12) {
                        i11++;
                    }
                }
            }
            arrayList.add("<tr>" + ((Object) sb2) + "</tr>");
        }
        return AbstractC2834b.m8493j("<table border=\"1\" cellspacing=\"0\" style=\"border-collapse:collapse\">\n", AbstractC7332o.m15727O(arrayList, "\n", null, null, null, 62), "\n</table>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toHtml$lambda$0(OcrData.TableInfo it) {
        AbstractC6405j.m14278f(it, "it");
        return INSTANCE.toHtml(it);
    }

    public final String selectionToHtml(OcrData.TableInfo table, C5479h rowRange, C5479h colRange) {
        AbstractC6405j.m14278f(table, "table");
        AbstractC6405j.m14278f(rowRange, "rowRange");
        AbstractC6405j.m14278f(colRange, "colRange");
        TableGrid tableGridFrom = TableGrid.INSTANCE.from(table);
        Pair pairClamp = tableGridFrom.clamp(rowRange, colRange);
        return pairClamp == null ? "" : gridToHtml(tableGridFrom, (C5479h) pairClamp.f28131a, (C5479h) pairClamp.f28132b);
    }

    public final String toHtml(List<OcrData.TableInfo> tableList) {
        AbstractC6405j.m14278f(tableList, "tableList");
        return AbstractC7332o.m15727O(tableList, "\n", null, null, new C12033a(12), 30);
    }

    public final String toHtml(OcrData.TableInfo table) {
        AbstractC6405j.m14278f(table, "table");
        TableGrid tableGridFrom = TableGrid.INSTANCE.from(table);
        return gridToHtml(tableGridFrom, tableGridFrom.getRowIndices(), tableGridFrom.getColumnIndices());
    }
}
