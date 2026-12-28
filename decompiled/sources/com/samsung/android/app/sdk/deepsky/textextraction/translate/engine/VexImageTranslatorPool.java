package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import android.content.Context;
import android.content.pm.PackageManager;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslator;
import com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2;
import java.lang.AutoCloseable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import mu.C7328k;
import my.AbstractC7421i;
import my.C7419g;
import my.C7420h;
import my.InterfaceC7416d;
import ng.C7551d;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0921r1;
import p127eq.C4291c;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11960z6;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 0*\f\b\u0000\u0010\u0003*\u00060\u0001j\u0002`\u00022\u00020\u0004:\u000210B%\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJD\u0010 \u001a\u00028\u0001\"\u0004\b\u0001\u0010\u001b2,\u0010\u001f\u001a(\b\u0001\u0012\u000e\u0012\f0\u001dR\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001cH\u0086@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010#R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00062"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "T", "", "", "maxSize", "", "idleTimeoutMs", "Lkotlin/Function0;", "createTranslator", "<init>", "(IJLkotlin/jvm/functions/Function0;)V", "create", "()Ljava/lang/AutoCloseable;", "translator", "", "returnToIdle", "(Ljava/lang/AutoCloseable;)V", "Lkotlinx/coroutines/Job;", "callingJob", "closeIdle", "(Lkotlinx/coroutines/Job;)V", "", "reason", "closeTranslator", "(Ljava/lang/AutoCloseable;Ljava/lang/String;)V", "R", "Lkotlin/Function2;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool$Lease;", "Lkotlin/coroutines/Continuation;", "block", "use", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I", "J", "Lkotlin/jvm/functions/Function0;", "Lmy/d;", "permits", "Lmy/d;", "Lmu/k;", "idleDeque", "Lmu/k;", "idleCloseJob", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "Companion", "Lease", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class VexImageTranslatorPool<T extends AutoCloseable> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile VexImageTranslatorPool<VexFwkImageTranslatorV2> instance;
    private static volatile VexImageTranslatorPool<VexFwkImageTranslator> v1Instance;
    private final Function0 createTranslator;
    private Job idleCloseJob;
    private final C7328k idleDeque;
    private final long idleTimeoutMs;
    private final int maxSize;
    private final InterfaceC7416d permits;
    private final CoroutineScope scope;

    @Metadata(m14255d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0002\b\u000eJ\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0015\u001a\u00020\u0016J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0015\u001a\u00020\u0016J2\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0010\"\f\b\u0001\u0010\u0019*\u00060\u001aj\u0002`\u001b2\u0006\u0010\u001c\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00190\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool$Companion;", "", "<init>", "()V", "TAG", "", "MAX_POOL_SIZE", "", "IDLE_TIMEOUT_MS", "", "UNICORE_PACKAGE", "MULTI_TRANSLATOR_MIN_VERSION_CODE", "maxPoolSize", "unicoreVersionCode", "maxPoolSize$deepsky_sdk_textextraction_9_5_40_release", "instance", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool;", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslatorV2;", "v1Instance", "Lcom/samsung/android/vexfwk/sdk/imagetranslator/VexFwkImageTranslator;", "getInstance", "context", "Landroid/content/Context;", "getV1Instance", "newPool", "T", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", StateHandler.KEY_APP_STATE, "createTranslator", "Lkotlin/Function0;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VexFwkImageTranslatorV2 getInstance$lambda$3$lambda$2$lambda$0(Context context) {
            AbstractC6405j.m14275c(context);
            return new VexFwkImageTranslatorV2(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VexFwkImageTranslator getV1Instance$lambda$6$lambda$4() {
            return new VexFwkImageTranslator().configure();
        }

        private final <T extends AutoCloseable> VexImageTranslatorPool<T> newPool(Context appContext, Function0 createTranslator) {
            long longVersionCode;
            try {
                longVersionCode = appContext.getPackageManager().getPackageInfo("com.samsung.android.unicore.framework.service", 0).getLongVersionCode();
            } catch (PackageManager.NameNotFoundException unused) {
                longVersionCode = 0;
            }
            int iMaxPoolSize$deepsky_sdk_textextraction_9_5_40_release = maxPoolSize$deepsky_sdk_textextraction_9_5_40_release(longVersionCode);
            LibLogger.m5344i("VexImageTranslatorPool", "pool size=" + iMaxPoolSize$deepsky_sdk_textextraction_9_5_40_release + " unicoreVersionCode=" + longVersionCode);
            return new VexImageTranslatorPool<>(iMaxPoolSize$deepsky_sdk_textextraction_9_5_40_release, 30000L, createTranslator);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final VexImageTranslatorPool<VexFwkImageTranslatorV2> getInstance(Context context) {
            VexImageTranslatorPool<VexFwkImageTranslatorV2> vexImageTranslatorPoolNewPool;
            AbstractC6405j.m14278f(context, "context");
            VexImageTranslatorPool<VexFwkImageTranslatorV2> vexImageTranslatorPool = VexImageTranslatorPool.instance;
            if (vexImageTranslatorPool != null) {
                return vexImageTranslatorPool;
            }
            synchronized (this) {
                vexImageTranslatorPoolNewPool = VexImageTranslatorPool.instance;
                if (vexImageTranslatorPoolNewPool == null) {
                    Companion companion = VexImageTranslatorPool.INSTANCE;
                    Context applicationContext = context.getApplicationContext();
                    AbstractC6405j.m14275c(applicationContext);
                    vexImageTranslatorPoolNewPool = companion.newPool(applicationContext, new C7551d(applicationContext, 0));
                    VexImageTranslatorPool.instance = vexImageTranslatorPoolNewPool;
                }
            }
            return vexImageTranslatorPoolNewPool;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final VexImageTranslatorPool<VexFwkImageTranslator> getV1Instance(Context context) {
            VexImageTranslatorPool<VexFwkImageTranslator> vexImageTranslatorPoolNewPool;
            AbstractC6405j.m14278f(context, "context");
            VexImageTranslatorPool<VexFwkImageTranslator> vexImageTranslatorPool = VexImageTranslatorPool.v1Instance;
            if (vexImageTranslatorPool != null) {
                return vexImageTranslatorPool;
            }
            synchronized (this) {
                vexImageTranslatorPoolNewPool = VexImageTranslatorPool.v1Instance;
                if (vexImageTranslatorPoolNewPool == null) {
                    Companion companion = VexImageTranslatorPool.INSTANCE;
                    Context applicationContext = context.getApplicationContext();
                    AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                    vexImageTranslatorPoolNewPool = companion.newPool(applicationContext, new C4291c(23));
                    VexImageTranslatorPool.v1Instance = vexImageTranslatorPoolNewPool;
                }
            }
            return vexImageTranslatorPoolNewPool;
        }

        public final int maxPoolSize$deepsky_sdk_textextraction_9_5_40_release(long unicoreVersionCode) {
            return unicoreVersionCode >= 100123000 ? 4 : 1;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00028\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u000b\u0010\u0011\u001a\u00028\u0000¢\u0006\u0002\u0010\tR \u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0000@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool$Lease;", "", "translator", "configured", "", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/VexImageTranslatorPool;Ljava/lang/AutoCloseable;Z)V", "value", "getTranslator", "()Ljava/lang/AutoCloseable;", "Ljava/lang/AutoCloseable;", "isConfigured", "()Z", "isFailed", "markFailed", "", "markConfigured", "replace", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public final class Lease {
        private boolean isConfigured;
        private boolean isFailed;
        final /* synthetic */ VexImageTranslatorPool<T> this$0;
        private T translator;

        public Lease(VexImageTranslatorPool vexImageTranslatorPool, T translator, boolean z9) {
            AbstractC6405j.m14278f(translator, "translator");
            this.this$0 = vexImageTranslatorPool;
            this.translator = translator;
            this.isConfigured = z9;
        }

        public final T getTranslator() {
            return this.translator;
        }

        /* JADX INFO: renamed from: isConfigured, reason: from getter */
        public final boolean getIsConfigured() {
            return this.isConfigured;
        }

        /* JADX INFO: renamed from: isFailed, reason: from getter */
        public final boolean getIsFailed() {
            return this.isFailed;
        }

        public final void markConfigured() {
            this.isConfigured = true;
        }

        public final void markFailed() {
            this.isFailed = true;
        }

        public final T replace() {
            this.this$0.closeTranslator(this.translator, "replaced");
            T t5 = (T) this.this$0.create();
            this.translator = t5;
            this.isConfigured = false;
            this.isFailed = false;
            return t5;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslatorPool$use$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.VexImageTranslatorPool", m18691f = "VexImageTranslatorPool.kt", m18692l = {187, 71}, m18693m = "use")
    public static final class C22141<R> extends AbstractC9529c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ VexImageTranslatorPool<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22141(VexImageTranslatorPool<T> vexImageTranslatorPool, Continuation<? super C22141> continuation) {
            super(continuation);
            this.this$0 = vexImageTranslatorPool;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.use(null, this);
        }
    }

    public VexImageTranslatorPool(int i11, long j11, Function0 createTranslator) {
        AbstractC6405j.m14278f(createTranslator, "createTranslator");
        this.maxSize = i11;
        this.idleTimeoutMs = j11;
        this.createTranslator = createTranslator;
        int i12 = AbstractC7421i.f31053a;
        this.permits = new C7420h(i11);
        this.idleDeque = new C7328k();
        C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
        C6237f c6237f = AbstractC0899k0.f3948a;
        this.scope = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(ExecutorC6236e.f27668c, c0921r1M2363e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeIdle(Job callingJob) {
        synchronized (this.idleDeque) {
            if (this.idleCloseJob != callingJob) {
                return;
            }
            this.idleCloseJob = null;
            ArrayList arrayList = new ArrayList(this.idleDeque);
            this.idleDeque.clear();
            Iterator it = arrayList.iterator();
            AbstractC6405j.m14277e(it, "iterator(...)");
            while (it.hasNext()) {
                AutoCloseable autoCloseable = (AutoCloseable) it.next();
                AbstractC6405j.m14275c(autoCloseable);
                closeTranslator(autoCloseable, "idle");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeTranslator(T translator, String reason) {
        Object objM20541a;
        LibLogger.m5344i("VexImageTranslatorPool", "close translator: " + reason);
        try {
            AbstractC10177l0.m19456v(translator);
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5343e("VexImageTranslatorPool", "close translator failed", thM14262a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T create() {
        LibLogger.m5344i("VexImageTranslatorPool", "create translator");
        return (T) this.createTranslator.invoke();
    }

    private final void returnToIdle(T translator) {
        synchronized (this.idleDeque) {
            try {
                this.idleDeque.addLast(translator);
                Job job = this.idleCloseJob;
                if (job != null) {
                    job.mo2419e(null);
                }
                this.idleCloseJob = AbstractC0878d0.m2345C(this.scope, null, null, new VexImageTranslatorPool$returnToIdle$1$1(this, null), 3);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c9 A[Catch: all -> 0x00c6, TRY_LEAVE, TryCatch #4 {all -> 0x00c6, blocks: (B:44:0x00ad, B:46:0x00b5, B:48:0x00bb, B:51:0x00c2, B:54:0x00c9, B:63:0x00e2, B:65:0x00ea, B:67:0x00f0, B:70:0x00f7, B:72:0x0100, B:71:0x00fb), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00fb A[Catch: all -> 0x00c6, TryCatch #4 {all -> 0x00c6, blocks: (B:44:0x00ad, B:46:0x00b5, B:48:0x00bb, B:51:0x00c2, B:54:0x00c9, B:63:0x00e2, B:65:0x00ea, B:67:0x00f0, B:70:0x00f7, B:72:0x0100, B:71:0x00fb), top: B:83:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <R> Object use(Function2 function2, Continuation<? super R> continuation) throws Throwable {
        C22141 c22141;
        Object obj;
        AutoCloseable autoCloseable;
        Lease lease;
        Ref$BooleanRef ref$BooleanRef;
        Lease lease2;
        Throwable th2;
        Ref$BooleanRef ref$BooleanRef2;
        CancellationException e2;
        Object obj2;
        AutoCloseable translator;
        AutoCloseable translator2;
        if (continuation instanceof C22141) {
            c22141 = (C22141) continuation;
            int i11 = c22141.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c22141.label = i11 - Integer.MIN_VALUE;
            } else {
                c22141 = new C22141(this, continuation);
            }
        } else {
            c22141 = new C22141(this, continuation);
        }
        Object obj3 = c22141.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c22141.label;
        try {
            try {
                try {
                    if (i12 == 0) {
                        AbstractC11267qe.m20542b(obj3);
                        obj = this.permits;
                        c22141.L$0 = function2;
                        c22141.L$1 = obj;
                        c22141.label = 1;
                        if (((C7419g) obj).m15946b(c22141) != enumC9174a) {
                        }
                        return enumC9174a;
                    }
                    if (i12 != 1) {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ref$BooleanRef2 = (Ref$BooleanRef) c22141.L$2;
                        lease2 = (Lease) c22141.L$1;
                        obj2 = (InterfaceC7416d) c22141.L$0;
                        try {
                            try {
                                AbstractC11267qe.m20542b(obj3);
                                ref$BooleanRef2.f28135a = false;
                                translator2 = lease2.getTranslator();
                                if (ref$BooleanRef2.f28135a && !lease2.getIsFailed() && lease2.getIsConfigured()) {
                                    returnToIdle(translator2);
                                } else {
                                    closeTranslator(translator2, "failed");
                                }
                                ((C7419g) obj2).m15948e();
                                return obj3;
                            } catch (CancellationException e11) {
                                e2 = e11;
                                ref$BooleanRef2.f28135a = false;
                                throw e2;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            translator = lease2.getTranslator();
                            if (ref$BooleanRef2.f28135a && !lease2.getIsFailed() && lease2.getIsConfigured()) {
                                returnToIdle(translator);
                            } else {
                                closeTranslator(translator, "failed");
                            }
                            throw th2;
                        }
                    }
                    InterfaceC7416d interfaceC7416d = (InterfaceC7416d) c22141.L$1;
                    Function2 function3 = (Function2) c22141.L$0;
                    AbstractC11267qe.m20542b(obj3);
                    obj = interfaceC7416d;
                    function2 = function3;
                    c22141.L$0 = obj;
                    c22141.L$1 = lease;
                    c22141.L$2 = ref$BooleanRef;
                    c22141.label = 2;
                    Object objInvoke = function2.invoke(lease, c22141);
                    if (objInvoke != enumC9174a) {
                        obj2 = obj;
                        lease2 = lease;
                        obj3 = objInvoke;
                        ref$BooleanRef2 = ref$BooleanRef;
                        ref$BooleanRef2.f28135a = false;
                        translator2 = lease2.getTranslator();
                        if (ref$BooleanRef2.f28135a) {
                            closeTranslator(translator2, "failed");
                        } else {
                            closeTranslator(translator2, "failed");
                        }
                        ((C7419g) obj2).m15948e();
                        return obj3;
                    }
                    return enumC9174a;
                } catch (CancellationException e12) {
                    lease2 = lease;
                    e2 = e12;
                    ref$BooleanRef2 = ref$BooleanRef;
                    ref$BooleanRef2.f28135a = false;
                    throw e2;
                } catch (Throwable th4) {
                    lease2 = lease;
                    th2 = th4;
                    ref$BooleanRef2 = ref$BooleanRef;
                    translator = lease2.getTranslator();
                    if (ref$BooleanRef2.f28135a) {
                        closeTranslator(translator, "failed");
                    } else {
                        closeTranslator(translator, "failed");
                    }
                    throw th2;
                }
                synchronized (this.idleDeque) {
                    C7328k c7328k = this.idleDeque;
                    autoCloseable = (AutoCloseable) (c7328k.isEmpty() ? null : c7328k.removeLast());
                }
                lease = autoCloseable != null ? new Lease(this, autoCloseable, true) : new Lease(this, create(), false);
                ref$BooleanRef = new Ref$BooleanRef();
                ref$BooleanRef.f28135a = true;
            } catch (Throwable th5) {
                th = th5;
                ((C7419g) obj).m15948e();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            obj = c22141;
        }
    }
}
