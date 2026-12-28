package com.samsung.android.vexfwk.param;

import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import mu.AbstractC7333p;
import mu.C7339v;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0007%&'()*+B1\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\t\u0010\u0010J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00038F¢\u0006\u0006\u001a\u0004\b!\u0010\u0012R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00038F¢\u0006\u0006\u001a\u0004\b$\u0010\u0012¨\u0006,"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResult;", "", "blockInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$BlockInfo;", "tableInfoList", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$TableInfo;", "isHandwrittenResult", "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "ocrResultMeta", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta;", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta;)V", "additionalMeta", "Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta;", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta;Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta;)V", "getBlockInfoList", "()Ljava/util/List;", "setBlockInfoList", "(Ljava/util/List;)V", "getTableInfoList", "setTableInfoList", "()Z", "setHandwrittenResult", "(Z)V", "equals", "other", "charInfoList", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$CharInfo;", "getCharInfoList", "wordInfoList", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$WordInfo;", "getWordInfoList", "lineInfoList", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$LineInfo;", "getLineInfoList", "CharInfo", "WordInfo", "LineInfo", "BlockInfo", "TableCellInfo", "TableRowInfo", "TableInfo", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
@InterfaceC6854c
public final class VexFwkOcrResult {
    private List<BlockInfo> blockInfoList;
    private boolean isHandwrittenResult;
    private List<TableInfo> tableInfoList;

    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$CharInfo;", "", TextConst.KEY_PARAM_STRING, "", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "<init>", "(Ljava/lang/String;Landroid/graphics/Rect;[Landroid/graphics/Point;)V", "getString", "()Ljava/lang/String;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "equals", "", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class CharInfo {
        private final Point[] poly;
        private final Rect rect;
        private final String string;

        public CharInfo(String str, Rect rect, Point[] poly) {
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.string = str;
            this.rect = rect;
            this.poly = poly;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CharInfo)) {
                return false;
            }
            CharInfo charInfo = (CharInfo) other;
            return AbstractC6405j.m14274b(this.string, charInfo.string) && AbstractC6405j.m14274b(this.rect, charInfo.rect) && Arrays.equals(this.poly, charInfo.poly);
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final String getString() {
            return this.string;
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$TableInfo;", "", "tableRowInfo", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$TableRowInfo;", "tableBoundary", "Landroid/graphics/Rect;", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;)V", "getTableRowInfo", "()Ljava/util/List;", "getTableBoundary", "()Landroid/graphics/Rect;", "equals", "", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableInfo {
        private final Rect tableBoundary;
        private final List<TableRowInfo> tableRowInfo;

        public TableInfo(List<TableRowInfo> tableRowInfo, Rect tableBoundary) {
            AbstractC6405j.m14278f(tableRowInfo, "tableRowInfo");
            AbstractC6405j.m14278f(tableBoundary, "tableBoundary");
            this.tableRowInfo = tableRowInfo;
            this.tableBoundary = tableBoundary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TableInfo) && this.tableRowInfo.size() == ((TableInfo) other).tableRowInfo.size();
        }

        public final Rect getTableBoundary() {
            return this.tableBoundary;
        }

        public final List<TableRowInfo> getTableRowInfo() {
            return this.tableRowInfo;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$TableRowInfo;", "", "tableCellInfo", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$TableCellInfo;", "<init>", "(Ljava/util/List;)V", "getTableCellInfo", "()Ljava/util/List;", "equals", "", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableRowInfo {
        private final List<TableCellInfo> tableCellInfo;

        public TableRowInfo(List<TableCellInfo> tableCellInfo) {
            AbstractC6405j.m14278f(tableCellInfo, "tableCellInfo");
            this.tableCellInfo = tableCellInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TableRowInfo) && this.tableCellInfo.size() == ((TableRowInfo) other).tableCellInfo.size();
        }

        public final List<TableCellInfo> getTableCellInfo() {
            return this.tableCellInfo;
        }
    }

    @Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$WordInfo;", "", "charInfo", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$CharInfo;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;)V", "getCharInfo", "()Ljava/util/List;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", TextConst.KEY_PARAM_STRING, "", "getString", "()Ljava/lang/String;", "equals", "", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class WordInfo {
        private final List<CharInfo> charInfo;
        private final Point[] poly;
        private final Rect rect;

        public WordInfo(List<CharInfo> charInfo, Rect rect, Point[] poly) {
            AbstractC6405j.m14278f(charInfo, "charInfo");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.charInfo = charInfo;
            this.rect = rect;
            this.poly = poly;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WordInfo)) {
                return false;
            }
            WordInfo wordInfo = (WordInfo) other;
            if (this.charInfo.size() != wordInfo.charInfo.size()) {
                return false;
            }
            int size = this.charInfo.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!this.charInfo.get(i11).equals(wordInfo.charInfo.get(i11))) {
                    return false;
                }
            }
            return AbstractC6405j.m14274b(this.rect, wordInfo.rect) && Arrays.equals(this.poly, wordInfo.poly);
        }

        public final List<CharInfo> getCharInfo() {
            return this.charInfo;
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final String getString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<CharInfo> it = this.charInfo.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getString());
            }
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return AbstractC12165o.m21669X(string).toString();
        }
    }

    public VexFwkOcrResult() {
        this(null, null, false, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkOcrResult)) {
            return false;
        }
        VexFwkOcrResult vexFwkOcrResult = (VexFwkOcrResult) other;
        if (this.blockInfoList.size() != vexFwkOcrResult.blockInfoList.size()) {
            return false;
        }
        int size = this.blockInfoList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!this.blockInfoList.get(i11).equals(vexFwkOcrResult.blockInfoList.get(i11))) {
                return false;
            }
        }
        return true;
    }

    public final List<BlockInfo> getBlockInfoList() {
        return this.blockInfoList;
    }

    public final List<CharInfo> getCharInfoList() {
        ArrayList arrayList = new ArrayList();
        Iterator<BlockInfo> it = this.blockInfoList.iterator();
        while (it.hasNext()) {
            Iterator<LineInfo> it2 = it.next().getLineInfo().iterator();
            while (it2.hasNext()) {
                Iterator<WordInfo> it3 = it2.next().getWordInfo().iterator();
                while (it3.hasNext()) {
                    arrayList.addAll(it3.next().getCharInfo());
                }
            }
        }
        return arrayList;
    }

    public final List<LineInfo> getLineInfoList() {
        ArrayList arrayList = new ArrayList();
        Iterator<BlockInfo> it = this.blockInfoList.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getLineInfo());
        }
        return arrayList;
    }

    public final List<TableInfo> getTableInfoList() {
        return this.tableInfoList;
    }

    public final List<WordInfo> getWordInfoList() {
        ArrayList arrayList = new ArrayList();
        Iterator<BlockInfo> it = this.blockInfoList.iterator();
        while (it.hasNext()) {
            Iterator<LineInfo> it2 = it.next().getLineInfo().iterator();
            while (it2.hasNext()) {
                arrayList.addAll(it2.next().getWordInfo());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: isHandwrittenResult, reason: from getter */
    public final boolean getIsHandwrittenResult() {
        return this.isHandwrittenResult;
    }

    public final void setBlockInfoList(List<BlockInfo> list) {
        AbstractC6405j.m14278f(list, "<set-?>");
        this.blockInfoList = list;
    }

    public final void setHandwrittenResult(boolean z9) {
        this.isHandwrittenResult = z9;
    }

    public final void setTableInfoList(List<TableInfo> list) {
        AbstractC6405j.m14278f(list, "<set-?>");
        this.tableInfoList = list;
    }

    public VexFwkOcrResult(List<BlockInfo> blockInfoList, List<TableInfo> tableInfoList, boolean z9) {
        AbstractC6405j.m14278f(blockInfoList, "blockInfoList");
        AbstractC6405j.m14278f(tableInfoList, "tableInfoList");
        this.blockInfoList = blockInfoList;
        this.tableInfoList = tableInfoList;
        this.isHandwrittenResult = z9;
    }

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$TableCellInfo;", "", "cellBoundary", "Landroid/graphics/Rect;", "cellText", "", "<init>", "(Landroid/graphics/Rect;Ljava/lang/String;)V", "getCellBoundary", "()Landroid/graphics/Rect;", "getCellText", "()Ljava/lang/String;", "equals", "", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableCellInfo {
        private final Rect cellBoundary;
        private final String cellText;

        public TableCellInfo(Rect cellBoundary, String cellText) {
            AbstractC6405j.m14278f(cellBoundary, "cellBoundary");
            AbstractC6405j.m14278f(cellText, "cellText");
            this.cellBoundary = cellBoundary;
            this.cellText = cellText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TableCellInfo)) {
                return false;
            }
            TableCellInfo tableCellInfo = (TableCellInfo) other;
            return AbstractC6405j.m14274b(this.cellText, tableCellInfo.cellText) && AbstractC6405j.m14274b(this.cellBoundary, tableCellInfo.cellBoundary);
        }

        public final Rect getCellBoundary() {
            return this.cellBoundary;
        }

        public final String getCellText() {
            return this.cellText;
        }

        public /* synthetic */ TableCellInfo(Rect rect, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(rect, (i11 & 2) != 0 ? "" : str);
        }
    }

    @Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$LineInfo;", "", "wordInfo", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$WordInfo;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "isCurved", "", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;Z)V", "getWordInfo", "()Ljava/util/List;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "()Z", "setCurved", "(Z)V", TextConst.KEY_PARAM_STRING, "", "getString", "()Ljava/lang/String;", "equals", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class LineInfo {
        private boolean isCurved;
        private final Point[] poly;
        private final Rect rect;
        private final List<WordInfo> wordInfo;

        public LineInfo(List<WordInfo> wordInfo, Rect rect, Point[] poly, boolean z9) {
            AbstractC6405j.m14278f(wordInfo, "wordInfo");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.wordInfo = wordInfo;
            this.rect = rect;
            this.poly = poly;
            this.isCurved = z9;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LineInfo)) {
                return false;
            }
            LineInfo lineInfo = (LineInfo) other;
            if (this.wordInfo.size() != lineInfo.wordInfo.size()) {
                return false;
            }
            int size = this.wordInfo.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!this.wordInfo.get(i11).equals(lineInfo.wordInfo.get(i11))) {
                    return false;
                }
            }
            return AbstractC6405j.m14274b(this.rect, lineInfo.rect) && Arrays.equals(this.poly, lineInfo.poly);
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final String getString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<WordInfo> it = this.wordInfo.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getString());
                sb2.append(" ");
            }
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return AbstractC12165o.m21669X(string).toString();
        }

        public final List<WordInfo> getWordInfo() {
            return this.wordInfo;
        }

        /* JADX INFO: renamed from: isCurved, reason: from getter */
        public final boolean getIsCurved() {
            return this.isCurved;
        }

        public final void setCurved(boolean z9) {
            this.isCurved = z9;
        }

        public /* synthetic */ LineInfo(List list, Rect rect, Point[] pointArr, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, rect, pointArr, (i11 & 8) != 0 ? false : z9);
        }
    }

    @Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001b¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$BlockInfo;", "", "lineInfo", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResult$LineInfo;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "poly", "", "Landroid/graphics/Point;", "isTabular", "", "translatedText", "", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;ILjava/lang/String;)V", "getLineInfo", "()Ljava/util/List;", "getRect", "()Landroid/graphics/Rect;", "getPoly", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "()I", "setTabular", "(I)V", "getTranslatedText", "()Ljava/lang/String;", "setTranslatedText", "(Ljava/lang/String;)V", TextConst.KEY_PARAM_STRING, "getString", "equals", "", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class BlockInfo {
        private int isTabular;
        private final List<LineInfo> lineInfo;
        private final Point[] poly;
        private final Rect rect;
        private String translatedText;

        public BlockInfo(List<LineInfo> lineInfo, Rect rect, Point[] poly, int i11, String translatedText) {
            AbstractC6405j.m14278f(lineInfo, "lineInfo");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            AbstractC6405j.m14278f(translatedText, "translatedText");
            this.lineInfo = lineInfo;
            this.rect = rect;
            this.poly = poly;
            this.isTabular = i11;
            this.translatedText = translatedText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockInfo)) {
                return false;
            }
            BlockInfo blockInfo = (BlockInfo) other;
            if (this.lineInfo.size() != blockInfo.lineInfo.size()) {
                return false;
            }
            int size = this.lineInfo.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!this.lineInfo.get(i11).equals(blockInfo.lineInfo.get(i11))) {
                    return false;
                }
            }
            return AbstractC6405j.m14274b(this.rect, blockInfo.rect) && Arrays.equals(this.poly, blockInfo.poly) && this.isTabular == blockInfo.isTabular;
        }

        public final List<LineInfo> getLineInfo() {
            return this.lineInfo;
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final String getString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<LineInfo> it = this.lineInfo.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getString());
                sb2.append("\n");
            }
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return AbstractC12165o.m21669X(string).toString();
        }

        public final String getTranslatedText() {
            return this.translatedText;
        }

        /* JADX INFO: renamed from: isTabular, reason: from getter */
        public final int getIsTabular() {
            return this.isTabular;
        }

        public final void setTabular(int i11) {
            this.isTabular = i11;
        }

        public final void setTranslatedText(String str) {
            AbstractC6405j.m14278f(str, "<set-?>");
            this.translatedText = str;
        }

        public /* synthetic */ BlockInfo(List list, Rect rect, Point[] pointArr, int i11, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, rect, pointArr, (i12 & 8) != 0 ? 0 : i11, (i12 & 16) != 0 ? "" : str);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ VexFwkOcrResult(List list, List list2, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        int i12 = i11 & 1;
        C7339v c7339v = C7339v.f30921a;
        this(i12 != 0 ? c7339v : list, (i11 & 2) != 0 ? c7339v : list2, (i11 & 4) != 0 ? false : z9);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VexFwkOcrResult(VexFwkOcrResultMeta ocrResultMeta) {
        this(null, null, false, 7, null);
        AbstractC6405j.m14278f(ocrResultMeta, "ocrResultMeta");
        List<VexFwkOcrResultMeta.BlockInfo> blockInfoList = ocrResultMeta.getBlockInfoList();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockInfoList, 10));
        for (VexFwkOcrResultMeta.BlockInfo blockInfo : blockInfoList) {
            List<VexFwkOcrResultMeta.LineInfo> lineInfo = blockInfo.getLineInfo();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(lineInfo, 10));
            for (VexFwkOcrResultMeta.LineInfo lineInfo2 : lineInfo) {
                List<VexFwkOcrResultMeta.WordInfo> wordInfo = lineInfo2.getWordInfo();
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(wordInfo, 10));
                for (VexFwkOcrResultMeta.WordInfo wordInfo2 : wordInfo) {
                    List<VexFwkOcrResultMeta.CharInfo> charInfo = wordInfo2.getCharInfo();
                    ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(charInfo, 10));
                    for (VexFwkOcrResultMeta.CharInfo charInfo2 : charInfo) {
                        arrayList4.add(new CharInfo(charInfo2.getString(), charInfo2.getRect(), charInfo2.getPoly()));
                    }
                    arrayList3.add(new WordInfo(arrayList4, wordInfo2.getRect(), wordInfo2.getPoly()));
                }
                arrayList2.add(new LineInfo(arrayList3, lineInfo2.getRect(), lineInfo2.getPoly(), false));
            }
            arrayList.add(new BlockInfo(arrayList2, blockInfo.getRect(), blockInfo.getPoly(), blockInfo.getIsTabular(), blockInfo.getTranslatedText()));
        }
        this.blockInfoList = arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VexFwkOcrResult(VexFwkOcrResultMeta ocrResultMeta, VexFwkOcrAdditionalMeta additionalMeta) {
        this(null, null, false, 7, null);
        AbstractC6405j.m14278f(ocrResultMeta, "ocrResultMeta");
        AbstractC6405j.m14278f(additionalMeta, "additionalMeta");
        Iterator<Boolean> it = additionalMeta.getLineCurveInfo().iterator();
        List<VexFwkOcrResultMeta.BlockInfo> blockInfoList = ocrResultMeta.getBlockInfoList();
        int i11 = 10;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockInfoList, 10));
        Iterator it2 = blockInfoList.iterator();
        while (it2.hasNext()) {
            VexFwkOcrResultMeta.BlockInfo blockInfo = (VexFwkOcrResultMeta.BlockInfo) it2.next();
            List<VexFwkOcrResultMeta.LineInfo> lineInfo = blockInfo.getLineInfo();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(lineInfo, i11));
            for (VexFwkOcrResultMeta.LineInfo lineInfo2 : lineInfo) {
                List<VexFwkOcrResultMeta.WordInfo> wordInfo = lineInfo2.getWordInfo();
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(wordInfo, i11));
                for (VexFwkOcrResultMeta.WordInfo wordInfo2 : wordInfo) {
                    List<VexFwkOcrResultMeta.CharInfo> charInfo = wordInfo2.getCharInfo();
                    ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(charInfo, i11));
                    for (VexFwkOcrResultMeta.CharInfo charInfo2 : charInfo) {
                        arrayList4.add(new CharInfo(charInfo2.getString(), charInfo2.getRect(), charInfo2.getPoly()));
                        it = it;
                        it2 = it2;
                    }
                    arrayList3.add(new WordInfo(arrayList4, wordInfo2.getRect(), wordInfo2.getPoly()));
                    it = it;
                    it2 = it2;
                    i11 = 10;
                }
                Iterator<Boolean> it3 = it;
                arrayList2.add(new LineInfo(arrayList3, lineInfo2.getRect(), lineInfo2.getPoly(), it3.next().booleanValue()));
                it = it3;
                it2 = it2;
                i11 = 10;
            }
            arrayList.add(new BlockInfo(arrayList2, blockInfo.getRect(), blockInfo.getPoly(), blockInfo.getIsTabular(), blockInfo.getTranslatedText()));
            i11 = 10;
        }
        this.blockInfoList = arrayList;
        List<VexFwkOcrAdditionalMeta.TableInfo> tableInfoList = additionalMeta.getTableInfoList();
        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(tableInfoList, 10));
        for (VexFwkOcrAdditionalMeta.TableInfo tableInfo : tableInfoList) {
            List<VexFwkOcrAdditionalMeta.TableRowInfo> tableRowInfo = tableInfo.getTableRowInfo();
            ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(tableRowInfo, 10));
            Iterator<T> it4 = tableRowInfo.iterator();
            while (it4.hasNext()) {
                List<VexFwkOcrAdditionalMeta.TableCellInfo> tableCellInfo = ((VexFwkOcrAdditionalMeta.TableRowInfo) it4.next()).getTableCellInfo();
                ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(tableCellInfo, 10));
                for (VexFwkOcrAdditionalMeta.TableCellInfo tableCellInfo2 : tableCellInfo) {
                    arrayList7.add(new TableCellInfo(tableCellInfo2.getCellBoundary(), tableCellInfo2.getCellText()));
                }
                arrayList6.add(new TableRowInfo(arrayList7));
            }
            arrayList5.add(new TableInfo(arrayList6, tableInfo.getTableBoundary()));
        }
        this.tableInfoList = arrayList5;
        this.isHandwrittenResult = additionalMeta.getIsHandWritten();
    }
}
