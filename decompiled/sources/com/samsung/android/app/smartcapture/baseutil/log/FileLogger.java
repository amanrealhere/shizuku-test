package com.samsung.android.app.smartcapture.baseutil.log;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import ck.C1706a;
import com.samsung.android.app.smartcapture.baseutil.log.FileLogger;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.C7339v;
import p083d4.C3903p0;
import p522w9.AbstractC11248pe;
import p534wx.C11553a;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12417gd;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/log/FileLogger;", "Lcom/samsung/android/app/smartcapture/baseutil/log/LoggerBase;", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FileLogger extends LoggerBase {

    /* JADX INFO: renamed from: l */
    public static final Companion f13185l = new Companion(0);

    /* JADX INFO: renamed from: d */
    public final Context f13186d;

    /* JADX INFO: renamed from: e */
    public final int f13187e;

    /* JADX INFO: renamed from: f */
    public final ConcurrentLinkedQueue f13188f;

    /* JADX INFO: renamed from: g */
    public final ReentrantReadWriteLock f13189g;

    /* JADX INFO: renamed from: h */
    public final C6866o f13190h;

    /* JADX INFO: renamed from: i */
    public final C6866o f13191i;

    /* JADX INFO: renamed from: j */
    public String f13192j;

    /* JADX INFO: renamed from: k */
    public String f13193k;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/log/FileLogger$Companion;", "", "<init>", "()V", "", "LOG_DIR_NAME", "Ljava/lang/String;", "", "DEFAULT_BUFFER_SIZE", "I", "DEFAULT_DAYS_TO_KEEP", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public FileLogger(Context context, int i11, String str) {
        super(i11, str);
        this.f13186d = context;
        this.f13187e = 100;
        this.f13188f = new ConcurrentLinkedQueue();
        this.f13189g = new ReentrantReadWriteLock();
        final int i12 = 0;
        this.f13190h = AbstractC11248pe.m20529b(new Function0(this) { // from class: vi.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FileLogger f42929b;

            {
                this.f42929b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo;
                String str2;
                int i13 = i12;
                FileLogger fileLogger = this.f42929b;
                switch (i13) {
                    case 0:
                        FileLogger.Companion companion = FileLogger.f13185l;
                        File file = new File(fileLogger.f13186d.getFilesDir(), "smartcapture_file_logs");
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        return file;
                    default:
                        FileLogger.Companion companion2 = FileLogger.f13185l;
                        try {
                            int iMyPid = Process.myPid();
                            Object systemService = fileLogger.f13186d.getSystemService("activity");
                            Object obj = null;
                            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                                for (Object obj2 : runningAppProcesses) {
                                    if (((ActivityManager.RunningAppProcessInfo) obj2).pid == iMyPid) {
                                        obj = obj2;
                                        runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                                        if (runningAppProcessInfo != null && (str2 = runningAppProcessInfo.processName) != null) {
                                            String strM21665T = AbstractC12165o.m21665T(':', str2, str2);
                                            return AbstractC12165o.m21665T('.', strM21665T, strM21665T);
                                        }
                                    }
                                }
                                runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                                if (runningAppProcessInfo != null) {
                                    String strM21665T2 = AbstractC12165o.m21665T(':', str2, str2);
                                    return AbstractC12165o.m21665T('.', strM21665T2, strM21665T2);
                                }
                            }
                            return "process_" + iMyPid;
                        } catch (Exception unused) {
                            return AbstractC8471a.m17545f(Process.myPid(), "process_");
                        }
                }
            }
        });
        final int i13 = 1;
        this.f13191i = AbstractC11248pe.m20529b(new Function0(this) { // from class: vi.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FileLogger f42929b;

            {
                this.f42929b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo;
                String str2;
                int i14 = i13;
                FileLogger fileLogger = this.f42929b;
                switch (i14) {
                    case 0:
                        FileLogger.Companion companion = FileLogger.f13185l;
                        File file = new File(fileLogger.f13186d.getFilesDir(), "smartcapture_file_logs");
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        return file;
                    default:
                        FileLogger.Companion companion2 = FileLogger.f13185l;
                        try {
                            int iMyPid = Process.myPid();
                            Object systemService = fileLogger.f13186d.getSystemService("activity");
                            Object obj = null;
                            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                                for (Object obj2 : runningAppProcesses) {
                                    if (((ActivityManager.RunningAppProcessInfo) obj2).pid == iMyPid) {
                                        obj = obj2;
                                        runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                                        if (runningAppProcessInfo != null && (str2 = runningAppProcessInfo.processName) != null) {
                                            String strM21665T2 = AbstractC12165o.m21665T(':', str2, str2);
                                            return AbstractC12165o.m21665T('.', strM21665T2, strM21665T2);
                                        }
                                    }
                                }
                                runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                                if (runningAppProcessInfo != null) {
                                    String strM21665T3 = AbstractC12165o.m21665T(':', str2, str2);
                                    return AbstractC12165o.m21665T('.', strM21665T3, strM21665T3);
                                }
                            }
                            return "process_" + iMyPid;
                        } catch (Exception unused) {
                            return AbstractC8471a.m17545f(Process.myPid(), "process_");
                        }
                }
            }
        });
        this.f13192j = "";
        this.f13193k = "";
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.log.LoggerBase
    /* JADX INFO: renamed from: f */
    public final void mo6496f(int i11, Exception exc, String msg) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f13188f;
        AbstractC6405j.m14278f(msg, "msg");
        LogEntry logEntry = new LogEntry(System.currentTimeMillis(), i11, this.f13205c, msg, exc);
        ReentrantReadWriteLock reentrantReadWriteLock = this.f13189g;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i12 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i13 = 0; i13 < readHoldCount; i13++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            concurrentLinkedQueue.offer(logEntry);
            if (concurrentLinkedQueue.size() >= this.f13187e) {
                m6499i();
            }
            while (i12 < readHoldCount) {
                lock.lock();
                i12++;
            }
            writeLock.unlock();
            if (i11 == 1) {
                android.util.Log.e("SmartCapture", msg, exc);
                return;
            }
            if (i11 == 2) {
                android.util.Log.w("SmartCapture", msg, exc);
            } else if (i11 == 3) {
                android.util.Log.i("SmartCapture", msg, exc);
            } else {
                if (i11 != 4) {
                    return;
                }
                android.util.Log.d("SmartCapture", msg, exc);
            }
        } catch (Throwable th2) {
            while (i12 < readHoldCount) {
                lock.lock();
                i12++;
            }
            writeLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6497g() {
        ReentrantReadWriteLock.ReadLock lock = this.f13189g.readLock();
        lock.lock();
        try {
            try {
                File[] fileArrListFiles = ((File) this.f13190h.getValue()).listFiles(new C1706a(4));
                List listM15681O = fileArrListFiles != null ? AbstractC7329l.m15681O(fileArrListFiles) : C7339v.f30921a;
                if (listM15681O.isEmpty()) {
                    android.util.Log.i("SmartCapture", "FileLogger: No log files found");
                    lock.unlock();
                    return;
                }
                android.util.Log.i("SmartCapture", "FileLogger: ========== LOG DUMP START ==========");
                android.util.Log.i("SmartCapture", "FileLogger: Found " + listM15681O.size() + " log file(s)");
                for (File file : AbstractC7332o.m15754p0(listM15681O, new Comparator() { // from class: com.samsung.android.app.smartcapture.baseutil.log.FileLogger$dumpAllLogs$lambda$0$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return AbstractC11726g0.m21021b(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
                    }
                })) {
                    android.util.Log.i("SmartCapture", "FileLogger: --- File: " + file.getName() + " ---");
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), AbstractC12151a.f46090a), SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
                        try {
                            Iterator it = new C11553a(new C3903p0(7, bufferedReader)).iterator();
                            while (it.hasNext()) {
                                android.util.Log.i("SmartCapture", "FileLogger: " + ((String) it.next()));
                            }
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                AbstractC12417gd.m21935a(bufferedReader, th2);
                                throw th3;
                            }
                        }
                    } catch (Exception e2) {
                        android.util.Log.e("SmartCapture", "FileLogger: Failed to read file " + file.getName(), e2);
                    }
                }
                android.util.Log.i("SmartCapture", "FileLogger: ========== LOG DUMP END ==========");
                lock.unlock();
            } catch (Exception e11) {
                android.util.Log.e("SmartCapture", "FileLogger: Failed to dump logs", e11);
            }
        } catch (Throwable th4) {
            lock.unlock();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m6498h() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f13189g;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i11 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i12 = 0; i12 < readHoldCount; i12++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            m6499i();
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
        } finally {
            while (i11 < readHoldCount) {
                lock.lock();
                i11++;
            }
            writeLock.unlock();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6499i() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f13188f;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        try {
            String strM6500j = m6500j();
            File file = new File((File) this.f13190h.getValue(), strM6500j);
            boolean zExists = file.exists();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), AbstractC12151a.f46090a), SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
            if (!zExists) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    bufferedWriter.write("=== SmartCapture Log File ===\n");
                    bufferedWriter.write("Created: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(jCurrentTimeMillis)) + "\n");
                    bufferedWriter.write("Process: " + Process.myPid() + " (" + ((String) this.f13191i.getValue()) + ")\n");
                    bufferedWriter.write("================================\n\n");
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(bufferedWriter, th2);
                        throw th3;
                    }
                }
            }
            while (!concurrentLinkedQueue.isEmpty()) {
                LogEntry logEntry = (LogEntry) concurrentLinkedQueue.poll();
                if (logEntry != null) {
                    bufferedWriter.write(logEntry.m6508a());
                    bufferedWriter.write("\n");
                }
            }
            bufferedWriter.flush();
            bufferedWriter.close();
            android.util.Log.i("SmartCapture", "FileLogger: Flushed logs to " + strM6500j);
        } catch (Exception e2) {
            android.util.Log.e("SmartCapture", "FileLogger: Failed to flush logs to file", e2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final String m6500j() {
        String str = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        if (!AbstractC6405j.m14274b(this.f13193k, str)) {
            AbstractC6405j.m14275c(str);
            this.f13193k = str;
            this.f13192j = ((String) this.f13191i.getValue()) + "_smartcapture_log_" + str + ".txt";
        }
        return this.f13192j;
    }
}
