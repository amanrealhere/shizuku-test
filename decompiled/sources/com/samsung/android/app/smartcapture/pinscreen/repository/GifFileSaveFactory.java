package com.samsung.android.app.smartcapture.pinscreen.repository;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.image.GifUtils;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.notification.SmartSelectNotification;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import com.samsung.android.app.smartcapture.pinscreen.model.FileSaveResponse;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;
import com.samsung.android.app.smartcapture.pinscreen.model.PinFileSaveTask;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.ToastHelper;
import com.samsung.android.app.smartcapture.pinscreen.util.ToastReason;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p220ij.RunnableC5679a;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/repository/GifFileSaveFactory;", "Lcom/samsung/android/app/smartcapture/pinscreen/model/PinFileSaveTask;", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GifFileSaveFactory implements PinFileSaveTask {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f13808d = 0;

    /* JADX INFO: renamed from: a */
    public final Context f13809a;

    /* JADX INFO: renamed from: b */
    public final PinData f13810b;

    /* JADX INFO: renamed from: c */
    public final PinLoggerImpl f13811c;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/repository/GifFileSaveFactory$Companion;", "", "<init>", "()V", "TAG", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public GifFileSaveFactory(Context context, PinData pinData) {
        AbstractC6405j.m14278f(context, "context");
        this.f13809a = context;
        this.f13810b = pinData;
        PinLogger.f13827a.getClass();
        this.f13811c = PinLogger.Companion.m6994a("GifFileSaveImpl");
    }

    @Override // com.samsung.android.app.smartcapture.pinscreen.model.PinFileSaveTask
    /* JADX INFO: renamed from: a */
    public final FileSaveResponse mo6988a() {
        PinData pinData = this.f13810b;
        String str = pinData.f13768a;
        Context context = this.f13809a;
        FileSaveResponse fileSaveResponse = new FileSaveResponse(false, "");
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath(), "GIF");
        if (!file.exists() && !file.mkdirs()) {
            return fileSaveResponse;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM6412n = FileUtils.m6412n(jCurrentTimeMillis, SmartCaptureConstants.f13410b, pinData.f13778k);
        String str2 = file.getPath() + File.separator + strM6412n + ".gif";
        String strM19441g = AbstractC10177l0.m19441g(strM6412n, ".gif");
        StringBuilder sbM17555p = AbstractC8471a.m17555p("imageFileName : ", strM6412n, ", imageFilePath : ", str2, ", mSavedFilePath : ");
        sbM17555p.append(str);
        PinLoggerImpl pinLoggerImpl = this.f13811c;
        pinLoggerImpl.mo6511c(sbM17555p.toString(), new Object[0]);
        Point pointM6462a = GifUtils.m6462a(str);
        try {
            FileUtils.m6400b(str, str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("_data", str2);
            contentValues.put("title", strM6412n);
            contentValues.put("_display_name", strM19441g);
            contentValues.put(IParameterKey.DATE_TAKEN, Long.valueOf(jCurrentTimeMillis));
            contentValues.put(IParameterKey.MIME_TYPE, "image/gif");
            contentValues.put(IParameterKey.SRC_WIDTH, Integer.valueOf(pointM6462a.x));
            contentValues.put(IParameterKey.SRC_HEIGHT, Integer.valueOf(pointM6462a.y));
            Uri uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            ImageUtils.m6466c(context, str2);
            C2paEmbedder.m6449e(context, str2, C2paProvenance.PIN, new RunnableC5679a(context.getApplicationContext(), str2, 0));
            ToastHelper toastHelper = ToastHelper.f13831a;
            ToastReason toastReason = ToastReason.GIF_SAVED;
            toastHelper.getClass();
            ToastHelper.m7000a(context, toastReason);
            new SmartSelectNotification(context).m6554d(ImageUtils.m6472i(str), MediaUtils.m6431a(str), str2);
            FileSaveResponse fileSaveResponse2 = new FileSaveResponse(true, str2);
            if (uriInsert != null) {
                return fileSaveResponse2;
            }
            try {
                pinLoggerImpl.mo6511c("imageUri is null", new Object[0]);
                return fileSaveResponse2;
            } catch (Exception e2) {
                e = e2;
                fileSaveResponse = fileSaveResponse2;
                pinLoggerImpl.mo6510b(e.toString(), new Object[0]);
                return fileSaveResponse;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }
}
