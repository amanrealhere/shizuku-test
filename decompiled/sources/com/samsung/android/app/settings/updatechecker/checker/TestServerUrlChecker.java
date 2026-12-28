package com.samsung.android.app.settings.updatechecker.checker;

import android.os.Environment;
import java.io.File;
import kotlin.Metadata;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/settings/updatechecker/checker/TestServerUrlChecker;", "", "<init>", "()V", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TestServerUrlChecker {

    /* JADX INFO: renamed from: a */
    public static final String f10116a;

    static {
        new TestServerUrlChecker();
        f10116a = AbstractC10177l0.m19442h(Environment.getExternalStorageDirectory().getPath(), File.separator, "Android/obb/go_to_andromeda.test");
    }

    private TestServerUrlChecker() {
    }
}
