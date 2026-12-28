package pl.droidsonroids.gif;

import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;

/* JADX INFO: renamed from: pl.droidsonroids.gif.d */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC8237d {
    NO_ERROR(0, "No error"),
    OPEN_FAILED(101, "Failed to open given input"),
    READ_FAILED(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR, "Failed to read from given input"),
    NOT_GIF_FILE(Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER, "Data is not in GIF format"),
    NO_SCRN_DSCR(Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER, "No screen descriptor detected"),
    NO_IMAG_DSCR(105, "No image descriptor detected"),
    NO_COLOR_MAP(106, "Neither global nor local color map found"),
    WRONG_RECORD(107, "Wrong record type detected"),
    DATA_TOO_BIG(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, "Number of pixels bigger than width * height"),
    NOT_ENOUGH_MEM(109, "Failed to allocate required memory"),
    CLOSE_FAILED(MOCRLang.TELUGU, "Failed to close given input"),
    NOT_READABLE(111, "Given file was not opened for read"),
    IMAGE_DEFECT(112, "Image is defective, decoding aborted"),
    EOF_TOO_SOON(113, "Image EOF detected before image complete"),
    NO_FRAMES(1000, "No frames found, at least one frame required"),
    INVALID_SCR_DIMS(1001, "Invalid screen size, dimensions must be positive"),
    INVALID_IMG_DIMS(ServiceManagerUtil.MSG_INSERT_CLIPPED_IMAGE_TO_DB, "Invalid image size, dimensions must be positive"),
    IMG_NOT_CONFINED(1003, "Image size exceeds screen size"),
    REWIND_FAILED(1004, "Input source rewind failed, animation stopped"),
    INVALID_BYTE_BUFFER(1005, "Invalid and/or indirect byte buffer specified"),
    UNKNOWN(-1, "Unknown error");

    public final String description;
    int errorCode;

    EnumC8237d(int i11, String str) {
        this.errorCode = i11;
        this.description = str;
    }
}
