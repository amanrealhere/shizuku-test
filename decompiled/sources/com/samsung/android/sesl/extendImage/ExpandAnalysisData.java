package com.samsung.android.sesl.extendImage;

import android.util.Base64;
import android.util.Log;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.sesl.extendImage.codec.AdvancedCompressionFormat;
import com.samsung.android.sesl.extendImage.codec.CompressionFormat;
import com.samsung.android.sesl.extendImage.codec.LegacyCompressionFormat;
import java.nio.ByteBuffer;
import java.util.Objects;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class ExpandAnalysisData {
    private static final int ADVANCED_FORMAT_VERSION = 1;
    private static final int BYTE_MASK = 255;
    private static final int EDGE_COUNT = 4;
    private static final int EXTENSION_BLOCK_HEADER_BYTES = 5;
    private static final int EXTENSION_MAGIC_HIGH = 69;
    private static final int EXTENSION_MAGIC_LOW = 88;
    private static final int MAX_LEGACY_ITEM_COUNT = 15;
    private static final int SHORT_MASK = 65535;
    private static final String TAG = "ExpandAnalysisData";
    final ExpandEdgeColorInfo[] edgeColorInfo;
    private int mExtractedBitmapHeight;
    private int mExtractedBitmapWidth;
    private static final CompressionFormat LEGACY_COMPRESSION = new LegacyCompressionFormat();
    private static final CompressionFormat ADVANCED_COMPRESSION = new AdvancedCompressionFormat();

    public static final class ExtensionDecodeResult extends Record {
        private final ExpandAnalysisData data;
        private final boolean foundFramedExtension;

        public /* synthetic */ ExtensionDecodeResult(ExpandAnalysisData expandAnalysisData, boolean z9, int i11) {
            this(expandAnalysisData, z9);
        }

        public ExpandAnalysisData data() {
            return this.data;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof ExtensionDecodeResult)) {
                return false;
            }
            ExtensionDecodeResult extensionDecodeResult = (ExtensionDecodeResult) obj;
            return this.foundFramedExtension == extensionDecodeResult.foundFramedExtension && Objects.equals(this.data, extensionDecodeResult.data);
        }

        public boolean foundFramedExtension() {
            return this.foundFramedExtension;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            boolean z9 = this.foundFramedExtension;
            ExpandAnalysisData expandAnalysisData = this.data;
            return Objects.hashCode(expandAnalysisData) + (Boolean.hashCode(z9) * 31);
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {this.data, Boolean.valueOf(this.foundFramedExtension)};
            String[] strArrSplit = "data;foundFramedExtension".length() == 0 ? new String[0] : "data;foundFramedExtension".split(";");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ExtensionDecodeResult.class.getSimpleName());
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

        private ExtensionDecodeResult(ExpandAnalysisData data, boolean foundFramedExtension) {
            this.data = data;
            this.foundFramedExtension = foundFramedExtension;
        }
    }

    public ExpandAnalysisData() {
        this.edgeColorInfo = new ExpandEdgeColorInfo[4];
        this.mExtractedBitmapWidth = 0;
        this.mExtractedBitmapHeight = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            this.edgeColorInfo[i11] = new ExpandEdgeColorInfo();
        }
    }

    private static ExpandAnalysisData decodeCombinedBinary(String str) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(Base64.decode(str, 10));
        ExpandAnalysisData expandAnalysisDataDecodeFromBuffer = LEGACY_COMPRESSION.decodeFromBuffer(byteBufferWrap);
        if (!byteBufferWrap.hasRemaining()) {
            return expandAnalysisDataDecodeFromBuffer;
        }
        ExtensionDecodeResult extensionDecodeResultDecodeFramedExtensions = decodeFramedExtensions(byteBufferWrap.slice(), expandAnalysisDataDecodeFromBuffer);
        return extensionDecodeResultDecodeFramedExtensions.foundFramedExtension() ? extensionDecodeResultDecodeFramedExtensions.data() : tryDecodeLegacyAdvancedTail(byteBufferWrap.slice(), expandAnalysisDataDecodeFromBuffer);
    }

    private static ExtensionDecodeResult decodeFramedExtensions(ByteBuffer byteBuffer, ExpandAnalysisData expandAnalysisData) {
        int i11 = 0;
        boolean z9 = false;
        while (byteBuffer.remaining() >= 5 && hasExtensionMagic(byteBuffer)) {
            byteBuffer.get();
            byteBuffer.get();
            int i12 = byteBuffer.get() & 255;
            int i13 = ((byteBuffer.get() & 255) << 8) | (byteBuffer.get() & 255);
            if (i13 > byteBuffer.remaining()) {
                StringBuilder sbM19444j = AbstractC10177l0.m19444j(i13, "Extension payload truncated. payloadLength=", ", remaining=");
                sbM19444j.append(byteBuffer.remaining());
                Log.w(TAG, sbM19444j.toString());
                z9 = true;
                break;
            }
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.limit(i13);
            byteBuffer.position(byteBuffer.position() + i13);
            if (i12 == 1) {
                try {
                    expandAnalysisData = ADVANCED_COMPRESSION.decodeFromBuffer(byteBufferSlice);
                } catch (Exception e2) {
                    Log.w(TAG, "Advanced extension parse failed, using previous decoded data", e2);
                }
            }
            z9 = true;
        }
        return new ExtensionDecodeResult(expandAnalysisData, z9, i11);
    }

    private static String encodeCombinedBinary(ExpandAnalysisData expandAnalysisData) {
        byte[] bArrEncodeToBytes = LEGACY_COMPRESSION.encodeToBytes(expandAnalysisData);
        if (!needsAdvancedPayload(expandAnalysisData)) {
            return Base64.encodeToString(bArrEncodeToBytes, 10);
        }
        byte[] bArrEncodeToBytes2 = ADVANCED_COMPRESSION.encodeToBytes(expandAnalysisData);
        if (bArrEncodeToBytes2.length > SHORT_MASK) {
            Log.w(TAG, "Advanced payload too large for extension block: " + bArrEncodeToBytes2.length + ", falling back to legacy payload");
            return Base64.encodeToString(bArrEncodeToBytes, 10);
        }
        byte[] bArr = new byte[bArrEncodeToBytes.length + 5 + bArrEncodeToBytes2.length];
        System.arraycopy(bArrEncodeToBytes, 0, bArr, 0, bArrEncodeToBytes.length);
        int length = bArrEncodeToBytes.length;
        bArr[length] = 69;
        bArr[length + 1] = 88;
        bArr[length + 2] = 1;
        bArr[length + 3] = (byte) ((bArrEncodeToBytes2.length >>> 8) & 255);
        bArr[length + 4] = (byte) (bArrEncodeToBytes2.length & 255);
        System.arraycopy(bArrEncodeToBytes2, 0, bArr, length + 5, bArrEncodeToBytes2.length);
        return Base64.encodeToString(bArr, 10);
    }

    private static boolean hasExtensionMagic(ByteBuffer byteBuffer) {
        return byteBuffer.remaining() >= 2 && (byteBuffer.get(byteBuffer.position()) & 255) == 69 && (byteBuffer.get(byteBuffer.position() + 1) & 255) == EXTENSION_MAGIC_LOW;
    }

    private static boolean needsAdvancedPayload(ExpandAnalysisData expandAnalysisData) {
        for (int i11 = 0; i11 < 4; i11++) {
            int[] rawEdgeColors = expandAnalysisData.edgeColorInfo[i11].getRawEdgeColors();
            float[] rawEdgeColorPositions = expandAnalysisData.edgeColorInfo[i11].getRawEdgeColorPositions();
            if (rawEdgeColors.length > 15 || rawEdgeColorPositions.length > 15) {
                return true;
            }
        }
        return false;
    }

    public static ExpandAnalysisData parse(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return decodeCombinedBinary(str);
            } catch (Exception e2) {
                Log.e(TAG, "Failed to parse ultra-compressed ExpandAnalysisData", e2);
            }
        }
        return null;
    }

    private static ExpandAnalysisData tryDecodeLegacyAdvancedTail(ByteBuffer byteBuffer, ExpandAnalysisData expandAnalysisData) {
        try {
            return ADVANCED_COMPRESSION.decodeFromBuffer(byteBuffer.slice());
        } catch (Exception e2) {
            Log.w(TAG, "Advanced tail parse failed, using legacy prefix", e2);
            return expandAnalysisData;
        }
    }

    public ExpandEdgeColorInfo[] getAllEdgeColorInfos() {
        return this.edgeColorInfo;
    }

    public int getExtractedBitmapHeight() {
        return this.mExtractedBitmapHeight;
    }

    public int getExtractedBitmapWidth() {
        return this.mExtractedBitmapWidth;
    }

    public String getString() {
        return encodeCombinedBinary(this);
    }

    public boolean isValid() {
        for (ExpandEdgeColorInfo expandEdgeColorInfo : this.edgeColorInfo) {
            if (!expandEdgeColorInfo.isValid()) {
                return false;
            }
        }
        return true;
    }

    public void setExtractedBitmapSize(int i11, int i12) {
        this.mExtractedBitmapWidth = i11;
        this.mExtractedBitmapHeight = i12;
    }

    public ExpandAnalysisData(ExpandEdgeColorInfo[] expandEdgeColorInfoArr, int i11, int i12) {
        this.edgeColorInfo = new ExpandEdgeColorInfo[4];
        this.mExtractedBitmapWidth = 0;
        this.mExtractedBitmapHeight = 0;
        for (int i13 = 0; i13 < 4; i13++) {
            this.edgeColorInfo[i13] = new ExpandEdgeColorInfo();
        }
        this.mExtractedBitmapWidth = i11;
        this.mExtractedBitmapHeight = i12;
        for (int i14 = 0; i14 < Math.min(expandEdgeColorInfoArr.length, 4); i14++) {
            ExpandEdgeColorInfo expandEdgeColorInfo = expandEdgeColorInfoArr[i14];
            this.edgeColorInfo[i14].updateColorData(expandEdgeColorInfo.getAreaColor(), expandEdgeColorInfo.getRawEdgeColors(), expandEdgeColorInfo.getRawEdgeColorPositions(), expandEdgeColorInfo.getRawConvergentColors(), expandEdgeColorInfo.getRawConvergentColorPositions());
            this.edgeColorInfo[i14].setValid(expandEdgeColorInfo.isValid());
        }
    }

    public ExpandAnalysisData(ExpandAnalysisData expandAnalysisData) {
        this.edgeColorInfo = new ExpandEdgeColorInfo[4];
        this.mExtractedBitmapWidth = 0;
        this.mExtractedBitmapHeight = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            this.edgeColorInfo[i11] = new ExpandEdgeColorInfo();
        }
        this.mExtractedBitmapWidth = expandAnalysisData.mExtractedBitmapWidth;
        this.mExtractedBitmapHeight = expandAnalysisData.mExtractedBitmapHeight;
        for (int i12 = 0; i12 < 4; i12++) {
            this.edgeColorInfo[i12].copyFrom(expandAnalysisData.edgeColorInfo[i12]);
        }
    }
}
