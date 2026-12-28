package com.samsung.android.app.smartcapture.baseutil.scrollcapture.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.ArrayList;
import java.util.Iterator;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public class GlobalScreenshotFileManager {

    /* JADX INFO: renamed from: d */
    public static GlobalScreenshotFileManager f13361d;

    /* JADX INFO: renamed from: a */
    public final ArrayList f13362a;

    /* JADX INFO: renamed from: b */
    public final Context f13363b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f13364c;

    public interface StateChangeListener {
        /* JADX INFO: renamed from: a */
        void mo6615a(ScreenshotFileState screenshotFileState, ScreenshotFileState screenshotFileState2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d5 A[SYNTHETIC] */
    public GlobalScreenshotFileManager(Context context) {
        ScreenshotFileState screenshotFileState;
        ArrayList arrayList = new ArrayList();
        this.f13362a = arrayList;
        this.f13364c = new ArrayList();
        Context applicationContext = context.getApplicationContext();
        this.f13363b = applicationContext;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("global_screenshot_file_state", 0);
        String string = sharedPreferences.getString("fileState", null);
        int i11 = sharedPreferences.getInt("global_screenshot_file_state_version", 2);
        if (i11 != 2) {
            Log.m6501a("GlobalScreenshotFileManager", "loadState : Preference version has changed. SavedVer=" + i11 + " / AppVer=2");
            arrayList.clear();
            m6611f();
            return;
        }
        arrayList.clear();
        if (string != null) {
            String[] strArrSplit = string.split(";");
            Log.m6501a("GlobalScreenshotFileManager", "loadState : " + strArrSplit.length + " items available");
            int length = strArrSplit.length;
            for (int i12 = 0; i12 < length; i12++) {
                String str = strArrSplit[i12];
                Log.m6501a("GlobalScreenshotFileManager", "loadState : " + str);
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit2 = str.split("\t");
                    if (strArrSplit2.length < 5) {
                        Log.m6502b("GlobalScreenshotFileManager", "createFromString : Too few fields! field = ".concat(str));
                    } else {
                        try {
                            screenshotFileState = new ScreenshotFileState(Long.parseLong(strArrSplit2[0]), strArrSplit2[1]);
                            screenshotFileState.f13367c = "true".equals(strArrSplit2[2]);
                            screenshotFileState.f13369e = "true".equals(strArrSplit2[3]);
                            screenshotFileState.f13368d = "true".equals(strArrSplit2[4]);
                        } catch (NumberFormatException unused) {
                            Log.m6502b("GlobalScreenshotFileManager", "createFromString : Invalid number format");
                            screenshotFileState = null;
                        }
                        if (screenshotFileState != null) {
                            arrayList.add(screenshotFileState);
                        }
                    }
                    screenshotFileState = null;
                    if (screenshotFileState != null) {
                        arrayList.add(screenshotFileState);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static GlobalScreenshotFileManager m6606d(Context context) {
        if (f13361d == null) {
            f13361d = new GlobalScreenshotFileManager(context);
        }
        return f13361d;
    }

    /* JADX INFO: renamed from: a */
    public final void m6607a(Context context, long j11) {
        ScreenshotFileState screenshotFileStateM6609c = m6609c(j11);
        if (screenshotFileStateM6609c == null) {
            Log.m6502b("GlobalScreenshotFileManager", "deleteFile : Could not find file state. TrId = " + j11);
            return;
        }
        String str = screenshotFileStateM6609c.f13366b;
        if (str == null) {
            Log.m6502b("GlobalScreenshotFileManager", "deleteFile : Filename is not given");
        } else if (screenshotFileStateM6609c.f13369e) {
            FileUtils.m6407i(context, str);
        } else {
            Log.m6502b("GlobalScreenshotFileManager", "deleteFile : File writing is not completed. File=".concat(str));
        }
    }

    /* JADX INFO: renamed from: b */
    public final ScreenshotFileState m6608b(long j11) {
        ScreenshotFileState screenshotFileStateM6609c = m6609c(j11);
        if (screenshotFileStateM6609c != null) {
            return new ScreenshotFileState(screenshotFileStateM6609c);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final ScreenshotFileState m6609c(long j11) {
        for (ScreenshotFileState screenshotFileState : this.f13362a) {
            if (j11 == screenshotFileState.f13365a) {
                return screenshotFileState;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m6610e(StateChangeListener stateChangeListener) {
        ArrayList arrayList = this.f13364c;
        if (arrayList.contains(stateChangeListener)) {
            Log.m6502b("GlobalScreenshotFileManager", "registerStateChangeListener : Already registered listener - " + stateChangeListener);
        } else {
            arrayList.add(stateChangeListener);
            Log.m6501a("GlobalScreenshotFileManager", "registerStateChangeListener : Registered listener count=" + arrayList.size());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m6611f() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<ScreenshotFileState> arrayList = this.f13362a;
        for (ScreenshotFileState screenshotFileState : arrayList) {
            sb2.append(String.format("%d\t%s\t%s\t%s\t%s", Long.valueOf(screenshotFileState.f13365a), screenshotFileState.f13366b, Boolean.valueOf(screenshotFileState.f13367c), Boolean.valueOf(screenshotFileState.f13369e), Boolean.valueOf(screenshotFileState.f13368d)));
            sb2.append(";");
        }
        SharedPreferences.Editor editorEdit = this.f13363b.getSharedPreferences("global_screenshot_file_state", 0).edit();
        editorEdit.putInt("global_screenshot_file_state_version", 2);
        editorEdit.putString("fileState", sb2.toString());
        editorEdit.apply();
        Log.m6501a("GlobalScreenshotFileManager", "saveState : " + arrayList.size() + " items are saved");
    }

    /* JADX INFO: renamed from: g */
    public final void m6612g(StateChangeListener stateChangeListener) {
        ArrayList arrayList = this.f13364c;
        if (arrayList.contains(stateChangeListener)) {
            arrayList.remove(stateChangeListener);
            return;
        }
        Log.m6502b("GlobalScreenshotFileManager", "registerStateChangeListener : Not registered listener. listener = " + stateChangeListener);
    }

    /* JADX INFO: renamed from: h */
    public final void m6613h(ScreenshotFileState screenshotFileState) {
        long j11 = screenshotFileState.f13365a;
        ScreenshotFileState screenshotFileStateM6609c = m6609c(j11);
        if (screenshotFileStateM6609c == null) {
            Log.m6502b("GlobalScreenshotFileManager", "updateFileState : stateToUpdate is not in table. TrId= " + j11 + " / File = " + screenshotFileState.f13366b);
            return;
        }
        ScreenshotFileState screenshotFileState2 = new ScreenshotFileState(screenshotFileStateM6609c);
        ScreenshotFileState screenshotFileState3 = new ScreenshotFileState(screenshotFileState);
        screenshotFileStateM6609c.m6614a(screenshotFileState);
        m6611f();
        Iterator it = this.f13364c.iterator();
        while (it.hasNext()) {
            ((StateChangeListener) it.next()).mo6615a(screenshotFileState2, screenshotFileState3);
        }
    }

    public static class ScreenshotFileState {

        /* JADX INFO: renamed from: a */
        public final long f13365a;

        /* JADX INFO: renamed from: b */
        public String f13366b;

        /* JADX INFO: renamed from: c */
        public boolean f13367c = false;

        /* JADX INFO: renamed from: d */
        public boolean f13368d = false;

        /* JADX INFO: renamed from: e */
        public boolean f13369e = false;

        public ScreenshotFileState(ScreenshotFileState screenshotFileState) {
            this.f13365a = screenshotFileState.f13365a;
            m6614a(screenshotFileState);
        }

        /* JADX INFO: renamed from: a */
        public final void m6614a(ScreenshotFileState screenshotFileState) {
            long j11 = screenshotFileState.f13365a;
            long j12 = this.f13365a;
            if (j12 != j11) {
                StringBuilder sbM169u = AbstractC0073a.m169u(j12, "copyFrom : Transaciton ID is different!", " / ");
                sbM169u.append(j11);
                Log.m6502b("GlobalScreenshotFileManager", sbM169u.toString());
            } else {
                this.f13366b = screenshotFileState.f13366b;
                this.f13367c = screenshotFileState.f13367c;
                this.f13369e = screenshotFileState.f13369e;
                this.f13368d = screenshotFileState.f13368d;
            }
        }

        public ScreenshotFileState(long j11, String str) {
            this.f13365a = j11;
            this.f13366b = str;
        }
    }
}
