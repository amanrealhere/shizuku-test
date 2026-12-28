package com.samsung.android.vexfwk.sdk.docscan;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.media.Image;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkDocumentCorners;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfiguration;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcess;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.Arrays;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\tJ\u001b\u0010\n\u001a\u00020\u000b\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u0002H\fH\u0002¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u0002H\f¢\u0006\u0002\u0010\u0011J0\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocEdgeSnap;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBase;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "configure", "Lcom/google/common/util/concurrent/ListenableFuture;", "validateImageBuffer", "", "T", "buffer", "(Ljava/lang/Object;)V", "setImage", "Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "(Ljava/lang/Object;)Lcom/google/common/util/concurrent/ListenableFuture;", "getAdjustedDocLine", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "originalCorners", "targetLineIndices", "Lkotlin/Pair;", "", "targetCorners", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkDocEdgeSnap extends VexFwkHelperBase<VexFwkDocEdgeSnap> {
    private static final int MAXIMUM_SUPPORTED_IMAGE_PIXELS = 12000000;
    private static final int STREAM_ID_IMAGE = 0;
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkDocEdgeSnap";
    private static final Lazy isAvailable$delegate = AbstractC11248pe.m20529b(new C3230a(2));

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R!\u0010\u000b\u001a\u00020\f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/docscan/VexFwkDocEdgeSnap$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_IMAGE", "", "MAXIMUM_SUPPORTED_IMAGE_PIXELS", "isAvailable", "", "isAvailable$annotations", "()Z", "isAvailable$delegate", "Lkotlin/Lazy;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final boolean isAvailable() {
            return ((Boolean) VexFwkDocEdgeSnap.isAvailable$delegate.getValue()).booleanValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$configure$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$configure$1", m18691f = "VexFwkDocEdgeSnap.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32261 extends AbstractC9534h implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$configure$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$Session;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$configure$1$1", m18691f = "VexFwkDocEdgeSnap.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$configure$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$configure$1$1$1", m18691f = "VexFwkDocEdgeSnap.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132351 extends AbstractC9534h implements Function2 {
                private /* synthetic */ Object L$0;
                int label;

                public C132351(Continuation<? super C132351> continuation) {
                    super(2, continuation);
                }

                @Override // su.AbstractC9527a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C132351 c132351 = new C132351(continuation);
                    c132351.L$0 = obj;
                    return c132351;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VexFwkHelperConfiguration.BufferStream bufferStream, Continuation<? super Unit> continuation) {
                    return ((C132351) create(bufferStream, continuation)).invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkHelperConfiguration.BufferStream bufferStream = (VexFwkHelperConfiguration.BufferStream) this.L$0;
                    bufferStream.setId(new Integer(0));
                    bufferStream.setType(VexFwkStreamType.BUFFER);
                    bufferStream.setUsage(VexFwkStreamUsage.IMAGE);
                    return Unit.f28134a;
                }
            }

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VexFwkHelperConfiguration.Session session, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(session, continuation)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                VexFwkHelperConfiguration.Session session = (VexFwkHelperConfiguration.Session) this.L$0;
                session.setUsecase(VexFwkUsecase.DOCUMENT_EDGE_SNAP);
                session.setInputBufferStream(new C132351(null));
                return Unit.f28134a;
            }
        }

        public C32261(Continuation<? super C32261> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32261 c32261 = new C32261(continuation);
            c32261.L$0 = obj;
            return c32261;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperConfiguration vexFwkHelperConfiguration, Continuation<? super Unit> continuation) {
            return ((C32261) create(vexFwkHelperConfiguration, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            ((VexFwkHelperConfiguration) this.L$0).setSession(new AnonymousClass1(null));
            return Unit.f28134a;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$getAdjustedDocLine$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$getAdjustedDocLine$1", m18691f = "VexFwkDocEdgeSnap.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32271 extends AbstractC9534h implements Function2 {
        final /* synthetic */ VexFwkDocumentCorners $originalCorners;
        final /* synthetic */ VexFwkDocumentCorners $targetCorners;
        final /* synthetic */ Pair $targetLineIndices;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$getAdjustedDocLine$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$getAdjustedDocLine$1$1", m18691f = "VexFwkDocEdgeSnap.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ int[] $lineIndicesArray;
            final /* synthetic */ VexFwkDocumentCorners $originalCorners;
            final /* synthetic */ VexFwkDocumentCorners $targetCorners;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$getAdjustedDocLine$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$getAdjustedDocLine$1$1$1", m18691f = "VexFwkDocEdgeSnap.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132361 extends AbstractC9534h implements Function3 {
                final /* synthetic */ int[] $lineIndicesArray;
                final /* synthetic */ VexFwkDocumentCorners $originalCorners;
                final /* synthetic */ VexFwkDocumentCorners $targetCorners;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C132361(int[] iArr, VexFwkDocumentCorners vexFwkDocumentCorners, VexFwkDocumentCorners vexFwkDocumentCorners2, Continuation<? super C132361> continuation) {
                    super(3, continuation);
                    this.$lineIndicesArray = iArr;
                    this.$originalCorners = vexFwkDocumentCorners;
                    this.$targetCorners = vexFwkDocumentCorners2;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(int[] iArr, VexFwkDocumentCorners vexFwkDocumentCorners, VexFwkDocumentCorners vexFwkDocumentCorners2, VexFwkMetadataNative vexFwkMetadataNative) {
                    vexFwkMetadataNative.set(VexFwkMetadataKey.PIPELINE_NAME.INSTANCE, "point");
                    vexFwkMetadataNative.set(VexFwkMetadataKey.DOCUMENT_LINE_INDEX.INSTANCE, iArr);
                    vexFwkMetadataNative.set(VexFwkMetadataKey.DOCUMENT_LINE_CURRENT_POINT.INSTANCE, vexFwkDocumentCorners);
                    vexFwkMetadataNative.set(VexFwkMetadataKey.DOCUMENT_LINE_NEW_POINT.INSTANCE, vexFwkDocumentCorners2);
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    C132361 c132361 = new C132361(this.$lineIndicesArray, this.$originalCorners, this.$targetCorners, continuation);
                    c132361.L$0 = vexFwkSessionRequest2;
                    return c132361.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    ((VexFwkSessionRequest) this.L$0).setSettingMetadata(new C3235f(this.$lineIndicesArray, this.$originalCorners, this.$targetCorners, 0));
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(int[] iArr, VexFwkDocumentCorners vexFwkDocumentCorners, VexFwkDocumentCorners vexFwkDocumentCorners2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$lineIndicesArray = iArr;
                this.$originalCorners = vexFwkDocumentCorners;
                this.$targetCorners = vexFwkDocumentCorners2;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$lineIndicesArray, this.$originalCorners, this.$targetCorners, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VexFwkHelperProcess.Request request, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(request, continuation)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                VexFwkHelperProcess.Request request = (VexFwkHelperProcess.Request) this.L$0;
                request.setUsecase(VexFwkUsecase.DOCUMENT_EDGE_SNAP);
                request.setOnRequestSetup(new C132361(this.$lineIndicesArray, this.$originalCorners, this.$targetCorners, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32271(Pair pair, VexFwkDocumentCorners vexFwkDocumentCorners, VexFwkDocumentCorners vexFwkDocumentCorners2, Continuation<? super C32271> continuation) {
            super(2, continuation);
            this.$targetLineIndices = pair;
            this.$originalCorners = vexFwkDocumentCorners;
            this.$targetCorners = vexFwkDocumentCorners2;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32271 c32271 = new C32271(this.$targetLineIndices, this.$originalCorners, this.$targetCorners, continuation);
            c32271.L$0 = obj;
            return c32271;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<VexFwkDocumentCorners> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32271) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            int[] iArr = {((Number) this.$targetLineIndices.f28131a).intValue(), ((Number) this.$targetLineIndices.f28132b).intValue()};
            String str = VexFwkDocEdgeSnap.TAG;
            VexFwkDocumentCorners vexFwkDocumentCorners = this.$originalCorners;
            String string = Arrays.toString(iArr);
            AbstractC6405j.m14277e(string, "toString(...)");
            Log.d(str, "getAdjustedDocLine started with originalCorners: " + vexFwkDocumentCorners + ",targetLineIndices: " + string + ", targetCorners: " + this.$targetCorners);
            vexFwkHelperProcess.setRequest(new AnonymousClass1(iArr, this.$originalCorners, this.$targetCorners, null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(null));
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$getAdjustedDocLine$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$getAdjustedDocLine$1$2", m18691f = "VexFwkDocEdgeSnap.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final VexFwkDocumentCorners invokeSuspend$lambda$1() {
                throw new IllegalStateException("No result for DOCUMENT_LINE_NEW_POINT");
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Result) obj).f28133a, (Continuation<? super VexFwkDocumentCorners>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) throws Throwable {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((Result) this.L$0).f28133a;
                Throwable thM14262a = Result.m14262a(obj2);
                if (thM14262a == null) {
                    return new VexFwkDocumentCorners((PointF[]) ((Collection) ((VexFwkSessionTotalResult) obj2).getResultMetadata().getOrElse(VexFwkMetadataKey.DOCUMENT_LINE_NEW_POINT.INSTANCE, new C3236g(0))).toArray(new PointF[0]));
                }
                AbstractC10177l0.m19457w("Failed to process request : ", VexFwkDocEdgeSnap.TAG, thM14262a);
                throw thM14262a;
            }

            public final Object invoke(Object obj, Continuation<? super VexFwkDocumentCorners> continuation) {
                return ((AnonymousClass2) create(new Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$setImage$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$setImage$1", m18691f = "VexFwkDocEdgeSnap.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32281 extends AbstractC9534h implements Function2 {
        final /* synthetic */ T $buffer;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$setImage$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$setImage$1$1", m18691f = "VexFwkDocEdgeSnap.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ T $buffer;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$setImage$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$setImage$1$1$1", m18691f = "VexFwkDocEdgeSnap.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132371 extends AbstractC9534h implements Function3 {
                final /* synthetic */ T $buffer;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C132371(T t5, Continuation<? super C132371> continuation) {
                    super(3, continuation);
                    this.$buffer = t5;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(Object obj, VexFwkSessionRequest.BufferSetter bufferSetter) {
                    bufferSetter.add(0, obj);
                    return Unit.f28134a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$1(VexFwkMetadataNative vexFwkMetadataNative) {
                    vexFwkMetadataNative.set(VexFwkMetadataKey.PIPELINE_NAME.INSTANCE, "default");
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    C132371 c132371 = new C132371(this.$buffer, continuation);
                    c132371.L$0 = vexFwkSessionRequest2;
                    return c132371.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkSessionRequest vexFwkSessionRequest = (VexFwkSessionRequest) this.L$0;
                    vexFwkSessionRequest.setInputBuffer(new C3232c(3, this.$buffer));
                    vexFwkSessionRequest.setSettingMetadata(new C3237h(0));
                    return Unit.f28134a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(T t5, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$buffer = t5;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$buffer, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VexFwkHelperProcess.Request request, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(request, continuation)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                VexFwkHelperProcess.Request request = (VexFwkHelperProcess.Request) this.L$0;
                request.setUsecase(VexFwkUsecase.DOCUMENT_EDGE_SNAP);
                request.setOnRequestSetup(new C132371(this.$buffer, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32281(T t5, Continuation<? super C32281> continuation) {
            super(2, continuation);
            this.$buffer = t5;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32281 c32281 = VexFwkDocEdgeSnap.this.new C32281(this.$buffer, continuation);
            c32281.L$0 = obj;
            return c32281;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<VexFwkNodeResultCode> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32281) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            VexFwkDocEdgeSnap.this.validateImageBuffer(this.$buffer);
            vexFwkHelperProcess.setRequest(new AnonymousClass1(this.$buffer, null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(null));
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$setImage$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.docscan.VexFwkDocEdgeSnap$setImage$1$2", m18691f = "VexFwkDocEdgeSnap.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final VexFwkNodeResultCode invokeSuspend$lambda$1() {
                Log.e(VexFwkDocEdgeSnap.TAG, "Failed to process request. Result code is null");
                return VexFwkNodeResultCode.PROCESS_FAIL;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Result) obj).f28133a, (Continuation<? super VexFwkNodeResultCode>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) throws Throwable {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((Result) this.L$0).f28133a;
                Throwable thM14262a = Result.m14262a(obj2);
                if (thM14262a == null) {
                    return ((VexFwkSessionTotalResult) obj2).getResultMetadata().getOrElse(VexFwkMetadataKey.RESULT_CODE.INSTANCE, new C3236g(1));
                }
                AbstractC10177l0.m19457w("Failed to process request : ", VexFwkDocEdgeSnap.TAG, thM14262a);
                throw thM14262a;
            }

            public final Object invoke(Object obj, Continuation<? super VexFwkNodeResultCode> continuation) {
                return ((AnonymousClass2) create(new Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    public VexFwkDocEdgeSnap(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAvailable_delegate$lambda$0() {
        return VexFwkHelperBase.INSTANCE.isAvailable(VexFwkUsecase.DOCUMENT_EDGE_SNAP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void validateImageBuffer(T buffer) {
        int width;
        int height;
        if (buffer instanceof Image) {
            Image image = (Image) buffer;
            width = image.getWidth();
            height = image.getHeight();
        } else {
            if (!(buffer instanceof Bitmap)) {
                throw new IllegalArgumentException("Unsupported buffer type. Supported types: Image, Bitmap");
            }
            Bitmap bitmap = (Bitmap) buffer;
            width = bitmap.getWidth();
            height = bitmap.getHeight();
        }
        int i11 = height * width;
        if (i11 > MAXIMUM_SUPPORTED_IMAGE_PIXELS) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "Image pixel count (", ") exceeds maximum supported pixels (12000000)"));
        }
    }

    public final ListenableFuture configure() {
        return supplyAsyncConfiguration(new C32261(null));
    }

    public final ListenableFuture getAdjustedDocLine(VexFwkDocumentCorners originalCorners, Pair targetLineIndices, VexFwkDocumentCorners targetCorners) {
        AbstractC6405j.m14278f(originalCorners, "originalCorners");
        AbstractC6405j.m14278f(targetLineIndices, "targetLineIndices");
        AbstractC6405j.m14278f(targetCorners, "targetCorners");
        return supplyAsyncProcess(new C32271(targetLineIndices, originalCorners, targetCorners, null));
    }

    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase
    public Context getContext() {
        return this.context;
    }

    public final <T> ListenableFuture setImage(T buffer) {
        return supplyAsyncProcess(new C32281(buffer, null));
    }
}
