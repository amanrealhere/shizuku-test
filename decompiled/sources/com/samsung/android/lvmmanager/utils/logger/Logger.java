package com.samsung.android.lvmmanager.utils.logger;

import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.lvmmanager.utils.LogFilter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class Logger {
    private static final String TAG = "LVMLogger";
    private final Map<Long, Log> logs;

    public static class Holder {
        private static final Logger INSTANCE = new Logger();

        private Holder() {
        }
    }

    public static class Log {
        private Map<String, LogItemTemplate> logs = new LinkedHashMap();

        public LogItemTemplate getLogItem(String className) {
            return this.logs.getOrDefault(className, null);
        }

        public Map<String, LogItemTemplate> getLogs() {
            return this.logs;
        }

        public void put(LogItemTemplate logItem) {
            this.logs.put(logItem.getClass().getSimpleName(), logItem);
        }

        public void remove(LogItemTemplate logItem) {
            if (this.logs.containsKey(logItem.getClass().getSimpleName())) {
                this.logs.remove(logItem.getClass().getSimpleName());
            }
        }
    }

    public static Logger getInstance() {
        return Holder.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$print$1(StringBuilder sb2, String str, LogItemTemplate logItemTemplate) {
        logItemTemplate.build(sb2).append(System.lineSeparator());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Log lambda$put$0(Long l11) {
        return new Log();
    }

    public void clean() {
        Map<Long, Log> map = this.logs;
        if (map == null) {
            return;
        }
        map.clear();
    }

    public Log getLog(long logId) {
        return this.logs.get(Long.valueOf(logId));
    }

    public void print(long logId, boolean flush) {
        Log log = this.logs.get(Long.valueOf(logId));
        if (log == null) {
            LogFilter.m8460i(TAG, "No log found " + logId);
        } else {
            StringBuilder sb2 = new StringBuilder();
            log.getLogs().forEach(new C2829a(0, sb2));
            LogFilter.m8460i(TAG, sb2.toString());
            if (flush) {
                this.logs.remove(Long.valueOf(logId));
            }
        }
    }

    public void put(long logId, LogItemTemplate logItem) {
        this.logs.computeIfAbsent(Long.valueOf(logId), new C2824b(3)).put(logItem);
    }

    private Logger() {
        this.logs = new ConcurrentHashMap();
    }
}
