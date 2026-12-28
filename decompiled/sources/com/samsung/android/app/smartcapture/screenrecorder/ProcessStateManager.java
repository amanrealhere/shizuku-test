package com.samsung.android.app.smartcapture.screenrecorder;

import android.os.Binder;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/ProcessStateManager;", "", "<init>", "()V", "Companion", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ProcessStateManager {

    /* JADX INFO: renamed from: c */
    public static final Companion f13872c = new Companion(0);

    /* JADX INFO: renamed from: d */
    public static ProcessStateManager f13873d;

    /* JADX INFO: renamed from: a */
    public final Binder f13874a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f13875b;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/ProcessStateManager$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "Lcom/samsung/android/app/smartcapture/screenrecorder/ProcessStateManager;", "instance", "Lcom/samsung/android/app/smartcapture/screenrecorder/ProcessStateManager;", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ ProcessStateManager(int i11) {
        this();
    }

    private ProcessStateManager() {
        this.f13874a = new Binder();
        this.f13875b = new ArrayList();
    }
}
