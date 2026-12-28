package com.samsung.android.sdk.ocr;

/* JADX INFO: loaded from: classes2.dex */
public class OCRException {

    public static class CallOnMainThreadException extends RuntimeException {
        public CallOnMainThreadException(String str) {
            super(str);
        }
    }

    public static class InitializationFailedException extends RuntimeException {
        public InitializationFailedException(String str) {
            super(str);
        }
    }

    public static class InvalidUsageException extends RuntimeException {
        public InvalidUsageException(String str) {
            super(str);
        }
    }

    public static class UnsupportedRecognizerException extends RuntimeException {
        public UnsupportedRecognizerException(String str) {
            super(str);
        }
    }
}
