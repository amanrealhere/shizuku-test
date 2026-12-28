package com.samsung.android.app.smartcapture.baseutil.memory;

import android.util.LruCache;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/memory/MemoryCache;", "T", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MemoryCache<T> {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f13240a;

    /* JADX INFO: renamed from: b */
    public final LruCache f13241b;

    public MemoryCache() {
        Logger.f13199a.getClass();
        this.f13240a = Logger.Companion.m6513b("MemoryCache");
        this.f13241b = new LruCache(SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
    }
}
