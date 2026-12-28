package com.samsung.android.sesl.extendImage.codec;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
abstract class BaseCompressionFormat {
    protected static final int BYTE_MASK = 255;
    protected static final int COLOR_ALPHA_OPAQUE = -16777216;
    protected static final int EDGE_COUNT = 4;
    protected static final int PATTERN_GRADIENT = 3;
    protected static final int PATTERN_LINEAR = 2;
    protected static final int PATTERN_RAW = 0;
    protected static final int PATTERN_UNIFORM = 1;
    protected static final float POSITION_BYTE_SCALE_FLOAT = 127.0f;
    protected static final int SHORT_MASK = 65535;
    protected static final int VALIDITY_FLAG_EDGE_MASK = 15;

    public static final class ColorPattern extends Record {
        private final int baseColor;
        private final int endColor;
        private final int stepColor;
        private final int type;

        public ColorPattern(int type, int baseColor, int stepColor, int endColor) {
            this.type = type;
            this.baseColor = baseColor;
            this.stepColor = stepColor;
            this.endColor = endColor;
        }

        public int baseColor() {
            return this.baseColor;
        }

        public int endColor() {
            return this.endColor;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof ColorPattern)) {
                return false;
            }
            ColorPattern colorPattern = (ColorPattern) obj;
            return this.type == colorPattern.type && this.baseColor == colorPattern.baseColor && this.stepColor == colorPattern.stepColor && this.endColor == colorPattern.endColor;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            int i11 = this.type;
            int i12 = this.baseColor;
            return (((((i11 * 31) + i12) * 31) + this.stepColor) * 31) + this.endColor;
        }

        public int stepColor() {
            return this.stepColor;
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {Integer.valueOf(this.type), Integer.valueOf(this.baseColor), Integer.valueOf(this.stepColor), Integer.valueOf(this.endColor)};
            String[] strArrSplit = "type;baseColor;stepColor;endColor".length() == 0 ? new String[0] : "type;baseColor;stepColor;endColor".split(";");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ColorPattern.class.getSimpleName());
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

        public int type() {
            return this.type;
        }
    }

    public static final class PackedEdgeMeta extends Record {
        private final int colorPatternType;
        private final int itemCount;
        private final int positionPatternType;

        public PackedEdgeMeta(int itemCount, int colorPatternType, int positionPatternType) {
            this.itemCount = itemCount;
            this.colorPatternType = colorPatternType;
            this.positionPatternType = positionPatternType;
        }

        public int colorPatternType() {
            return this.colorPatternType;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof PackedEdgeMeta)) {
                return false;
            }
            PackedEdgeMeta packedEdgeMeta = (PackedEdgeMeta) obj;
            return this.itemCount == packedEdgeMeta.itemCount && this.colorPatternType == packedEdgeMeta.colorPatternType && this.positionPatternType == packedEdgeMeta.positionPatternType;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            int i11 = this.itemCount;
            return (((i11 * 31) + this.colorPatternType) * 31) + this.positionPatternType;
        }

        public int itemCount() {
            return this.itemCount;
        }

        public int positionPatternType() {
            return this.positionPatternType;
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {Integer.valueOf(this.itemCount), Integer.valueOf(this.colorPatternType), Integer.valueOf(this.positionPatternType)};
            String[] strArrSplit = "itemCount;colorPatternType;positionPatternType".length() == 0 ? new String[0] : "itemCount;colorPatternType;positionPatternType".split(";");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(PackedEdgeMeta.class.getSimpleName());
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
    }

    public static final class PositionPattern extends Record {
        private final float end;
        private final float start;
        private final float step;
        private final int type;

        public PositionPattern(int type, float start, float step, float end) {
            this.type = type;
            this.start = start;
            this.step = step;
            this.end = end;
        }

        public float end() {
            return this.end;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof PositionPattern)) {
                return false;
            }
            PositionPattern positionPattern = (PositionPattern) obj;
            return this.type == positionPattern.type && this.start == positionPattern.start && this.step == positionPattern.step && this.end == positionPattern.end;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            int i11 = this.type;
            float f11 = this.start;
            float f12 = this.step;
            float f13 = this.end;
            return Float.hashCode(f13) + AbstractC0073a.m149a(f12, AbstractC0073a.m149a(f11, i11 * 31, 31), 31);
        }

        public float start() {
            return this.start;
        }

        public float step() {
            return this.step;
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {Integer.valueOf(this.type), Float.valueOf(this.start), Float.valueOf(this.step), Float.valueOf(this.end)};
            String[] strArrSplit = "type;start;step;end".length() == 0 ? new String[0] : "type;start;step;end".split(";");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(PositionPattern.class.getSimpleName());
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

        public int type() {
            return this.type;
        }
    }
}
