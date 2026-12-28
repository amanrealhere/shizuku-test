package com.samsung.android.app.sdk.deepsky.textextraction.util;

import android.content.Context;
import android.provider.Settings;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/TaskBarUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/util/TaskBarUtils$TaskBarMode;", "isTaskBarAvailable", "(Landroid/content/Context;)Lcom/samsung/android/app/sdk/deepsky/textextraction/util/TaskBarUtils$TaskBarMode;", "", "getTaskBarCurrentSize", "(Landroid/content/Context;)I", "TaskBarMode", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TaskBarUtils {
    public static final TaskBarUtils INSTANCE = new TaskBarUtils();

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/TaskBarUtils$TaskBarMode;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Full", "Semi", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public enum TaskBarMode {
        None,
        Full,
        Semi;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
    }

    private TaskBarUtils() {
    }

    public final int getTaskBarCurrentSize(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return Settings.Global.getInt(context.getContentResolver(), "task_bar_current_size", 0);
    }

    public final TaskBarMode isTaskBarAvailable(Context context) {
        AbstractC6405j.m14278f(context, "context");
        int i11 = Settings.Global.getInt(context.getContentResolver(), "sem_task_bar_available", 0);
        if (i11 != 1) {
            return i11 != 2 ? TaskBarMode.None : TaskBarMode.Semi;
        }
        return TaskBarMode.Full;
    }
}
