package com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader;

import android.os.SystemClock;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/IProgressive;", "", "startProgress", "", "getStartProgress", "()J", "setStartProgress", "(J)V", "setProgress", "", "progress", "", "initProgressByTime", "updateProgressByTime", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface IProgressive {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static void initProgressByTime(IProgressive iProgressive) {
            iProgressive.setStartProgress(SystemClock.elapsedRealtime());
        }

        public static void updateProgressByTime(IProgressive iProgressive) {
            iProgressive.setProgress((SystemClock.elapsedRealtime() - iProgressive.getStartProgress()) * 0.001f);
        }
    }

    long getStartProgress();

    void initProgressByTime();

    void setProgress(float progress);

    void setStartProgress(long j11);

    void updateProgressByTime();
}
