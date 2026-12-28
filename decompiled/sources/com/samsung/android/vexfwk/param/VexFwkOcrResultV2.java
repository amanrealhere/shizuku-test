package com.samsung.android.vexfwk.param;

import android.graphics.Point;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p522w9.AbstractC11248pe;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0007%&'()*+B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0006\u0010#\u001a\u00020$R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0011\"\u0004\b\u0012\u0010\u0013R!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\fR!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001d\u0010\fR!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b!\u0010\f¨\u0006,"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "", "blockInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$BlockInfo;", "tableInfoList", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableInfo;", "isHandwrittenResult", "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "getBlockInfoList", "()Ljava/util/List;", "setBlockInfoList", "(Ljava/util/List;)V", "getTableInfoList", "setTableInfoList", "()Z", "setHandwrittenResult", "(Z)V", "equals", "other", "charInfoList", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$CharInfo;", "getCharInfoList", "charInfoList$delegate", "Lkotlin/Lazy;", "wordInfoList", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$WordInfo;", "getWordInfoList", "wordInfoList$delegate", "lineInfoList", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$LineInfo;", "getLineInfoList", "lineInfoList$delegate", "toResultMeta", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2;", "CharInfo", "WordInfo", "LineInfo", "BlockInfo", "TableCellInfo", "TableRowInfo", "TableInfo", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkOcrResultV2 {
    private List<BlockInfo> blockInfoList;

    /* JADX INFO: renamed from: charInfoList$delegate, reason: from kotlin metadata */
    private final Lazy charInfoList;
    private boolean isHandwrittenResult;

    /* JADX INFO: renamed from: lineInfoList$delegate, reason: from kotlin metadata */
    private final Lazy lineInfoList;
    private List<TableInfo> tableInfoList;

    /* JADX INFO: renamed from: wordInfoList$delegate, reason: from kotlin metadata */
    private final Lazy wordInfoList;

    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$CharInfo;", "", TextConst.KEY_PARAM_STRING, "", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "angle", "", "<init>", "(Ljava/lang/String;[Landroid/graphics/Point;F)V", "getString", "()Ljava/lang/String;", "getRect", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getAngle", "()F", "equals", "", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class CharInfo {
        private final float angle;
        private final Point[] rect;
        private final String string;

        public CharInfo(String str, Point[] rect, float f11) {
            AbstractC6405j.m14278f(rect, "rect");
            this.string = str;
            this.rect = rect;
            this.angle = f11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CharInfo)) {
                return false;
            }
            CharInfo charInfo = (CharInfo) other;
            return AbstractC6405j.m14274b(this.string, charInfo.string) && Arrays.equals(this.rect, charInfo.rect);
        }

        public final float getAngle() {
            return this.angle;
        }

        public final Point[] getRect() {
            return this.rect;
        }

        public final String getString() {
            return this.string;
        }
    }

    @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B;\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableCellInfo;", "", "cellBoundary", "", "Landroid/graphics/Point;", "cellText", "", "angle", "", "rowSpan", "", "colSpan", "<init>", "([Landroid/graphics/Point;Ljava/lang/String;FII)V", "getCellBoundary", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getCellText", "()Ljava/lang/String;", "getAngle", "()F", "getRowSpan", "()I", "getColSpan", "equals", "", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableCellInfo {
        private final float angle;
        private final Point[] cellBoundary;
        private final String cellText;
        private final int colSpan;
        private final int rowSpan;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public TableCellInfo(Point[] cellBoundary, String cellText, float f11) {
            this(cellBoundary, cellText, f11, 0, 0, 24, null);
            AbstractC6405j.m14278f(cellBoundary, "cellBoundary");
            AbstractC6405j.m14278f(cellText, "cellText");
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TableCellInfo)) {
                return false;
            }
            TableCellInfo tableCellInfo = (TableCellInfo) other;
            return AbstractC6405j.m14274b(this.cellText, tableCellInfo.cellText) && AbstractC6405j.m14274b(this.cellBoundary, tableCellInfo.cellBoundary) && this.rowSpan == tableCellInfo.rowSpan && this.colSpan == tableCellInfo.colSpan;
        }

        public final float getAngle() {
            return this.angle;
        }

        public final Point[] getCellBoundary() {
            return this.cellBoundary;
        }

        public final String getCellText() {
            return this.cellText;
        }

        public final int getColSpan() {
            return this.colSpan;
        }

        public final int getRowSpan() {
            return this.rowSpan;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public TableCellInfo(Point[] cellBoundary, String cellText, float f11, int i11) {
            this(cellBoundary, cellText, f11, i11, 0, 16, null);
            AbstractC6405j.m14278f(cellBoundary, "cellBoundary");
            AbstractC6405j.m14278f(cellText, "cellText");
        }

        public TableCellInfo(Point[] cellBoundary, String cellText, float f11, int i11, int i12) {
            AbstractC6405j.m14278f(cellBoundary, "cellBoundary");
            AbstractC6405j.m14278f(cellText, "cellText");
            this.cellBoundary = cellBoundary;
            this.cellText = cellText;
            this.angle = f11;
            this.rowSpan = i11;
            this.colSpan = i12;
        }

        public /* synthetic */ TableCellInfo(Point[] pointArr, String str, float f11, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(pointArr, str, f11, (i13 & 8) != 0 ? 1 : i11, (i13 & 16) != 0 ? 1 : i12);
        }
    }

    @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableInfo;", "", "tableRowInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableRowInfo;", "tableBoundary", "", "Landroid/graphics/Point;", "angle", "", "<init>", "(Ljava/util/List;[Landroid/graphics/Point;F)V", "getTableRowInfoList", "()Ljava/util/List;", "getTableBoundary", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getAngle", "()F", "equals", "", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableInfo {
        private final float angle;
        private final Point[] tableBoundary;
        private final List<TableRowInfo> tableRowInfoList;

        public TableInfo(List<TableRowInfo> tableRowInfoList, Point[] tableBoundary, float f11) {
            AbstractC6405j.m14278f(tableRowInfoList, "tableRowInfoList");
            AbstractC6405j.m14278f(tableBoundary, "tableBoundary");
            this.tableRowInfoList = tableRowInfoList;
            this.tableBoundary = tableBoundary;
            this.angle = f11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TableInfo) && this.tableRowInfoList.size() == ((TableInfo) other).tableRowInfoList.size();
        }

        public final float getAngle() {
            return this.angle;
        }

        public final Point[] getTableBoundary() {
            return this.tableBoundary;
        }

        public final List<TableRowInfo> getTableRowInfoList() {
            return this.tableRowInfoList;
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableRowInfo;", "", "tableCellInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$TableCellInfo;", "angle", "", "<init>", "(Ljava/util/List;F)V", "getTableCellInfoList", "()Ljava/util/List;", "getAngle", "()F", "equals", "", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableRowInfo {
        private final float angle;
        private final List<TableCellInfo> tableCellInfoList;

        public TableRowInfo(List<TableCellInfo> tableCellInfoList, float f11) {
            AbstractC6405j.m14278f(tableCellInfoList, "tableCellInfoList");
            this.tableCellInfoList = tableCellInfoList;
            this.angle = f11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TableRowInfo) && this.tableCellInfoList.size() == ((TableRowInfo) other).tableCellInfoList.size();
        }

        public final float getAngle() {
            return this.angle;
        }

        public final List<TableCellInfo> getTableCellInfoList() {
            return this.tableCellInfoList;
        }
    }

    @Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$WordInfo;", "", "charInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$CharInfo;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "poly", "angle", "", "<init>", "(Ljava/util/List;[Landroid/graphics/Point;[Landroid/graphics/Point;F)V", "getCharInfoList", "()Ljava/util/List;", "getRect", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getPoly", "getAngle", "()F", TextConst.KEY_PARAM_STRING, "", "getString", "()Ljava/lang/String;", "equals", "", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class WordInfo {
        private final float angle;
        private final List<CharInfo> charInfoList;
        private final Point[] poly;
        private final Point[] rect;

        public WordInfo(List<CharInfo> charInfoList, Point[] rect, Point[] poly, float f11) {
            AbstractC6405j.m14278f(charInfoList, "charInfoList");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.charInfoList = charInfoList;
            this.rect = rect;
            this.poly = poly;
            this.angle = f11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WordInfo)) {
                return false;
            }
            WordInfo wordInfo = (WordInfo) other;
            if (this.charInfoList.size() != wordInfo.charInfoList.size()) {
                return false;
            }
            int size = this.charInfoList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!this.charInfoList.get(i11).equals(wordInfo.charInfoList.get(i11))) {
                    return false;
                }
            }
            return Arrays.equals(this.rect, wordInfo.rect) && Arrays.equals(this.poly, wordInfo.poly);
        }

        public final float getAngle() {
            return this.angle;
        }

        public final List<CharInfo> getCharInfoList() {
            return this.charInfoList;
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Point[] getRect() {
            return this.rect;
        }

        public final String getString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<CharInfo> it = this.charInfoList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getString());
            }
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return AbstractC12165o.m21669X(string).toString();
        }
    }

    public VexFwkOcrResultV2(List<BlockInfo> blockInfoList, List<TableInfo> tableInfoList, boolean z9) {
        AbstractC6405j.m14278f(blockInfoList, "blockInfoList");
        AbstractC6405j.m14278f(tableInfoList, "tableInfoList");
        this.blockInfoList = blockInfoList;
        this.tableInfoList = tableInfoList;
        this.isHandwrittenResult = z9;
        final int i11 = 0;
        this.charInfoList = AbstractC11248pe.m20529b(new Function0(this) { // from class: com.samsung.android.vexfwk.param.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ VexFwkOcrResultV2 f18669b;

            {
                this.f18669b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                VexFwkOcrResultV2 vexFwkOcrResultV2 = this.f18669b;
                switch (i12) {
                    case 0:
                        return VexFwkOcrResultV2.charInfoList_delegate$lambda$1(vexFwkOcrResultV2);
                    case 1:
                        return VexFwkOcrResultV2.wordInfoList_delegate$lambda$3(vexFwkOcrResultV2);
                    default:
                        return VexFwkOcrResultV2.lineInfoList_delegate$lambda$5(vexFwkOcrResultV2);
                }
            }
        });
        final int i12 = 1;
        this.wordInfoList = AbstractC11248pe.m20529b(new Function0(this) { // from class: com.samsung.android.vexfwk.param.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ VexFwkOcrResultV2 f18669b;

            {
                this.f18669b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                VexFwkOcrResultV2 vexFwkOcrResultV2 = this.f18669b;
                switch (i13) {
                    case 0:
                        return VexFwkOcrResultV2.charInfoList_delegate$lambda$1(vexFwkOcrResultV2);
                    case 1:
                        return VexFwkOcrResultV2.wordInfoList_delegate$lambda$3(vexFwkOcrResultV2);
                    default:
                        return VexFwkOcrResultV2.lineInfoList_delegate$lambda$5(vexFwkOcrResultV2);
                }
            }
        });
        final int i13 = 2;
        this.lineInfoList = AbstractC11248pe.m20529b(new Function0(this) { // from class: com.samsung.android.vexfwk.param.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ VexFwkOcrResultV2 f18669b;

            {
                this.f18669b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i13;
                VexFwkOcrResultV2 vexFwkOcrResultV2 = this.f18669b;
                switch (i14) {
                    case 0:
                        return VexFwkOcrResultV2.charInfoList_delegate$lambda$1(vexFwkOcrResultV2);
                    case 1:
                        return VexFwkOcrResultV2.wordInfoList_delegate$lambda$3(vexFwkOcrResultV2);
                    default:
                        return VexFwkOcrResultV2.lineInfoList_delegate$lambda$5(vexFwkOcrResultV2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List charInfoList_delegate$lambda$1(VexFwkOcrResultV2 this$0) {
        AbstractC6405j.m14278f(this$0, "this$0");
        List<WordInfo> wordInfoList = this$0.getWordInfoList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = wordInfoList.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((WordInfo) it.next()).getCharInfoList());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List lineInfoList_delegate$lambda$5(VexFwkOcrResultV2 this$0) {
        AbstractC6405j.m14278f(this$0, "this$0");
        List<BlockInfo> list = this$0.blockInfoList;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((BlockInfo) it.next()).getLineInfoList());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List wordInfoList_delegate$lambda$3(VexFwkOcrResultV2 this$0) {
        AbstractC6405j.m14278f(this$0, "this$0");
        List<LineInfo> lineInfoList = this$0.getLineInfoList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = lineInfoList.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((LineInfo) it.next()).getWordInfoList());
        }
        return arrayList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkOcrResultV2)) {
            return false;
        }
        VexFwkOcrResultV2 vexFwkOcrResultV2 = (VexFwkOcrResultV2) other;
        if (this.blockInfoList.size() != vexFwkOcrResultV2.blockInfoList.size()) {
            return false;
        }
        int size = this.blockInfoList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!this.blockInfoList.get(i11).equals(vexFwkOcrResultV2.blockInfoList.get(i11))) {
                return false;
            }
        }
        return true;
    }

    public final List<BlockInfo> getBlockInfoList() {
        return this.blockInfoList;
    }

    public final List<CharInfo> getCharInfoList() {
        return (List) this.charInfoList.getValue();
    }

    public final List<LineInfo> getLineInfoList() {
        return (List) this.lineInfoList.getValue();
    }

    public final List<TableInfo> getTableInfoList() {
        return this.tableInfoList;
    }

    public final List<WordInfo> getWordInfoList() {
        return (List) this.wordInfoList.getValue();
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

    public final VexFwkOcrResultMetaV2 toResultMeta() {
        List<BlockInfo> list = this.blockInfoList;
        int i11 = 10;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        for (BlockInfo blockInfo : list) {
            List<LineInfo> lineInfoList = blockInfo.getLineInfoList();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(lineInfoList, i11));
            for (LineInfo lineInfo : lineInfoList) {
                List<WordInfo> wordInfoList = lineInfo.getWordInfoList();
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(wordInfoList, i11));
                for (WordInfo wordInfo : wordInfoList) {
                    List<CharInfo> charInfoList = wordInfo.getCharInfoList();
                    ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(charInfoList, i11));
                    for (CharInfo charInfo : charInfoList) {
                        arrayList4.add(new VexFwkOcrResultMetaV2.CharInfo(charInfo.getString(), charInfo.getRect(), charInfo.getAngle()));
                    }
                    arrayList3.add(new VexFwkOcrResultMetaV2.WordInfo(arrayList4, wordInfo.getRect(), wordInfo.getPoly(), wordInfo.getAngle()));
                    i11 = 10;
                }
                arrayList2.add(new VexFwkOcrResultMetaV2.LineInfo(arrayList3, lineInfo.getRect(), lineInfo.getIsCurved(), lineInfo.getAngle()));
                i11 = 10;
            }
            arrayList.add(new VexFwkOcrResultMetaV2.BlockInfo(arrayList2, blockInfo.getRect(), blockInfo.getIsTabular(), blockInfo.getAngle()));
            i11 = 10;
        }
        List<TableInfo> list2 = this.tableInfoList;
        ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(list2, 10));
        for (TableInfo tableInfo : list2) {
            List<TableRowInfo> tableRowInfoList = tableInfo.getTableRowInfoList();
            ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(tableRowInfoList, 10));
            for (TableRowInfo tableRowInfo : tableRowInfoList) {
                List<TableCellInfo> tableCellInfoList = tableRowInfo.getTableCellInfoList();
                ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(tableCellInfoList, 10));
                for (TableCellInfo tableCellInfo : tableCellInfoList) {
                    arrayList7.add(new VexFwkOcrResultMetaV2.TableCellInfo(tableCellInfo.getCellBoundary(), tableCellInfo.getCellText(), tableCellInfo.getAngle()));
                }
                arrayList6.add(new VexFwkOcrResultMetaV2.TableRowInfo(arrayList7, tableRowInfo.getAngle()));
            }
            arrayList5.add(new VexFwkOcrResultMetaV2.TableInfo(arrayList6, tableInfo.getTableBoundary(), tableInfo.getAngle()));
        }
        return new VexFwkOcrResultMetaV2(arrayList, arrayList5, this.isHandwrittenResult);
    }

    @Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$BlockInfo;", "", "lineInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$LineInfo;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "isTabular", "", "angle", "", "<init>", "(Ljava/util/List;[Landroid/graphics/Point;IF)V", "getLineInfoList", "()Ljava/util/List;", "getRect", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "()I", "setTabular", "(I)V", "getAngle", "()F", TextConst.KEY_PARAM_STRING, "", "getString", "()Ljava/lang/String;", "equals", "", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class BlockInfo {
        private final float angle;
        private int isTabular;
        private final List<LineInfo> lineInfoList;
        private final Point[] rect;

        public BlockInfo(List<LineInfo> lineInfoList, Point[] rect, int i11, float f11) {
            AbstractC6405j.m14278f(lineInfoList, "lineInfoList");
            AbstractC6405j.m14278f(rect, "rect");
            this.lineInfoList = lineInfoList;
            this.rect = rect;
            this.isTabular = i11;
            this.angle = f11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockInfo)) {
                return false;
            }
            BlockInfo blockInfo = (BlockInfo) other;
            if (this.lineInfoList.size() != blockInfo.lineInfoList.size()) {
                return false;
            }
            int size = this.lineInfoList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!this.lineInfoList.get(i11).equals(blockInfo.lineInfoList.get(i11))) {
                    return false;
                }
            }
            return Arrays.equals(this.rect, blockInfo.rect) && this.isTabular == blockInfo.isTabular;
        }

        public final float getAngle() {
            return this.angle;
        }

        public final List<LineInfo> getLineInfoList() {
            return this.lineInfoList;
        }

        public final Point[] getRect() {
            return this.rect;
        }

        public final String getString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<LineInfo> it = this.lineInfoList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getString());
                sb2.append("\n");
            }
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return AbstractC12165o.m21669X(string).toString();
        }

        /* JADX INFO: renamed from: isTabular, reason: from getter */
        public final int getIsTabular() {
            return this.isTabular;
        }

        public final void setTabular(int i11) {
            this.isTabular = i11;
        }

        public /* synthetic */ BlockInfo(List list, Point[] pointArr, int i11, float f11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, pointArr, (i12 & 4) != 0 ? 0 : i11, f11);
        }
    }

    @Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$LineInfo;", "", "wordInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2$WordInfo;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "isCurved", "", "angle", "", "<init>", "(Ljava/util/List;[Landroid/graphics/Point;ZF)V", "getWordInfoList", "()Ljava/util/List;", "getRect", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "()Z", "setCurved", "(Z)V", "getAngle", "()F", TextConst.KEY_PARAM_STRING, "", "getString", "()Ljava/lang/String;", "equals", "other", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class LineInfo {
        private final float angle;
        private boolean isCurved;
        private final Point[] rect;
        private final List<WordInfo> wordInfoList;

        public LineInfo(List<WordInfo> wordInfoList, Point[] rect, boolean z9, float f11) {
            AbstractC6405j.m14278f(wordInfoList, "wordInfoList");
            AbstractC6405j.m14278f(rect, "rect");
            this.wordInfoList = wordInfoList;
            this.rect = rect;
            this.isCurved = z9;
            this.angle = f11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LineInfo)) {
                return false;
            }
            LineInfo lineInfo = (LineInfo) other;
            if (this.isCurved != lineInfo.isCurved || this.wordInfoList.size() != lineInfo.wordInfoList.size()) {
                return false;
            }
            int size = this.wordInfoList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (!this.wordInfoList.get(i11).equals(lineInfo.wordInfoList.get(i11))) {
                    return false;
                }
            }
            return Arrays.equals(this.rect, lineInfo.rect);
        }

        public final float getAngle() {
            return this.angle;
        }

        public final Point[] getRect() {
            return this.rect;
        }

        public final String getString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<WordInfo> it = this.wordInfoList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getString());
                sb2.append(" ");
            }
            String string = sb2.toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return AbstractC12165o.m21669X(string).toString();
        }

        public final List<WordInfo> getWordInfoList() {
            return this.wordInfoList;
        }

        /* JADX INFO: renamed from: isCurved, reason: from getter */
        public final boolean getIsCurved() {
            return this.isCurved;
        }

        public final void setCurved(boolean z9) {
            this.isCurved = z9;
        }

        public /* synthetic */ LineInfo(List list, Point[] pointArr, boolean z9, float f11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, pointArr, (i11 & 4) != 0 ? false : z9, f11);
        }
    }
}
