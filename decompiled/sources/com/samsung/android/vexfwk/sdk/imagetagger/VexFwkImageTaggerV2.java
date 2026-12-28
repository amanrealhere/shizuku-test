package com.samsung.android.vexfwk.sdk.imagetagger;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.param.VexFwkImageTaggerV2Result;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfiguration;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcess;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\t\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u0002H\fH\u0002¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0010\u001a\u00020\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetagger/VexFwkImageTaggerV2;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBase;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "configure", "Lcom/google/common/util/concurrent/ListenableFuture;", "detectImageTagsImpl", "Lcom/samsung/android/vexfwk/param/VexFwkImageTaggerV2Result;", "T", "buffer", "(Ljava/lang/Object;)Lcom/google/common/util/concurrent/ListenableFuture;", "detectImageTags", "image", "Landroid/graphics/Bitmap;", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageTaggerV2 extends VexFwkHelperBase<VexFwkImageTaggerV2> {
    private static final int STREAM_ID_IMAGE = 0;
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkImageTaggerV2";
    private static final boolean isAvailable = VexFwkHelperBase.INSTANCE.isAvailable(VexFwkUsecase.IMAGE_TAGGER_V2);

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagetagger/VexFwkImageTaggerV2$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_IMAGE", "", "isAvailable", "", "isAvailable$annotations", "()Z", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final boolean isAvailable() {
            return VexFwkImageTaggerV2.isAvailable;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$configure$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$configure$1", m18691f = "VexFwkImageTaggerV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32441 extends AbstractC9534h implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$configure$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$Session;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$configure$1$1", m18691f = "VexFwkImageTaggerV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$configure$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$configure$1$1$1", m18691f = "VexFwkImageTaggerV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132401 extends AbstractC9534h implements Function2 {
                private /* synthetic */ Object L$0;
                int label;

                public C132401(Continuation<? super C132401> continuation) {
                    super(2, continuation);
                }

                @Override // su.AbstractC9527a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C132401 c132401 = new C132401(continuation);
                    c132401.L$0 = obj;
                    return c132401;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VexFwkHelperConfiguration.BufferStream bufferStream, Continuation<? super Unit> continuation) {
                    return ((C132401) create(bufferStream, continuation)).invokeSuspend(Unit.f28134a);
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
                session.setUsecase(VexFwkUsecase.IMAGE_TAGGER_V2);
                session.setInputBufferStream(new C132401(null));
                return Unit.f28134a;
            }
        }

        public C32441(Continuation<? super C32441> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32441 c32441 = new C32441(continuation);
            c32441.L$0 = obj;
            return c32441;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperConfiguration vexFwkHelperConfiguration, Continuation<? super Unit> continuation) {
            return ((C32441) create(vexFwkHelperConfiguration, continuation)).invokeSuspend(Unit.f28134a);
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

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$detectImageTagsImpl$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/param/VexFwkImageTaggerV2Result;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$detectImageTagsImpl$1", m18691f = "VexFwkImageTaggerV2.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32451 extends AbstractC9534h implements Function2 {
        final /* synthetic */ T $buffer;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$detectImageTagsImpl$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$detectImageTagsImpl$1$1", m18691f = "VexFwkImageTaggerV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ T $buffer;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$detectImageTagsImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$detectImageTagsImpl$1$1$1", m18691f = "VexFwkImageTaggerV2.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132411 extends AbstractC9534h implements Function3 {
                final /* synthetic */ T $buffer;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C132411(T t5, Continuation<? super C132411> continuation) {
                    super(3, continuation);
                    this.$buffer = t5;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invokeSuspend$lambda$0(Object obj, VexFwkSessionRequest.BufferSetter bufferSetter) {
                    bufferSetter.add(0, obj);
                    return Unit.f28134a;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(VexFwkSessionRequest vexFwkSessionRequest, VexFwkSessionRequest vexFwkSessionRequest2, Continuation<? super Unit> continuation) {
                    C132411 c132411 = new C132411(this.$buffer, continuation);
                    c132411.L$0 = vexFwkSessionRequest2;
                    return c132411.invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkSessionRequest vexFwkSessionRequest = (VexFwkSessionRequest) this.L$0;
                    final T t5 = this.$buffer;
                    vexFwkSessionRequest.setInputBuffer(new Function1() { // from class: com.samsung.android.vexfwk.sdk.imagetagger.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VexFwkImageTaggerV2.C32451.AnonymousClass1.C132411.invokeSuspend$lambda$0(t5, (VexFwkSessionRequest.BufferSetter) obj2);
                        }
                    });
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
                request.setUsecase(VexFwkUsecase.IMAGE_TAGGER_V2);
                request.setOnRequestSetup(new C132411(this.$buffer, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32451(T t5, Continuation<? super C32451> continuation) {
            super(2, continuation);
            this.$buffer = t5;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32451 c32451 = new C32451(this.$buffer, continuation);
            c32451.L$0 = obj;
            return c32451;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<VexFwkImageTaggerV2Result> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32451) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            Log.d(VexFwkImageTaggerV2.TAG, "detectImageTagsImpl E");
            vexFwkHelperProcess.setRequest(new AnonymousClass1(this.$buffer, null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(null));
            Log.d(VexFwkImageTaggerV2.TAG, "detectImageTagsImpl X");
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$detectImageTagsImpl$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/param/VexFwkImageTaggerV2Result;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagetagger.VexFwkImageTaggerV2$detectImageTagsImpl$1$2", m18691f = "VexFwkImageTaggerV2.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final VexFwkImageTaggerV2Result invokeSuspend$lambda$1() {
                return new VexFwkImageTaggerV2Result(new HashSet());
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Result) obj).f28133a, (Continuation<? super VexFwkImageTaggerV2Result>) obj2);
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
                    return ((VexFwkSessionTotalResult) obj2).getResultMetadata().getOrElse(VexFwkMetadataKey.IMAGE_TAGGER_RESULT_V2.INSTANCE, new C3250e(0));
                }
                AbstractC10177l0.m19457w("Failed to process request : ", VexFwkImageTaggerV2.TAG, thM14262a);
                throw thM14262a;
            }

            public final Object invoke(Object obj, Continuation<? super VexFwkImageTaggerV2Result> continuation) {
                return ((AnonymousClass2) create(new Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    public VexFwkImageTaggerV2(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
    }

    private final <T> ListenableFuture detectImageTagsImpl(T buffer) {
        return supplyAsyncProcess(new C32451(buffer, null));
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    public final ListenableFuture configure() {
        return supplyAsyncConfiguration(new C32441(null));
    }

    public final ListenableFuture detectImageTags(Bitmap image) {
        AbstractC6405j.m14278f(image, "image");
        return detectImageTagsImpl(image);
    }

    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase
    public Context getContext() {
        return this.context;
    }
}
