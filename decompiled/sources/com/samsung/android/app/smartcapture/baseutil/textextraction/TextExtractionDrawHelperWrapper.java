package com.samsung.android.app.smartcapture.baseutil.textextraction;

import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/textextraction/TextExtractionDrawHelperWrapper;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextExtractionDrawHelperWrapper {

    /* JADX INFO: renamed from: a */
    public Optional f13442a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f13443b;

    public TextExtractionDrawHelperWrapper() {
        Optional optionalEmpty = Optional.empty();
        AbstractC6405j.m14277e(optionalEmpty, "empty(...)");
        this.f13442a = optionalEmpty;
        Logger.f13199a.getClass();
        this.f13443b = Logger.Companion.m6513b("TextExtractionDrawHelper");
    }
}
