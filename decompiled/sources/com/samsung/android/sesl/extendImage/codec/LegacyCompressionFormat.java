package com.samsung.android.sesl.extendImage.codec;

import android.util.Log;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.extendImage.ExpandAnalysisData;
import com.samsung.android.sesl.extendImage.ExpandEdgeColorInfo;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class LegacyCompressionFormat extends BaseCompressionFormat implements CompressionFormat {
    private static final int AREA_COLOR_BYTES = 3;
    private static final int COLOR_INTERPOLATION_TOLERANCE = 1;
    private static final int DIMENSION_BLOCK_BYTES = 4;
    private static final int GRADIENT_COLOR_BYTES = 6;
    private static final int LEGACY_COLOR_PATTERN_SHIFT = 4;
    private static final int LEGACY_ITEM_COUNT_MASK = 15;
    private static final int LEGACY_PACKED_META_BYTES = 1;
    private static final int LEGACY_PATTERN_MASK = 3;
    private static final int LEGACY_POSITION_BYTE_MASK = 127;
    private static final int LEGACY_POSITION_PATTERN_SHIFT = 6;
    private static final int LINEAR_POSITION_BYTES = 2;
    private static final int MAX_DIMENSION = 65535;
    private static final int MAX_LEGACY_ITEM_COUNT = 15;
    private static final int POSITION_BYTE_SCALE = 127;
    private static final float POSITION_COMPARISON_TOLERANCE = 0.001f;
    private static final int RGB_COMPONENT_BYTES = 3;
    private static final String TAG = "ExpandAnalysisData";
    private static final int UNIFORM_POSITION_BYTES = 1;
    private static final int VALIDITY_FLAGS_BYTES = 1;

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
                int i18 = (i15 >> 16) & ScoverState.TYPE_NFC_SMART_COVER;
                int i19 = (i15 >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
                int i21 = i15 & ScoverState.TYPE_NFC_SMART_COVER;
                int i22 = (i17 >> 16) & ScoverState.TYPE_NFC_SMART_COVER;
                int i23 = (i17 >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
                int i24 = i17 & ScoverState.TYPE_NFC_SMART_COVER;
                int i25 = 1;
                while (i25 < i16) {
                    float f11 = i25 / i16;
                    int i26 = (int) (((i22 - i18) * f11) + i18 + 0.5f);
                    int i27 = (int) (((i23 - i19) * f11) + i19 + 0.5f);
                    int i28 = (int) (((i24 - i21) * f11) + i21 + 0.5f);
                    int i29 = iArr[i25];
                    int iAbs = Math.abs(((i29 >> 16) & ScoverState.TYPE_NFC_SMART_COVER) - i26);
                    int iAbs2 = Math.abs(((i29 >> 8) & ScoverState.TYPE_NFC_SMART_COVER) - i27);
                    int iAbs3 = Math.abs((i29 & ScoverState.TYPE_NFC_SMART_COVER) - i28);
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

    private int calculateBufferSize(ExpandAnalysisData expandAnalysisData) {
        ExpandEdgeColorInfo[] allEdgeColorInfos = expandAnalysisData.getAllEdgeColorInfos();
        int iCalculateEdgePayloadSize = 5;
        for (int i11 = 0; i11 < 4; i11++) {
            iCalculateEdgePayloadSize += calculateEdgePayloadSize(allEdgeColorInfos[i11]);
        }
        return iCalculateEdgePayloadSize;
    }

    private int calculateEdgePayloadSize(ExpandEdgeColorInfo expandEdgeColorInfo) {
        return calculatePatternPayloadSize(expandEdgeColorInfo.getRawEdgeColors(), expandEdgeColorInfo.getRawEdgeColorPositions()) + 3;
    }

    private int calculatePatternPayloadSize(int[] iArr, float[] fArr) {
        int i11;
        int iMin = Math.min(Math.min(iArr.length, fArr.length), 15);
        BaseCompressionFormat.ColorPattern colorPatternAnalyzeColorPattern = analyzeColorPattern(iArr, iMin);
        BaseCompressionFormat.PositionPattern positionPatternAnalyzePositionPattern = analyzePositionPattern(fArr, iMin);
        int iType = colorPatternAnalyzeColorPattern.type();
        if (iType != 1) {
            i11 = iType != 3 ? (iMin * 3) + 1 : 7;
        } else {
            i11 = 4;
        }
        int iType2 = positionPatternAnalyzePositionPattern.type();
        if (iType2 != 1) {
            return iType2 != 2 ? i11 + iMin : i11 + 2;
        }
        return i11 + 1;
    }

    private static float legacyByteToPosition(int i11) {
        return (i11 & 127) / 127.0f;
    }

    private static int legacyScalePositionToByte(float f11) {
        return (int) ((Math.max(0.0f, Math.min(1.0f, f11)) * 127.0f) + 0.5f);
    }

    private static int legacyScaleStepToByte(float f11) {
        return (int) ((Math.max(-1.0f, Math.min(1.0f, f11)) * 127.0f) + 0.5f);
    }

    private static void packAreaColor(ByteBuffer byteBuffer, int i11) {
        byteBuffer.put((byte) (i11 >>> 16));
        byteBuffer.put((byte) (i11 >>> 8));
        byteBuffer.put((byte) i11);
    }

    private static void packColors(ByteBuffer byteBuffer, int[] iArr, int i11, BaseCompressionFormat.ColorPattern colorPattern) {
        int iType = colorPattern.type();
        if (iType == 1) {
            byteBuffer.put((byte) (colorPattern.baseColor() >>> 16));
            byteBuffer.put((byte) (colorPattern.baseColor() >>> 8));
            byteBuffer.put((byte) colorPattern.baseColor());
            return;
        }
        if (iType == 3) {
            byteBuffer.put((byte) (colorPattern.baseColor() >>> 16));
            byteBuffer.put((byte) (colorPattern.baseColor() >>> 8));
            byteBuffer.put((byte) colorPattern.baseColor());
            byteBuffer.put((byte) (colorPattern.endColor() >>> 16));
            byteBuffer.put((byte) (colorPattern.endColor() >>> 8));
            byteBuffer.put((byte) colorPattern.endColor());
            return;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            byteBuffer.put((byte) (i13 >>> 16));
            byteBuffer.put((byte) (i13 >>> 8));
            byteBuffer.put((byte) i13);
        }
    }

    private void packEdge(ByteBuffer byteBuffer, ExpandEdgeColorInfo expandEdgeColorInfo) {
        packAreaColor(byteBuffer, expandEdgeColorInfo.getAreaColor());
        int[] rawEdgeColors = expandEdgeColorInfo.getRawEdgeColors();
        float[] rawEdgeColorPositions = expandEdgeColorInfo.getRawEdgeColorPositions();
        int iMin = Math.min(Math.min(rawEdgeColors.length, rawEdgeColorPositions.length), 15);
        BaseCompressionFormat.ColorPattern colorPatternAnalyzeColorPattern = analyzeColorPattern(rawEdgeColors, iMin);
        BaseCompressionFormat.PositionPattern positionPatternAnalyzePositionPattern = analyzePositionPattern(rawEdgeColorPositions, iMin);
        writeEdgeMeta(byteBuffer, iMin, colorPatternAnalyzeColorPattern, positionPatternAnalyzePositionPattern);
        packColors(byteBuffer, rawEdgeColors, iMin, colorPatternAnalyzeColorPattern);
        packPositions(byteBuffer, rawEdgeColorPositions, iMin, positionPatternAnalyzePositionPattern);
    }

    private void packPositions(ByteBuffer byteBuffer, float[] fArr, int i11, BaseCompressionFormat.PositionPattern positionPattern) {
        int iType = positionPattern.type();
        if (iType == 1) {
            byteBuffer.put((byte) legacyScalePositionToByte(positionPattern.start()));
            return;
        }
        if (iType == 2) {
            byteBuffer.put((byte) legacyScalePositionToByte(positionPattern.start()));
            byteBuffer.put((byte) legacyScaleStepToByte(positionPattern.step()));
        } else {
            for (int i12 = 0; i12 < i11; i12++) {
                byteBuffer.put((byte) legacyScalePositionToByte(Math.max(0.0f, Math.min(1.0f, fArr[i12]))));
            }
        }
    }

    private static int readAreaColor(ByteBuffer byteBuffer) {
        return (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 16) | (-16777216) | ((byteBuffer.get() & 255) << 8);
    }

    private BaseCompressionFormat.PackedEdgeMeta readEdgeMeta(ByteBuffer byteBuffer) {
        byte b9 = byteBuffer.get();
        int i11 = b9 & 255;
        return new BaseCompressionFormat.PackedEdgeMeta(b9 & 15, (i11 >> 4) & 3, (i11 >> 6) & 3);
    }

    private static int[] unpackColors(ByteBuffer byteBuffer, int i11, int i12) {
        int[] iArr = new int[i11];
        if (i12 == 1) {
            Arrays.fill(iArr, (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 16) | (-16777216) | ((byteBuffer.get() & 255) << 8));
            return iArr;
        }
        int i13 = 0;
        if (i12 != 3) {
            while (i13 < i11) {
                iArr[i13] = ((byteBuffer.get() & 255) << 16) | (-16777216) | ((byteBuffer.get() & 255) << 8) | (byteBuffer.get() & 255);
                i13++;
            }
        } else {
            int i14 = ((byteBuffer.get() & 255) << 16) | (-16777216) | ((byteBuffer.get() & 255) << 8) | (byteBuffer.get() & 255);
            int i15 = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 16) | (-16777216) | ((byteBuffer.get() & 255) << 8);
            if (i11 == 1) {
                iArr[0] = i14;
                return iArr;
            }
            int i16 = (i14 >> 16) & ScoverState.TYPE_NFC_SMART_COVER;
            int i17 = (i14 >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
            int i18 = i14 & ScoverState.TYPE_NFC_SMART_COVER;
            int i19 = (i15 >> 16) & ScoverState.TYPE_NFC_SMART_COVER;
            int i21 = (i15 >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
            int i22 = i15 & ScoverState.TYPE_NFC_SMART_COVER;
            while (i13 < i11) {
                float f11 = i13 / (i11 - 1);
                iArr[i13] = ((int) (((i22 - i18) * f11) + i18 + 0.5f)) | (((int) ((((i19 - i16) * f11) + i16) + 0.5f)) << 16) | (-16777216) | (((int) ((((i21 - i17) * f11) + i17) + 0.5f)) << 8);
                i13++;
            }
        }
        return iArr;
    }

    private void unpackEdge(ByteBuffer byteBuffer, ExpandEdgeColorInfo expandEdgeColorInfo, int i11, int i12) {
        int areaColor = readAreaColor(byteBuffer);
        BaseCompressionFormat.PackedEdgeMeta edgeMeta = readEdgeMeta(byteBuffer);
        int[] iArrUnpackColors = unpackColors(byteBuffer, edgeMeta.itemCount(), edgeMeta.colorPatternType());
        float[] fArrUnpackPositions = unpackPositions(byteBuffer, edgeMeta.itemCount(), edgeMeta.positionPatternType());
        boolean z9 = ((i11 & 15) & (1 << i12)) != 0;
        expandEdgeColorInfo.updateColorData(areaColor, iArrUnpackColors, fArrUnpackPositions);
        expandEdgeColorInfo.setValid(z9);
    }

    private float[] unpackPositions(ByteBuffer byteBuffer, int i11, int i12) {
        float[] fArr = new float[i11];
        if (i12 == 1) {
            Arrays.fill(fArr, legacyByteToPosition(byteBuffer.get()));
            return fArr;
        }
        int i13 = 0;
        if (i12 != 2) {
            while (i13 < i11) {
                fArr[i13] = legacyByteToPosition(byteBuffer.get());
                i13++;
            }
        } else {
            float fLegacyByteToPosition = legacyByteToPosition(byteBuffer.get() & 127);
            float f11 = byteBuffer.get() / 127.0f;
            while (i13 < i11) {
                fArr[i13] = Math.max(0.0f, Math.min(1.0f, (i13 * f11) + fLegacyByteToPosition));
                i13++;
            }
        }
        return fArr;
    }

    private void writeDimensions(ByteBuffer byteBuffer, int i11, int i12) {
        byteBuffer.putShort((short) Math.min(i11, MAX_DIMENSION));
        byteBuffer.putShort((short) Math.min(i12, MAX_DIMENSION));
    }

    private void writeEdgeMeta(ByteBuffer byteBuffer, int i11, BaseCompressionFormat.ColorPattern colorPattern, BaseCompressionFormat.PositionPattern positionPattern) {
        byteBuffer.put((byte) ((i11 & 15) | ((colorPattern.type() & 3) << 4) | ((positionPattern.type() & 3) << 6)));
    }

    private void writeToBuffer(ByteBuffer byteBuffer, ExpandAnalysisData expandAnalysisData) {
        writeDimensions(byteBuffer, expandAnalysisData.getExtractedBitmapWidth(), expandAnalysisData.getExtractedBitmapHeight());
        writeValidityFlags(byteBuffer, expandAnalysisData.getAllEdgeColorInfos());
        for (int i11 = 0; i11 < 4; i11++) {
            packEdge(byteBuffer, expandAnalysisData.getAllEdgeColorInfos()[i11]);
        }
    }

    private void writeValidityFlags(ByteBuffer byteBuffer, ExpandEdgeColorInfo[] expandEdgeColorInfoArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            if (expandEdgeColorInfoArr[i12].isValid()) {
                i11 |= 1 << i12;
            }
        }
        byteBuffer.put((byte) i11);
    }

    @Override // com.samsung.android.sesl.extendImage.codec.CompressionFormat
    public ExpandAnalysisData decodeFromBuffer(ByteBuffer byteBuffer) {
        try {
            int i11 = byteBuffer.getShort() & MAX_DIMENSION;
            int i12 = MAX_DIMENSION & byteBuffer.getShort();
            int i13 = byteBuffer.get() & 255;
            ExpandEdgeColorInfo[] expandEdgeColorInfoArr = new ExpandEdgeColorInfo[4];
            for (int i14 = 0; i14 < 4; i14++) {
                ExpandEdgeColorInfo expandEdgeColorInfo = new ExpandEdgeColorInfo();
                expandEdgeColorInfoArr[i14] = expandEdgeColorInfo;
                unpackEdge(byteBuffer, expandEdgeColorInfo, i13, i14);
            }
            return new ExpandAnalysisData(expandEdgeColorInfoArr, i11, i12);
        } catch (Exception e2) {
            Log.e(TAG, "Failed to parse legacy compressed format: " + e2.getMessage());
            throw new IllegalArgumentException("Invalid legacy hyper-compressed format", e2);
        }
    }

    @Override // com.samsung.android.sesl.extendImage.codec.CompressionFormat
    public byte[] encodeToBytes(ExpandAnalysisData expandAnalysisData) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(calculateBufferSize(expandAnalysisData));
        writeToBuffer(byteBufferAllocate, expandAnalysisData);
        byte[] bArr = new byte[byteBufferAllocate.position()];
        byteBufferAllocate.rewind();
        byteBufferAllocate.get(bArr);
        return bArr;
    }
}
