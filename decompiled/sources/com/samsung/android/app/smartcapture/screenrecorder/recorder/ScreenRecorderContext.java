package com.samsung.android.app.smartcapture.screenrecorder.recorder;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class ScreenRecorderContext {

    /* JADX INFO: renamed from: a */
    public int f14246a;

    /* JADX INFO: renamed from: b */
    public Context f14247b;

    /* JADX INFO: renamed from: c */
    public Point f14248c;

    /* JADX INFO: renamed from: d */
    public int f14249d;

    /* JADX INFO: renamed from: e */
    public Uri f14250e;

    /* JADX INFO: renamed from: f */
    public int f14251f;

    /* JADX INFO: renamed from: g */
    public int f14252g;

    /* JADX INFO: renamed from: h */
    public boolean f14253h;

    /* JADX INFO: renamed from: i */
    public boolean f14254i;

    /* JADX INFO: renamed from: j */
    public long f14255j;

    /* JADX INFO: renamed from: k */
    public int f14256k;

    /* JADX INFO: renamed from: l */
    public boolean f14257l;

    /* JADX INFO: renamed from: m */
    public boolean f14258m;

    /* JADX INFO: renamed from: n */
    public RectF f14259n;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        public final Context f14260a;

        /* JADX INFO: renamed from: b */
        public boolean f14261b = false;

        /* JADX INFO: renamed from: c */
        public boolean f14262c = false;

        /* JADX INFO: renamed from: d */
        public int f14263d = 0;

        public Builder(Context context) {
            this.f14260a = context;
        }

        /* JADX INFO: renamed from: a */
        public final ScreenRecorderContext m7124a() {
            ScreenRecorderContext screenRecorderContext = new ScreenRecorderContext();
            screenRecorderContext.f14259n = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
            Context context = this.f14260a;
            screenRecorderContext.f14247b = context;
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            screenRecorderContext.f14251f = 1;
            screenRecorderContext.f14252g = 60;
            screenRecorderContext.f14255j = 200L;
            int rotation = windowManager.getDefaultDisplay().getRotation();
            screenRecorderContext.f14257l = this.f14261b;
            screenRecorderContext.f14258m = this.f14262c;
            ScreenRecorderSharePreference screenRecorderSharePreference = ScreenRecorderSharePreference.f14444c;
            int iIntValue = Integer.valueOf(screenRecorderSharePreference.m7191d(context, "video_quality", "1080")).intValue();
            screenRecorderContext.f14256k = iIntValue;
            int iM7199e = ScreenRecorderUtils.m7199e(context, iIntValue);
            Log.m7178d("ScreenRecorderContext", "recordingResolution: " + screenRecorderContext.f14256k + "p");
            StringBuilder sb2 = new StringBuilder("rotation: ");
            sb2.append(rotation);
            Log.m7178d("ScreenRecorderContext", sb2.toString());
            int iM7190c = screenRecorderSharePreference.m7190c(context, 0, "pref_setting_bitrate");
            Log.m7175a("ScreenRecorderContext", "isBitrateAuto : bitrate = " + iM7190c);
            if (iM7190c == 0) {
                screenRecorderContext.f14249d = Math.round(screenRecorderContext.f14256k * iM7199e * 8.25f);
                Log.m7178d("ScreenRecorderContext", "auto bitrate");
            } else {
                int iM7190c2 = screenRecorderSharePreference.m7190c(context, 0, "pref_setting_bitrate");
                Log.m7175a("ScreenRecorderContext", "getBitrate : bitrate = " + iM7190c2);
                screenRecorderContext.f14249d = iM7190c2;
            }
            Log.m7178d("ScreenRecorderContext", "bitrate:" + screenRecorderContext.f14249d);
            if (context.getResources().getConfiguration().orientation == 1) {
                screenRecorderContext.f14248c = new Point(screenRecorderContext.f14256k, iM7199e);
            } else {
                screenRecorderContext.f14248c = new Point(iM7199e, screenRecorderContext.f14256k);
            }
            Log.m7178d("ScreenRecorderContext", "screenSize:" + screenRecorderContext.f14248c);
            int i11 = this.f14263d;
            Log.m7178d("ScreenRecorderContext", "AudioOption:" + i11);
            if (i11 == 0) {
                screenRecorderContext.f14253h = false;
                screenRecorderContext.f14254i = false;
            } else if (i11 == 2) {
                screenRecorderContext.f14253h = false;
                screenRecorderContext.f14254i = true;
            } else if (i11 == 4) {
                screenRecorderContext.f14253h = true;
                screenRecorderContext.f14254i = true;
            }
            MediaSaveUtil.MediaSaveInfo mediaSaveInfo = new MediaSaveUtil.MediaSaveInfo(MediaSaveUtil.m6419b(context));
            Uri contentUri = MediaStore.Video.Media.getContentUri(mediaSaveInfo.f13106a.toLowerCase());
            ContentValues contentValues = new ContentValues();
            contentValues.put(IParameterKey.MIME_TYPE, "video/mp4");
            contentValues.put("is_pending", (Integer) 1);
            String str = mediaSaveInfo.f13107b;
            if (str.isEmpty()) {
                str = File.separator;
            }
            contentValues.put("relative_path", str);
            screenRecorderContext.f14250e = context.getContentResolver().insert(contentUri, contentValues);
            return screenRecorderContext;
        }
    }
}
