package com.samsung.android.spen.pen;

import android.content.Context;
import android.content.pm.PackageManager;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.SsdkUnsupportedException;
import com.samsung.android.spen.SpenLoader;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\n\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/spen/pen/Spen;", "", "<init>", "()V", "coreImpl", "Lcom/samsung/android/spen/pen/ICoreSpen;", ScpmApiContract.Method.INITIALIZE, "", "context", "Landroid/content/Context;", "maxCacheSize", "", "runtime", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class Spen {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ICoreSpen coreImpl;

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/spen/pen/Spen$Companion;", "", "<init>", "()V", "trimCache", "", "context", "Landroid/content/Context;", "maxCacheSize", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void trimCache(Context context, int maxCacheSize) {
            if (context == null) {
                return;
            }
            SpenLoader spenLoader = SpenLoader.INSTANCE;
            spenLoader.ensureCoreRuntime(context);
            ICoreSpen iCoreSpenCreateSpen = spenLoader.createSpen();
            if (iCoreSpenCreateSpen != null) {
                iCoreSpenCreateSpen.trimCache(context, maxCacheSize);
            }
        }

        private Companion() {
        }
    }

    private final ICoreSpen runtime() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ICoreSpen iCoreSpen = this.coreImpl;
        if (iCoreSpen != null) {
            return iCoreSpen;
        }
        ICoreSpen iCoreSpenCreateSpen = SpenLoader.INSTANCE.createSpen();
        if (iCoreSpenCreateSpen == null) {
            return null;
        }
        this.coreImpl = iCoreSpenCreateSpen;
        return iCoreSpenCreateSpen;
    }

    public static final void trimCache(Context context, int i11) {
        INSTANCE.trimCache(context, i11);
    }

    public final void initialize(Context context) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, SsdkUnsupportedException {
        if (context == null) {
            throw new IllegalArgumentException("context is invalid.");
        }
        SpenLoader.INSTANCE.requireCoreRuntime$SPenApi_release(context);
        ICoreSpen iCoreSpenRuntime = runtime();
        if (iCoreSpenRuntime != null) {
            iCoreSpenRuntime.initialize(context);
        }
    }

    public final void initialize(Context context, int maxCacheSize) throws SsdkUnsupportedException {
        if (context != null) {
            SpenLoader.INSTANCE.requireCoreRuntime$SPenApi_release(context);
            ICoreSpen iCoreSpenRuntime = runtime();
            if (iCoreSpenRuntime != null) {
                iCoreSpenRuntime.initialize(context, maxCacheSize);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("context is invalid.");
    }
}
