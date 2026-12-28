package com.samsung.android.app.sdk.deepsky.textextraction.result;

import ad.InterfaceC0241b;
import ag.C0255a;
import android.graphics.Point;
import android.graphics.Rect;
import ar.C0758b;
import cg.C1699a;
import cg.C1700b;
import cg.C1701c;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.OcrEntityExtractor;
import com.samsung.android.app.sdk.deepsky.textextraction.util.OcrUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PointUtil;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import com.samsung.android.settings.external.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p566xx.AbstractC12165o;
import p610zc.C13107k;
import p610zc.C13108l;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\b-./0123,B;\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ3\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0017\u0010\u0018JD\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b+\u0010'¨\u00064"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "", "", "version", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;", "blockList", "Landroid/graphics/Rect;", "validRect", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "tableList", "<init>", "(Ljava/lang/String;Ljava/util/List;Landroid/graphics/Rect;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "toJson", "lineSeparator", "wordSeparator", "charSeparator", "toBlockStringList$deepsky_sdk_textextraction_9_5_40_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "toBlockStringList", "blockSeparator", "joinToStringWithSeparator$deepsky_sdk_textextraction_9_5_40_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "joinToStringWithSeparator", "copy", "(Ljava/lang/String;Ljava/util/List;Landroid/graphics/Rect;Ljava/util/List;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVersion", "Ljava/util/List;", "getBlockList", "()Ljava/util/List;", "Landroid/graphics/Rect;", "getValidRect", "()Landroid/graphics/Rect;", "getTableList", "Companion", "BlockInfo", "LineInfo", "WordInfo", "CharInfo", "TableInfo", "TableRowInfo", "TableCellInfo", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class OcrData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC0241b("block_list")
    private final List<BlockInfo> blockList;

    @InterfaceC0241b("table_list")
    private final List<TableInfo> tableList;

    @InterfaceC0241b("valid_rect")
    private final Rect validRect;

    @InterfaceC0241b("version")
    private final String version;

    @Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B7\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0016JD\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b\u000b\u0010\u001a¨\u0006)"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;", "", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$LineInfo;", "lineList", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "poly", "", "isTabular", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;I)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$BlockInfo;", "toOcrResultBlockInfo$deepsky_sdk_textextraction_9_5_40_release", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$BlockInfo;", "toOcrResultBlockInfo", "", "toString", "()Ljava/lang/String;", "lineSeparator", "(Ljava/lang/String;)Ljava/lang/String;", "copy", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;I)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getLineList", "()Ljava/util/List;", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "[Landroid/graphics/Point;", "getPoly", "()[Landroid/graphics/Point;", "I", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class BlockInfo {

        @InterfaceC0241b("is_tabular")
        private final int isTabular;

        @InterfaceC0241b("line_list")
        private final List<LineInfo> lineList;

        @InterfaceC0241b("poly")
        private final Point[] poly;

        @InterfaceC0241b(ImageConst.KEY_RECT)
        private final Rect rect;

        public BlockInfo(List<LineInfo> lineList, Rect rect, Point[] poly, int i11) {
            AbstractC6405j.m14278f(lineList, "lineList");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.lineList = lineList;
            this.rect = rect;
            this.poly = poly;
            this.isTabular = i11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BlockInfo copy$default(BlockInfo blockInfo, List list, Rect rect, Point[] pointArr, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                list = blockInfo.lineList;
            }
            if ((i12 & 2) != 0) {
                rect = blockInfo.rect;
            }
            if ((i12 & 4) != 0) {
                pointArr = blockInfo.poly;
            }
            if ((i12 & 8) != 0) {
                i11 = blockInfo.isTabular;
            }
            return blockInfo.copy(list, rect, pointArr, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence toString$lambda$1(LineInfo it) {
            AbstractC6405j.m14278f(it, "it");
            return it.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence toString$lambda$2(LineInfo it) {
            AbstractC6405j.m14278f(it, "it");
            return it.toString();
        }

        public final BlockInfo copy(List<LineInfo> lineList, Rect rect, Point[] poly, int isTabular) {
            AbstractC6405j.m14278f(lineList, "lineList");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            return new BlockInfo(lineList, rect, poly, isTabular);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockInfo)) {
                return false;
            }
            BlockInfo blockInfo = (BlockInfo) other;
            return AbstractC6405j.m14274b(this.lineList, blockInfo.lineList) && AbstractC6405j.m14274b(this.rect, blockInfo.rect) && AbstractC6405j.m14274b(this.poly, blockInfo.poly) && this.isTabular == blockInfo.isTabular;
        }

        public final List<LineInfo> getLineList() {
            return this.lineList;
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public int hashCode() {
            return Integer.hashCode(this.isTabular) + ((((this.rect.hashCode() + (this.lineList.hashCode() * 31)) * 31) + Arrays.hashCode(this.poly)) * 31);
        }

        /* JADX INFO: renamed from: isTabular, reason: from getter */
        public final int getIsTabular() {
            return this.isTabular;
        }

        public final OcrResult.BlockInfo toOcrResultBlockInfo$deepsky_sdk_textextraction_9_5_40_release() {
            List<LineInfo> list = this.lineList;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((LineInfo) it.next()).toOcrResultLineInfo$deepsky_sdk_textextraction_9_5_40_release());
            }
            return new OcrResult.BlockInfo(arrayList, this.rect, this.poly);
        }

        public String toString() {
            return AbstractC12165o.m21669X(AbstractC7332o.m15727O(this.lineList, " ", null, null, new C0255a(29), 30)).toString();
        }

        public final String toString(String lineSeparator) {
            AbstractC6405j.m14278f(lineSeparator, "lineSeparator");
            return AbstractC12165o.m21669X(AbstractC7332o.m15727O(this.lineList, lineSeparator, null, null, new C1701c(0), 30)).toString();
        }

        public /* synthetic */ BlockInfo(List list, Rect rect, Point[] pointArr, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, rect, pointArr, (i12 & 8) != 0 ? 0 : i11);
        }
    }

    @Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;", "", "", "text", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "poly", "<init>", "(Ljava/lang/String;Landroid/graphics/Rect;[Landroid/graphics/Point;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$CharInfo;", "toOcrResultCharInfo$deepsky_sdk_textextraction_9_5_40_release", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$CharInfo;", "toOcrResultCharInfo", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;Landroid/graphics/Rect;[Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "[Landroid/graphics/Point;", "getPoly", "()[Landroid/graphics/Point;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class CharInfo {

        @InterfaceC0241b("poly")
        private final Point[] poly;

        @InterfaceC0241b(ImageConst.KEY_RECT)
        private final Rect rect;

        @InterfaceC0241b("text")
        private final String text;

        public CharInfo(String text, Rect rect, Point[] poly) {
            AbstractC6405j.m14278f(text, "text");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.text = text;
            this.rect = rect;
            this.poly = poly;
        }

        public static /* synthetic */ CharInfo copy$default(CharInfo charInfo, String str, Rect rect, Point[] pointArr, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = charInfo.text;
            }
            if ((i11 & 2) != 0) {
                rect = charInfo.rect;
            }
            if ((i11 & 4) != 0) {
                pointArr = charInfo.poly;
            }
            return charInfo.copy(str, rect, pointArr);
        }

        public final CharInfo copy(String text, Rect rect, Point[] poly) {
            AbstractC6405j.m14278f(text, "text");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            return new CharInfo(text, rect, poly);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CharInfo)) {
                return false;
            }
            CharInfo charInfo = (CharInfo) other;
            return AbstractC6405j.m14274b(this.text, charInfo.text) && AbstractC6405j.m14274b(this.rect, charInfo.rect) && AbstractC6405j.m14274b(this.poly, charInfo.poly);
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return ((this.rect.hashCode() + (this.text.hashCode() * 31)) * 31) + Arrays.hashCode(this.poly);
        }

        public final OcrResult.CharInfo toOcrResultCharInfo$deepsky_sdk_textextraction_9_5_40_release() {
            return new OcrResult.CharInfo(this.text, this.rect, this.poly);
        }

        public String toString() {
            return this.text;
        }
    }

    @Metadata(m14255d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\f\u0010\r\u001a\u00020\u000b*\u00020\u000bH\u0002J\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J\f\u0010\u0012\u001a\u00020\u0013*\u00020\u0014H\u0002J\f\u0010\u0015\u001a\u00020\u0016*\u00020\u0017H\u0002J\f\u0010\u0018\u001a\u00020\u0019*\u00020\u001aH\u0002J\u001f\u0010\u001b\u001a\u00020\u001c*\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0002\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$Companion;", "", "<init>", "()V", "OCR_DATA_VERSION", "", "BLOCK_SEPARATOR", "LINE_SEPARATOR", "WORD_SEPARATOR", "CHAR_SEPARATOR", "fromJson", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", OCRServiceConstant.KEY_PARAM_JSON, "sanitizeCharPolys", "fromOcrResult", "ocrResult", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "fromOcrResult$deepsky_sdk_textextraction_9_5_40_release", "toOcrDataBlockInfo", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$BlockInfo;", "toOcrDataLineInfo", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$LineInfo;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$LineInfo;", "toOcrDataWordInfo", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$WordInfo;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$WordInfo;", "toOcrDataCharInfo", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$CharInfo;", "wordPoly", "", "Landroid/graphics/Point;", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$CharInfo;[Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final OcrData sanitizeCharPolys(OcrData ocrData) {
            List<BlockInfo> blockList = ocrData.getBlockList();
            int i11 = 10;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockList, 10));
            for (BlockInfo blockInfo : blockList) {
                List<LineInfo> lineList = blockInfo.getLineList();
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(lineList, i11));
                for (LineInfo lineInfo : lineList) {
                    List<WordInfo> wordList = lineInfo.getWordList();
                    ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(wordList, i11));
                    for (WordInfo wordInfo : wordList) {
                        Rect rectContainingPoly = PointUtil.INSTANCE.getRectContainingPoly(wordInfo.getPoly());
                        List<CharInfo> charList = wordInfo.getCharList();
                        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(charList, i11));
                        for (CharInfo charInfo : charList) {
                            arrayList4.add(CharInfo.copy$default(charInfo, null, null, OcrEntityExtractor.INSTANCE.sanitizeCharPoly(charInfo.getPoly(), wordInfo.getPoly(), rectContainingPoly), 3, null));
                        }
                        arrayList3.add(WordInfo.copy$default(wordInfo, arrayList4, null, null, null, 14, null));
                        i11 = 10;
                    }
                    arrayList2.add(LineInfo.copy$default(lineInfo, arrayList3, null, null, false, 14, null));
                    i11 = 10;
                }
                arrayList.add(BlockInfo.copy$default(blockInfo, arrayList2, null, null, 0, 14, null));
                i11 = 10;
            }
            return OcrData.copy$default(ocrData, null, arrayList, null, null, 13, null);
        }

        private final BlockInfo toOcrDataBlockInfo(OcrResult.BlockInfo blockInfo) {
            List<OcrResult.LineInfo> lineInfo = blockInfo.getLineInfo();
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(lineInfo, 10));
            Iterator<T> it = lineInfo.iterator();
            while (it.hasNext()) {
                arrayList.add(OcrData.INSTANCE.toOcrDataLineInfo((OcrResult.LineInfo) it.next()));
            }
            return new BlockInfo(arrayList, blockInfo.getRect(), blockInfo.getPoly(), 0, 8, null);
        }

        private final CharInfo toOcrDataCharInfo(OcrResult.CharInfo charInfo, Point[] pointArr) {
            Point[] pointArrSanitizeCharPoly = OcrEntityExtractor.INSTANCE.sanitizeCharPoly(charInfo.getPoly(), pointArr, PointUtil.INSTANCE.getRectContainingPoly(pointArr));
            String string = charInfo.getString();
            if (string == null) {
                string = "";
            }
            return new CharInfo(string, charInfo.getRect(), pointArrSanitizeCharPoly);
        }

        private final LineInfo toOcrDataLineInfo(OcrResult.LineInfo lineInfo) {
            List<OcrResult.WordInfo> wordInfo = lineInfo.getWordInfo();
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(wordInfo, 10));
            Iterator<T> it = wordInfo.iterator();
            while (it.hasNext()) {
                arrayList.add(OcrData.INSTANCE.toOcrDataWordInfo((OcrResult.WordInfo) it.next()));
            }
            return new LineInfo(arrayList, lineInfo.getRect(), lineInfo.getPoly(), false, 8, null);
        }

        private final WordInfo toOcrDataWordInfo(OcrResult.WordInfo wordInfo) {
            List<OcrResult.CharInfo> charInfo = wordInfo.getCharInfo();
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(charInfo, 10));
            Iterator<T> it = charInfo.iterator();
            while (it.hasNext()) {
                arrayList.add(OcrData.INSTANCE.toOcrDataCharInfo((OcrResult.CharInfo) it.next(), wordInfo.getPoly()));
            }
            return new WordInfo(arrayList, wordInfo.getRect(), wordInfo.getPoly(), null, 8, null);
        }

        public final OcrData fromJson(String json) {
            AbstractC6405j.m14278f(json, "json");
            Object objM22571d = new C13107k(new C13108l()).m22571d(json, OcrData.class);
            AbstractC6405j.m14277e(objM22571d, "fromJson(...)");
            return sanitizeCharPolys((OcrData) objM22571d);
        }

        public final OcrData fromOcrResult$deepsky_sdk_textextraction_9_5_40_release(OcrResult ocrResult) {
            AbstractC6405j.m14278f(ocrResult, "ocrResult");
            List<OcrResult.BlockInfo> blockInfoList = ocrResult.getBlockInfoList();
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockInfoList, 10));
            Iterator<T> it = blockInfoList.iterator();
            while (it.hasNext()) {
                arrayList.add(OcrData.INSTANCE.toOcrDataBlockInfo((OcrResult.BlockInfo) it.next()));
            }
            return new OcrData(BuildConfig.VERSION_NAME, arrayList, null, null, 12, null);
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableInfo;", "", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableRowInfo;", "rowList", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "poly", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getRowList", "()Ljava/util/List;", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "[Landroid/graphics/Point;", "getPoly", "()[Landroid/graphics/Point;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class TableInfo {

        @InterfaceC0241b("poly")
        private final Point[] poly;

        @InterfaceC0241b(ImageConst.KEY_RECT)
        private final Rect rect;

        @InterfaceC0241b("row_list")
        private final List<TableRowInfo> rowList;

        public TableInfo(List<TableRowInfo> rowList, Rect rect, Point[] poly) {
            AbstractC6405j.m14278f(rowList, "rowList");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.rowList = rowList;
            this.rect = rect;
            this.poly = poly;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TableInfo)) {
                return false;
            }
            TableInfo tableInfo = (TableInfo) other;
            return AbstractC6405j.m14274b(this.rowList, tableInfo.rowList) && AbstractC6405j.m14274b(this.rect, tableInfo.rect) && AbstractC6405j.m14274b(this.poly, tableInfo.poly);
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final List<TableRowInfo> getRowList() {
            return this.rowList;
        }

        public int hashCode() {
            return ((this.rect.hashCode() + (this.rowList.hashCode() * 31)) * 31) + Arrays.hashCode(this.poly);
        }

        public String toString() {
            List<TableRowInfo> list = this.rowList;
            Rect rect = this.rect;
            String string = Arrays.toString(this.poly);
            StringBuilder sb2 = new StringBuilder("TableInfo(rowList=");
            sb2.append(list);
            sb2.append(", rect=");
            sb2.append(rect);
            sb2.append(", poly=");
            return AbstractC0073a.m167s(sb2, string, ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableRowInfo;", "", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableCellInfo;", "cellList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getCellList", "()Ljava/util/List;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class TableRowInfo {

        @InterfaceC0241b("cell_list")
        private final List<TableCellInfo> cellList;

        public TableRowInfo(List<TableCellInfo> cellList) {
            AbstractC6405j.m14278f(cellList, "cellList");
            this.cellList = cellList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TableRowInfo) && AbstractC6405j.m14274b(this.cellList, ((TableRowInfo) other).cellList);
        }

        public final List<TableCellInfo> getCellList() {
            return this.cellList;
        }

        public int hashCode() {
            return this.cellList.hashCode();
        }

        public String toString() {
            return AbstractC8471a.m17549j("TableRowInfo(cellList=", ")", this.cellList);
        }
    }

    public OcrData(String version, List<BlockInfo> blockList, Rect validRect, List<TableInfo> tableList) {
        AbstractC6405j.m14278f(version, "version");
        AbstractC6405j.m14278f(blockList, "blockList");
        AbstractC6405j.m14278f(validRect, "validRect");
        AbstractC6405j.m14278f(tableList, "tableList");
        this.version = version;
        this.blockList = blockList;
        this.validRect = validRect;
        this.tableList = tableList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OcrData copy$default(OcrData ocrData, String str, List list, Rect rect, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = ocrData.version;
        }
        if ((i11 & 2) != 0) {
            list = ocrData.blockList;
        }
        if ((i11 & 4) != 0) {
            rect = ocrData.validRect;
        }
        if ((i11 & 8) != 0) {
            list2 = ocrData.tableList;
        }
        return ocrData.copy(str, list, rect, list2);
    }

    /* JADX INFO: renamed from: joinToStringWithSeparator$deepsky_sdk_textextraction_9_5_40_release$default */
    public static /* synthetic */ String m5354x43a386b2(OcrData ocrData, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "\n";
        }
        if ((i11 & 2) != 0) {
            str2 = " ";
        }
        if ((i11 & 4) != 0) {
            str3 = " ";
        }
        if ((i11 & 8) != 0) {
            str4 = "";
        }
        return ocrData.m5356x39ee4615(str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence joinToStringWithSeparator$lambda$9(String str, String str2, String str3, BlockInfo block) {
        AbstractC6405j.m14278f(block, "block");
        return AbstractC12165o.m21669X(AbstractC7332o.m15727O(block.getLineList(), str, null, null, new C1699a(str2, str3, 1), 30)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence joinToStringWithSeparator$lambda$9$lambda$8(String str, String str2, LineInfo line) {
        AbstractC6405j.m14278f(line, "line");
        return AbstractC12165o.m21669X(AbstractC7332o.m15727O(line.getWordList(), str, null, null, new C1700b(str2, 1), 30)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence joinToStringWithSeparator$lambda$9$lambda$8$lambda$7(String str, WordInfo word) {
        AbstractC6405j.m14278f(word, "word");
        return AbstractC7332o.m15727O(word.getCharList(), str, null, null, new C0255a(27), 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence joinToStringWithSeparator$lambda$9$lambda$8$lambda$7$lambda$6(CharInfo it) {
        AbstractC6405j.m14278f(it, "it");
        return it.getText();
    }

    /* JADX INFO: renamed from: toBlockStringList$deepsky_sdk_textextraction_9_5_40_release$default */
    public static /* synthetic */ List m5355xad0f4eca(OcrData ocrData, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = " ";
        }
        if ((i11 & 2) != 0) {
            str2 = " ";
        }
        if ((i11 & 4) != 0) {
            str3 = "";
        }
        return ocrData.toBlockStringList$deepsky_sdk_textextraction_9_5_40_release(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toBlockStringList$lambda$5$lambda$4(String str, String str2, LineInfo line) {
        AbstractC6405j.m14278f(line, "line");
        return AbstractC12165o.m21669X(AbstractC7332o.m15727O(line.getWordList(), str, null, null, new C1700b(str2, 0), 30)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toBlockStringList$lambda$5$lambda$4$lambda$3(String str, WordInfo word) {
        AbstractC6405j.m14278f(word, "word");
        return AbstractC12165o.m21669X(AbstractC7332o.m15727O(word.getCharList(), str, null, null, new C0255a(28), 30)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toBlockStringList$lambda$5$lambda$4$lambda$3$lambda$2(CharInfo it) {
        AbstractC6405j.m14278f(it, "it");
        return it.getText();
    }

    public final OcrData copy(String version, List<BlockInfo> blockList, Rect validRect, List<TableInfo> tableList) {
        AbstractC6405j.m14278f(version, "version");
        AbstractC6405j.m14278f(blockList, "blockList");
        AbstractC6405j.m14278f(validRect, "validRect");
        AbstractC6405j.m14278f(tableList, "tableList");
        return new OcrData(version, blockList, validRect, tableList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OcrData)) {
            return false;
        }
        OcrData ocrData = (OcrData) other;
        return AbstractC6405j.m14274b(this.version, ocrData.version) && AbstractC6405j.m14274b(this.blockList, ocrData.blockList) && AbstractC6405j.m14274b(this.validRect, ocrData.validRect) && AbstractC6405j.m14274b(this.tableList, ocrData.tableList);
    }

    public final List<BlockInfo> getBlockList() {
        return this.blockList;
    }

    public final List<TableInfo> getTableList() {
        return this.tableList;
    }

    public final Rect getValidRect() {
        return this.validRect;
    }

    public int hashCode() {
        return this.tableList.hashCode() + ((this.validRect.hashCode() + AbstractC8471a.m17541b(this.version.hashCode() * 31, 31, this.blockList)) * 31);
    }

    /* JADX INFO: renamed from: joinToStringWithSeparator$deepsky_sdk_textextraction_9_5_40_release */
    public final String m5356x39ee4615(String blockSeparator, String lineSeparator, String wordSeparator, String charSeparator) {
        AbstractC6405j.m14278f(blockSeparator, "blockSeparator");
        AbstractC6405j.m14278f(lineSeparator, "lineSeparator");
        AbstractC6405j.m14278f(wordSeparator, "wordSeparator");
        AbstractC6405j.m14278f(charSeparator, "charSeparator");
        return AbstractC12165o.m21669X(AbstractC7332o.m15727O(this.blockList, blockSeparator, null, null, new C0758b(lineSeparator, wordSeparator, charSeparator, 1), 30)).toString();
    }

    public final List<String> toBlockStringList$deepsky_sdk_textextraction_9_5_40_release(String lineSeparator, String wordSeparator, String charSeparator) {
        AbstractC6405j.m14278f(lineSeparator, "lineSeparator");
        AbstractC6405j.m14278f(wordSeparator, "wordSeparator");
        AbstractC6405j.m14278f(charSeparator, "charSeparator");
        List<BlockInfo> list = this.blockList;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String str = lineSeparator;
            arrayList.add(AbstractC12165o.m21669X(AbstractC7332o.m15727O(((BlockInfo) it.next()).getLineList(), str, null, null, new C1699a(wordSeparator, charSeparator, 0), 30)).toString());
            lineSeparator = str;
        }
        return arrayList;
    }

    public final String toJson() {
        String strM22577j = new C13107k(new C13108l()).m22577j(this);
        AbstractC6405j.m14277e(strM22577j, "toJson(...)");
        return strM22577j;
    }

    public String toString() {
        return m5354x43a386b2(this, null, null, null, null, 15, null);
    }

    @Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B7\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014JD\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b\u000b\u0010'¨\u0006("}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$LineInfo;", "", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$WordInfo;", "wordList", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "poly", "", "isCurved", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;Z)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$LineInfo;", "toOcrResultLineInfo$deepsky_sdk_textextraction_9_5_40_release", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$LineInfo;", "toOcrResultLineInfo", "", "toString", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;Z)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$LineInfo;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getWordList", "()Ljava/util/List;", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "[Landroid/graphics/Point;", "getPoly", "()[Landroid/graphics/Point;", "Z", "()Z", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class LineInfo {

        @InterfaceC0241b("is_curved")
        private final boolean isCurved;

        @InterfaceC0241b("poly")
        private final Point[] poly;

        @InterfaceC0241b(ImageConst.KEY_RECT)
        private final Rect rect;

        @InterfaceC0241b("word_list")
        private final List<WordInfo> wordList;

        public LineInfo(List<WordInfo> wordList, Rect rect, Point[] poly, boolean z9) {
            AbstractC6405j.m14278f(wordList, "wordList");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.wordList = wordList;
            this.rect = rect;
            this.poly = poly;
            this.isCurved = z9;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LineInfo copy$default(LineInfo lineInfo, List list, Rect rect, Point[] pointArr, boolean z9, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = lineInfo.wordList;
            }
            if ((i11 & 2) != 0) {
                rect = lineInfo.rect;
            }
            if ((i11 & 4) != 0) {
                pointArr = lineInfo.poly;
            }
            if ((i11 & 8) != 0) {
                z9 = lineInfo.isCurved;
            }
            return lineInfo.copy(list, rect, pointArr, z9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence toString$lambda$1(WordInfo it) {
            AbstractC6405j.m14278f(it, "it");
            return it.toString();
        }

        public final LineInfo copy(List<WordInfo> wordList, Rect rect, Point[] poly, boolean isCurved) {
            AbstractC6405j.m14278f(wordList, "wordList");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            return new LineInfo(wordList, rect, poly, isCurved);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LineInfo)) {
                return false;
            }
            LineInfo lineInfo = (LineInfo) other;
            return AbstractC6405j.m14274b(this.wordList, lineInfo.wordList) && AbstractC6405j.m14274b(this.rect, lineInfo.rect) && AbstractC6405j.m14274b(this.poly, lineInfo.poly) && this.isCurved == lineInfo.isCurved;
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final List<WordInfo> getWordList() {
            return this.wordList;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isCurved) + ((((this.rect.hashCode() + (this.wordList.hashCode() * 31)) * 31) + Arrays.hashCode(this.poly)) * 31);
        }

        /* JADX INFO: renamed from: isCurved, reason: from getter */
        public final boolean getIsCurved() {
            return this.isCurved;
        }

        public final OcrResult.LineInfo toOcrResultLineInfo$deepsky_sdk_textextraction_9_5_40_release() {
            List<WordInfo> list = this.wordList;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((WordInfo) it.next()).toOcrResultWordInfo$deepsky_sdk_textextraction_9_5_40_release());
            }
            return new OcrResult.LineInfo(arrayList, this.rect, this.poly);
        }

        public String toString() {
            return AbstractC12165o.m21669X(AbstractC7332o.m15727O(this.wordList, " ", null, null, new C1701c(1), 30)).toString();
        }

        public /* synthetic */ LineInfo(List list, Rect rect, Point[] pointArr, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, rect, pointArr, (i11 & 8) != 0 ? false : z9);
        }
    }

    @Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B=\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0010\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013JJ\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b&\u0010%¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$WordInfo;", "", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$CharInfo;", "charList", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "poly", "curvedPoly", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;[Landroid/graphics/Point;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$WordInfo;", "toOcrResultWordInfo$deepsky_sdk_textextraction_9_5_40_release", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$WordInfo;", "toOcrResultWordInfo", "", "toString", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Landroid/graphics/Rect;[Landroid/graphics/Point;[Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$WordInfo;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getCharList", "()Ljava/util/List;", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "[Landroid/graphics/Point;", "getPoly", "()[Landroid/graphics/Point;", "getCurvedPoly", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class WordInfo {

        @InterfaceC0241b("char_list")
        private final List<CharInfo> charList;

        @InterfaceC0241b("curved_poly")
        private final Point[] curvedPoly;

        @InterfaceC0241b("poly")
        private final Point[] poly;

        @InterfaceC0241b(ImageConst.KEY_RECT)
        private final Rect rect;

        public WordInfo(List<CharInfo> charList, Rect rect, Point[] poly, Point[] curvedPoly) {
            AbstractC6405j.m14278f(charList, "charList");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            AbstractC6405j.m14278f(curvedPoly, "curvedPoly");
            this.charList = charList;
            this.rect = rect;
            this.poly = poly;
            this.curvedPoly = curvedPoly;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WordInfo copy$default(WordInfo wordInfo, List list, Rect rect, Point[] pointArr, Point[] pointArr2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = wordInfo.charList;
            }
            if ((i11 & 2) != 0) {
                rect = wordInfo.rect;
            }
            if ((i11 & 4) != 0) {
                pointArr = wordInfo.poly;
            }
            if ((i11 & 8) != 0) {
                pointArr2 = wordInfo.curvedPoly;
            }
            return wordInfo.copy(list, rect, pointArr, pointArr2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence toString$lambda$1(CharInfo it) {
            AbstractC6405j.m14278f(it, "it");
            return it.toString();
        }

        public final WordInfo copy(List<CharInfo> charList, Rect rect, Point[] poly, Point[] curvedPoly) {
            AbstractC6405j.m14278f(charList, "charList");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            AbstractC6405j.m14278f(curvedPoly, "curvedPoly");
            return new WordInfo(charList, rect, poly, curvedPoly);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WordInfo)) {
                return false;
            }
            WordInfo wordInfo = (WordInfo) other;
            return AbstractC6405j.m14274b(this.charList, wordInfo.charList) && AbstractC6405j.m14274b(this.rect, wordInfo.rect) && AbstractC6405j.m14274b(this.poly, wordInfo.poly) && AbstractC6405j.m14274b(this.curvedPoly, wordInfo.curvedPoly);
        }

        public final List<CharInfo> getCharList() {
            return this.charList;
        }

        public final Point[] getCurvedPoly() {
            return this.curvedPoly;
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public int hashCode() {
            return ((((this.rect.hashCode() + (this.charList.hashCode() * 31)) * 31) + Arrays.hashCode(this.poly)) * 31) + Arrays.hashCode(this.curvedPoly);
        }

        public final OcrResult.WordInfo toOcrResultWordInfo$deepsky_sdk_textextraction_9_5_40_release() {
            List<CharInfo> list = this.charList;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((CharInfo) it.next()).toOcrResultCharInfo$deepsky_sdk_textextraction_9_5_40_release());
            }
            return new OcrResult.WordInfo(arrayList, this.rect, this.poly);
        }

        public String toString() {
            return AbstractC12165o.m21669X(AbstractC7332o.m15727O(this.charList, "", null, null, new C1701c(2), 30)).toString();
        }

        public /* synthetic */ WordInfo(List list, Rect rect, Point[] pointArr, Point[] pointArr2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, rect, pointArr, (i11 & 8) != 0 ? new Point[0] : pointArr2);
        }
    }

    @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b \u0010\u0011¨\u0006!"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$TableCellInfo;", "", "", "text", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "poly", "", "rowSpan", "colSpan", "<init>", "(Ljava/lang/String;Landroid/graphics/Rect;[Landroid/graphics/Point;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "[Landroid/graphics/Point;", "getPoly", "()[Landroid/graphics/Point;", "I", "getRowSpan", "getColSpan", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class TableCellInfo {

        @InterfaceC0241b("col_span")
        private final int colSpan;

        @InterfaceC0241b("poly")
        private final Point[] poly;

        @InterfaceC0241b(ImageConst.KEY_RECT)
        private final Rect rect;

        @InterfaceC0241b("row_span")
        private final int rowSpan;

        @InterfaceC0241b("text")
        private final String text;

        public TableCellInfo(String text, Rect rect, Point[] poly, int i11, int i12) {
            AbstractC6405j.m14278f(text, "text");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.text = text;
            this.rect = rect;
            this.poly = poly;
            this.rowSpan = i11;
            this.colSpan = i12;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TableCellInfo)) {
                return false;
            }
            TableCellInfo tableCellInfo = (TableCellInfo) other;
            return AbstractC6405j.m14274b(this.text, tableCellInfo.text) && AbstractC6405j.m14274b(this.rect, tableCellInfo.rect) && AbstractC6405j.m14274b(this.poly, tableCellInfo.poly) && this.rowSpan == tableCellInfo.rowSpan && this.colSpan == tableCellInfo.colSpan;
        }

        public final int getColSpan() {
            return this.colSpan;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final int getRowSpan() {
            return this.rowSpan;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return Integer.hashCode(this.colSpan) + AbstractC2834b.m8485b(this.rowSpan, (((this.rect.hashCode() + (this.text.hashCode() * 31)) * 31) + Arrays.hashCode(this.poly)) * 31, 31);
        }

        public String toString() {
            String str = this.text;
            Rect rect = this.rect;
            String string = Arrays.toString(this.poly);
            int i11 = this.rowSpan;
            int i12 = this.colSpan;
            StringBuilder sb2 = new StringBuilder("TableCellInfo(text=");
            sb2.append(str);
            sb2.append(", rect=");
            sb2.append(rect);
            sb2.append(", poly=");
            sb2.append(string);
            sb2.append(", rowSpan=");
            sb2.append(i11);
            sb2.append(", colSpan=");
            return AbstractC6317a.m14169m(sb2, i12, ")");
        }

        public /* synthetic */ TableCellInfo(String str, Rect rect, Point[] pointArr, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, rect, pointArr, (i13 & 8) != 0 ? 1 : i11, (i13 & 16) != 0 ? 1 : i12);
        }
    }

    public /* synthetic */ OcrData(String str, List list, Rect rect, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i11 & 1) != 0 ? BuildConfig.VERSION_NAME : str;
        if ((i11 & 4) != 0) {
            OcrUtil ocrUtil = OcrUtil.INSTANCE;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((BlockInfo) it.next()).getRect());
            }
            rect = ocrUtil.calculateBoundingRect(arrayList);
        }
        this(str, list, rect, (i11 & 8) != 0 ? C7339v.f30921a : list2);
    }
}
