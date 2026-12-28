package com.samsung.android.vexfwk.sdk.common;

import android.content.Context;
import android.util.Log;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.scs.p069ai.sdkcommon.tts.C2848a;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.vexfwk.VexFwkJniLoader;
import com.samsung.android.vexfwk.coroutines.VexFwkCachedScope;
import com.samsung.android.vexfwk.extensions.CollectionsKt;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkProvider;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSession;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkStream;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import lu.C6864m;
import my.C7414b;
import p008a7.C0153r;
import p015ak.RunnableC0272g;
import p021ay.AbstractC0878d0;
import p405qu.C8703g;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 <*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00060\u0002j\u0002`\u0003:\u0001<B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0084@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0084@¢\u0006\u0004\b\u0010\u0010\u0011JY\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172B\u0010\u0016\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0012j\u001e\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0012H\u0004¢\u0006\u0004\b\u0018\u0010\u0019Jk\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u0017\"\u0004\b\u0001\u0010\u001a2N\u0010\u001c\u001aJ\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0012j$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0012H\u0004¢\u0006\u0004\b\u001d\u0010\u0019J9\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010\u0017\"\u0004\b\u0001\u0010\u001a2\u001c\u0010\u001f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001eH\u0004¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0006H\u0004¢\u0006\u0004\b#\u0010\u0005R\u001b\u0010(\u001a\u00028\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001e\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088$X¤\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006="}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBase;", "IMPL", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "", "closeInternal", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "usecase", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;", "getSession", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "streamId", "Landroid/view/Surface;", "getSurface", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration;", "Lkotlin/coroutines/Continuation;", "", "configurationInitializer", "Lcom/google/common/util/concurrent/ListenableFuture;", "supplyAsyncConfiguration", "(Lkotlin/jvm/functions/Function2;)Lcom/google/common/util/concurrent/ListenableFuture;", "T", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "processInitializer", "supplyAsyncProcess", "Lkotlin/Function1;", CommandContract.KEY_ACTION, "supplyAsyncCustom", "(Lkotlin/jvm/functions/Function1;)Lcom/google/common/util/concurrent/ListenableFuture;", ExtensionConst.VALUE_SCS_OP_CLOSE, "finalize", "impl$delegate", "Lkotlin/Lazy;", "getImpl", "()Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBase;", "impl", "Lcom/samsung/android/vexfwk/coroutines/VexFwkCachedScope;", "helperScope", "Lcom/samsung/android/vexfwk/coroutines/VexFwkCachedScope;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture;", "configureFuture", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture;", "Lkotlinx/coroutines/sync/Mutex;", "configureFutureMutex", "Lkotlinx/coroutines/sync/Mutex;", "Ljava/lang/Thread;", "closeThread", "Ljava/lang/Thread;", "getConfigureFutureOrThrow", "()Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture;", "configureFutureOrThrow", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class VexFwkHelperBase<IMPL extends VexFwkHelperBase<IMPL>> implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkHelperBase";
    private Thread closeThread;
    private VexFwkHelperConfigurationFuture<IMPL> configureFuture;

    /* JADX INFO: renamed from: impl$delegate, reason: from kotlin metadata */
    private final Lazy impl = AbstractC11248pe.m20529b(new C0153r(14, this));
    private final VexFwkCachedScope helperScope = new VexFwkCachedScope(null, null, 3, null);
    private final Mutex configureFutureMutex = new C7414b();

    @Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J+\u0010\f\u001a\u0004\u0018\u0001H\r\"\u0004\b\u0001\u0010\r2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000fH\u0007¢\u0006\u0002\u0010\u0010J7\u0010\u0011\u001a\u0002H\r\"\u0004\b\u0001\u0010\r2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u0013H\u0007¢\u0006\u0002\u0010\u0014R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBase$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "isAvailable", "", "usecase", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "getProperties", "T", "propertiesKey", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;)Ljava/lang/Object;", "getPropertiesOrElse", EternalContract.ATTRIBUTE_DEFAULT_VALUE, "Ljava/util/function/Supplier;", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataKey;Ljava/util/function/Supplier;)Ljava/lang/Object;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T> T getProperties(VexFwkUsecase usecase, VexFwkMetadataKey<T> propertiesKey) {
            T t5;
            AbstractC6405j.m14278f(usecase, "usecase");
            AbstractC6405j.m14278f(propertiesKey, "propertiesKey");
            try {
                t5 = (T) VexFwkProvider.fetchProperties(usecase).get(propertiesKey);
            } catch (Throwable th2) {
                t5 = (T) AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(t5);
            if (thM14262a != null) {
                Log.w(VexFwkHelperBase.TAG, "getProperties : failed to fetch properties, maybe this is not supported on the device : " + usecase, thM14262a);
            }
            if (t5 instanceof C6864m) {
                return null;
            }
            return t5;
        }

        public final <T> T getPropertiesOrElse(VexFwkUsecase usecase, VexFwkMetadataKey<T> propertiesKey, Supplier<T> defaultValue) {
            AbstractC6405j.m14278f(usecase, "usecase");
            AbstractC6405j.m14278f(propertiesKey, "propertiesKey");
            AbstractC6405j.m14278f(defaultValue, "defaultValue");
            T t5 = (T) getProperties(usecase, propertiesKey);
            return t5 == null ? defaultValue.get() : t5;
        }

        public final boolean isAvailable(VexFwkUsecase usecase) {
            AbstractC6405j.m14278f(usecase, "usecase");
            boolean zBooleanValue = ((Boolean) getPropertiesOrElse(usecase, VexFwkMetadataKey.PROPERTY_IS_AVAILABLE.INSTANCE, new C2848a(21))).booleanValue();
            Log.d(VexFwkHelperBase.TAG, "isAvailable : " + usecase + " -> " + zBooleanValue);
            return zBooleanValue;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase$closeInternal$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase$closeInternal$1", m18691f = "VexFwkHelperBase.kt", m18692l = {200, 158, 162}, m18693m = "invokeSuspend")
    public static final class C32061 extends AbstractC9534h implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ VexFwkHelperBase<IMPL> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32061(VexFwkHelperBase<IMPL> vexFwkHelperBase, Continuation<? super C32061> continuation) {
            super(2, continuation);
            this.this$0 = vexFwkHelperBase;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32061 c32061 = new C32061(this.this$0, continuation);
            c32061.L$0 = obj;
            return c32061;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x0092 A[Catch: all -> 0x00af, TRY_LEAVE, TryCatch #3 {all -> 0x00af, blocks: (B:36:0x008c, B:38:0x0092, B:35:0x0088, B:23:0x0065), top: B:57:0x0065 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:47:0x00b2  */
        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            Mutex mutex;
            VexFwkHelperBase<IMPL> vexFwkHelperBase;
            CoroutineScope coroutineScope2;
            Throwable th2;
            Object objM20541a;
            Mutex mutex2;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            Unit unit = Unit.f28134a;
            try {
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    coroutineScope = (CoroutineScope) this.L$0;
                    mutex = ((VexFwkHelperBase) this.this$0).configureFutureMutex;
                    vexFwkHelperBase = this.this$0;
                    this.L$0 = coroutineScope;
                    this.L$1 = mutex;
                    this.L$2 = vexFwkHelperBase;
                    this.label = 1;
                    if (mutex.mo14314a(this) != enumC9174a) {
                    }
                    return enumC9174a;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (Mutex) this.L$0;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            mutex2.mo14315d(null);
                            return unit;
                        } catch (Throwable th3) {
                            th = th3;
                            mutex2.mo14315d(null);
                            throw th;
                        }
                    }
                    mutex = (Mutex) this.L$1;
                    coroutineScope2 = (CoroutineScope) this.L$0;
                    try {
                        AbstractC11267qe.m20542b(obj);
                        objM20541a = (List) obj;
                    } catch (Throwable th4) {
                        th2 = th4;
                        objM20541a = AbstractC11267qe.m20541a(th2);
                    }
                    if (Result.m14262a(objM20541a) == null) {
                        mutex.mo14315d(null);
                        return unit;
                    }
                    VexFwkHelperBase$closeInternal$1$1$1 vexFwkHelperBase$closeInternal$1$1$1 = new VexFwkHelperBase$closeInternal$1$1$1(coroutineScope2, null);
                    this.L$0 = mutex;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    obj = CollectionsKt.launchEach((List) objM20541a, (Function2) vexFwkHelperBase$closeInternal$1$1$1, (Continuation<? super List<? extends Job>>) this);
                    if (obj != enumC9174a) {
                        mutex2 = mutex;
                        mutex2.mo14315d(null);
                        return unit;
                    }
                    return enumC9174a;
                }
                VexFwkHelperBase<IMPL> vexFwkHelperBase2 = (VexFwkHelperBase) this.L$2;
                Mutex mutex3 = (Mutex) this.L$1;
                CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                AbstractC11267qe.m20542b(obj);
                coroutineScope = coroutineScope3;
                vexFwkHelperBase = vexFwkHelperBase2;
                mutex = mutex3;
                VexFwkHelperConfigurationFuture vexFwkHelperConfigurationFuture = ((VexFwkHelperBase) vexFwkHelperBase).configureFuture;
                if (vexFwkHelperConfigurationFuture == null) {
                    mutex.mo14315d(null);
                    return unit;
                }
                try {
                    this.L$0 = coroutineScope;
                    this.L$1 = mutex;
                    this.L$2 = null;
                    this.label = 2;
                    Object allSessions = vexFwkHelperConfigurationFuture.getAllSessions(this);
                    if (allSessions != enumC9174a) {
                        coroutineScope2 = coroutineScope;
                        obj = allSessions;
                        objM20541a = (List) obj;
                        if (Result.m14262a(objM20541a) == null) {
                            mutex.mo14315d(null);
                            return unit;
                        }
                        VexFwkHelperBase$closeInternal$1$1$1 vexFwkHelperBase$closeInternal$1$1$2 = new VexFwkHelperBase$closeInternal$1$1$1(coroutineScope2, null);
                        this.L$0 = mutex;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        obj = CollectionsKt.launchEach((List) objM20541a, (Function2) vexFwkHelperBase$closeInternal$1$1$2, (Continuation<? super List<? extends Job>>) this);
                        if (obj != enumC9174a) {
                            mutex2 = mutex;
                            mutex2.mo14315d(null);
                            return unit;
                        }
                    }
                } catch (Throwable th5) {
                    coroutineScope2 = coroutineScope;
                    th2 = th5;
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                return enumC9174a;
            } catch (Throwable th6) {
                th = th6;
                mutex2 = mutex;
                mutex2.mo14315d(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C32061) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase$getSession$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase", m18691f = "VexFwkHelperBase.kt", m18692l = {200, MOCRLang.NEPALI}, m18693m = "getSession")
    public static final class C32071 extends AbstractC9529c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ VexFwkHelperBase<IMPL> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32071(VexFwkHelperBase<IMPL> vexFwkHelperBase, Continuation<? super C32071> continuation) {
            super(continuation);
            this.this$0 = vexFwkHelperBase;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.getSession(null, this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase$getSurface$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase", m18691f = "VexFwkHelperBase.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER}, m18693m = "getSurface")
    public static final class C32081 extends AbstractC9529c {
        int I$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ VexFwkHelperBase<IMPL> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32081(VexFwkHelperBase<IMPL> vexFwkHelperBase, Continuation<? super C32081> continuation) {
            super(continuation);
            this.this$0 = vexFwkHelperBase;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.getSurface(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase$supplyAsyncConfiguration$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase$supplyAsyncConfiguration$1", m18691f = "VexFwkHelperBase.kt", m18692l = {200}, m18693m = "invokeSuspend")
    public static final class C32091 extends AbstractC9534h implements Function2 {
        final /* synthetic */ VexFwkHelperConfigurationFuture<IMPL> $future;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ VexFwkHelperBase<IMPL> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32091(VexFwkHelperBase<IMPL> vexFwkHelperBase, VexFwkHelperConfigurationFuture<IMPL> vexFwkHelperConfigurationFuture, Continuation<? super C32091> continuation) {
            super(2, continuation);
            this.this$0 = vexFwkHelperBase;
            this.$future = vexFwkHelperConfigurationFuture;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C32091(this.this$0, this.$future, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            VexFwkHelperBase<IMPL> vexFwkHelperBase;
            Mutex mutex;
            VexFwkHelperConfigurationFuture<IMPL> vexFwkHelperConfigurationFuture;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                Mutex mutex2 = ((VexFwkHelperBase) this.this$0).configureFutureMutex;
                vexFwkHelperBase = this.this$0;
                VexFwkHelperConfigurationFuture<IMPL> vexFwkHelperConfigurationFuture2 = this.$future;
                this.L$0 = mutex2;
                this.L$1 = vexFwkHelperBase;
                this.L$2 = vexFwkHelperConfigurationFuture2;
                this.label = 1;
                if (mutex2.mo14314a(this) == enumC9174a) {
                    return enumC9174a;
                }
                mutex = mutex2;
                vexFwkHelperConfigurationFuture = vexFwkHelperConfigurationFuture2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vexFwkHelperConfigurationFuture = (VexFwkHelperConfigurationFuture) this.L$2;
                vexFwkHelperBase = (VexFwkHelperBase) this.L$1;
                mutex = (Mutex) this.L$0;
                AbstractC11267qe.m20542b(obj);
            }
            try {
                VexFwkHelperConfigurationFuture vexFwkHelperConfigurationFuture3 = ((VexFwkHelperBase) vexFwkHelperBase).configureFuture;
                if (vexFwkHelperConfigurationFuture3 != null) {
                }
                ((VexFwkHelperBase) vexFwkHelperBase).configureFuture = vexFwkHelperConfigurationFuture;
                vexFwkHelperConfigurationFuture.start();
                return Unit.f28134a;
            } finally {
                mutex.mo14315d(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C32091) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase$supplyAsyncProcess$1 */
    @Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;", "it", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase$supplyAsyncProcess$1", m18691f = "VexFwkHelperBase.kt", m18692l = {139}, m18693m = "invokeSuspend")
    public static final class C32101 extends AbstractC9534h implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ VexFwkHelperBase<IMPL> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32101(VexFwkHelperBase<IMPL> vexFwkHelperBase, Continuation<? super C32101> continuation) {
            super(2, continuation);
            this.this$0 = vexFwkHelperBase;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32101 c32101 = new C32101(this.this$0, continuation);
            c32101.L$0 = obj;
            return c32101;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkUsecase vexFwkUsecase, Continuation<? super VexFwkSession> continuation) {
            return ((C32101) create(vexFwkUsecase, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return obj;
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkUsecase vexFwkUsecase = (VexFwkUsecase) this.L$0;
            VexFwkHelperBase<IMPL> vexFwkHelperBase = this.this$0;
            this.label = 1;
            Object session = vexFwkHelperBase.getSession(vexFwkUsecase, this);
            return session == enumC9174a ? enumC9174a : session;
        }
    }

    static {
        VexFwkJniLoader.loadLibrary("common-jni.vexfwk.samsung");
        VexFwkJniLoader.loadLibrary("sdk-v2-jni.vexfwk.samsung");
    }

    public VexFwkHelperBase() {
        Log.i(TAG, "Creating helper " + getImpl() + " with sdkVersion=1.0.55");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$10(VexFwkHelperBase this$0) throws Throwable {
        AbstractC6405j.m14278f(this$0, "this$0");
        this$0.closeInternal();
    }

    private final void closeInternal() throws Throwable {
        this.helperScope.close();
        AbstractC0878d0.m2349G(C8703g.f36530a, new C32061(this, null));
    }

    private final VexFwkHelperConfigurationFuture<IMPL> getConfigureFutureOrThrow() {
        VexFwkHelperConfigurationFuture<IMPL> vexFwkHelperConfigurationFuture = this.configureFuture;
        if (vexFwkHelperConfigurationFuture != null) {
            return vexFwkHelperConfigurationFuture;
        }
        throw new IllegalStateException("configureFuture is null. maybe you should call configure first.");
    }

    private final IMPL getImpl() {
        return (IMPL) this.impl.getValue();
    }

    public static final <T> T getProperties(VexFwkUsecase vexFwkUsecase, VexFwkMetadataKey<T> vexFwkMetadataKey) {
        return (T) INSTANCE.getProperties(vexFwkUsecase, vexFwkMetadataKey);
    }

    public static final <T> T getPropertiesOrElse(VexFwkUsecase vexFwkUsecase, VexFwkMetadataKey<T> vexFwkMetadataKey, Supplier<T> supplier) {
        return (T) INSTANCE.getPropertiesOrElse(vexFwkUsecase, vexFwkMetadataKey, supplier);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VexFwkHelperBase impl_delegate$lambda$0(VexFwkHelperBase this$0) {
        AbstractC6405j.m14278f(this$0, "this$0");
        return this$0;
    }

    public static final boolean isAvailable(VexFwkUsecase vexFwkUsecase) {
        return INSTANCE.isAvailable(vexFwkUsecase);
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        if (this.closeThread != null) {
            Log.i(TAG, "already closed helper " + getImpl());
            return;
        }
        Log.i(TAG, "closing helper " + getImpl());
        Thread thread = new Thread(new RunnableC0272g(15, this));
        thread.start();
        this.closeThread = thread;
    }

    public final synchronized void finalize() {
        try {
            Thread thread = this.closeThread;
            if (thread != null) {
                thread.join();
            } else {
                closeInternal();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public abstract Context getContext();

    /* JADX WARN: Code duplicated, block: B:34:0x008c A[Catch: all -> 0x0092, TRY_LEAVE, TryCatch #0 {all -> 0x0092, blocks: (B:32:0x0086, B:34:0x008c, B:39:0x0094, B:40:0x00a5, B:31:0x0082), top: B:43:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0094 A[Catch: all -> 0x0092, TRY_ENTER, TryCatch #0 {all -> 0x0092, blocks: (B:32:0x0086, B:34:0x008c, B:39:0x0094, B:40:0x00a5, B:31:0x0082), top: B:43:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x0094, please report this as an issue */
    public final Object getSession(VexFwkUsecase vexFwkUsecase, Continuation<? super VexFwkSession> continuation) {
        C32071 c32071;
        Mutex mutex;
        Throwable th2;
        Mutex mutex2;
        Object objM20541a;
        Throwable thM14262a;
        if (continuation instanceof C32071) {
            c32071 = (C32071) continuation;
            int i11 = c32071.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c32071.label = i11 - Integer.MIN_VALUE;
            } else {
                c32071 = new C32071(this, continuation);
            }
        } else {
            c32071 = new C32071(this, continuation);
        }
        Object obj = c32071.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c32071.label;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                mutex = this.configureFutureMutex;
                c32071.L$0 = this;
                c32071.L$1 = vexFwkUsecase;
                c32071.L$2 = mutex;
                c32071.label = 1;
                if (mutex.mo14314a(c32071) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) c32071.L$1;
                vexFwkUsecase = (VexFwkUsecase) c32071.L$0;
                try {
                    AbstractC11267qe.m20542b(obj);
                    objM20541a = (VexFwkSession) obj;
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        objM20541a = AbstractC11267qe.m20541a(th2);
                    } catch (Throwable th4) {
                        mutex2.mo14315d(null);
                        throw th4;
                    }
                }
                thM14262a = Result.m14262a(objM20541a);
                if (thM14262a == null) {
                    VexFwkSession vexFwkSession = (VexFwkSession) objM20541a;
                    mutex2.mo14315d(null);
                    return vexFwkSession;
                }
                throw new IllegalStateException("failed to get session for " + vexFwkUsecase, thM14262a);
            }
            Mutex mutex3 = (Mutex) c32071.L$2;
            vexFwkUsecase = (VexFwkUsecase) c32071.L$1;
            VexFwkHelperBase<IMPL> vexFwkHelperBase = (VexFwkHelperBase) c32071.L$0;
            AbstractC11267qe.m20542b(obj);
            mutex = mutex3;
            this = vexFwkHelperBase;
            VexFwkHelperConfigurationFuture<IMPL> configureFutureOrThrow = this.getConfigureFutureOrThrow();
            c32071.L$0 = vexFwkUsecase;
            c32071.L$1 = mutex;
            c32071.L$2 = null;
            c32071.label = 2;
            Object objAwaitSession = configureFutureOrThrow.awaitSession(vexFwkUsecase, c32071);
            if (objAwaitSession != enumC9174a) {
                Mutex mutex4 = mutex;
                obj = objAwaitSession;
                mutex2 = mutex4;
                objM20541a = (VexFwkSession) obj;
                thM14262a = Result.m14262a(objM20541a);
                if (thM14262a == null) {
                    VexFwkSession vexFwkSession2 = (VexFwkSession) objM20541a;
                    mutex2.mo14315d(null);
                    return vexFwkSession2;
                }
                throw new IllegalStateException("failed to get session for " + vexFwkUsecase, thM14262a);
            }
            return enumC9174a;
        } catch (Throwable th5) {
            Mutex mutex5 = mutex;
            th2 = th5;
            mutex2 = mutex5;
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSurface(VexFwkUsecase vexFwkUsecase, int i11, Continuation<? super Surface> continuation) {
        C32081 c32081;
        Object next;
        if (continuation instanceof C32081) {
            c32081 = (C32081) continuation;
            int i12 = c32081.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c32081.label = i12 - Integer.MIN_VALUE;
            } else {
                c32081 = new C32081(this, continuation);
            }
        } else {
            c32081 = new C32081(this, continuation);
        }
        Object session = c32081.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c32081.label;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(session);
            c32081.I$0 = i11;
            c32081.label = 1;
            session = getSession(vexFwkUsecase, c32081);
            if (session == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = c32081.I$0;
            AbstractC11267qe.m20542b(session);
        }
        Iterator<T> it = ((VexFwkSession) session).getStreams().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((VexFwkStream) next).getId() != i11);
        VexFwkStream vexFwkStream = (VexFwkStream) next;
        if (vexFwkStream == null) {
            throw new IllegalStateException(AbstractC8471a.m17546g(i11, "stream is null. maybe you should call configure first or invalid stream id(", ")").toString());
        }
        Surface surface = vexFwkStream.getSurface();
        if (surface != null) {
            return surface;
        }
        throw new IllegalStateException(AbstractC8471a.m17546g(i11, "surface is null. maybe you should call configure first or invalid stream id(", ")").toString());
    }

    public final synchronized ListenableFuture supplyAsyncConfiguration(Function2 configurationInitializer) {
        VexFwkHelperConfigurationFuture vexFwkHelperConfigurationFuture;
        AbstractC6405j.m14278f(configurationInitializer, "configurationInitializer");
        vexFwkHelperConfigurationFuture = new VexFwkHelperConfigurationFuture(this.helperScope.getCoroutineScope(), getImpl(), configurationInitializer);
        AbstractC0878d0.m2349G(C8703g.f36530a, new C32091(this, vexFwkHelperConfigurationFuture, null));
        return vexFwkHelperConfigurationFuture;
    }

    public final <T> ListenableFuture supplyAsyncCustom(Function1 action) {
        AbstractC6405j.m14278f(action, "action");
        VexFwkHelperCustomFuture vexFwkHelperCustomFuture = new VexFwkHelperCustomFuture(this.helperScope.getCoroutineScope(), action);
        vexFwkHelperCustomFuture.start();
        return vexFwkHelperCustomFuture;
    }

    public final <T> ListenableFuture supplyAsyncProcess(Function2 processInitializer) {
        AbstractC6405j.m14278f(processInitializer, "processInitializer");
        VexFwkHelperProcessFuture vexFwkHelperProcessFuture = new VexFwkHelperProcessFuture(this.helperScope.getCoroutineScope(), processInitializer, new C32101(this, null));
        vexFwkHelperProcessFuture.start();
        return vexFwkHelperProcessFuture;
    }
}
