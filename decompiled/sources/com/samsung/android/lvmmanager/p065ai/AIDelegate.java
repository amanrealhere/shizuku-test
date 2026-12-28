package com.samsung.android.lvmmanager.p065ai;

import android.graphics.Bitmap;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public interface AIDelegate {

    public interface Callback {

        public enum RESULT_CODE {
            DONE,
            ERROR,
            CANCEL,
            TIMEOUT
        }

        void onResponse(RESULT_CODE resultCode, ResponseResult result);
    }

    public enum ERROR_TYPE {
        ERROR_SKETCH_LOGO_FILTER(false),
        ERROR_SKETCH_SAFETY_FILTER_UNKNOWN(false),
        ERROR_SKETCH_SAFETY_FILTER(false),
        ERROR_LOGO_FILTER(false),
        ERROR_SKETCH_CHARACTER_FILTER(false),
        ERROR_FACE_DETECTION_FILTER(false),
        ERROR_UNKNOWN(true),
        ERROR_WRONG_RESPONSE(true),
        ERROR_HUMAN_FACE(false),
        ERROR_SAFETY_FILTER(false),
        ERROR_SAFETY_FILTER_UNKNOWN(false),
        ERROR_SEMANTIC_FILTER(false),
        ERROR_PERSON_GENERATION_FILTER(false),
        ERROR_AUTH_FAILED(true),
        ERROR_TIMEOUT(true);

        private final boolean failureVerifiable;

        ERROR_TYPE(boolean failureVerifiable) {
            this.failureVerifiable = failureVerifiable;
        }

        public boolean isFailureVerifiable() {
            return this.failureVerifiable;
        }
    }

    public enum REQ_TYPE {
        REQ_TYPE_TXT_TO_IMG,
        REQ_TYPE_EDIT_IMG,
        REQ_TYPE_OUT_PAINING,
        REQ_TYPE_IMG_TO_TXT,
        REQ_TYPE_IMG_UPSCALE_SERVER,
        REQ_TYPE_IMG_UPSCALE_ON_DEVICE,
        REQ_TYPE_PROVIDER_CALL_METHOD_INPUT_IMAGE_CHUNK_WRITE,
        REQ_TYPE_PROVIDER_CALL_METHOD_MASK_CHUNK_WRITE,
        REQ_TYPE_AI_DRAWING
    }

    public enum RESPONSE_IMAGE_TYPE {
        BASE64,
        BYTE_ARRAY_JPEG_ENCODED,
        BITMAP
    }

    public static abstract class RequestContent {
        String backend;
        public long logId;

        @Override // 
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public abstract RequestContent mo22723clone();
    }

    public static class ResponseResult {
        public String[] base64Images;
        public String[] base64RefinedMasks;
        public Bitmap[] bitmapImages;
        public Bitmap[] bitmapImagesRefinedMasks;
        public byte[][] bytesImages;
        public byte[][] bytesRefinedMasks;
        public String errorCode;
        public String errorMessage;
        public ERROR_TYPE errorType;
        public Size expectedImageSize;
        public boolean isError;
        public boolean[] isFaceFiltered;
        public String predictions;
        public RESPONSE_IMAGE_TYPE responseImageType;

        public static ResponseResult makeError(ERROR_TYPE errorType, String message, String errorCode) {
            ResponseResult responseResult = new ResponseResult();
            responseResult.isError = true;
            responseResult.errorType = errorType;
            responseResult.errorMessage = message;
            responseResult.errorCode = errorCode;
            return responseResult;
        }
    }

    Size getDefaultModelInputSize();

    Size getDefaultModelOutputSize();

    ResponseResult request(REQ_TYPE requestType, RequestContent requestContent, Callback callback);
}
