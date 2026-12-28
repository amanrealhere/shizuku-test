package com.samsung.android.sdk.routines.p070v3.internal;

import android.icu.text.DateFormat;
import android.icu.text.SimpleDateFormat;
import android.icu.util.Calendar;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/internal/TimeHelper;", "", "", "timeInMillis", "", "getReadableTime", "(J)Ljava/lang/String;", "getSimpleReadableTime", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TimeHelper {
    public static final TimeHelper INSTANCE = new TimeHelper();

    public static final String getReadableTime(long timeInMillis) {
        if (timeInMillis < 0) {
            return "invalid time";
        }
        DateFormat dateTimeInstance = DateFormat.getDateTimeInstance();
        if (dateTimeInstance == null) {
            return ModelDownloader.MODEL_FEATURE_UNKNOWN;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timeInMillis);
        String str = dateTimeInstance.format(calendar);
        return str == null ? ModelDownloader.MODEL_FEATURE_UNKNOWN : str;
    }

    public static final String getSimpleReadableTime(long timeInMillis) {
        if (timeInMillis < 0) {
            return "invalid time";
        }
        String str = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").format(new Date(timeInMillis));
        return str == null ? ModelDownloader.MODEL_FEATURE_UNKNOWN : str;
    }
}
