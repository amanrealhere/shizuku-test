package com.samsung.android.ocr;

/* JADX INFO: loaded from: classes2.dex */
public class MOCRConstants {

    public enum MOCREngineType {
        None(-1),
        Stride(0);

        private final int value;

        MOCREngineType(int i11) {
            this.value = i11;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum MOCRImageType {
        Generic(0),
        SPenInput(1),
        HorizontalDocument(2);

        private final int value;

        MOCRImageType(int i11) {
            this.value = i11;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum MOCRLanguageMode {
        Auto(0),
        ImageLevel(1),
        LineLevel(2);

        private final int value;

        MOCRLanguageMode(int i11) {
            this.value = i11;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum MOCRPxlFmt {
        ARGB8888(0),
        NV21(1),
        RGBA8888(2),
        RGB(3);

        private final int value;

        MOCRPxlFmt(int i11) {
            this.value = i11;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum MOCRSTRBackbone {
        Auto(0),
        CRNN(1),
        ViT(2),
        SVTR(3);

        private final int value;

        MOCRSTRBackbone(int i11) {
            this.value = i11;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum MOCRSpec {
        HighAccuracy(0),
        HighPerformance(1);

        private final int value;

        MOCRSpec(int i11) {
            this.value = i11;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum MOCRStatus {
        MOCRSuccess(0),
        MOCRModelReadError(1),
        MOCRModelPropertiesError(2),
        MOCRModelCharsetError(3),
        MOCRModelNotInitError(4),
        MOCRModelConfigureError(1),
        MOCRModelExecutionError(2),
        MOCRUnsupportedFormat(3),
        MOCRNoResultText(11),
        MOCRNoTextDetection(12),
        MOCRActiveEngineError(13),
        MOCRUnknownError(-1);

        private final int value;

        MOCRStatus(int i11) {
            this.value = i11;
        }

        public int getValue() {
            return this.value;
        }
    }
}
