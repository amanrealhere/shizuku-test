package com.samsung.android.vexfwk.sdk.common;

import android.util.Log;
import androidx.core.util.Supplier;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.vexfwk.VexFwkJniLoader;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkProvider;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSession;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import p028b5.C1029k;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 &2\u00060\u0001j\u0002`\u0002:\u0002&'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0010*\u00028\u00002\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\nH\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0004R\"\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001e0\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR$\u0010%\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00178F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006("}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "usecase", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;", "getSession", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;", "Lkotlin/Function1;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest$Builder;", "", "onConfigureSession", ImageConst.ImageUpscaleConst.ARG_CREATE_SESSION, "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;Lkotlin/jvm/functions/Function1;)V", "T", "onConfigure", "configureWith", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "awaitConfiguration", ExtensionConst.VALUE_SCS_OP_CLOSE, "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase$State;", "kotlin.jvm.PlatformType", "stateAtomic", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/ConcurrentHashMap;", "sessionMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/CompletableFuture;", "configureFuture", "value", "getState", "()Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase$State;", "setState", "(Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase$State;)V", "state", "Companion", "State", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class VexFwkSdkBase implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkSdkBase";
    private final AtomicReference<State> stateAtomic = new AtomicReference<>(State.IDLE);
    private final ConcurrentHashMap<VexFwkUsecase, VexFwkSession> sessionMap = new ConcurrentHashMap<>();
    private AtomicReference<CompletableFuture<Unit>> configureFuture = new AtomicReference<>(null);

    @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J7\u0010\f\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\r0\u0011H\u0007¢\u0006\u0002\u0010\u0012R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "isAvailable", "", "usecase", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "getProperties", "T", "propertiesKey", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", EternalContract.ATTRIBUTE_DEFAULT_VALUE, "Landroidx/core/util/Supplier;", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;Landroidx/core/util/Supplier;)Ljava/lang/Object;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T> T getProperties(VexFwkUsecase usecase, VexFwkMetadataKey<T> propertiesKey, Supplier defaultValue) {
            Object objM20541a;
            AbstractC6405j.m14278f(usecase, "usecase");
            AbstractC6405j.m14278f(propertiesKey, "propertiesKey");
            AbstractC6405j.m14278f(defaultValue, "defaultValue");
            try {
                objM20541a = (T) VexFwkProvider.fetchProperties(usecase).get(propertiesKey);
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                Log.w(VexFwkSdkBase.TAG, "getProperties : failed to fetch properties, maybe this is not supported on the device : " + usecase, thM14262a);
            }
            if (objM20541a instanceof C6864m) {
                objM20541a = (T) null;
            }
            return objM20541a == null ? (T) defaultValue.get() : (T) objM20541a;
        }

        public final boolean isAvailable(VexFwkUsecase usecase) {
            AbstractC6405j.m14278f(usecase, "usecase");
            boolean zBooleanValue = ((Boolean) getProperties(usecase, VexFwkMetadataKey.PROPERTY_IS_AVAILABLE.INSTANCE, new C1029k(23))).booleanValue();
            Log.d(VexFwkSdkBase.TAG, "isAvailable : " + usecase + " -> " + zBooleanValue);
            return zBooleanValue;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase$State;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "CONFIGURING", "CONFIGURE_SUCCEEDED", "CONFIGURE_FAILED", "CLOSED", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum State {
        IDLE,
        CONFIGURING,
        CONFIGURE_SUCCEEDED,
        CONFIGURE_FAILED,
        CLOSED;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    static {
        VexFwkJniLoader.loadLibrary("common-jni.vexfwk.samsung");
        VexFwkJniLoader.loadLibrary("sdk-v2-jni.vexfwk.samsung");
    }

    public VexFwkSdkBase() {
        Log.i(TAG, "VexFwkSdk is created : version(1.0.55)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureWith$lambda$11(Object obj, Function1 onConfigure, VexFwkSdkBase this$0) {
        Object objM20541a;
        Unit unit = Unit.f28134a;
        AbstractC6405j.m14278f(onConfigure, "$onConfigure");
        AbstractC6405j.m14278f(this$0, "this$0");
        try {
            onConfigure.invoke(obj);
            objM20541a = unit;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (!(objM20541a instanceof C6864m)) {
            if (this$0.getState() == State.CONFIGURING) {
                this$0.setState(State.CONFIGURE_SUCCEEDED);
            }
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            Log.e(TAG, "configure failed", thM14262a);
            this$0.setState(State.CONFIGURE_FAILED);
        }
        AbstractC11267qe.m20542b(objM20541a);
        return unit;
    }

    public static final <T> T getProperties(VexFwkUsecase vexFwkUsecase, VexFwkMetadataKey<T> vexFwkMetadataKey, Supplier supplier) {
        return (T) INSTANCE.getProperties(vexFwkUsecase, vexFwkMetadataKey, supplier);
    }

    public static final boolean isAvailable(VexFwkUsecase vexFwkUsecase) {
        return INSTANCE.isAvailable(vexFwkUsecase);
    }

    private final void setState(State state) {
        this.stateAtomic.set(state);
    }

    public final void awaitConfiguration() {
        Object objM20541a;
        CompletableFuture<Unit> completableFuture = this.configureFuture.get();
        if (completableFuture != null) {
            try {
                completableFuture.get();
                objM20541a = Unit.f28134a;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            if (Result.m14262a(objM20541a) != null) {
                Log.e(TAG, "Failed to await configuration");
                setState(State.CONFIGURE_FAILED);
            }
            this.configureFuture.set(null);
        }
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        try {
            Log.d(TAG, "close E");
            if ((getState() != State.IDLE) & (getState() != State.CLOSED)) {
                awaitConfiguration();
                Collection<VexFwkSession> collectionValues = this.sessionMap.values();
                AbstractC6405j.m14277e(collectionValues, "<get-values>(...)");
                for (VexFwkSession vexFwkSession : collectionValues) {
                    Log.d(TAG, "close session : usecase(" + vexFwkSession + ")");
                    vexFwkSession.flush();
                    vexFwkSession.close();
                }
                this.sessionMap.clear();
                setState(State.CLOSED);
            }
            Log.d(TAG, "close X");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final <T> T configureWith(T t5, Function1 onConfigure) {
        AbstractC6405j.m14278f(onConfigure, "onConfigure");
        String str = TAG;
        Log.d(str, "configureWith E");
        if (getState() == State.IDLE) {
            setState(State.CONFIGURING);
            this.configureFuture.set(CompletableFuture.supplyAsync(new C3225a(t5, onConfigure, this, 0)));
        }
        Log.d(str, "configureWith X");
        return t5;
    }

    public final void createSession(VexFwkUsecase usecase, Function1 onConfigureSession) {
        Object objM20541a;
        Object objM20541a2;
        AbstractC6405j.m14278f(usecase, "usecase");
        AbstractC6405j.m14278f(onConfigureSession, "onConfigureSession");
        try {
            VexFwkSession vexFwkSessionRemove = this.sessionMap.remove(usecase);
            if (vexFwkSessionRemove != null) {
                Log.w(TAG, "createSession : remove old session for usecase(" + usecase + ")");
                vexFwkSessionRemove.close();
            }
            VexFwkSession vexFwkSession = new VexFwkSession(usecase);
            try {
                VexFwkSessionConfigRequest.Builder builder = new VexFwkSessionConfigRequest.Builder();
                onConfigureSession.invoke(builder);
                VexFwkSessionConfigRequest vexFwkSessionConfigRequestBuild = builder.build();
                vexFwkSession.configure(vexFwkSessionConfigRequestBuild);
                objM20541a2 = vexFwkSessionConfigRequestBuild;
            } catch (Throwable th2) {
                objM20541a2 = AbstractC11267qe.m20541a(th2);
            }
            if (!(objM20541a2 instanceof C6864m)) {
                this.sessionMap.put(usecase, vexFwkSession);
            }
            if (Result.m14262a(objM20541a2) != null) {
                vexFwkSession.close();
            }
            AbstractC11267qe.m20542b(objM20541a2);
            objM20541a = (VexFwkSessionConfigRequest) objM20541a2;
        } catch (Throwable th3) {
            objM20541a = AbstractC11267qe.m20541a(th3);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            Log.e(TAG, "createSession : failed to create session for usecase(" + usecase + ")", thM14262a);
            setState(State.CONFIGURE_FAILED);
        }
    }

    public final VexFwkSession getSession(VexFwkUsecase usecase) {
        AbstractC6405j.m14278f(usecase, "usecase");
        awaitConfiguration();
        VexFwkSession vexFwkSession = this.sessionMap.get(usecase);
        if (vexFwkSession != null) {
            return vexFwkSession;
        }
        throw new IllegalArgumentException("no session with usecase(" + usecase + ")");
    }

    public final State getState() {
        State state = this.stateAtomic.get();
        AbstractC6405j.m14277e(state, "get(...)");
        return state;
    }
}
