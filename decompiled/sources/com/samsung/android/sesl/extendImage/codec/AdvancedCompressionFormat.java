package com.samsung.android.sesl.extendImage.codec;

import android.util.Log;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sesl.extendImage.ExpandAnalysisData;
import com.samsung.android.sesl.extendImage.ExpandEdgeColorInfo;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public final class AdvancedCompressionFormat extends BaseCompressionFormat implements CompressionFormat {
    private static final int ADVANCED_PATTERN_MASK = 15;
    private static final int COLOR_INTERPOLATION_TOLERANCE = 1;
    private static final TagData<EdgePayload> EDGE_BOTTOM_TAG;
    private static final int EDGE_FIELD_AREA_COLOR = 1;
    private static final int EDGE_FIELD_COLORS = 5;
    private static final int EDGE_FIELD_COLOR_PATTERN = 3;
    private static final int EDGE_FIELD_ITEM_COUNT = 2;
    private static final int EDGE_FIELD_POSITIONS = 6;
    private static final int EDGE_FIELD_POSITION_PATTERN = 4;
    private static final TagData<EdgePayload> EDGE_LEFT_TAG;
    private static final TagData<EdgePayload> EDGE_RIGHT_TAG;
    private static final List<TagData<EdgePayload>> EDGE_TAGS;
    private static final TagData<EdgePayload> EDGE_TOP_TAG;
    private static final int GRADIENT_COLOR_BYTES = 6;
    private static final int MAX_ADVANCED_ITEM_COUNT = 255;
    private static final int MAX_DIMENSION = 65535;
    private static final int POSITION_BYTE_SCALE = 127;
    private static final float POSITION_COMPARISON_TOLERANCE = 0.001f;
    private static final int RGB_COMPONENT_BYTES = 3;
    private static final Map<Integer, TagData<?>> ROOT_TAG_DISPATCH;
    private static final int SUPPORTED_TLV_VERSION = 1;
    private static final String TAG = "ExpandAnalysisData";
    private static final TagData<Integer> VERSION_TAG = new TagData<Integer>(1) { // from class: com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat.TagData
        public Integer decode(TlvField tlvField) {
            if (tlvField.value().length == 1) {
                return Integer.valueOf(tlvField.value()[0] & 255);
            }
            throw new IllegalArgumentException("Invalid VERSION field length: " + tlvField.value().length);
        }

        @Override // com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat.TagData
        public TlvField encode(Integer num) {
            return new TlvField(this.tag, new byte[]{(byte) (num.intValue() & 255)});
        }
    };
    private static final TagData<BitmapSize> BITMAP_SIZE_TAG = new TagData<BitmapSize>(2) { // from class: com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat.TagData
        public BitmapSize decode(TlvField tlvField) {
            if (tlvField.value().length == 4) {
                return new BitmapSize(AdvancedCompressionFormat.m9311b(0, tlvField.value()), AdvancedCompressionFormat.m9311b(2, tlvField.value()), 0);
            }
            throw new IllegalArgumentException("Invalid BITMAP_SIZE field length: " + tlvField.value().length);
        }

        @Override // com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat.TagData
        public TlvField encode(BitmapSize bitmapSize) {
            byte[] bArr = new byte[4];
            AdvancedCompressionFormat.writeUnsignedShort(bArr, 0, bitmapSize.width());
            AdvancedCompressionFormat.writeUnsignedShort(bArr, 2, bitmapSize.height());
            return new TlvField(this.tag, bArr);
        }
    };
    private static final TagData<Integer> VALIDITY_FLAGS_TAG = new TagData<Integer>(3) { // from class: com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat.3
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat.TagData
        public Integer decode(TlvField tlvField) {
            if (tlvField.value().length == 1) {
                return Integer.valueOf(tlvField.value()[0] & 255);
            }
            throw new IllegalArgumentException("Invalid VALIDITY_FLAGS field length: " + tlvField.value().length);
        }

        @Override // com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat.TagData
        public TlvField encode(Integer num) {
            return new TlvField(this.tag, new byte[]{(byte) (num.intValue() & 255)});
        }
    };

    public static final class AdvancedPayload extends Record {
        private final BitmapSize bitmapSize;
        private final EdgePayload[] edges;
        private final int validityFlags;
        private final int version;

        public /* synthetic */ AdvancedPayload(int i11, BitmapSize bitmapSize, int i12, EdgePayload[] edgePayloadArr, int i13) {
            this(i11, bitmapSize, i12, edgePayloadArr);
        }

        public BitmapSize bitmapSize() {
            return this.bitmapSize;
        }

        public EdgePayload[] edges() {
            return this.edges;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof AdvancedPayload)) {
                return false;
            }
            AdvancedPayload advancedPayload = (AdvancedPayload) obj;
            return this.version == advancedPayload.version && this.validityFlags == advancedPayload.validityFlags && Objects.equals(this.bitmapSize, advancedPayload.bitmapSize) && Objects.equals(this.edges, advancedPayload.edges);
        }

        @Override // java.lang.Record
        public final int hashCode() {
            int i11 = this.version;
            int i12 = this.validityFlags;
            BitmapSize bitmapSize = this.bitmapSize;
            EdgePayload[] edgePayloadArr = this.edges;
            return Objects.hashCode(edgePayloadArr) + ((Objects.hashCode(bitmapSize) + AbstractC8471a.m17540a(i11, 31, i12, 31)) * 31);
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {Integer.valueOf(this.version), this.bitmapSize, Integer.valueOf(this.validityFlags), this.edges};
            String[] strArrSplit = "version;bitmapSize;validityFlags;edges".length() == 0 ? new String[0] : "version;bitmapSize;validityFlags;edges".split(";");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(AdvancedPayload.class.getSimpleName());
            sb2.append("[");
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                sb2.append(strArrSplit[i11]);
                sb2.append("=");
                sb2.append(objArr[i11]);
                if (i11 != strArrSplit.length - 1) {
                    sb2.append(ArcCommonLog.TAG_COMMA);
                }
            }
            sb2.append("]");
            return sb2.toString();
        }

        public int validityFlags() {
            return this.validityFlags;
        }

        public int version() {
            return this.version;
        }

        private AdvancedPayload(int version, BitmapSize bitmapSize, int validityFlags, EdgePayload[] edges) {
            this.version = version;
            this.bitmapSize = bitmapSize;
            this.validityFlags = validityFlags;
            this.edges = edges;
        }
    }

    public static final class BitmapSize extends Record {
        private final int height;
        private final int width;

        public /* synthetic */ BitmapSize(int i11, int i12, int i13) {
            this(i11, i12);
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof BitmapSize)) {
                return false;
            }
            BitmapSize bitmapSize = (BitmapSize) obj;
            return this.width == bitmapSize.width && this.height == bitmapSize.height;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (this.width * 31) + this.height;
        }

        public int height() {
            return this.height;
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {Integer.valueOf(this.width), Integer.valueOf(this.height)};
            String[] strArrSplit = "width;height".length() == 0 ? new String[0] : "width;height".split(";");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(BitmapSize.class.getSimpleName());
            sb2.append("[");
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                sb2.append(strArrSplit[i11]);
                sb2.append("=");
                sb2.append(objArr[i11]);
                if (i11 != strArrSplit.length - 1) {
                    sb2.append(ArcCommonLog.TAG_COMMA);
                }
            }
            sb2.append("]");
            return sb2.toString();
        }

        public int width() {
            return this.width;
        }

        private BitmapSize(int width, int height) {
            this.width = width;
            this.height = height;
        }
    }

    public static final class DecodedAdvancedState {
        BitmapSize bitmapSize;
        final EdgePayload[] edges;
        Integer validityFlags;
        Integer version;

        public /* synthetic */ DecodedAdvancedState(int i11) {
            this();
        }

        private DecodedAdvancedState() {
            this.edges = new EdgePayload[4];
        }
    }

    public static final class DecodedEdgeState {
        Integer areaColor;
        Integer colorPatternType;
        byte[] colorsPayload;
        Integer itemCount;
        Integer positionPatternType;
        byte[] positionsPayload;

        public /* synthetic */ DecodedEdgeState(int i11) {
            this();
        }

        private DecodedEdgeState() {
        }
    }

    public static final class EdgePayload extends Record {
        private final int areaColor;
        private final int colorPatternType;
        private final byte[] colorsPayload;
        private final int itemCount;
        private final int positionPatternType;
        private final byte[] positionsPayload;

        public /* synthetic */ EdgePayload(int i11, int i12, int i13, int i14, byte[] bArr, byte[] bArr2, int i15) {
            this(i11, i12, i13, i14, bArr, bArr2);
        }

        public int areaColor() {
            return this.areaColor;
        }

        public int colorPatternType() {
            return this.colorPatternType;
        }

        public byte[] colorsPayload() {
            return this.colorsPayload;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof EdgePayload)) {
                return false;
            }
            EdgePayload edgePayload = (EdgePayload) obj;
            return this.areaColor == edgePayload.areaColor && this.itemCount == edgePayload.itemCount && this.colorPatternType == edgePayload.colorPatternType && this.positionPatternType == edgePayload.positionPatternType && Objects.equals(this.colorsPayload, edgePayload.colorsPayload) && Objects.equals(this.positionsPayload, edgePayload.positionsPayload);
        }

        @Override // java.lang.Record
        public final int hashCode() {
            int i11 = this.areaColor;
            int i12 = this.itemCount;
            int i13 = this.colorPatternType;
            int i14 = this.positionPatternType;
            byte[] bArr = this.colorsPayload;
            byte[] bArr2 = this.positionsPayload;
            return Objects.hashCode(bArr2) + ((Objects.hashCode(bArr) + (((((((i11 * 31) + i12) * 31) + i13) * 31) + i14) * 31)) * 31);
        }

        public int itemCount() {
            return this.itemCount;
        }

        public int positionPatternType() {
            return this.positionPatternType;
        }

        public byte[] positionsPayload() {
            return this.positionsPayload;
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {Integer.valueOf(this.areaColor), Integer.valueOf(this.itemCount), Integer.valueOf(this.colorPatternType), Integer.valueOf(this.positionPatternType), this.colorsPayload, this.positionsPayload};
            String[] strArrSplit = "areaColor;itemCount;colorPatternType;positionPatternType;colorsPayload;positionsPayload".length() == 0 ? new String[0] : "areaColor;itemCount;colorPatternType;positionPatternType;colorsPayload;positionsPayload".split(";");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(EdgePayload.class.getSimpleName());
            sb2.append("[");
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                sb2.append(strArrSplit[i11]);
                sb2.append("=");
                sb2.append(objArr[i11]);
                if (i11 != strArrSplit.length - 1) {
                    sb2.append(ArcCommonLog.TAG_COMMA);
                }
            }
            sb2.append("]");
            return sb2.toString();
        }

        private EdgePayload(int areaColor, int itemCount, int colorPatternType, int positionPatternType, byte[] colorsPayload, byte[] positionsPayload) {
            this.areaColor = areaColor;
            this.itemCount = itemCount;
            this.colorPatternType = colorPatternType;
            this.positionPatternType = positionPatternType;
            this.colorsPayload = colorsPayload;
            this.positionsPayload = positionsPayload;
        }
    }

    public static abstract class TagData<T> {
        final int tag;

        public TagData(int i11) {
            this.tag = i11;
        }

        public abstract T decode(TlvField tlvField);

        public abstract TlvField encode(T t5);
    }

    static {
        TagData<EdgePayload> tagDataCreateEdgeTag = createEdgeTag(16);
        EDGE_TOP_TAG = tagDataCreateEdgeTag;
        TagData<EdgePayload> tagDataCreateEdgeTag2 = createEdgeTag(17);
        EDGE_BOTTOM_TAG = tagDataCreateEdgeTag2;
        TagData<EdgePayload> tagDataCreateEdgeTag3 = createEdgeTag(18);
        EDGE_LEFT_TAG = tagDataCreateEdgeTag3;
        TagData<EdgePayload> tagDataCreateEdgeTag4 = createEdgeTag(19);
        EDGE_RIGHT_TAG = tagDataCreateEdgeTag4;
        EDGE_TAGS = List.of(tagDataCreateEdgeTag, tagDataCreateEdgeTag2, tagDataCreateEdgeTag3, tagDataCreateEdgeTag4);
        ROOT_TAG_DISPATCH = createRootTagDispatch();
    }

    private static BaseCompressionFormat.ColorPattern analyzeColorPattern(int[] iArr, int i11) {
        int i12 = 0;
        if (i11 <= 1) {
            return new BaseCompressionFormat.ColorPattern(1, i11 > 0 ? iArr[0] : 0, 0, 0);
        }
        int i13 = iArr[0];
        for (int i14 = 1; i14 < i11; i14++) {
            if (iArr[i14] != i13) {
                int i15 = iArr[0];
                int i16 = i11 - 1;
                int i17 = iArr[i16];
                int i18 = (i15 >> 16) & 255;
                int i19 = (i15 >> 8) & 255;
                int i21 = i15 & 255;
                int i22 = (i17 >> 16) & 255;
                int i23 = (i17 >> 8) & 255;
                int i24 = i17 & 255;
                int i25 = 1;
                while (i25 < i16) {
                    float f11 = i25 / i16;
                    int i26 = (int) (((i22 - i18) * f11) + i18 + 0.5f);
                    int i27 = (int) (((i23 - i19) * f11) + i19 + 0.5f);
                    int i28 = (int) (((i24 - i21) * f11) + i21 + 0.5f);
                    int i29 = iArr[i25];
                    int iAbs = Math.abs(((i29 >> 16) & 255) - i26);
                    int iAbs2 = Math.abs(((i29 >> 8) & 255) - i27);
                    int iAbs3 = Math.abs((i29 & 255) - i28);
                    if (iAbs > 1 || iAbs2 > 1 || iAbs3 > 1) {
                        return new BaseCompressionFormat.ColorPattern(0, 0, 0, 0);
                    }
                    i25++;
                    i12 = 0;
                }
                return new BaseCompressionFormat.ColorPattern(3, i15, i12, i17);
            }
        }
        return new BaseCompressionFormat.ColorPattern(1, i13, 0, 0);
    }

    private static BaseCompressionFormat.PositionPattern analyzePositionPattern(float[] fArr, int i11) {
        if (i11 <= 1) {
            return new BaseCompressionFormat.PositionPattern(1, i11 > 0 ? fArr[0] : 0.0f, 0.0f, 0.0f);
        }
        float f11 = fArr[0];
        for (int i12 = 1; i12 < i11; i12++) {
            if (Math.abs(fArr[i12] - f11) > 0.001f) {
                float f12 = fArr[0];
                int i13 = i11 - 1;
                float f13 = fArr[i13];
                float f14 = (f13 - f12) / i13;
                for (int i14 = 1; i14 < i11; i14++) {
                    if (Math.abs(fArr[i14] - ((i14 * f14) + f12)) > 0.001f) {
                        return new BaseCompressionFormat.PositionPattern(0, 0.0f, 0.0f, 0.0f);
                    }
                }
                return new BaseCompressionFormat.PositionPattern(2, f12, f14, f13);
            }
        }
        return new BaseCompressionFormat.PositionPattern(1, f11, 0.0f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void applyEdgeField(DecodedEdgeState decodedEdgeState, TlvField tlvField) {
        switch (tlvField.tag()) {
            case 1:
                if (tlvField.value().length == 3) {
                    decodedEdgeState.areaColor = Integer.valueOf((tlvField.value()[2] & 255) | ((tlvField.value()[0] & 255) << 16) | (-16777216) | ((tlvField.value()[1] & 255) << 8));
                    return;
                } else {
                    throw new IllegalArgumentException("Invalid edge area color length: " + tlvField.value().length);
                }
            case 2:
                decodedEdgeState.itemCount = Integer.valueOf(decodeSingleByte(tlvField.value(), 2));
                return;
            case 3:
                decodedEdgeState.colorPatternType = Integer.valueOf(decodeSingleByte(tlvField.value(), 3) & 15);
                return;
            case 4:
                decodedEdgeState.positionPatternType = Integer.valueOf(decodeSingleByte(tlvField.value(), 4) & 15);
                return;
            case 5:
                decodedEdgeState.colorsPayload = tlvField.value();
                return;
            case 6:
                decodedEdgeState.positionsPayload = tlvField.value();
                return;
            default:
                return;
        }
    }

    private static void applyRootField(DecodedAdvancedState decodedAdvancedState, TagData<?> tagData, TlvField tlvField) {
        TagData<Integer> tagData2 = VERSION_TAG;
        if (tagData == tagData2) {
            decodedAdvancedState.version = tagData2.decode(tlvField);
            return;
        }
        TagData<BitmapSize> tagData3 = BITMAP_SIZE_TAG;
        if (tagData == tagData3) {
            decodedAdvancedState.bitmapSize = tagData3.decode(tlvField);
            return;
        }
        TagData<Integer> tagData4 = VALIDITY_FLAGS_TAG;
        if (tagData == tagData4) {
            decodedAdvancedState.validityFlags = tagData4.decode(tlvField);
            return;
        }
        int i11 = 0;
        while (true) {
            List<TagData<EdgePayload>> list = EDGE_TAGS;
            if (i11 >= list.size()) {
                return;
            }
            if (tagData == list.get(i11)) {
                decodedAdvancedState.edges[i11] = list.get(i11).decode(tlvField);
                return;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* bridge */ /* synthetic */ int m9311b(int i11, byte[] bArr) {
        return readUnsignedShort(bArr, i11);
    }

    private static EdgePayload buildEdgePayload(ExpandEdgeColorInfo expandEdgeColorInfo) {
        int[] rawEdgeColors = expandEdgeColorInfo.getRawEdgeColors();
        float[] rawEdgeColorPositions = expandEdgeColorInfo.getRawEdgeColorPositions();
        int iMin = Math.min(Math.min(rawEdgeColors.length, rawEdgeColorPositions.length), 255);
        BaseCompressionFormat.ColorPattern colorPatternAnalyzeColorPattern = analyzeColorPattern(rawEdgeColors, iMin);
        BaseCompressionFormat.PositionPattern positionPatternAnalyzePositionPattern = analyzePositionPattern(rawEdgeColorPositions, iMin);
        return new EdgePayload(expandEdgeColorInfo.getAreaColor(), iMin, colorPatternAnalyzeColorPattern.type(), positionPatternAnalyzePositionPattern.type(), encodeColors(rawEdgeColors, iMin, colorPatternAnalyzeColorPattern), encodePositions(rawEdgeColorPositions, iMin, positionPatternAnalyzePositionPattern), 0);
    }

    private static int buildValidityFlags(ExpandEdgeColorInfo[] expandEdgeColorInfoArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            if (expandEdgeColorInfoArr[i12].isValid()) {
                i11 |= 1 << i12;
            }
        }
        return i11;
    }

    private static TagData<EdgePayload> createEdgeTag(int i11) {
        return new TagData<EdgePayload>(i11) { // from class: com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat.TagData
            public EdgePayload decode(TlvField tlvField) {
                DecodedEdgeState decodedEdgeState = new DecodedEdgeState(0);
                Iterator<TlvField> it = TlvReader.readAll(tlvField.value()).iterator();
                while (it.hasNext()) {
                    AdvancedCompressionFormat.applyEdgeField(decodedEdgeState, it.next());
                }
                if (decodedEdgeState.areaColor != null && decodedEdgeState.itemCount != null && decodedEdgeState.colorPatternType != null && decodedEdgeState.positionPatternType != null && decodedEdgeState.colorsPayload != null && decodedEdgeState.positionsPayload != null) {
                    return new EdgePayload(decodedEdgeState.areaColor.intValue(), decodedEdgeState.itemCount.intValue(), decodedEdgeState.colorPatternType.intValue(), decodedEdgeState.positionPatternType.intValue(), decodedEdgeState.colorsPayload, decodedEdgeState.positionsPayload, 0);
                }
                throw new IllegalArgumentException("Missing required edge fields for tag: " + this.tag);
            }

            @Override // com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat.TagData
            public TlvField encode(EdgePayload edgePayload) {
                TlvWriter tlvWriter = new TlvWriter();
                tlvWriter.writeField(1, new byte[]{(byte) (edgePayload.areaColor() >>> 16), (byte) (edgePayload.areaColor() >>> 8), (byte) edgePayload.areaColor()});
                tlvWriter.writeField(2, new byte[]{(byte) (edgePayload.itemCount() & 255)});
                tlvWriter.writeField(3, new byte[]{(byte) (edgePayload.colorPatternType() & 255)});
                tlvWriter.writeField(4, new byte[]{(byte) (edgePayload.positionPatternType() & 255)});
                tlvWriter.writeField(5, edgePayload.colorsPayload());
                tlvWriter.writeField(6, edgePayload.positionsPayload());
                return new TlvField(this.tag, tlvWriter.toByteArray());
            }
        };
    }

    private static Map<Integer, TagData<?>> createRootTagDispatch() {
        HashMap map = new HashMap();
        TagData<Integer> tagData = VERSION_TAG;
        map.put(Integer.valueOf(tagData.tag), tagData);
        TagData<BitmapSize> tagData2 = BITMAP_SIZE_TAG;
        map.put(Integer.valueOf(tagData2.tag), tagData2);
        TagData<Integer> tagData3 = VALIDITY_FLAGS_TAG;
        map.put(Integer.valueOf(tagData3.tag), tagData3);
        for (TagData<EdgePayload> tagData4 : EDGE_TAGS) {
            map.put(Integer.valueOf(tagData4.tag), tagData4);
        }
        return map;
    }

    private static int[] decodeColors(int i11, int i12, byte[] bArr) {
        int[] iArr = new int[i11];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (i12 == 1) {
            if (byteBufferWrap.remaining() < 3) {
                throw new IllegalArgumentException("Uniform color payload truncated");
            }
            Arrays.fill(iArr, ((byteBufferWrap.get() & 255) << 16) | (-16777216) | ((byteBufferWrap.get() & 255) << 8) | (byteBufferWrap.get() & 255));
            return iArr;
        }
        int i13 = 0;
        if (i12 != 3) {
            if (byteBufferWrap.remaining() < i11 * 3) {
                throw new IllegalArgumentException("Raw color payload truncated");
            }
            while (i13 < i11) {
                iArr[i13] = ((byteBufferWrap.get() & 255) << 16) | (-16777216) | ((byteBufferWrap.get() & 255) << 8) | (byteBufferWrap.get() & 255);
                i13++;
            }
        } else {
            if (byteBufferWrap.remaining() < 6) {
                throw new IllegalArgumentException("Gradient color payload truncated");
            }
            int i14 = ((byteBufferWrap.get() & 255) << 16) | (-16777216) | ((byteBufferWrap.get() & 255) << 8) | (byteBufferWrap.get() & 255);
            int i15 = (byteBufferWrap.get() & 255) | ((byteBufferWrap.get() & 255) << 16) | (-16777216) | ((byteBufferWrap.get() & 255) << 8);
            if (i11 == 1) {
                iArr[0] = i14;
                return iArr;
            }
            int i16 = (i14 >> 16) & 255;
            int i17 = (i14 >> 8) & 255;
            int i18 = i14 & 255;
            int i19 = (i15 >> 16) & 255;
            int i21 = (i15 >> 8) & 255;
            int i22 = i15 & 255;
            while (i13 < i11) {
                float f11 = i13 / (i11 - 1);
                iArr[i13] = ((int) (((i22 - i18) * f11) + i18 + 0.5f)) | (((int) ((((i19 - i16) * f11) + i16) + 0.5f)) << 16) | (-16777216) | (((int) ((((i21 - i17) * f11) + i17) + 0.5f)) << 8);
                i13++;
            }
        }
        return iArr;
    }

    private static AdvancedPayload decodePayload(ByteBuffer byteBuffer) {
        int i11 = 0;
        DecodedAdvancedState decodedAdvancedState = new DecodedAdvancedState(i11);
        for (TlvField tlvField : TlvReader.readAll(byteBuffer)) {
            TagData<?> tagData = ROOT_TAG_DISPATCH.get(Integer.valueOf(tlvField.tag()));
            if (tagData != null) {
                applyRootField(decodedAdvancedState, tagData, tlvField);
            }
        }
        Integer num = decodedAdvancedState.version;
        if (num == null || decodedAdvancedState.bitmapSize == null || decodedAdvancedState.validityFlags == null) {
            throw new IllegalArgumentException("Missing required advanced root fields");
        }
        int iIntValue = num.intValue();
        while (i11 < EDGE_TAGS.size()) {
            if (decodedAdvancedState.edges[i11] == null) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Missing required edge field for index: "));
            }
            i11++;
        }
        return new AdvancedPayload(iIntValue, decodedAdvancedState.bitmapSize, decodedAdvancedState.validityFlags.intValue(), decodedAdvancedState.edges, 0);
    }

    private static float[] decodePositions(int i11, int i12, byte[] bArr) {
        float[] fArr = new float[i11];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (i12 == 1) {
            if (byteBufferWrap.remaining() < 1) {
                throw new IllegalArgumentException("Uniform position payload truncated");
            }
            Arrays.fill(fArr, unscalePosition(byteBufferWrap.get()));
            return fArr;
        }
        int i13 = 0;
        if (i12 != 2) {
            if (byteBufferWrap.remaining() < i11) {
                throw new IllegalArgumentException("Raw position payload truncated");
            }
            while (i13 < i11) {
                fArr[i13] = unscalePosition(byteBufferWrap.get());
                i13++;
            }
        } else {
            if (byteBufferWrap.remaining() < 2) {
                throw new IllegalArgumentException("Linear position payload truncated");
            }
            int i14 = byteBufferWrap.get() & 255;
            int i15 = byteBufferWrap.get() & 255;
            if (i11 == 1) {
                fArr[0] = unscalePosition((byte) i14);
                return fArr;
            }
            while (i13 < i11) {
                fArr[i13] = Math.max(0.0f, Math.min(1.0f, (((i15 - i14) * (i13 / (i11 - 1))) + i14) / 127.0f));
                i13++;
            }
        }
        return fArr;
    }

    private static int decodeSingleByte(byte[] bArr, int i11) {
        if (bArr.length == 1) {
            return bArr[0] & 255;
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Expected single byte for tag "));
    }

    private static byte[] encodeColors(int[] iArr, int i11, BaseCompressionFormat.ColorPattern colorPattern) {
        ByteBuffer byteBufferAllocate;
        ByteBuffer byteBufferAllocate2;
        int iType = colorPattern.type();
        if (iType != 1) {
            if (iType != 3) {
                byteBufferAllocate2 = ByteBuffer.allocate(i11 * 3);
                for (int i12 = 0; i12 < i11; i12++) {
                    int i13 = iArr[i12];
                    byteBufferAllocate2.put((byte) (i13 >>> 16));
                    byteBufferAllocate2.put((byte) (i13 >>> 8));
                    byteBufferAllocate2.put((byte) i13);
                }
            } else {
                byteBufferAllocate = ByteBuffer.allocate(6);
                byteBufferAllocate.put((byte) (colorPattern.baseColor() >>> 16));
                byteBufferAllocate.put((byte) (colorPattern.baseColor() >>> 8));
                byteBufferAllocate.put((byte) colorPattern.baseColor());
                byteBufferAllocate.put((byte) (colorPattern.endColor() >>> 16));
                byteBufferAllocate.put((byte) (colorPattern.endColor() >>> 8));
                byteBufferAllocate.put((byte) colorPattern.endColor());
            }
            return byteBufferAllocate2.array();
        }
        byteBufferAllocate = ByteBuffer.allocate(3);
        byteBufferAllocate.put((byte) (colorPattern.baseColor() >>> 16));
        byteBufferAllocate.put((byte) (colorPattern.baseColor() >>> 8));
        byteBufferAllocate.put((byte) colorPattern.baseColor());
        byteBufferAllocate2 = byteBufferAllocate;
        return byteBufferAllocate2.array();
    }

    private static byte[] encodePositions(float[] fArr, int i11, BaseCompressionFormat.PositionPattern positionPattern) {
        ByteBuffer byteBufferAllocate;
        ByteBuffer byteBufferAllocate2;
        int iType = positionPattern.type();
        if (iType != 1) {
            if (iType != 2) {
                byteBufferAllocate2 = ByteBuffer.allocate(i11);
                for (int i12 = 0; i12 < i11; i12++) {
                    byteBufferAllocate2.put((byte) scalePosition(fArr[i12]));
                }
            } else {
                byteBufferAllocate = ByteBuffer.allocate(2);
                byteBufferAllocate.put((byte) scalePosition(positionPattern.start()));
                byteBufferAllocate.put((byte) scalePosition(positionPattern.end()));
            }
            return byteBufferAllocate2.array();
        }
        byteBufferAllocate = ByteBuffer.allocate(1);
        byteBufferAllocate.put((byte) scalePosition(positionPattern.start()));
        byteBufferAllocate2 = byteBufferAllocate;
        return byteBufferAllocate2.array();
    }

    private static int readUnsignedShort(byte[] bArr, int i11) {
        return (bArr[i11 + 1] & 255) | ((bArr[i11] & 255) << 8);
    }

    private static int scalePosition(float f11) {
        return Math.round(Math.max(0.0f, Math.min(1.0f, f11)) * 127.0f);
    }

    private static float unscalePosition(byte b9) {
        return (b9 & 255) / 127.0f;
    }

    private static void writeField(TlvWriter tlvWriter, TlvField tlvField) {
        tlvWriter.writeField(tlvField);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeUnsignedShort(byte[] bArr, int i11, int i12) {
        int iMin = Math.min(i12, MAX_DIMENSION);
        bArr[i11] = (byte) ((iMin >>> 8) & 255);
        bArr[i11 + 1] = (byte) (iMin & 255);
    }

    @Override // com.samsung.android.sesl.extendImage.codec.CompressionFormat
    public ExpandAnalysisData decodeFromBuffer(ByteBuffer byteBuffer) {
        try {
            AdvancedPayload advancedPayloadDecodePayload = decodePayload(byteBuffer.slice());
            ExpandEdgeColorInfo[] expandEdgeColorInfoArr = new ExpandEdgeColorInfo[4];
            for (int i11 = 0; i11 < 4; i11++) {
                EdgePayload edgePayload = advancedPayloadDecodePayload.edges()[i11];
                int[] iArrDecodeColors = decodeColors(edgePayload.itemCount(), edgePayload.colorPatternType(), edgePayload.colorsPayload());
                float[] fArrDecodePositions = decodePositions(edgePayload.itemCount(), edgePayload.positionPatternType(), edgePayload.positionsPayload());
                ExpandEdgeColorInfo expandEdgeColorInfo = new ExpandEdgeColorInfo();
                expandEdgeColorInfo.updateColorData(edgePayload.areaColor(), iArrDecodeColors, fArrDecodePositions);
                boolean z9 = true;
                if ((advancedPayloadDecodePayload.validityFlags() & 15 & (1 << i11)) == 0) {
                    z9 = false;
                }
                expandEdgeColorInfo.setValid(z9);
                expandEdgeColorInfoArr[i11] = expandEdgeColorInfo;
            }
            return new ExpandAnalysisData(expandEdgeColorInfoArr, advancedPayloadDecodePayload.bitmapSize().width(), advancedPayloadDecodePayload.bitmapSize().height());
        } catch (Exception e2) {
            Log.e(TAG, "Failed to parse advanced compressed format: " + e2.getMessage());
            throw new IllegalArgumentException("Invalid advanced TLV format", e2);
        }
    }

    @Override // com.samsung.android.sesl.extendImage.codec.CompressionFormat
    public byte[] encodeToBytes(ExpandAnalysisData expandAnalysisData) {
        TlvWriter tlvWriter = new TlvWriter();
        writeField(tlvWriter, VERSION_TAG.encode(1));
        int i11 = 0;
        writeField(tlvWriter, BITMAP_SIZE_TAG.encode(new BitmapSize(expandAnalysisData.getExtractedBitmapWidth(), expandAnalysisData.getExtractedBitmapHeight(), i11)));
        writeField(tlvWriter, VALIDITY_FLAGS_TAG.encode(Integer.valueOf(buildValidityFlags(expandAnalysisData.getAllEdgeColorInfos()))));
        ExpandEdgeColorInfo[] allEdgeColorInfos = expandAnalysisData.getAllEdgeColorInfos();
        while (i11 < 4) {
            writeField(tlvWriter, EDGE_TAGS.get(i11).encode(buildEdgePayload(allEdgeColorInfos[i11])));
            i11++;
        }
        return tlvWriter.toByteArray();
    }
}
