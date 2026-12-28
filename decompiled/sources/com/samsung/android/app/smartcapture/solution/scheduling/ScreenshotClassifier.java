package com.samsung.android.app.smartcapture.solution.scheduling;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.PowerManager;
import android.provider.Settings;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.FileLogger;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngineExtKt;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7341x;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12417gd;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/scheduling/ScreenshotClassifier;", "", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenshotClassifier {

    /* JADX INFO: renamed from: a */
    public final Context f16957a;

    /* JADX INFO: renamed from: b */
    public final FileLogger f16958b;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/scheduling/ScreenshotClassifier$Companion;", "", "<init>", "()V", "TAG", "", "TEMPERATURE_THRESHOLD", "", "SEC_MEDIA_URI", "SEC_MEDIA_FILE", "DEFAULT_SCREENSHOT_PREFIX", "DEFAULT_SCREENSHOT_SAVE_PATH", "URI_SCREENSHOT_FOLDER_PICKER", "COLUMN_MEDIA_ID", "COLUMN_SEF_FILE_TYPES", "CLASSIFIED_IDS", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public ScreenshotClassifier(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f16957a = context;
        this.f16958b = Logger.Companion.m6512a(Logger.f13199a, context, "ScreenshotClassifier");
    }

    /* JADX INFO: renamed from: a */
    public static void m8035a(ScreenshotClassifier screenshotClassifier, boolean z9, boolean z11, long j11, int i11, int i12) {
        long j12 = (i12 & 8) != 0 ? Long.MAX_VALUE : j11;
        synchronized (screenshotClassifier) {
            try {
                screenshotClassifier.f16958b.mo6511c("classify, skipIsEnabled: " + z9 + ", skipDelay: " + z11 + ", reClassify: false, limitTime: " + j12 + ", limitCount: " + i11, new Object[0]);
                ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(screenshotClassifier.m8038c(screenshotClassifier.f16957a));
                ArrayList arrayListM8039d = screenshotClassifier.m8039d(screenshotClassifier.f16957a, arrayListM15766x0, false, i11);
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i13 = 0;
                for (Object obj : arrayListM8039d) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                    long jLongValue = ((Number) obj).longValue();
                    screenshotClassifier.f16958b.mo6511c("classify, mediaId: " + jLongValue, new Object[0]);
                    if (z9 || screenshotClassifier.m8040e(screenshotClassifier.f16957a)) {
                        boolean z12 = System.currentTimeMillis() - jCurrentTimeMillis <= j12;
                        boolean z13 = z12;
                        screenshotClassifier.f16958b.mo6511c("isTimeIn " + z12, new Object[0]);
                        if (z13) {
                            Context context = screenshotClassifier.f16957a;
                            Uri uri = Uri.parse("content://media/external/images/media/" + jLongValue);
                            ScreenAiEngine screenAiEngine = ScreenAiEngine.f16395a;
                            screenAiEngine.getClass();
                            ScreenAiEngine.m7819d(context);
                            ScreenAiEngineExtKt.m7823c(screenAiEngine, context, uri, ScreenAiEngineExtKt.m7821a(screenAiEngine, context, uri, null, false));
                            arrayListM15766x0.add(Long.valueOf(jLongValue));
                            m8036f(screenshotClassifier.f16957a, arrayListM15766x0);
                            if (!z11) {
                                screenshotClassifier.m8037b();
                            }
                        }
                    }
                    screenshotClassifier.f16958b.mo6511c("classify, mediaId: " + jLongValue + " done", new Object[0]);
                    String it = i14 + "/" + arrayListM8039d.size() + " (id: " + jLongValue + ")";
                    AbstractC6405j.m14278f(it, "it");
                    i13 = i14;
                }
                screenshotClassifier.f16958b.mo6511c("classify, duration: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", new Object[0]);
                screenshotClassifier.f16958b.m6498h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m8036f(Context context, ArrayList arrayList) {
        AbstractC6405j.m14278f(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("ScreenshotClassifier", 0);
        AbstractC6405j.m14275c(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(String.valueOf(((Number) it.next()).longValue()));
        }
        editorEdit.putStringSet("classified_ids", AbstractC7332o.m15711A0(arrayList2));
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: b */
    public final void m8037b() throws InterruptedException {
        Thread.sleep(TimeUnit.SECONDS.toMillis(30L));
        for (int i11 = 0; i11 < 7; i11++) {
            Float fM6276A = DeviceUtils.m6276A();
            if (fM6276A.floatValue() < 40.0f) {
                return;
            }
            this.f16958b.mo6511c("delay by temperature " + fM6276A, new Object[0]);
            Thread.sleep(TimeUnit.SECONDS.toMillis(10L));
        }
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m8038c(Context context) {
        AbstractC6405j.m14278f(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("ScreenshotClassifier", 0);
        Set<String> set = C7341x.f30923a;
        Set<String> stringSet = sharedPreferences.getStringSet("classified_ids", set);
        if (stringSet != null) {
            set = stringSet;
        }
        this.f16958b.mo6511c(AbstractC8471a.m17545f(set.size(), "getClassifiedList size "), new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (String str : set) {
            AbstractC6405j.m14275c(str);
            Long lM21696q = AbstractC12172v.m21696q(str);
            if (lM21696q != null) {
                arrayList.add(lM21696q);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m8039d(Context context, ArrayList arrayList, boolean z9, int i11) throws IOException {
        AbstractC6405j.m14278f(context, "context");
        ArrayList arrayList2 = new ArrayList();
        Uri uri = Uri.parse("content://secmedia/media/");
        String[] strArr = {"_id", "media_id"};
        String string = Settings.System.getString(context.getContentResolver(), "screenshot_current_save_dir");
        if (string == null) {
            string = "external_primary:DCIM/Screenshots/";
        }
        Cursor cursorQuery = context.getContentResolver().query(uri, strArr, "(relative_path LIKE ? OR relative_path LIKE ? OR sef_file_types LIKE ?)", new String[]{AbstractC2834b.m8493j("%%", AbstractC12165o.m21655J(string, "external_primary:"), "%%"), AbstractC2834b.m8493j("%%", AbstractC12165o.m21655J("external_primary:DCIM/Screenshots/", "external_primary:"), "%%"), "%%3153%%"}, "media_id DESC");
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() != 0) {
                    int columnIndex = cursorQuery.getColumnIndex("media_id");
                    while (cursorQuery.moveToNext()) {
                        long j11 = cursorQuery.getLong(columnIndex);
                        if (z9 || !arrayList.contains(Long.valueOf(j11))) {
                            arrayList2.add(Long.valueOf(j11));
                        }
                        if (arrayList2.size() >= i11) {
                            break;
                        }
                    }
                }
                cursorQuery.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(cursorQuery, th2);
                    throw th3;
                }
            }
        }
        this.f16958b.mo6511c(AbstractC8471a.m17545f(arrayList2.size(), "getNotClassifiedList size "), new Object[0]);
        return arrayList2;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8040e(Context context) {
        Object systemService = context.getSystemService("power");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        boolean zIsInteractive = ((PowerManager) systemService).isInteractive();
        FileLogger fileLogger = this.f16958b;
        if (zIsInteractive) {
            fileLogger.mo6511c("isEnabled false, interactive mode", new Object[0]);
            return false;
        }
        if (DeviceUtils.m6276A().floatValue() < 40.0f) {
            return true;
        }
        fileLogger.mo6511c("isEnabled false, high temperature", new Object[0]);
        return false;
    }
}
