package com.samsung.android.lvmmanager.p065ai.direct.scs;

import android.graphics.Bitmap;
import com.google.protobuf.ByteString;
import com.samsung.android.lvmmanager.p065ai.direct.SCSAccessServer;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.StringUtil;
import com.samsung.android.lvmmanager.utils.Utils;
import com.samsung.scs.vision.Image;

/* JADX INFO: loaded from: classes.dex */
public class ImageTypeBuilder {
    private static final int COMPRESSION_QUALITY_DEFAULT = 100;
    private static final String TAG = "ImageTypeBuilder";

    public static ImageTypeInterface build(Bitmap bitmap, SCSAccessServer.REQUEST_DATA_TYPE dataType) {
        return build(bitmap, dataType, 100);
    }

    private static ImageTypeInterface buildBase64(Bitmap bitmap, int compressionQuality) {
        LogFilter.m8460i(TAG, "@buildBase64");
        String strConvertBitmapToBase64 = Utils.convertBitmapToBase64(bitmap, compressionQuality);
        if (!StringUtil.isNullOrEmpty(strConvertBitmapToBase64)) {
            return new ImageTypeBase64(strConvertBitmapToBase64);
        }
        LogFilter.m8459e(TAG, "@buildBase64, data is null");
        return null;
    }

    private static ImageTypeInterface buildByteString(Bitmap bitmap, int compressionQuality) {
        LogFilter.m8460i(TAG, "@buildByteString");
        ByteString byteStringConvertBitmapToByteString = Utils.convertBitmapToByteString(bitmap, compressionQuality);
        if (!StringUtil.isNullOrEmpty(byteStringConvertBitmapToByteString)) {
            return new ImageTypeByteString(byteStringConvertBitmapToByteString);
        }
        LogFilter.m8459e(TAG, "@buildByteString, data is null");
        return null;
    }

    public static ImageTypeInterface build(Bitmap bitmap, SCSAccessServer.REQUEST_DATA_TYPE dataType, int compressionQuality) {
        LogFilter.m8460i(TAG, "@build, dataType : " + dataType + ", compressionQuality : " + compressionQuality);
        if (dataType == SCSAccessServer.REQUEST_DATA_TYPE.BASE64) {
            return buildBase64(bitmap, compressionQuality);
        }
        if (dataType == SCSAccessServer.REQUEST_DATA_TYPE.BYTE_STRING) {
            return buildByteString(bitmap, compressionQuality);
        }
        LogFilter.m8459e(TAG, "@build, not supported type " + dataType);
        return null;
    }

    public static ImageTypeInterface build(Image image, SCSAccessServer.REQUEST_DATA_TYPE dataType) {
        LogFilter.m8460i(TAG, "@build, dataType : " + dataType);
        if (dataType == SCSAccessServer.REQUEST_DATA_TYPE.BASE64) {
            return new ImageTypeBase64(image.m10018S());
        }
        if (dataType == SCSAccessServer.REQUEST_DATA_TYPE.BYTE_STRING) {
            return new ImageTypeByteString(image.m10017R());
        }
        LogFilter.m8459e(TAG, "@build, not supported type " + dataType);
        return null;
    }
}
