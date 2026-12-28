package com.samsung.android.sesl.renderEffectImageFilter;

/* JADX INFO: loaded from: classes2.dex */
public class ImageFilterParams {

    public static class BGColorAdjustment {
        public float amount = 0.0f;
        public float minLevel = 0.0f;
        public float maxLevel = 1.0f;
    }

    public enum Direction {
        UP(0),
        RIGHT(1),
        DOWN(2),
        LEFT(3);

        private int type;

        Direction(int i11) {
            this.type = i11;
        }

        public int getNumericType() {
            return this.type;
        }
    }

    public static class GradientBlur {
        public float direction = 0.0f;
        public float percent = 0.0f;
        public float pivotPercent = 0.0f;

        /* JADX INFO: renamed from: p1 */
        public float f18477p1 = 0.42f;

        /* JADX INFO: renamed from: p2 */
        public float f18478p2 = 0.58f;
        public OverlayType overlayType = OverlayType.NORMAL;
    }

    public static class GradientColor {
        public Direction direction;
        public float percent = 0.0f;
        public float pivotPercent = 0.0f;
        public float pivotAlphaPercent = 0.0f;
        public float controlP1 = 0.47f;
        public float controlP2 = 0.58f;
        public int[] colors = {-16776961, 65535};
    }

    public static class OffsetTransition {
        public Direction direction;
        public float percent = 0.0f;
    }

    public enum OverlayType {
        NORMAL(0),
        OVERLAY(1),
        MASK(2);

        private int type;

        OverlayType(int i11) {
            this.type = i11;
        }

        public int getNumericType() {
            return this.type;
        }
    }
}
