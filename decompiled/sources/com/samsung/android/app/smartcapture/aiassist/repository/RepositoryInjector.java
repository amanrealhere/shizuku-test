package com.samsung.android.app.smartcapture.aiassist.repository;

import android.content.Context;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepositoryImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/repository/RepositoryInjector;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RepositoryInjector {
    static {
        new RepositoryInjector();
    }

    private RepositoryInjector() {
    }

    /* JADX INFO: renamed from: a */
    public static final ImageFileRepositoryImpl m6012a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        return new ImageFileRepositoryImpl(applicationContext);
    }
}
