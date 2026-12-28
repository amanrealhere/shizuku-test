package com.samsung.android.app.smartcapture.baseutil.content;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.graphics.Rect;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.SpenGestureManagerServiceReflection;
import com.samsung.android.content.smartclip.SemSmartClipDataRepository;
import com.samsung.android.content.smartclip.SemSmartClipMetaTag;
import com.samsung.android.content.smartclip.SemSmartClipMetaTagArray;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.util.Iterator;
import java.util.Objects;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public abstract class SmartClipDataExtractor {

    /* JADX INFO: renamed from: a */
    public static final String[] f12925a = {"com.android.chrome", "com.sec.android.app.sbrowser", "com.sec.android.app.sbrowser.beta"};

    public static class WebData implements Parcelable {
        public static final Parcelable.Creator<WebData> CREATOR = new Parcelable.Creator<WebData>() { // from class: com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor.WebData.1
            @Override // android.os.Parcelable.Creator
            public final WebData createFromParcel(Parcel parcel) {
                WebData webData = new WebData();
                webData.f12926a = parcel.readString();
                webData.f12927b = parcel.readString();
                return webData;
            }

            @Override // android.os.Parcelable.Creator
            public final WebData[] newArray(int i11) {
                return new WebData[i11];
            }
        };

        /* JADX INFO: renamed from: a */
        public String f12926a;

        /* JADX INFO: renamed from: b */
        public String f12927b;

        public WebData(String str, String str2) {
            this.f12926a = str;
            this.f12927b = str2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.f12926a);
            parcel.writeString(this.f12927b);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Uri m6259a(Context context, Rect rect, IBinder iBinder) {
        int i11 = Rune.f13090u0 ? 4 : 1;
        int iCenterX = rect.centerX();
        int iCenterY = rect.centerY();
        SemSmartClipDataRepository semSmartClipDataRepositoryM6596h = new SpenGestureManagerServiceReflection().m6596h(context, new Rect(iCenterX, iCenterY, iCenterX + 1, iCenterY + 1), iBinder, i11);
        Uri uri = null;
        try {
            uri = Uri.parse(((SemSmartClipMetaTag) semSmartClipDataRepositoryM6596h.getMetaTag("image_uri").get(0)).getValue());
            String value = ((SemSmartClipMetaTag) semSmartClipDataRepositoryM6596h.getMetaTag(IParameterKey.SRC_WIDTH).get(0)).getValue();
            Objects.requireNonNull(value);
            int i12 = Integer.parseInt(value);
            String value2 = ((SemSmartClipMetaTag) semSmartClipDataRepositoryM6596h.getMetaTag(IParameterKey.SRC_HEIGHT).get(0)).getValue();
            Objects.requireNonNull(value2);
            int i13 = Integer.parseInt(value2);
            String value3 = ((SemSmartClipMetaTag) semSmartClipDataRepositoryM6596h.getMetaTag("error_code").get(0)).getValue();
            Objects.requireNonNull(value3);
            Log.m6504d("SmartClipDataExtractor", "getImageUriFromBrowser inputW=" + rect.width() + ", inputH=" + rect.height() + ", returnW=" + i12 + ", returnH=" + i13 + ", errorCode=" + Integer.parseInt(value3));
            return uri;
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "Failed to load uri from browser ", "SmartClipDataExtractor");
            return uri;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0082  */
    /* JADX INFO: renamed from: b */
    public static WebData m6260b(Context context, Rect rect, IBinder iBinder) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iCenterX = rect.centerX();
        int iCenterY = rect.centerY();
        SemSmartClipDataRepository semSmartClipDataRepositoryM6596h = new SpenGestureManagerServiceReflection().m6596h(context, new Rect(iCenterX, iCenterY, iCenterX + 1, iCenterY + 1), iBinder, 1);
        if (semSmartClipDataRepositoryM6596h == null) {
            Log.m6502b("SmartClipDataExtractor", "getWebData : Failed to extract the SmartClip data");
            return null;
        }
        Log.m6506f("SmartClipDataExtractor", "Repository package = " + semSmartClipDataRepositoryM6596h.getAppPackageName());
        WebData webDataM6261c = m6261c(semSmartClipDataRepositoryM6596h);
        StringBuilder sb2 = new StringBuilder("getWebData : Elapsed=");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append("ms / url=");
        if (webDataM6261c != null) {
            String str2 = webDataM6261c.f12926a;
            if (TextUtils.isEmpty(str2)) {
                str = "empty";
            } else {
                str = str2.substring(0, Math.min(str2.length(), 10)) + "...";
            }
        } else {
            str = "empty";
        }
        sb2.append(str);
        Log.m6501a("SmartClipDataExtractor", sb2.toString());
        return webDataM6261c;
    }

    /* JADX INFO: renamed from: c */
    public static WebData m6261c(SemSmartClipDataRepository semSmartClipDataRepository) {
        SemSmartClipMetaTagArray metaTag = semSmartClipDataRepository.getMetaTag("url");
        if (metaTag == null || metaTag.isEmpty()) {
            return null;
        }
        Iterator it = metaTag.iterator();
        while (it.hasNext()) {
            String value = ((SemSmartClipMetaTag) it.next()).getValue();
            if (value != null) {
                String lowerCase = value.toLowerCase();
                if (lowerCase.startsWith("http://") || lowerCase.startsWith("https://")) {
                    String appPackageName = semSmartClipDataRepository.getAppPackageName();
                    WebData webData = new WebData(value, appPackageName);
                    if (appPackageName == null) {
                        Log.m6502b("SmartClipDataExtractor", "isValidWebData : url or appPkgName is null");
                    } else {
                        String lowerCase2 = value.toLowerCase();
                        if (lowerCase2.startsWith("http://") || lowerCase2.startsWith("https://")) {
                            for (int i11 = 0; i11 < 3; i11++) {
                                if (f12925a[i11].equals(appPackageName)) {
                                    return webData;
                                }
                            }
                            Log.m6504d("SmartClipDataExtractor", "isValidWebData : Not white app : ".concat(appPackageName));
                        } else {
                            Log.m6502b("SmartClipDataExtractor", "isValidWebData : Not valid url : ".concat(value));
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static WebData m6262d(Context context, String str) {
        long jM6433c = MediaUtils.m6433c(context, str);
        Long lValueOf = Long.valueOf(jM6433c);
        WebData webData = null;
        if (jM6433c <= 0) {
            Log.m6504d("SmartClipDataExtractor", "getWebDataFromSecMediaProvider() MediaId is not available. id = " + lValueOf);
            return null;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://secmedia/images/media/" + lValueOf), new String[]{"captured_url", "captured_app"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        webData = new WebData(cursorQuery.getString(0), cursorQuery.getString(1));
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
            return webData;
        } catch (SQLException e2) {
            Log.m6502b("SmartClipDataExtractor", "Exception : " + e2);
            return null;
        }
    }
}
