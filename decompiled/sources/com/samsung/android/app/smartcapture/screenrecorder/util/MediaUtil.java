package com.samsung.android.app.smartcapture.screenrecorder.util;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.view.Display;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SemWindowManagerWrapper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediaUtil {
    /* JADX INFO: renamed from: a */
    public static int m7181a(Context context, Uri uri) {
        try {
            return context.getContentResolver().delete(uri, null, null);
        } catch (IllegalArgumentException e2) {
            Log.m7177c("MediaUtil", "", e2);
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m7182b(Context context, Uri uri) {
        int columnIndex;
        if (uri != null) {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_data")) != -1) {
                        String string = cursorQuery.getString(columnIndex);
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th2) {
                    try {
                        cursorQuery.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static Point m7183c(Context context, int i11, int i12) {
        Point point;
        MediaCodecInfo.VideoCapabilities videoCapabilitiesM7184d = m7184d();
        if (videoCapabilitiesM7184d != null) {
            int i13 = (i11 / 2) * 2;
            int i14 = (i12 / 2) * 2;
            int iIntValue = ((Integer) (((Integer) videoCapabilitiesM7184d.getSupportedWidths().getUpper()).intValue() < ((Integer) videoCapabilitiesM7184d.getSupportedHeights().getUpper()).intValue() ? videoCapabilitiesM7184d.getSupportedWidths() : videoCapabilitiesM7184d.getSupportedHeights()).getUpper()).intValue();
            int iIntValue2 = ((Integer) (((Integer) videoCapabilitiesM7184d.getSupportedWidths().getLower()).intValue() < ((Integer) videoCapabilitiesM7184d.getSupportedHeights().getLower()).intValue() ? videoCapabilitiesM7184d.getSupportedWidths() : videoCapabilitiesM7184d.getSupportedHeights()).getLower()).intValue();
            int iIntValue3 = ((Integer) (((Integer) videoCapabilitiesM7184d.getSupportedHeights().getUpper()).intValue() > ((Integer) videoCapabilitiesM7184d.getSupportedWidths().getUpper()).intValue() ? videoCapabilitiesM7184d.getSupportedHeights() : videoCapabilitiesM7184d.getSupportedWidths()).getUpper()).intValue();
            int iIntValue4 = ((Integer) (((Integer) videoCapabilitiesM7184d.getSupportedHeights().getLower()).intValue() > ((Integer) videoCapabilitiesM7184d.getSupportedWidths().getLower()).intValue() ? videoCapabilitiesM7184d.getSupportedHeights() : videoCapabilitiesM7184d.getSupportedWidths()).getLower()).intValue();
            if (i11 < i12) {
                if (i13 > iIntValue) {
                    Log.m7178d("MediaUtil", "force set width as: " + iIntValue + "(supported maximum width)");
                    i13 = iIntValue;
                } else if (i13 < iIntValue2) {
                    Log.m7178d("MediaUtil", "force set width as: " + iIntValue2 + "(supported minimum width)");
                    i13 = iIntValue2;
                }
                if (i14 > iIntValue3) {
                    Log.m7178d("MediaUtil", "force set height as: " + iIntValue3 + "(supported maximum height)");
                    i14 = iIntValue3;
                } else if (i14 < iIntValue4) {
                    Log.m7178d("MediaUtil", "force set height as: " + iIntValue4 + "(supported minimum height)");
                    i14 = iIntValue4;
                }
            } else {
                if (i13 > iIntValue3) {
                    Log.m7178d("MediaUtil", "force set width as: " + iIntValue3 + "(supported maximum width)");
                    i13 = iIntValue3;
                } else if (i13 < iIntValue4) {
                    Log.m7178d("MediaUtil", "force set width as: " + iIntValue4 + "(supported minimum width)");
                    i13 = iIntValue4;
                }
                if (i14 > iIntValue) {
                    Log.m7178d("MediaUtil", "force set height as: " + iIntValue + "(supported maximum height)");
                    i14 = iIntValue;
                } else if (i14 < iIntValue2) {
                    Log.m7178d("MediaUtil", "force set height as: " + iIntValue2 + "(supported minimum height)");
                    i14 = iIntValue2;
                }
            }
            if (!ScreenRecorderUtils.m7200f() || context == null) {
                HashMap map = DeviceUtils.f12964a;
                point = new Point();
                SemWindowManagerWrapper.m6635a(point);
            } else {
                Display.Mode mode = DexUtils.m6353b(context, -1).getMode();
                point = new Point(mode.getPhysicalWidth(), mode.getPhysicalHeight());
            }
            if (i14 >= i13) {
                if (i14 != ScreenRecorderUtils.m7199e(context, i13)) {
                    i13 = (point.x * i14) / point.y;
                }
            } else if (i13 != ScreenRecorderUtils.m7199e(context, i14)) {
                i14 = (point.x * i13) / point.y;
            }
            Point point2 = new Point(i13, i14);
            i11 = (point2.x / 2) * 2;
            i12 = (point2.y / 2) * 2;
        }
        return new Point(i11, i12);
    }

    /* JADX INFO: renamed from: d */
    public static MediaCodecInfo.VideoCapabilities m7184d() {
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
            if (mediaCodecInfo.isEncoder()) {
                for (String str : mediaCodecInfo.getSupportedTypes()) {
                    if (str.equalsIgnoreCase("video/avc")) {
                        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                        if (videoCapabilities != null) {
                            Log.m7179e("MediaUtil", "BitrateRange = " + videoCapabilities.getBitrateRange());
                            Log.m7179e("MediaUtil", "FrameRate = " + videoCapabilities.getSupportedFrameRates());
                            Log.m7179e("MediaUtil", "SupportedHeights = " + videoCapabilities.getSupportedHeights());
                            Log.m7179e("MediaUtil", "SupportedWidths = " + videoCapabilities.getSupportedWidths());
                        }
                        return videoCapabilities;
                    }
                }
            }
        }
        return null;
    }
}
