package com.samsung.android.aidrawing.common.logging;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/logging/Logger;", "", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public interface Logger {

    /* JADX INFO: renamed from: a */
    public static final Companion f8663a = Companion.f8664a;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/logging/Logger$Companion;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f8664a = new Companion();

        /* JADX INFO: renamed from: b */
        public static final int f8665b = 4;

        /* JADX INFO: renamed from: c */
        public static final int f8666c = 3;

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public static LoggerBase m4849a(String str) {
            int i11 = f8666c;
            int i12 = f8665b;
            return i11 == 3 ? new HoneyLogger(i12, str) : new PrintLogger(i12, str);
        }
    }
}
