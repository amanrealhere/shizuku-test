package com.samsung.android.vexfwk.param;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.samsung.android.vexfwk.extensions.RectKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import mu.C7339v;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000  2\u00020\u0001:\b !\"#$%&'B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\u0013\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001aR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0013¨\u0006("}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2;", "Landroid/os/Parcelable;", "blockInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$BlockInfo;", "tableInfoList", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$TableInfo;", "isHandwrittenResult", "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "ocrResultV1", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta;", "ocrAdditionalResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta;", "(Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMeta;Lcom/samsung/android/vexfwk/param/VexFwkOcrAdditionalMeta;)V", "getBlockInfoList", "()Ljava/util/List;", "getTableInfoList", "()Z", "equals", "other", "", "toResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "CharInfo", "WordInfo", "LineInfo", "BlockInfo", "TableCellInfo", "TableRowInfo", "TableInfo", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkOcrResultMetaV2 implements Parcelable {
    private final List<BlockInfo> blockInfoList;
    private final boolean isHandwrittenResult;
    private final List<TableInfo> tableInfoList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<VexFwkOcrResultMetaV2> CREATOR = new Creator();

    @Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$CharInfo;", "Landroid/os/Parcelable;", TextConst.KEY_PARAM_STRING, "", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "angle", "", "<init>", "(Ljava/lang/String;[Landroid/graphics/Point;F)V", "getString", "()Ljava/lang/String;", "getRect", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getAngle", "()F", "equals", "", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class CharInfo implements Parcelable {
        public static final Parcelable.Creator<CharInfo> CREATOR = new Creator();
        private final float angle;
        private final Point[] rect;
        private final String string;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<CharInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Parcelable.Creator
            public final CharInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                String string = parcel.readString();
                int i11 = parcel.readInt();
                Point[] pointArr = new Point[i11];
                for (int i12 = 0; i12 != i11; i12++) {
                    pointArr[i12] = parcel.readParcelable(CharInfo.class.getClassLoader());
                }
                return new CharInfo(string, pointArr, parcel.readFloat());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CharInfo[] newArray(int i11) {
                return new CharInfo[i11];
            }
        }

        public CharInfo(String str, Point[] rect, float f11) {
            AbstractC6405j.m14278f(rect, "rect");
            this.string = str;
            this.rect = rect;
            this.angle = f11;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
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

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            dest.writeString(this.string);
            Point[] pointArr = this.rect;
            int length = pointArr.length;
            dest.writeInt(length);
            for (int i11 = 0; i11 != length; i11++) {
                dest.writeParcelable(pointArr[i11], flags);
            }
            dest.writeFloat(this.angle);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseParcelable;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2;", "<init>", "()V", "fromResult", "result", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseParcelable<VexFwkOcrResultMetaV2> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VexFwkOcrResultMetaV2 fromResult(VexFwkOcrResultV2 result) {
            AbstractC6405j.m14278f(result, "result");
            List<VexFwkOcrResultV2.BlockInfo> blockInfoList = result.getBlockInfoList();
            int i11 = 10;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockInfoList, 10));
            for (VexFwkOcrResultV2.BlockInfo blockInfo : blockInfoList) {
                List<VexFwkOcrResultV2.LineInfo> lineInfoList = blockInfo.getLineInfoList();
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(lineInfoList, i11));
                for (VexFwkOcrResultV2.LineInfo lineInfo : lineInfoList) {
                    List<VexFwkOcrResultV2.WordInfo> wordInfoList = lineInfo.getWordInfoList();
                    ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(wordInfoList, i11));
                    for (VexFwkOcrResultV2.WordInfo wordInfo : wordInfoList) {
                        List<VexFwkOcrResultV2.CharInfo> charInfoList = wordInfo.getCharInfoList();
                        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(charInfoList, i11));
                        for (VexFwkOcrResultV2.CharInfo charInfo : charInfoList) {
                            arrayList4.add(new CharInfo(charInfo.getString(), charInfo.getRect(), charInfo.getAngle()));
                        }
                        arrayList3.add(new WordInfo(arrayList4, wordInfo.getRect(), wordInfo.getPoly(), wordInfo.getAngle()));
                        i11 = 10;
                    }
                    arrayList2.add(new LineInfo(arrayList3, lineInfo.getRect(), lineInfo.getIsCurved(), lineInfo.getAngle()));
                    i11 = 10;
                }
                arrayList.add(new BlockInfo(arrayList2, blockInfo.getRect(), blockInfo.getIsTabular(), blockInfo.getAngle()));
                i11 = 10;
            }
            List<VexFwkOcrResultV2.TableInfo> tableInfoList = result.getTableInfoList();
            ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(tableInfoList, 10));
            for (VexFwkOcrResultV2.TableInfo tableInfo : tableInfoList) {
                List<VexFwkOcrResultV2.TableRowInfo> tableRowInfoList = tableInfo.getTableRowInfoList();
                ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(tableRowInfoList, 10));
                for (VexFwkOcrResultV2.TableRowInfo tableRowInfo : tableRowInfoList) {
                    List<VexFwkOcrResultV2.TableCellInfo> tableCellInfoList = tableRowInfo.getTableCellInfoList();
                    ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(tableCellInfoList, 10));
                    for (VexFwkOcrResultV2.TableCellInfo tableCellInfo : tableCellInfoList) {
                        arrayList7.add(new TableCellInfo(tableCellInfo.getCellBoundary(), tableCellInfo.getCellText(), tableCellInfo.getAngle()));
                    }
                    arrayList6.add(new TableRowInfo(arrayList7, tableRowInfo.getAngle()));
                }
                arrayList5.add(new TableInfo(arrayList6, tableInfo.getTableBoundary(), tableInfo.getAngle()));
            }
            return new VexFwkOcrResultMetaV2(arrayList, arrayList5, result.getIsHandwrittenResult());
        }

        private Companion() {
            super(new C2848a(18));
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<VexFwkOcrResultMetaV2> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkOcrResultMetaV2 createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            int iM17542c = 0;
            while (iM17542c != i11) {
                iM17542c = AbstractC8471a.m17542c(BlockInfo.CREATOR, parcel, arrayList, iM17542c, 1);
            }
            int i12 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i12);
            int iM17542c2 = 0;
            while (iM17542c2 != i12) {
                iM17542c2 = AbstractC8471a.m17542c(TableInfo.CREATOR, parcel, arrayList2, iM17542c2, 1);
            }
            return new VexFwkOcrResultMetaV2(arrayList, arrayList2, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VexFwkOcrResultMetaV2[] newArray(int i11) {
            return new VexFwkOcrResultMetaV2[i11];
        }
    }

    @Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096\u0002J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$LineInfo;", "Landroid/os/Parcelable;", "wordInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$WordInfo;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "isCurved", "", "angle", "", "<init>", "(Ljava/util/List;[Landroid/graphics/Point;ZF)V", "getWordInfoList", "()Ljava/util/List;", "getRect", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "()Z", "getAngle", "()F", TextConst.KEY_PARAM_STRING, "", "getString", "()Ljava/lang/String;", "equals", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class LineInfo implements Parcelable {
        public static final Parcelable.Creator<LineInfo> CREATOR = new Creator();
        private final float angle;
        private final boolean isCurved;
        private final Point[] rect;
        private final List<WordInfo> wordInfoList;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<LineInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Parcelable.Creator
            public final LineInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                int iM17542c = 0;
                while (iM17542c != i11) {
                    iM17542c = AbstractC8471a.m17542c(WordInfo.CREATOR, parcel, arrayList, iM17542c, 1);
                }
                int i12 = parcel.readInt();
                Point[] pointArr = new Point[i12];
                for (int i13 = 0; i13 != i12; i13++) {
                    pointArr[i13] = parcel.readParcelable(LineInfo.class.getClassLoader());
                }
                return new LineInfo(arrayList, pointArr, parcel.readInt() != 0, parcel.readFloat());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LineInfo[] newArray(int i11) {
                return new LineInfo[i11];
            }
        }

        public LineInfo(List<WordInfo> wordInfoList, Point[] rect, boolean z9, float f11) {
            AbstractC6405j.m14278f(wordInfoList, "wordInfoList");
            AbstractC6405j.m14278f(rect, "rect");
            this.wordInfoList = wordInfoList;
            this.rect = rect;
            this.isCurved = z9;
            this.angle = f11;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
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
                sb2.append("     ");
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

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            Iterator itM17558s = AbstractC8471a.m17558s(dest, this.wordInfoList);
            while (itM17558s.hasNext()) {
                ((WordInfo) itM17558s.next()).writeToParcel(dest, flags);
            }
            Point[] pointArr = this.rect;
            int length = pointArr.length;
            dest.writeInt(length);
            for (int i11 = 0; i11 != length; i11++) {
                dest.writeParcelable(pointArr[i11], flags);
            }
            dest.writeInt(this.isCurved ? 1 : 0);
            dest.writeFloat(this.angle);
        }
    }

    @Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0017R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$TableCellInfo;", "Landroid/os/Parcelable;", "cellBoundary", "", "Landroid/graphics/Point;", "cellText", "", "angle", "", "<init>", "([Landroid/graphics/Point;Ljava/lang/String;F)V", "getCellBoundary", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getCellText", "()Ljava/lang/String;", "getAngle", "()F", "equals", "", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableCellInfo implements Parcelable {
        public static final Parcelable.Creator<TableCellInfo> CREATOR = new Creator();
        private final float angle;
        private final Point[] cellBoundary;
        private final String cellText;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<TableCellInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Parcelable.Creator
            public final TableCellInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                int i11 = parcel.readInt();
                Point[] pointArr = new Point[i11];
                for (int i12 = 0; i12 != i11; i12++) {
                    pointArr[i12] = parcel.readParcelable(TableCellInfo.class.getClassLoader());
                }
                return new TableCellInfo(pointArr, parcel.readString(), parcel.readFloat());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TableCellInfo[] newArray(int i11) {
                return new TableCellInfo[i11];
            }
        }

        public TableCellInfo(Point[] cellBoundary, String cellText, float f11) {
            AbstractC6405j.m14278f(cellBoundary, "cellBoundary");
            AbstractC6405j.m14278f(cellText, "cellText");
            this.cellBoundary = cellBoundary;
            this.cellText = cellText;
            this.angle = f11;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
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

        public final float getAngle() {
            return this.angle;
        }

        public final Point[] getCellBoundary() {
            return this.cellBoundary;
        }

        public final String getCellText() {
            return this.cellText;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            Point[] pointArr = this.cellBoundary;
            int length = pointArr.length;
            dest.writeInt(length);
            for (int i11 = 0; i11 != length; i11++) {
                dest.writeParcelable(pointArr[i11], flags);
            }
            dest.writeString(this.cellText);
            dest.writeFloat(this.angle);
        }
    }

    @Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0018R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$TableInfo;", "Landroid/os/Parcelable;", "tableRowInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$TableRowInfo;", "tableBoundary", "", "Landroid/graphics/Point;", "angle", "", "<init>", "(Ljava/util/List;[Landroid/graphics/Point;F)V", "getTableRowInfoList", "()Ljava/util/List;", "getTableBoundary", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getAngle", "()F", "equals", "", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableInfo implements Parcelable {
        public static final Parcelable.Creator<TableInfo> CREATOR = new Creator();
        private final float angle;
        private final Point[] tableBoundary;
        private final List<TableRowInfo> tableRowInfoList;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<TableInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Parcelable.Creator
            public final TableInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                int iM17542c = 0;
                while (iM17542c != i11) {
                    iM17542c = AbstractC8471a.m17542c(TableRowInfo.CREATOR, parcel, arrayList, iM17542c, 1);
                }
                int i12 = parcel.readInt();
                Point[] pointArr = new Point[i12];
                for (int i13 = 0; i13 != i12; i13++) {
                    pointArr[i13] = parcel.readParcelable(TableInfo.class.getClassLoader());
                }
                return new TableInfo(arrayList, pointArr, parcel.readFloat());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TableInfo[] newArray(int i11) {
                return new TableInfo[i11];
            }
        }

        public TableInfo(List<TableRowInfo> tableRowInfoList, Point[] tableBoundary, float f11) {
            AbstractC6405j.m14278f(tableRowInfoList, "tableRowInfoList");
            AbstractC6405j.m14278f(tableBoundary, "tableBoundary");
            this.tableRowInfoList = tableRowInfoList;
            this.tableBoundary = tableBoundary;
            this.angle = f11;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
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

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            Iterator itM17558s = AbstractC8471a.m17558s(dest, this.tableRowInfoList);
            while (itM17558s.hasNext()) {
                ((TableRowInfo) itM17558s.next()).writeToParcel(dest, flags);
            }
            Point[] pointArr = this.tableBoundary;
            int length = pointArr.length;
            dest.writeInt(length);
            for (int i11 = 0; i11 != length; i11++) {
                dest.writeParcelable(pointArr[i11], flags);
            }
            dest.writeFloat(this.angle);
        }
    }

    @Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$TableRowInfo;", "Landroid/os/Parcelable;", "tableCellInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$TableCellInfo;", "angle", "", "<init>", "(Ljava/util/List;F)V", "getTableCellInfoList", "()Ljava/util/List;", "getAngle", "()F", "equals", "", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableRowInfo implements Parcelable {
        public static final Parcelable.Creator<TableRowInfo> CREATOR = new Creator();
        private final float angle;
        private final List<TableCellInfo> tableCellInfoList;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<TableRowInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TableRowInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                int iM17542c = 0;
                while (iM17542c != i11) {
                    iM17542c = AbstractC8471a.m17542c(TableCellInfo.CREATOR, parcel, arrayList, iM17542c, 1);
                }
                return new TableRowInfo(arrayList, parcel.readFloat());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TableRowInfo[] newArray(int i11) {
                return new TableRowInfo[i11];
            }
        }

        public TableRowInfo(List<TableCellInfo> tableCellInfoList, float f11) {
            AbstractC6405j.m14278f(tableCellInfoList, "tableCellInfoList");
            this.tableCellInfoList = tableCellInfoList;
            this.angle = f11;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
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

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            Iterator itM17558s = AbstractC8471a.m17558s(dest, this.tableCellInfoList);
            while (itM17558s.hasNext()) {
                ((TableCellInfo) itM17558s.next()).writeToParcel(dest, flags);
            }
            dest.writeFloat(this.angle);
        }
    }

    @Metadata(m14255d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096\u0002J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$WordInfo;", "Landroid/os/Parcelable;", "charInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$CharInfo;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "poly", "angle", "", "<init>", "(Ljava/util/List;[Landroid/graphics/Point;[Landroid/graphics/Point;F)V", "getCharInfoList", "()Ljava/util/List;", "getRect", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getPoly", "getAngle", "()F", TextConst.KEY_PARAM_STRING, "", "getString", "()Ljava/lang/String;", "equals", "", "other", "", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class WordInfo implements Parcelable {
        public static final Parcelable.Creator<WordInfo> CREATOR = new Creator();
        private final float angle;
        private final List<CharInfo> charInfoList;
        private final Point[] poly;
        private final Point[] rect;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<WordInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Parcelable.Creator
            public final WordInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                int iM17542c = 0;
                while (iM17542c != i11) {
                    iM17542c = AbstractC8471a.m17542c(CharInfo.CREATOR, parcel, arrayList, iM17542c, 1);
                }
                int i12 = parcel.readInt();
                Point[] pointArr = new Point[i12];
                for (int i13 = 0; i13 != i12; i13++) {
                    pointArr[i13] = parcel.readParcelable(WordInfo.class.getClassLoader());
                }
                int i14 = parcel.readInt();
                Point[] pointArr2 = new Point[i14];
                for (int i15 = 0; i15 != i14; i15++) {
                    pointArr2[i15] = parcel.readParcelable(WordInfo.class.getClassLoader());
                }
                return new WordInfo(arrayList, pointArr, pointArr2, parcel.readFloat());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WordInfo[] newArray(int i11) {
                return new WordInfo[i11];
            }
        }

        public WordInfo(List<CharInfo> charInfoList, Point[] rect, Point[] poly, float f11) {
            AbstractC6405j.m14278f(charInfoList, "charInfoList");
            AbstractC6405j.m14278f(rect, "rect");
            AbstractC6405j.m14278f(poly, "poly");
            this.charInfoList = charInfoList;
            this.rect = rect;
            this.poly = poly;
            this.angle = f11;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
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

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            Iterator itM17558s = AbstractC8471a.m17558s(dest, this.charInfoList);
            while (itM17558s.hasNext()) {
                ((CharInfo) itM17558s.next()).writeToParcel(dest, flags);
            }
            Point[] pointArr = this.rect;
            int length = pointArr.length;
            dest.writeInt(length);
            for (int i11 = 0; i11 != length; i11++) {
                dest.writeParcelable(pointArr[i11], flags);
            }
            Point[] pointArr2 = this.poly;
            int length2 = pointArr2.length;
            dest.writeInt(length2);
            for (int i12 = 0; i12 != length2; i12++) {
                dest.writeParcelable(pointArr2[i12], flags);
            }
            dest.writeFloat(this.angle);
        }
    }

    public VexFwkOcrResultMetaV2(List<BlockInfo> blockInfoList, List<TableInfo> tableInfoList, boolean z9) {
        AbstractC6405j.m14278f(blockInfoList, "blockInfoList");
        AbstractC6405j.m14278f(tableInfoList, "tableInfoList");
        this.blockInfoList = blockInfoList;
        this.tableInfoList = tableInfoList;
        this.isHandwrittenResult = z9;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkOcrResultMetaV2)) {
            return false;
        }
        VexFwkOcrResultMetaV2 vexFwkOcrResultMetaV2 = (VexFwkOcrResultMetaV2) other;
        if (this.isHandwrittenResult != vexFwkOcrResultMetaV2.isHandwrittenResult || this.blockInfoList.size() != vexFwkOcrResultMetaV2.blockInfoList.size() || this.tableInfoList.size() != vexFwkOcrResultMetaV2.tableInfoList.size()) {
            return false;
        }
        int size = this.blockInfoList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!this.blockInfoList.get(i11).equals(vexFwkOcrResultMetaV2.blockInfoList.get(i11))) {
                return false;
            }
        }
        int size2 = this.tableInfoList.size();
        for (int i12 = 0; i12 < size2; i12++) {
            if (!this.tableInfoList.get(i12).equals(vexFwkOcrResultMetaV2.tableInfoList.get(i12))) {
                return false;
            }
        }
        return true;
    }

    public final List<BlockInfo> getBlockInfoList() {
        return this.blockInfoList;
    }

    public final List<TableInfo> getTableInfoList() {
        return this.tableInfoList;
    }

    /* JADX INFO: renamed from: isHandwrittenResult, reason: from getter */
    public final boolean getIsHandwrittenResult() {
        return this.isHandwrittenResult;
    }

    public final VexFwkOcrResultV2 toResult() {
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
                        arrayList4.add(new VexFwkOcrResultV2.CharInfo(charInfo.getString(), charInfo.getRect(), charInfo.getAngle()));
                    }
                    arrayList3.add(new VexFwkOcrResultV2.WordInfo(arrayList4, wordInfo.getRect(), wordInfo.getPoly(), wordInfo.getAngle()));
                    i11 = 10;
                }
                arrayList2.add(new VexFwkOcrResultV2.LineInfo(arrayList3, lineInfo.getRect(), lineInfo.getIsCurved(), lineInfo.getAngle()));
                i11 = 10;
            }
            arrayList.add(new VexFwkOcrResultV2.BlockInfo(arrayList2, blockInfo.getRect(), blockInfo.getIsTabular(), blockInfo.getAngle()));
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
                    arrayList7.add(new VexFwkOcrResultV2.TableCellInfo(tableCellInfo.getCellBoundary(), tableCellInfo.getCellText(), tableCellInfo.getAngle(), 0, 0, 24, null));
                }
                arrayList6.add(new VexFwkOcrResultV2.TableRowInfo(arrayList7, tableRowInfo.getAngle()));
            }
            arrayList5.add(new VexFwkOcrResultV2.TableInfo(arrayList6, tableInfo.getTableBoundary(), tableInfo.getAngle()));
        }
        return new VexFwkOcrResultV2(arrayList, arrayList5, this.isHandwrittenResult);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        AbstractC6405j.m14278f(dest, "dest");
        Iterator itM17558s = AbstractC8471a.m17558s(dest, this.blockInfoList);
        while (itM17558s.hasNext()) {
            ((BlockInfo) itM17558s.next()).writeToParcel(dest, flags);
        }
        Iterator itM17558s2 = AbstractC8471a.m17558s(dest, this.tableInfoList);
        while (itM17558s2.hasNext()) {
            ((TableInfo) itM17558s2.next()).writeToParcel(dest, flags);
        }
        dest.writeInt(this.isHandwrittenResult ? 1 : 0);
    }

    @Metadata(m14255d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\u0006\u0010 \u001a\u00020\tJ\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006&"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$BlockInfo;", "Landroid/os/Parcelable;", "lineInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$LineInfo;", ImageConst.KEY_RECT, "", "Landroid/graphics/Point;", "isTabular", "", "angle", "", "<init>", "(Ljava/util/List;[Landroid/graphics/Point;IF)V", "getLineInfoList", "()Ljava/util/List;", "getRect", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "()I", "setTabular", "(I)V", "getAngle", "()F", TextConst.KEY_PARAM_STRING, "", "getString", "()Ljava/lang/String;", "equals", "", "other", "", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class BlockInfo implements Parcelable {
        public static final Parcelable.Creator<BlockInfo> CREATOR = new Creator();
        private final float angle;
        private int isTabular;
        private final List<LineInfo> lineInfoList;
        private final Point[] rect;

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Creator implements Parcelable.Creator<BlockInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Parcelable.Creator
            public final BlockInfo createFromParcel(Parcel parcel) {
                AbstractC6405j.m14278f(parcel, "parcel");
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                int iM17542c = 0;
                while (iM17542c != i11) {
                    iM17542c = AbstractC8471a.m17542c(LineInfo.CREATOR, parcel, arrayList, iM17542c, 1);
                }
                int i12 = parcel.readInt();
                Point[] pointArr = new Point[i12];
                for (int i13 = 0; i13 != i12; i13++) {
                    pointArr[i13] = parcel.readParcelable(BlockInfo.class.getClassLoader());
                }
                return new BlockInfo(arrayList, pointArr, parcel.readInt(), parcel.readFloat());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final BlockInfo[] newArray(int i11) {
                return new BlockInfo[i11];
            }
        }

        public BlockInfo(List<LineInfo> lineInfoList, Point[] rect, int i11, float f11) {
            AbstractC6405j.m14278f(lineInfoList, "lineInfoList");
            AbstractC6405j.m14278f(rect, "rect");
            this.lineInfoList = lineInfoList;
            this.rect = rect;
            this.isTabular = i11;
            this.angle = f11;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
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

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            AbstractC6405j.m14278f(dest, "dest");
            Iterator itM17558s = AbstractC8471a.m17558s(dest, this.lineInfoList);
            while (itM17558s.hasNext()) {
                ((LineInfo) itM17558s.next()).writeToParcel(dest, flags);
            }
            Point[] pointArr = this.rect;
            int length = pointArr.length;
            dest.writeInt(length);
            for (int i11 = 0; i11 != length; i11++) {
                dest.writeParcelable(pointArr[i11], flags);
            }
            dest.writeInt(this.isTabular);
            dest.writeFloat(this.angle);
        }

        public /* synthetic */ BlockInfo(List list, Point[] pointArr, int i11, float f11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, pointArr, (i12 & 4) != 0 ? 0 : i11, f11);
        }
    }

    public VexFwkOcrResultMetaV2(VexFwkOcrResultMeta ocrResultV1, VexFwkOcrAdditionalMeta vexFwkOcrAdditionalMeta) {
        boolean z9;
        List arrayList;
        List<VexFwkOcrAdditionalMeta.TableInfo> tableInfoList;
        AbstractC6405j.m14278f(ocrResultV1, "ocrResultV1");
        List<VexFwkOcrResultMeta.BlockInfo> blockInfoList = ocrResultV1.getBlockInfoList();
        int i11 = 10;
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(blockInfoList, 10));
        Iterator<T> it = blockInfoList.iterator();
        while (true) {
            z9 = false;
            if (!it.hasNext()) {
                break;
            }
            VexFwkOcrResultMeta.BlockInfo blockInfo = (VexFwkOcrResultMeta.BlockInfo) it.next();
            List<VexFwkOcrResultMeta.LineInfo> lineInfo = blockInfo.getLineInfo();
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(lineInfo, i11));
            for (VexFwkOcrResultMeta.LineInfo lineInfo2 : lineInfo) {
                List<VexFwkOcrResultMeta.WordInfo> wordInfo = lineInfo2.getWordInfo();
                ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(wordInfo, i11));
                for (VexFwkOcrResultMeta.WordInfo wordInfo2 : wordInfo) {
                    List<VexFwkOcrResultMeta.CharInfo> charInfo = wordInfo2.getCharInfo();
                    ArrayList arrayList5 = new ArrayList(AbstractC7333p.m15774d(charInfo, i11));
                    for (VexFwkOcrResultMeta.CharInfo charInfo2 : charInfo) {
                        arrayList5.add(new CharInfo(charInfo2.getString(), RectKt.toArrayOfPoints(charInfo2.getRect()), 0.0f));
                    }
                    arrayList4.add(new WordInfo(arrayList5, RectKt.toArrayOfPoints(wordInfo2.getRect()), wordInfo2.getPoly(), 0.0f));
                    i11 = 10;
                }
                arrayList3.add(new LineInfo(arrayList4, RectKt.toArrayOfPoints(lineInfo2.getRect()), false, 0.0f));
                i11 = 10;
            }
            arrayList2.add(new BlockInfo(arrayList3, RectKt.toArrayOfPoints(blockInfo.getRect()), blockInfo.getIsTabular(), 0.0f));
            i11 = 10;
        }
        if (vexFwkOcrAdditionalMeta != null && (tableInfoList = vexFwkOcrAdditionalMeta.getTableInfoList()) != null) {
            arrayList = new ArrayList(AbstractC7333p.m15774d(tableInfoList, 10));
            for (VexFwkOcrAdditionalMeta.TableInfo tableInfo : tableInfoList) {
                List<VexFwkOcrAdditionalMeta.TableRowInfo> tableRowInfo = tableInfo.getTableRowInfo();
                ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(tableRowInfo, 10));
                Iterator<T> it2 = tableRowInfo.iterator();
                while (it2.hasNext()) {
                    List<VexFwkOcrAdditionalMeta.TableCellInfo> tableCellInfo = ((VexFwkOcrAdditionalMeta.TableRowInfo) it2.next()).getTableCellInfo();
                    ArrayList arrayList7 = new ArrayList(AbstractC7333p.m15774d(tableCellInfo, 10));
                    for (VexFwkOcrAdditionalMeta.TableCellInfo tableCellInfo2 : tableCellInfo) {
                        arrayList7.add(new TableCellInfo(RectKt.toArrayOfPoints(tableCellInfo2.getCellBoundary()), tableCellInfo2.getCellText(), 0.0f));
                    }
                    arrayList6.add(new TableRowInfo(arrayList7, 0.0f));
                }
                arrayList.add(new TableInfo(arrayList6, RectKt.toArrayOfPoints(tableInfo.getTableBoundary()), 0.0f));
            }
        } else {
            arrayList = C7339v.f30921a;
        }
        if (vexFwkOcrAdditionalMeta != null && vexFwkOcrAdditionalMeta.getIsHandWritten()) {
            z9 = true;
        }
        this(arrayList2, arrayList, z9);
    }
}
