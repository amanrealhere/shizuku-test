package com.samsung.android.vexfwk.sdk.common;

import af.C0254l;
import android.util.Log;
import android.view.Surface;
import androidx.room.C0624a0;
import com.arcsoft.libarccommon.parameters.ASVLOFFSCREEN;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.vexfwk.extensions.CollectionsKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSession;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.session.VexFwkStreamInoutDirection;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import lu.C6864m;
import p021ay.AbstractC0878d0;
import p257k3.AbstractC6317a;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 )*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0005)*+,-B[\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012B\u0010\u000b\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006j\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0082@¢\u0006\u0004\b\u0013\u0010\u0012J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0018\u0010\u0012J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001dH\u0086@¢\u0006\u0004\b\u001e\u0010\u0012R\u0014\u0010\u0005\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fRP\u0010\u000b\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006j\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R&\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010%\u001a\u00020$8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006."}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture;", "T", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "helper", "Lkotlin/Function2;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration;", "Lkotlin/coroutines/Continuation;", "", "", "configurationInitializer", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$Config;", "buildConfigMap", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitConfigMap", "futureConfig", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionConfigRequest;", "createSessionConfig", "(Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$Config;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "usecase", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;", "awaitSession", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getAllSessions", "Ljava/lang/Object;", "Lkotlin/jvm/functions/Function2;", "Lkotlinx/coroutines/CompletableDeferred;", "configMap", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture$OnCompletedCallback;", "onCompletedCallback", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture$OnCompletedCallback;", "getOnCompletedCallback", "()Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBaseFuture$OnCompletedCallback;", "Companion", "Stream", "BufferStream", "SurfaceStream", "Config", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkHelperConfigurationFuture<T> extends VexFwkHelperBaseFuture<T> {
    private static final String TAG = "VexFwkHelperConfigurationFuture";
    private final CompletableDeferred configMap;
    private final Function2 configurationInitializer;
    private final T helper;
    private final VexFwkHelperBaseFuture.OnCompletedCallback onCompletedCallback;

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture$1", m18691f = "VexFwkHelperConfigurationFuture.kt", m18692l = {MOCRLang.GURMUKHI}, m18693m = "invokeSuspend")
    public static final class C32121 extends AbstractC9534h implements Function2 {
        Object L$0;
        int label;
        final /* synthetic */ VexFwkHelperConfigurationFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32121(VexFwkHelperConfigurationFuture<T> vexFwkHelperConfigurationFuture, Continuation<? super C32121> continuation) {
            super(2, continuation);
            this.this$0 = vexFwkHelperConfigurationFuture;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C32121(this.this$0, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            CompletableDeferred completableDeferred;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                CompletableDeferred completableDeferred2 = ((VexFwkHelperConfigurationFuture) this.this$0).configMap;
                VexFwkHelperConfigurationFuture<T> vexFwkHelperConfigurationFuture = this.this$0;
                this.L$0 = completableDeferred2;
                this.label = 1;
                Object objBuildConfigMap = vexFwkHelperConfigurationFuture.buildConfigMap(this);
                if (objBuildConfigMap == enumC9174a) {
                    return enumC9174a;
                }
                obj = objBuildConfigMap;
                completableDeferred = completableDeferred2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                completableDeferred = (CompletableDeferred) this.L$0;
                AbstractC11267qe.m20542b(obj);
            }
            return Boolean.valueOf(completableDeferred.m14306M(obj));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C32121) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    @Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\b\u0018\u0000 *2\u00020\u0001:\u0001*B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J1\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$BufferStream;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$Stream;", "id", "", "direction", "Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "type", "Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "usage", "Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", "<init>", "(ILcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;Lcom/samsung/android/vexfwk/session/VexFwkStreamType;Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;)V", "getId", "()I", "getDirection", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "getType", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "getUsage", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", IParameterKey.SRC_WIDTH, "getWidth", IParameterKey.SRC_HEIGHT, "getHeight", "format", "getFormat", "surface", "Landroid/view/Surface;", "getSurface", "()Landroid/view/Surface;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class BufferStream implements Stream {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final VexFwkStreamInoutDirection direction;
        private final int format;
        private final int height;
        private final int id;
        private final Surface surface;
        private final VexFwkStreamType type;
        private final VexFwkStreamUsage usage;
        private final int width;

        @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$BufferStream$Companion;", "", "<init>", "()V", "from", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$BufferStream;", "stream", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;", "direction", "Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final BufferStream from(VexFwkHelperConfiguration.BufferStream stream, VexFwkStreamInoutDirection direction) {
                AbstractC6405j.m14278f(stream, "stream");
                AbstractC6405j.m14278f(direction, "direction");
                Integer id2 = stream.getId();
                if (id2 == null) {
                    throw new IllegalStateException(("Stream ID is not specified for stream " + stream).toString());
                }
                int iIntValue = id2.intValue();
                VexFwkStreamType type = stream.getType();
                if (type == null) {
                    throw new IllegalStateException(("Stream type is not specified for stream " + stream).toString());
                }
                VexFwkStreamUsage usage = stream.getUsage();
                if (usage != null) {
                    return new BufferStream(iIntValue, direction, type, usage);
                }
                throw new IllegalStateException(("Stream usage is not specified for stream " + stream).toString());
            }

            private Companion() {
            }
        }

        public BufferStream(int i11, VexFwkStreamInoutDirection direction, VexFwkStreamType type, VexFwkStreamUsage usage) {
            AbstractC6405j.m14278f(direction, "direction");
            AbstractC6405j.m14278f(type, "type");
            AbstractC6405j.m14278f(usage, "usage");
            this.id = i11;
            this.direction = direction;
            this.type = type;
            this.usage = usage;
            this.width = -1;
            this.height = -1;
            this.format = -1;
        }

        public static /* synthetic */ BufferStream copy$default(BufferStream bufferStream, int i11, VexFwkStreamInoutDirection vexFwkStreamInoutDirection, VexFwkStreamType vexFwkStreamType, VexFwkStreamUsage vexFwkStreamUsage, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i11 = bufferStream.id;
            }
            if ((i12 & 2) != 0) {
                vexFwkStreamInoutDirection = bufferStream.direction;
            }
            if ((i12 & 4) != 0) {
                vexFwkStreamType = bufferStream.type;
            }
            if ((i12 & 8) != 0) {
                vexFwkStreamUsage = bufferStream.usage;
            }
            return bufferStream.copy(i11, vexFwkStreamInoutDirection, vexFwkStreamType, vexFwkStreamUsage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VexFwkStreamInoutDirection getDirection() {
            return this.direction;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final VexFwkStreamType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VexFwkStreamUsage getUsage() {
            return this.usage;
        }

        public final BufferStream copy(int id2, VexFwkStreamInoutDirection direction, VexFwkStreamType type, VexFwkStreamUsage usage) {
            AbstractC6405j.m14278f(direction, "direction");
            AbstractC6405j.m14278f(type, "type");
            AbstractC6405j.m14278f(usage, "usage");
            return new BufferStream(id2, direction, type, usage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BufferStream)) {
                return false;
            }
            BufferStream bufferStream = (BufferStream) other;
            return this.id == bufferStream.id && this.direction == bufferStream.direction && this.type == bufferStream.type && this.usage == bufferStream.usage;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public VexFwkStreamInoutDirection getDirection() {
            return this.direction;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public int getFormat() {
            return this.format;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public int getHeight() {
            return this.height;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public int getId() {
            return this.id;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public Surface getSurface() {
            return this.surface;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public VexFwkStreamType getType() {
            return this.type;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public VexFwkStreamUsage getUsage() {
            return this.usage;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public int getWidth() {
            return this.width;
        }

        public int hashCode() {
            return this.usage.hashCode() + ((this.type.hashCode() + ((this.direction.hashCode() + (Integer.hashCode(this.id) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "BufferStream(id=" + this.id + ", direction=" + this.direction + ", type=" + this.type + ", usage=" + this.usage + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001B÷\u0002\u0012F\u0010\u0006\u001aB\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j \b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002\u0012H\u0010\t\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u0007\u0012H\u0010\u000b\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u0007\u0012H\u0010\f\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u0007\u0012H\u0010\r\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJP\u0010\u0010\u001aB\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j \b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JR\u0010\u0012\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JR\u0010\u0014\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013JR\u0010\u0015\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013JR\u0010\u0016\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u008a\u0003\u0010\u0017\u001a\u00020\u00002H\b\u0002\u0010\u0006\u001aB\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j \b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00022J\b\u0002\u0010\t\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u00072J\b\u0002\u0010\u000b\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u00072J\b\u0002\u0010\f\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u00072J\b\u0002\u0010\r\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"RW\u0010\u0006\u001aB\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0002j \b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0011RY\u0010\t\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0013RY\u0010\u000b\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b'\u0010\u0013RY\u0010\f\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b(\u0010\u0013RY\u0010\r\u001aD\u0012@\u0012>\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b)\u0010\u0013R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$Config;", "", "Lkotlin/Function2;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "Lkotlin/coroutines/Continuation;", "", "configMetadata", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;", "inputBufferStreams", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$SurfaceStream;", "inputSurfaceStreams", "outputBufferStreams", "outputSurfaceStreams", "<init>", "(Lkotlin/jvm/functions/Function2;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "component1", "()Lkotlin/jvm/functions/Function2;", "component2", "()Ljava/util/List;", "component3", "component4", "component5", "copy", "(Lkotlin/jvm/functions/Function2;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$Config;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function2;", "getConfigMetadata", "Ljava/util/List;", "getInputBufferStreams", "getInputSurfaceStreams", "getOutputBufferStreams", "getOutputSurfaceStreams", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;", "session", "Lkotlinx/coroutines/CompletableDeferred;", "getSession", "()Lkotlinx/coroutines/CompletableDeferred;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Config {
        private final Function2 configMetadata;
        private final List<Function2> inputBufferStreams;
        private final List<Function2> inputSurfaceStreams;
        private final List<Function2> outputBufferStreams;
        private final List<Function2> outputSurfaceStreams;
        private final CompletableDeferred session;

        /* JADX WARN: Multi-variable type inference failed */
        public Config(Function2 function2, List<? extends Function2> inputBufferStreams, List<? extends Function2> inputSurfaceStreams, List<? extends Function2> outputBufferStreams, List<? extends Function2> outputSurfaceStreams) {
            AbstractC6405j.m14278f(inputBufferStreams, "inputBufferStreams");
            AbstractC6405j.m14278f(inputSurfaceStreams, "inputSurfaceStreams");
            AbstractC6405j.m14278f(outputBufferStreams, "outputBufferStreams");
            AbstractC6405j.m14278f(outputSurfaceStreams, "outputSurfaceStreams");
            this.configMetadata = function2;
            this.inputBufferStreams = inputBufferStreams;
            this.inputSurfaceStreams = inputSurfaceStreams;
            this.outputBufferStreams = outputBufferStreams;
            this.outputSurfaceStreams = outputSurfaceStreams;
            this.session = AbstractC0878d0.m2360b();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Config copy$default(Config config, Function2 function2, List list, List list2, List list3, List list4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                function2 = config.configMetadata;
            }
            if ((i11 & 2) != 0) {
                list = config.inputBufferStreams;
            }
            if ((i11 & 4) != 0) {
                list2 = config.inputSurfaceStreams;
            }
            if ((i11 & 8) != 0) {
                list3 = config.outputBufferStreams;
            }
            if ((i11 & 16) != 0) {
                list4 = config.outputSurfaceStreams;
            }
            List list5 = list4;
            List list6 = list2;
            return config.copy(function2, list, list6, list3, list5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Function2 getConfigMetadata() {
            return this.configMetadata;
        }

        public final List<Function2> component2() {
            return this.inputBufferStreams;
        }

        public final List<Function2> component3() {
            return this.inputSurfaceStreams;
        }

        public final List<Function2> component4() {
            return this.outputBufferStreams;
        }

        public final List<Function2> component5() {
            return this.outputSurfaceStreams;
        }

        public final Config copy(Function2 configMetadata, List<? extends Function2> inputBufferStreams, List<? extends Function2> inputSurfaceStreams, List<? extends Function2> outputBufferStreams, List<? extends Function2> outputSurfaceStreams) {
            AbstractC6405j.m14278f(inputBufferStreams, "inputBufferStreams");
            AbstractC6405j.m14278f(inputSurfaceStreams, "inputSurfaceStreams");
            AbstractC6405j.m14278f(outputBufferStreams, "outputBufferStreams");
            AbstractC6405j.m14278f(outputSurfaceStreams, "outputSurfaceStreams");
            return new Config(configMetadata, inputBufferStreams, inputSurfaceStreams, outputBufferStreams, outputSurfaceStreams);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return AbstractC6405j.m14274b(this.configMetadata, config.configMetadata) && AbstractC6405j.m14274b(this.inputBufferStreams, config.inputBufferStreams) && AbstractC6405j.m14274b(this.inputSurfaceStreams, config.inputSurfaceStreams) && AbstractC6405j.m14274b(this.outputBufferStreams, config.outputBufferStreams) && AbstractC6405j.m14274b(this.outputSurfaceStreams, config.outputSurfaceStreams);
        }

        public final Function2 getConfigMetadata() {
            return this.configMetadata;
        }

        public final List<Function2> getInputBufferStreams() {
            return this.inputBufferStreams;
        }

        public final List<Function2> getInputSurfaceStreams() {
            return this.inputSurfaceStreams;
        }

        public final List<Function2> getOutputBufferStreams() {
            return this.outputBufferStreams;
        }

        public final List<Function2> getOutputSurfaceStreams() {
            return this.outputSurfaceStreams;
        }

        public final CompletableDeferred getSession() {
            return this.session;
        }

        public int hashCode() {
            Function2 function2 = this.configMetadata;
            return this.outputSurfaceStreams.hashCode() + AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC8471a.m17541b((function2 == null ? 0 : function2.hashCode()) * 31, 31, this.inputBufferStreams), 31, this.inputSurfaceStreams), 31, this.outputBufferStreams);
        }

        public String toString() {
            return "Config(configMetadata=" + this.configMetadata + ", inputBufferStreams=" + this.inputBufferStreams + ", inputSurfaceStreams=" + this.inputSurfaceStreams + ", outputBufferStreams=" + this.outputBufferStreams + ", outputSurfaceStreams=" + this.outputSurfaceStreams + ")";
        }
    }

    @Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u0012\u0010\u0014\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u0012\u0010\u0016\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0005R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$Stream;", "", "id", "", "getId", "()I", "direction", "Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "getDirection", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "type", "Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "getType", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "usage", "Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", "getUsage", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", IParameterKey.SRC_WIDTH, "getWidth", IParameterKey.SRC_HEIGHT, "getHeight", "format", "getFormat", "surface", "Landroid/view/Surface;", "getSurface", "()Landroid/view/Surface;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public interface Stream {
        VexFwkStreamInoutDirection getDirection();

        int getFormat();

        int getHeight();

        int getId();

        Surface getSurface();

        VexFwkStreamType getType();

        VexFwkStreamUsage getUsage();

        int getWidth();
    }

    @Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\b\u0018\u0000 .2\u00020\u0001:\u0001.BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003J[\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$SurfaceStream;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$Stream;", "id", "", "direction", "Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "type", "Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "usage", "Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "format", "surface", "Landroid/view/Surface;", "<init>", "(ILcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;Lcom/samsung/android/vexfwk/session/VexFwkStreamType;Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;IIILandroid/view/Surface;)V", "getId", "()I", "getDirection", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "getType", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamType;", "getUsage", "()Lcom/samsung/android/vexfwk/session/VexFwkStreamUsage;", "getWidth", "getHeight", "getFormat", "getSurface", "()Landroid/view/Surface;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class SurfaceStream implements Stream {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final VexFwkStreamInoutDirection direction;
        private final int format;
        private final int height;
        private final int id;
        private final Surface surface;
        private final VexFwkStreamType type;
        private final VexFwkStreamUsage usage;
        private final int width;

        @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$SurfaceStream$Companion;", "", "<init>", "()V", "from", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$SurfaceStream;", "stream", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$SurfaceStream;", "direction", "Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final SurfaceStream from(VexFwkHelperConfiguration.SurfaceStream stream, VexFwkStreamInoutDirection direction) {
                AbstractC6405j.m14278f(stream, "stream");
                AbstractC6405j.m14278f(direction, "direction");
                Integer id2 = stream.getId();
                if (id2 == null) {
                    throw new IllegalStateException(("Stream ID is not specified for stream " + stream).toString());
                }
                int iIntValue = id2.intValue();
                VexFwkStreamType type = stream.getType();
                if (type == null) {
                    throw new IllegalStateException(("Stream type is not specified for stream " + stream).toString());
                }
                VexFwkStreamUsage usage = stream.getUsage();
                if (usage == null) {
                    throw new IllegalStateException(("Stream usage is not specified for stream " + stream).toString());
                }
                Integer width = stream.getWidth();
                if (width == null) {
                    throw new IllegalStateException(("Width is not specified for stream " + stream).toString());
                }
                int iIntValue2 = width.intValue();
                Integer height = stream.getHeight();
                if (height == null) {
                    throw new IllegalStateException(("Height is not specified for stream " + stream).toString());
                }
                int iIntValue3 = height.intValue();
                Integer format = stream.getFormat();
                if (format != null) {
                    return new SurfaceStream(iIntValue, direction, type, usage, iIntValue2, iIntValue3, format.intValue(), stream.getSurface());
                }
                throw new IllegalStateException(("Format is not specified for stream " + stream).toString());
            }

            private Companion() {
            }
        }

        public SurfaceStream(int i11, VexFwkStreamInoutDirection direction, VexFwkStreamType type, VexFwkStreamUsage usage, int i12, int i13, int i14, Surface surface) {
            AbstractC6405j.m14278f(direction, "direction");
            AbstractC6405j.m14278f(type, "type");
            AbstractC6405j.m14278f(usage, "usage");
            this.id = i11;
            this.direction = direction;
            this.type = type;
            this.usage = usage;
            this.width = i12;
            this.height = i13;
            this.format = i14;
            this.surface = surface;
        }

        public static /* synthetic */ SurfaceStream copy$default(SurfaceStream surfaceStream, int i11, VexFwkStreamInoutDirection vexFwkStreamInoutDirection, VexFwkStreamType vexFwkStreamType, VexFwkStreamUsage vexFwkStreamUsage, int i12, int i13, int i14, Surface surface, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i11 = surfaceStream.id;
            }
            if ((i15 & 2) != 0) {
                vexFwkStreamInoutDirection = surfaceStream.direction;
            }
            if ((i15 & 4) != 0) {
                vexFwkStreamType = surfaceStream.type;
            }
            if ((i15 & 8) != 0) {
                vexFwkStreamUsage = surfaceStream.usage;
            }
            if ((i15 & 16) != 0) {
                i12 = surfaceStream.width;
            }
            if ((i15 & 32) != 0) {
                i13 = surfaceStream.height;
            }
            if ((i15 & 64) != 0) {
                i14 = surfaceStream.format;
            }
            if ((i15 & 128) != 0) {
                surface = surfaceStream.surface;
            }
            int i16 = i14;
            Surface surface2 = surface;
            int i17 = i12;
            int i18 = i13;
            return surfaceStream.copy(i11, vexFwkStreamInoutDirection, vexFwkStreamType, vexFwkStreamUsage, i17, i18, i16, surface2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VexFwkStreamInoutDirection getDirection() {
            return this.direction;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final VexFwkStreamType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final VexFwkStreamUsage getUsage() {
            return this.usage;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getFormat() {
            return this.format;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Surface getSurface() {
            return this.surface;
        }

        public final SurfaceStream copy(int id2, VexFwkStreamInoutDirection direction, VexFwkStreamType type, VexFwkStreamUsage usage, int width, int height, int format, Surface surface) {
            AbstractC6405j.m14278f(direction, "direction");
            AbstractC6405j.m14278f(type, "type");
            AbstractC6405j.m14278f(usage, "usage");
            return new SurfaceStream(id2, direction, type, usage, width, height, format, surface);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SurfaceStream)) {
                return false;
            }
            SurfaceStream surfaceStream = (SurfaceStream) other;
            return this.id == surfaceStream.id && this.direction == surfaceStream.direction && this.type == surfaceStream.type && this.usage == surfaceStream.usage && this.width == surfaceStream.width && this.height == surfaceStream.height && this.format == surfaceStream.format && AbstractC6405j.m14274b(this.surface, surfaceStream.surface);
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public VexFwkStreamInoutDirection getDirection() {
            return this.direction;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public int getFormat() {
            return this.format;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public int getHeight() {
            return this.height;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public int getId() {
            return this.id;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public Surface getSurface() {
            return this.surface;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public VexFwkStreamType getType() {
            return this.type;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public VexFwkStreamUsage getUsage() {
            return this.usage;
        }

        @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Stream
        public int getWidth() {
            return this.width;
        }

        public int hashCode() {
            int iM8485b = AbstractC2834b.m8485b(this.format, AbstractC2834b.m8485b(this.height, AbstractC2834b.m8485b(this.width, (this.usage.hashCode() + ((this.type.hashCode() + ((this.direction.hashCode() + (Integer.hashCode(this.id) * 31)) * 31)) * 31)) * 31, 31), 31), 31);
            Surface surface = this.surface;
            return iM8485b + (surface == null ? 0 : surface.hashCode());
        }

        public String toString() {
            int i11 = this.id;
            VexFwkStreamInoutDirection vexFwkStreamInoutDirection = this.direction;
            VexFwkStreamType vexFwkStreamType = this.type;
            VexFwkStreamUsage vexFwkStreamUsage = this.usage;
            int i12 = this.width;
            int i13 = this.height;
            int i14 = this.format;
            Surface surface = this.surface;
            StringBuilder sb2 = new StringBuilder("SurfaceStream(id=");
            sb2.append(i11);
            sb2.append(", direction=");
            sb2.append(vexFwkStreamInoutDirection);
            sb2.append(", type=");
            sb2.append(vexFwkStreamType);
            sb2.append(", usage=");
            sb2.append(vexFwkStreamUsage);
            sb2.append(", width=");
            AbstractC6317a.m14178v(sb2, i12, ", height=", i13, ", format=");
            sb2.append(i14);
            sb2.append(", surface=");
            sb2.append(surface);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture$awaitSession$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture", m18691f = "VexFwkHelperConfigurationFuture.kt", m18692l = {291, 295}, m18693m = "awaitSession")
    public static final class C32131 extends AbstractC9529c {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ VexFwkHelperConfigurationFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32131(VexFwkHelperConfigurationFuture<T> vexFwkHelperConfigurationFuture, Continuation<? super C32131> continuation) {
            super(continuation);
            this.this$0 = vexFwkHelperConfigurationFuture;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.awaitSession(null, this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture$buildConfigMap$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture", m18691f = "VexFwkHelperConfigurationFuture.kt", m18692l = {179, LlmServiceConst.Error.Code.DEVICE_WATCH_ON_DEVICE_PACKAGE_ERROR}, m18693m = "buildConfigMap")
    public static final class C32141 extends AbstractC9529c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ VexFwkHelperConfigurationFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32141(VexFwkHelperConfigurationFuture<T> vexFwkHelperConfigurationFuture, Continuation<? super C32141> continuation) {
            super(continuation);
            this.this$0 = vexFwkHelperConfigurationFuture;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.buildConfigMap(this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture$createSessionConfig$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture", m18691f = "VexFwkHelperConfigurationFuture.kt", m18692l = {211, 219, 224, 229, 234}, m18693m = "createSessionConfig")
    public static final class C32151 extends AbstractC9529c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ VexFwkHelperConfigurationFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32151(VexFwkHelperConfigurationFuture<T> vexFwkHelperConfigurationFuture, Continuation<? super C32151> continuation) {
            super(continuation);
            this.this$0 = vexFwkHelperConfigurationFuture;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.createSessionConfig(null, this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture$execute$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture", m18691f = "VexFwkHelperConfigurationFuture.kt", m18692l = {ScoverState.TYPE_NFC_SMART_COVER, ScoverState.TYPE_NFC_SMART_COVER, 283}, m18693m = "execute")
    public static final class C32161 extends AbstractC9529c {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ VexFwkHelperConfigurationFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32161(VexFwkHelperConfigurationFuture<T> vexFwkHelperConfigurationFuture, Continuation<? super C32161> continuation) {
            super(continuation);
            this.this$0 = vexFwkHelperConfigurationFuture;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.execute(this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture$execute$2 */
    @Metadata(m14255d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\n"}, m14256d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSession;", "<destruct>", "", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfigurationFuture$Config;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture$execute$2", m18691f = "VexFwkHelperConfigurationFuture.kt", m18692l = {ASVLOFFSCREEN.ASVL_PAF_RGB16_R5G6B5}, m18693m = "invokeSuspend")
    public static final class C32172 extends AbstractC9534h implements Function2 {
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ VexFwkHelperConfigurationFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32172(VexFwkHelperConfigurationFuture<T> vexFwkHelperConfigurationFuture, Continuation<? super C32172> continuation) {
            super(2, continuation);
            this.this$0 = vexFwkHelperConfigurationFuture;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32172 c32172 = new C32172(this.this$0, continuation);
            c32172.L$0 = obj;
            return c32172;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            VexFwkUsecase vexFwkUsecase;
            Config config;
            C6415t c6415t;
            C6415t c6415t2;
            C6415t c6415t3;
            Object objM20541a;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                Map.Entry entry = (Map.Entry) this.L$0;
                vexFwkUsecase = (VexFwkUsecase) entry.getKey();
                config = (Config) entry.getValue();
                C6415t c6415t4 = new C6415t();
                c6415t = new C6415t();
                VexFwkHelperConfigurationFuture<T> vexFwkHelperConfigurationFuture = this.this$0;
                try {
                    AbstractC0878d0.m2374p(getContext());
                    this.L$0 = vexFwkUsecase;
                    this.L$1 = config;
                    this.L$2 = c6415t4;
                    this.L$3 = c6415t;
                    this.L$4 = c6415t4;
                    this.label = 1;
                    Object objCreateSessionConfig = vexFwkHelperConfigurationFuture.createSessionConfig(config, this);
                    if (objCreateSessionConfig == enumC9174a) {
                        return enumC9174a;
                    }
                    c6415t3 = c6415t4;
                    obj = objCreateSessionConfig;
                    c6415t2 = c6415t3;
                } catch (Throwable th2) {
                    th = th2;
                    c6415t2 = c6415t4;
                    objM20541a = AbstractC11267qe.m20541a(th);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6415t3 = (C6415t) this.L$4;
                c6415t = (C6415t) this.L$3;
                c6415t2 = (C6415t) this.L$2;
                config = (Config) this.L$1;
                vexFwkUsecase = (VexFwkUsecase) this.L$0;
                try {
                    AbstractC11267qe.m20542b(obj);
                } catch (Throwable th3) {
                    th = th3;
                    objM20541a = AbstractC11267qe.m20541a(th);
                }
            }
            c6415t3.f28155a = obj;
            AbstractC0878d0.m2374p(getContext());
            c6415t.f28155a = new VexFwkSession(vexFwkUsecase);
            AbstractC0878d0.m2374p(getContext());
            ((VexFwkSession) c6415t.f28155a).configure((VexFwkSessionConfigRequest) c6415t2.f28155a);
            objM20541a = (VexFwkSession) c6415t.f28155a;
            if (!(objM20541a instanceof C6864m)) {
                config.getSession().m14306M((VexFwkSession) objM20541a);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                if (thM14262a instanceof CancellationException) {
                    Log.i(VexFwkHelperConfigurationFuture.TAG, "Cancelled while configuring session for usecase " + vexFwkUsecase);
                } else {
                    Log.e(VexFwkHelperConfigurationFuture.TAG, "Failed to configure session for usecase " + vexFwkUsecase, thM14262a);
                }
                config.getSession().mo2465L(thM14262a);
                VexFwkSessionConfigRequest vexFwkSessionConfigRequest = (VexFwkSessionConfigRequest) c6415t2.f28155a;
                if (vexFwkSessionConfigRequest != null) {
                    vexFwkSessionConfigRequest.close();
                }
                VexFwkSession vexFwkSession = (VexFwkSession) c6415t.f28155a;
                if (vexFwkSession != null) {
                    vexFwkSession.close();
                }
            }
            return new Result(objM20541a);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Map.Entry<? extends VexFwkUsecase, Config> entry, Continuation<? super Result> continuation) {
            return ((C32172) create(entry, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture$getAllSessions$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture", m18691f = "VexFwkHelperConfigurationFuture.kt", m18692l = {299, 300}, m18693m = "getAllSessions")
    public static final class C32181 extends AbstractC9529c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ VexFwkHelperConfigurationFuture<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32181(VexFwkHelperConfigurationFuture<T> vexFwkHelperConfigurationFuture, Continuation<? super C32181> continuation) {
            super(continuation);
            this.this$0 = vexFwkHelperConfigurationFuture;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.getAllSessions(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexFwkHelperConfigurationFuture(CoroutineScope coroutineScope, T t5, Function2 configurationInitializer) {
        super(coroutineScope);
        AbstractC6405j.m14278f(coroutineScope, "coroutineScope");
        AbstractC6405j.m14278f(configurationInitializer, "configurationInitializer");
        this.helper = t5;
        this.configurationInitializer = configurationInitializer;
        this.configMap = AbstractC0878d0.m2360b();
        this.onCompletedCallback = new C0254l(17, this);
        AbstractC0878d0.m2365g(coroutineScope, null, null, new C32121(this, null), 3).mo2405J(new C0624a0(16, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(VexFwkHelperConfigurationFuture this$0, Throwable th2) {
        AbstractC6405j.m14278f(this$0, "this$0");
        boolean zMo2411T = this$0.configMap.mo2411T();
        Unit unit = Unit.f28134a;
        if (zMo2411T) {
            return unit;
        }
        if (th2 != null) {
            this$0.configMap.mo2465L(th2);
            return unit;
        }
        this$0.configMap.mo2465L(new IllegalStateException("Failed to build config map due to unknown reason"));
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitConfigMap(Continuation<? super Map<VexFwkUsecase, Config>> continuation) {
        return this.configMap.mo2387x(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00a1 -> B:30:0x00a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object buildConfigMap(kotlin.coroutines.Continuation<? super java.util.Map<com.samsung.android.vexfwk.session.VexFwkUsecase, com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Config>> r13) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.buildConfigMap(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x0226  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0163 -> B:37:0x0164). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x01c9 -> B:45:0x01cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0226 -> B:53:0x0228). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0288 -> B:61:0x028a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object createSessionConfig(com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.Config r26, kotlin.coroutines.Continuation<? super com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest> r27) {
        /*
            Method dump skipped, instruction units count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture.createSessionConfig(com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfigurationFuture$Config, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCompletedCallback$lambda$0(VexFwkHelperConfigurationFuture this$0) throws Throwable {
        AbstractC6405j.m14278f(this$0, "this$0");
        AbstractC0878d0.m2349G(C8703g.f36530a, new VexFwkHelperConfigurationFuture$onCompletedCallback$1$1(this$0, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object awaitSession(VexFwkUsecase vexFwkUsecase, Continuation<? super VexFwkSession> continuation) {
        C32131 c32131;
        if (continuation instanceof C32131) {
            c32131 = (C32131) continuation;
            int i11 = c32131.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c32131.label = i11 - Integer.MIN_VALUE;
            } else {
                c32131 = new C32131(this, continuation);
            }
        } else {
            c32131 = new C32131(this, continuation);
        }
        Object objAwaitConfigMap = c32131.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c32131.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objAwaitConfigMap);
            c32131.L$0 = vexFwkUsecase;
            c32131.label = 1;
            objAwaitConfigMap = awaitConfigMap(c32131);
            if (objAwaitConfigMap != enumC9174a) {
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objAwaitConfigMap);
            return objAwaitConfigMap;
        }
        vexFwkUsecase = (VexFwkUsecase) c32131.L$0;
        AbstractC11267qe.m20542b(objAwaitConfigMap);
        Object obj = ((Map) objAwaitConfigMap).get(vexFwkUsecase);
        if (obj == null) {
            throw new IllegalStateException(("No session found for usecase " + vexFwkUsecase).toString());
        }
        CompletableDeferred session = ((Config) obj).getSession();
        c32131.L$0 = null;
        c32131.label = 2;
        Object objMo2387x = session.mo2387x(c32131);
        return objMo2387x == enumC9174a ? enumC9174a : objMo2387x;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (p021ay.AbstractC0878d0.m2366h((java.util.Collection) r7, r0) == r1) goto L26;
     */
    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBaseFuture
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(Continuation<? super T> continuation) {
        C32161 c32161;
        if (continuation instanceof C32161) {
            c32161 = (C32161) continuation;
            int i11 = c32161.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c32161.label = i11 - Integer.MIN_VALUE;
            } else {
                c32161 = new C32161(this, continuation);
            }
        } else {
            c32161 = new C32161(this, continuation);
        }
        Object objAwaitConfigMap = c32161.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c32161.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objAwaitConfigMap);
            c32161.L$0 = this;
            c32161.label = 1;
            objAwaitConfigMap = awaitConfigMap(c32161);
            if (objAwaitConfigMap != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            this = (VexFwkHelperConfigurationFuture) c32161.L$0;
            AbstractC11267qe.m20542b(objAwaitConfigMap);
        } else if (i12 == 2) {
            this = (VexFwkHelperConfigurationFuture) c32161.L$0;
            AbstractC11267qe.m20542b(objAwaitConfigMap);
            c32161.L$0 = this;
            c32161.label = 3;
        } else {
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (VexFwkHelperConfigurationFuture) c32161.L$0;
            AbstractC11267qe.m20542b(objAwaitConfigMap);
        }
        return this.helper;
        C32172 c32172 = new C32172(this, null);
        c32161.L$0 = this;
        c32161.label = 2;
        objAwaitConfigMap = CollectionsKt.asyncEach((Map) objAwaitConfigMap, c32172, c32161);
        if (objAwaitConfigMap != enumC9174a) {
            c32161.L$0 = this;
            c32161.label = 3;
        }
        return enumC9174a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x0098  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        if (r7 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0085, code lost:
    
        if (r7 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0087, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0085 -> B:30:0x0088). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAllSessions(Continuation<? super List<VexFwkSession>> continuation) {
        C32181 c32181;
        Collection arrayList;
        VexFwkHelperConfigurationFuture<T> vexFwkHelperConfigurationFuture;
        Iterator<T> it;
        Object objM20541a;
        VexFwkSession vexFwkSession;
        if (continuation instanceof C32181) {
            c32181 = (C32181) continuation;
            int i11 = c32181.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c32181.label = i11 - Integer.MIN_VALUE;
            } else {
                c32181 = new C32181(this, continuation);
            }
        } else {
            c32181 = new C32181(this, continuation);
        }
        Object objAwaitConfigMap = c32181.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c32181.label;
        if (i12 != 0) {
            if (i12 == 1) {
                this = (VexFwkHelperConfigurationFuture) c32181.L$0;
                AbstractC11267qe.m20542b(objAwaitConfigMap);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) c32181.L$2;
                arrayList = (Collection) c32181.L$1;
                vexFwkHelperConfigurationFuture = (VexFwkHelperConfigurationFuture) c32181.L$0;
                try {
                    AbstractC11267qe.m20542b(objAwaitConfigMap);
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                    if (objM20541a instanceof C6864m) {
                        objM20541a = null;
                    }
                    vexFwkSession = (VexFwkSession) objM20541a;
                    if (vexFwkSession != null) {
                        arrayList.add(vexFwkSession);
                    }
                    if (!it.hasNext()) {
                        return (List) arrayList;
                    }
                    CompletableDeferred session = ((Config) it.next()).getSession();
                    c32181.L$0 = vexFwkHelperConfigurationFuture;
                    c32181.L$1 = arrayList;
                    c32181.L$2 = it;
                    c32181.label = 2;
                    objAwaitConfigMap = session.mo2387x(c32181);
                }
            }
            objM20541a = (VexFwkSession) objAwaitConfigMap;
            if (objM20541a instanceof C6864m) {
                objM20541a = null;
            }
            vexFwkSession = (VexFwkSession) objM20541a;
            if (vexFwkSession != null) {
                arrayList.add(vexFwkSession);
            }
            if (!it.hasNext()) {
                return (List) arrayList;
            }
            CompletableDeferred session2 = ((Config) it.next()).getSession();
            c32181.L$0 = vexFwkHelperConfigurationFuture;
            c32181.L$1 = arrayList;
            c32181.L$2 = it;
            c32181.label = 2;
            objAwaitConfigMap = session2.mo2387x(c32181);
        } else {
            AbstractC11267qe.m20542b(objAwaitConfigMap);
            c32181.L$0 = this;
            c32181.label = 1;
            objAwaitConfigMap = awaitConfigMap(c32181);
        }
        Collection collectionValues = ((Map) objAwaitConfigMap).values();
        arrayList = new ArrayList();
        vexFwkHelperConfigurationFuture = this;
        it = collectionValues.iterator();
        if (!it.hasNext()) {
            return (List) arrayList;
        }
        CompletableDeferred session3 = ((Config) it.next()).getSession();
        c32181.L$0 = vexFwkHelperConfigurationFuture;
        c32181.L$1 = arrayList;
        c32181.L$2 = it;
        c32181.label = 2;
        objAwaitConfigMap = session3.mo2387x(c32181);
    }

    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBaseFuture
    public VexFwkHelperBaseFuture.OnCompletedCallback getOnCompletedCallback() {
        return this.onCompletedCallback;
    }
}
