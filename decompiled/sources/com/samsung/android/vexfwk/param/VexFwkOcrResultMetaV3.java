package com.samsung.android.vexfwk.param;

import android.graphics.Point;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import mu.C7339v;
import p257k3.AbstractC6317a;
import p566xx.AbstractC12151a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0004\u0011\u0012\u0013\u0014B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u000f\u001a\u00020\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000e¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV3;", "", "blockInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV2$BlockInfo;", "tableInfoList", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV3$TableInfo;", "isHandwrittenResult", "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "getBlockInfoList", "()Ljava/util/List;", "getTableInfoList", "()Z", "toResult", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "TableCellInfo", "TableRowInfo", "TableInfo", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkOcrResultMetaV3 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<VexFwkOcrResultMetaV2.BlockInfo> blockInfoList;
    private final boolean isHandwrittenResult;
    private final List<TableInfo> tableInfoList;

    @Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\f\u0010\r\u001a\u00020\u000e*\u00020\nH\u0002J'\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u0011*\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0013H\u0082\bJ\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015*\u00020\nH\u0002¢\u0006\u0002\u0010\u0017J\f\u0010\u0018\u001a\u00020\u0019*\u00020\nH\u0002¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV3$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV3;", "<init>", "()V", "fromResult", "result", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultV2;", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "readCount", "", "readList", "", "T", "element", "Lkotlin/Function0;", "readPoints", "", "Landroid/graphics/Point;", "(Ljava/nio/ByteBuffer;)[Landroid/graphics/Point;", "readString", "", "Writer", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkOcrResultMetaV3> {

        @Metadata(m14255d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0014H\u0002J\u001b\u0010\u0015\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0002\u0010\u0018J1\u0010\u0019\u001a\u00020\f\"\u0004\b\u0000\u0010\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\u001a\u0012\u0004\u0012\u00020\f0\u001eH\u0082\bR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV3$Companion$Writer;", "", "out", "Ljava/nio/ByteBuffer;", "<init>", "(Ljava/nio/ByteBuffer;)V", "value", "", CaptureRoutineContract.Tool.PARAM_SIZE, "getSize", "()I", "write", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV3;", "int", "float", "", "bool", "", TextConst.KEY_PARAM_STRING, "", "points", "", "Landroid/graphics/Point;", "([Landroid/graphics/Point;)V", "list", "T", StateHandler.VALUES, "", "element", "Lkotlin/Function1;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Writer {
            private final ByteBuffer out;
            private int size;

            public Writer(ByteBuffer byteBuffer) {
                this.out = byteBuffer;
            }

            private final void bool(boolean value) {
                ByteBuffer byteBuffer = this.out;
                if (byteBuffer != null) {
                    byteBuffer.put(value ? (byte) 1 : (byte) 0);
                }
                this.size++;
            }

            /* JADX INFO: renamed from: float, reason: not valid java name */
            private final void m22727float(float value) {
                ByteBuffer byteBuffer = this.out;
                if (byteBuffer != null) {
                    byteBuffer.putFloat(value);
                }
                this.size += 4;
            }

            /* JADX INFO: renamed from: int, reason: not valid java name */
            private final void m22728int(int value) {
                ByteBuffer byteBuffer = this.out;
                if (byteBuffer != null) {
                    byteBuffer.putInt(value);
                }
                this.size += 4;
            }

            private final <T> void list(List<? extends T> values, Function1 element) {
                m22728int(values.size());
                Iterator<T> it = values.iterator();
                while (it.hasNext()) {
                    element.invoke(it.next());
                }
            }

            private final void points(Point[] value) {
                m22728int(value.length);
                for (Point point : value) {
                    m22728int(point.x);
                    m22728int(point.y);
                }
            }

            private final void string(String value) {
                byte[] bytes = value.getBytes(AbstractC12151a.f46090a);
                AbstractC6405j.m14277e(bytes, "getBytes(...)");
                m22728int(bytes.length);
                ByteBuffer byteBuffer = this.out;
                if (byteBuffer != null) {
                    byteBuffer.put(bytes);
                }
                this.size += bytes.length;
            }

            public final int getSize() {
                return this.size;
            }

            public final void write(VexFwkOcrResultMetaV3 value) {
                AbstractC6405j.m14278f(value, "value");
                List<VexFwkOcrResultMetaV2.BlockInfo> blockInfoList = value.getBlockInfoList();
                m22728int(blockInfoList.size());
                for (VexFwkOcrResultMetaV2.BlockInfo blockInfo : blockInfoList) {
                    List<VexFwkOcrResultMetaV2.LineInfo> lineInfoList = blockInfo.getLineInfoList();
                    m22728int(lineInfoList.size());
                    for (VexFwkOcrResultMetaV2.LineInfo lineInfo : lineInfoList) {
                        List<VexFwkOcrResultMetaV2.WordInfo> wordInfoList = lineInfo.getWordInfoList();
                        m22728int(wordInfoList.size());
                        for (VexFwkOcrResultMetaV2.WordInfo wordInfo : wordInfoList) {
                            List<VexFwkOcrResultMetaV2.CharInfo> charInfoList = wordInfo.getCharInfoList();
                            m22728int(charInfoList.size());
                            for (VexFwkOcrResultMetaV2.CharInfo charInfo : charInfoList) {
                                String string = charInfo.getString();
                                bool(string != null);
                                if (string != null) {
                                    string(string);
                                }
                                points(charInfo.getRect());
                                m22727float(charInfo.getAngle());
                            }
                            points(wordInfo.getRect());
                            points(wordInfo.getPoly());
                            m22727float(wordInfo.getAngle());
                        }
                        points(lineInfo.getRect());
                        bool(lineInfo.getIsCurved());
                        m22727float(lineInfo.getAngle());
                    }
                    points(blockInfo.getRect());
                    m22728int(blockInfo.getIsTabular());
                    m22727float(blockInfo.getAngle());
                }
                List<TableInfo> tableInfoList = value.getTableInfoList();
                m22728int(tableInfoList.size());
                for (TableInfo tableInfo : tableInfoList) {
                    List<TableRowInfo> tableRowInfoList = tableInfo.getTableRowInfoList();
                    m22728int(tableRowInfoList.size());
                    for (TableRowInfo tableRowInfo : tableRowInfoList) {
                        List<TableCellInfo> tableCellInfoList = tableRowInfo.getTableCellInfoList();
                        m22728int(tableCellInfoList.size());
                        for (TableCellInfo tableCellInfo : tableCellInfoList) {
                            points(tableCellInfo.getCellBoundary());
                            string(tableCellInfo.getCellText());
                            m22727float(tableCellInfo.getAngle());
                            m22728int(tableCellInfo.getRowSpan());
                            m22728int(tableCellInfo.getColSpan());
                        }
                        m22727float(tableRowInfo.getAngle());
                    }
                    points(tableInfo.getTableBoundary());
                    m22727float(tableInfo.getAngle());
                }
                bool(value.getIsHandwrittenResult());
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int readCount(ByteBuffer byteBuffer) {
            int i11 = byteBuffer.getInt();
            if (i11 < 0 || i11 > byteBuffer.remaining()) {
                throw new IllegalArgumentException(AbstractC6317a.m14167k("element count ", " does not fit the ", " bytes left", i11, byteBuffer.remaining()).toString());
            }
            return i11;
        }

        private final <T> List<T> readList(ByteBuffer byteBuffer, Function0 function0) {
            int count = readCount(byteBuffer);
            ArrayList arrayList = new ArrayList(count);
            for (int i11 = 0; i11 < count; i11++) {
                arrayList.add(function0.invoke());
            }
            return arrayList;
        }

        private final Point[] readPoints(ByteBuffer byteBuffer) {
            int count = readCount(byteBuffer);
            Point[] pointArr = new Point[count];
            for (int i11 = 0; i11 < count; i11++) {
                pointArr[i11] = new Point(byteBuffer.getInt(), byteBuffer.getInt());
            }
            return pointArr;
        }

        private final String readString(ByteBuffer byteBuffer) {
            byte[] bArr = new byte[readCount(byteBuffer)];
            byteBuffer.get(bArr);
            return new String(bArr, AbstractC12151a.f46090a);
        }

        public final VexFwkOcrResultMetaV3 fromResult(VexFwkOcrResultV2 result) {
            AbstractC6405j.m14278f(result, "result");
            List<VexFwkOcrResultMetaV2.BlockInfo> blockInfoList = VexFwkOcrResultMetaV2.INSTANCE.fromResult(result).getBlockInfoList();
            List<VexFwkOcrResultV2.TableInfo> tableInfoList = result.getTableInfoList();
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(tableInfoList, 10));
            for (VexFwkOcrResultV2.TableInfo tableInfo : tableInfoList) {
                List<VexFwkOcrResultV2.TableRowInfo> tableRowInfoList = tableInfo.getTableRowInfoList();
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(tableRowInfoList, 10));
                for (VexFwkOcrResultV2.TableRowInfo tableRowInfo : tableRowInfoList) {
                    List<VexFwkOcrResultV2.TableCellInfo> tableCellInfoList = tableRowInfo.getTableCellInfoList();
                    ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(tableCellInfoList, 10));
                    for (VexFwkOcrResultV2.TableCellInfo tableCellInfo : tableCellInfoList) {
                        arrayList3.add(new TableCellInfo(tableCellInfo.getCellBoundary(), tableCellInfo.getCellText(), tableCellInfo.getAngle(), tableCellInfo.getRowSpan(), tableCellInfo.getColSpan()));
                    }
                    arrayList2.add(new TableRowInfo(arrayList3, tableRowInfo.getAngle()));
                }
                arrayList.add(new TableInfo(arrayList2, tableInfo.getTableBoundary(), tableInfo.getAngle()));
            }
            return new VexFwkOcrResultMetaV3(blockInfoList, arrayList, result.getIsHandwrittenResult());
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkOcrResultMetaV3 fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            int count = VexFwkOcrResultMetaV3.INSTANCE.readCount(buffer);
            ArrayList arrayList = new ArrayList(count);
            int i11 = 0;
            while (i11 < count) {
                int count2 = VexFwkOcrResultMetaV3.INSTANCE.readCount(buffer);
                ArrayList arrayList2 = new ArrayList(count2);
                int i12 = 0;
                while (i12 < count2) {
                    int count3 = VexFwkOcrResultMetaV3.INSTANCE.readCount(buffer);
                    ArrayList arrayList3 = new ArrayList(count3);
                    int i13 = 0;
                    while (i13 < count3) {
                        int count4 = VexFwkOcrResultMetaV3.INSTANCE.readCount(buffer);
                        ArrayList arrayList4 = new ArrayList(count4);
                        int i14 = 0;
                        while (i14 < count4) {
                            arrayList4.add(new VexFwkOcrResultMetaV2.CharInfo(buffer.get() != 0 ? VexFwkOcrResultMetaV3.INSTANCE.readString(buffer) : null, VexFwkOcrResultMetaV3.INSTANCE.readPoints(buffer), buffer.getFloat()));
                            i14++;
                            count = count;
                        }
                        int i15 = count;
                        Companion companion = VexFwkOcrResultMetaV3.INSTANCE;
                        arrayList3.add(new VexFwkOcrResultMetaV2.WordInfo(arrayList4, companion.readPoints(buffer), companion.readPoints(buffer), buffer.getFloat()));
                        i13++;
                        count = i15;
                    }
                    int i16 = count;
                    arrayList2.add(new VexFwkOcrResultMetaV2.LineInfo(arrayList3, VexFwkOcrResultMetaV3.INSTANCE.readPoints(buffer), buffer.get() != 0, buffer.getFloat()));
                    i12++;
                    count = i16;
                }
                arrayList.add(new VexFwkOcrResultMetaV2.BlockInfo(arrayList2, VexFwkOcrResultMetaV3.INSTANCE.readPoints(buffer), buffer.getInt(), buffer.getFloat()));
                i11++;
                count = count;
            }
            int count5 = VexFwkOcrResultMetaV3.INSTANCE.readCount(buffer);
            ArrayList arrayList5 = new ArrayList(count5);
            for (int i17 = 0; i17 < count5; i17++) {
                int count6 = VexFwkOcrResultMetaV3.INSTANCE.readCount(buffer);
                ArrayList arrayList6 = new ArrayList(count6);
                for (int i18 = 0; i18 < count6; i18++) {
                    int count7 = VexFwkOcrResultMetaV3.INSTANCE.readCount(buffer);
                    ArrayList arrayList7 = new ArrayList(count7);
                    for (int i19 = 0; i19 < count7; i19++) {
                        Companion companion2 = VexFwkOcrResultMetaV3.INSTANCE;
                        arrayList7.add(new TableCellInfo(companion2.readPoints(buffer), companion2.readString(buffer), buffer.getFloat(), buffer.getInt(), buffer.getInt()));
                    }
                    arrayList6.add(new TableRowInfo(arrayList7, buffer.getFloat()));
                }
                arrayList5.add(new TableInfo(arrayList6, VexFwkOcrResultMetaV3.INSTANCE.readPoints(buffer), buffer.getFloat()));
            }
            boolean z9 = buffer.get() != 0;
            if (!buffer.hasRemaining()) {
                return new VexFwkOcrResultMetaV3(arrayList, arrayList5, z9);
            }
            throw new IllegalStateException((buffer.remaining() + " bytes left over after decoding").toString());
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkOcrResultMetaV3 value) {
            AbstractC6405j.m14278f(value, "value");
            Writer writer = new Writer(null);
            writer.write(value);
            ByteBuffer byteBufferAllocateBuffer = allocateBuffer(writer.getSize());
            new Writer(byteBufferAllocateBuffer).write(value);
            return byteBufferAllocateBuffer;
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV3$TableCellInfo;", "", "cellBoundary", "", "Landroid/graphics/Point;", "cellText", "", "angle", "", "rowSpan", "", "colSpan", "<init>", "([Landroid/graphics/Point;Ljava/lang/String;FII)V", "getCellBoundary", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getCellText", "()Ljava/lang/String;", "getAngle", "()F", "getRowSpan", "()I", "getColSpan", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableCellInfo {
        private final float angle;
        private final Point[] cellBoundary;
        private final String cellText;
        private final int colSpan;
        private final int rowSpan;

        public TableCellInfo(Point[] cellBoundary, String cellText, float f11, int i11, int i12) {
            AbstractC6405j.m14278f(cellBoundary, "cellBoundary");
            AbstractC6405j.m14278f(cellText, "cellText");
            this.cellBoundary = cellBoundary;
            this.cellText = cellText;
            this.angle = f11;
            this.rowSpan = i11;
            this.colSpan = i12;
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
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV3$TableInfo;", "", "tableRowInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV3$TableRowInfo;", "tableBoundary", "", "Landroid/graphics/Point;", "angle", "", "<init>", "(Ljava/util/List;[Landroid/graphics/Point;F)V", "getTableRowInfoList", "()Ljava/util/List;", "getTableBoundary", "()[Landroid/graphics/Point;", "[Landroid/graphics/Point;", "getAngle", "()F", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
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

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV3$TableRowInfo;", "", "tableCellInfoList", "", "Lcom/samsung/android/vexfwk/param/VexFwkOcrResultMetaV3$TableCellInfo;", "angle", "", "<init>", "(Ljava/util/List;F)V", "getTableCellInfoList", "()Ljava/util/List;", "getAngle", "()F", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class TableRowInfo {
        private final float angle;
        private final List<TableCellInfo> tableCellInfoList;

        public TableRowInfo(List<TableCellInfo> tableCellInfoList, float f11) {
            AbstractC6405j.m14278f(tableCellInfoList, "tableCellInfoList");
            this.tableCellInfoList = tableCellInfoList;
            this.angle = f11;
        }

        public final float getAngle() {
            return this.angle;
        }

        public final List<TableCellInfo> getTableCellInfoList() {
            return this.tableCellInfoList;
        }
    }

    public VexFwkOcrResultMetaV3(List<VexFwkOcrResultMetaV2.BlockInfo> blockInfoList, List<TableInfo> tableInfoList, boolean z9) {
        AbstractC6405j.m14278f(blockInfoList, "blockInfoList");
        AbstractC6405j.m14278f(tableInfoList, "tableInfoList");
        this.blockInfoList = blockInfoList;
        this.tableInfoList = tableInfoList;
        this.isHandwrittenResult = z9;
    }

    public final List<VexFwkOcrResultMetaV2.BlockInfo> getBlockInfoList() {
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
        List<VexFwkOcrResultV2.BlockInfo> blockInfoList = new VexFwkOcrResultMetaV2(this.blockInfoList, C7339v.f30921a, this.isHandwrittenResult).toResult().getBlockInfoList();
        List<TableInfo> list = this.tableInfoList;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        for (TableInfo tableInfo : list) {
            List<TableRowInfo> tableRowInfoList = tableInfo.getTableRowInfoList();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(tableRowInfoList, 10));
            for (TableRowInfo tableRowInfo : tableRowInfoList) {
                List<TableCellInfo> tableCellInfoList = tableRowInfo.getTableCellInfoList();
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(tableCellInfoList, 10));
                for (TableCellInfo tableCellInfo : tableCellInfoList) {
                    arrayList3.add(new VexFwkOcrResultV2.TableCellInfo(tableCellInfo.getCellBoundary(), tableCellInfo.getCellText(), tableCellInfo.getAngle(), tableCellInfo.getRowSpan(), tableCellInfo.getColSpan()));
                }
                arrayList2.add(new VexFwkOcrResultV2.TableRowInfo(arrayList3, tableRowInfo.getAngle()));
            }
            arrayList.add(new VexFwkOcrResultV2.TableInfo(arrayList2, tableInfo.getTableBoundary(), tableInfo.getAngle()));
        }
        return new VexFwkOcrResultV2(blockInfoList, arrayList, this.isHandwrittenResult);
    }
}
