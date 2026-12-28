package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TranslateListener;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/TranslateCapsuleCreator;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TranslateCapsuleCreator {

    /* JADX INFO: renamed from: a */
    public static final TranslateCapsuleCreator f10973a = new TranslateCapsuleCreator();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f10974b;

    /* JADX INFO: renamed from: c */
    public static WeakReference f10975c;

    /* JADX INFO: renamed from: d */
    public static TranslateListener f10976d;

    static {
        Logger.f13199a.getClass();
        f10974b = Logger.Companion.m6513b("TranslateCapsuleCreator");
    }

    private TranslateCapsuleCreator() {
    }

    /* JADX INFO: renamed from: a */
    public static Configuration.AiSelectConfiguration m5747a() {
        ConfigurationRepository.f12930a.getClass();
        Configuration.AiSelectConfiguration aiSelectConfigurationM6774O = ConfigurationRepository.m6266d().m6774O();
        AbstractC6405j.m14277e(aiSelectConfigurationM6774O, "getAiSelectConfiguration(...)");
        return aiSelectConfigurationM6774O;
    }
}
