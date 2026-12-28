package com.samsung.android.vexfwk.sdk.imagecaption;

import android.content.Context;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfiguration;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcess;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import kotlin.Metadata;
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
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0012\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\t\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u0002H\fH\u0002¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u0010\u001a\u00020\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionGenerator;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBase;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "configure", "Lcom/google/common/util/concurrent/ListenableFuture;", "generateCaptionImpl", "Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionGenerator$Result;", "T", "buffer", "(Ljava/lang/Object;)Lcom/google/common/util/concurrent/ListenableFuture;", "generateCaption", "processParam", "Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionProcessParam;", "Companion", "Result", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageCaptionGenerator extends VexFwkHelperBase<VexFwkImageCaptionGenerator> {
    private static final int STREAM_ID_IMAGE = 0;
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkImageCaptionGenerator";
    private static final boolean isAvailable = VexFwkHelperBase.INSTANCE.isAvailable(VexFwkUsecase.IMAGE_CAPTION);

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionGenerator$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_IMAGE", "", "isAvailable", "", "isAvailable$annotations", "()Z", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final boolean isAvailable() {
            return VexFwkImageCaptionGenerator.isAvailable;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionGenerator$Result;", "", "<init>", "()V", "Success", "Error", "Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionGenerator$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionGenerator$Result$Success;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class Result {

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionGenerator$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionGenerator$Result;", "resultCode", "Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "<init>", "(Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;)V", "getResultCode", "()Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Error extends Result {
            private final VexFwkNodeResultCode resultCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(VexFwkNodeResultCode resultCode) {
                super(null);
                AbstractC6405j.m14278f(resultCode, "resultCode");
                this.resultCode = resultCode;
            }

            public static /* synthetic */ Error copy$default(Error error, VexFwkNodeResultCode vexFwkNodeResultCode, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    vexFwkNodeResultCode = error.resultCode;
                }
                return error.copy(vexFwkNodeResultCode);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final VexFwkNodeResultCode getResultCode() {
                return this.resultCode;
            }

            public final Error copy(VexFwkNodeResultCode resultCode) {
                AbstractC6405j.m14278f(resultCode, "resultCode");
                return new Error(resultCode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && this.resultCode == ((Error) other).resultCode;
            }

            public final VexFwkNodeResultCode getResultCode() {
                return this.resultCode;
            }

            public int hashCode() {
                return this.resultCode.hashCode();
            }

            public String toString() {
                return "Error(resultCode=" + this.resultCode + ")";
            }
        }

        @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionGenerator$Result$Success;", "Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionGenerator$Result;", "caption", "", "<init>", "(Ljava/lang/String;)V", "getCaption", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Success extends Result {
            private final String caption;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(String caption) {
                super(null);
                AbstractC6405j.m14278f(caption, "caption");
                this.caption = caption;
            }

            public static /* synthetic */ Success copy$default(Success success, String str, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    str = success.caption;
                }
                return success.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCaption() {
                return this.caption;
            }

            public final Success copy(String caption) {
                AbstractC6405j.m14278f(caption, "caption");
                return new Success(caption);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && AbstractC6405j.m14274b(this.caption, ((Success) other).caption);
            }

            public final String getCaption() {
                return this.caption;
            }

            public int hashCode() {
                return this.caption.hashCode();
            }

            public String toString() {
                return AbstractC2834b.m8493j("Success(caption=", this.caption, ")");
            }
        }

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Result() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$configure$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$configure$1", m18691f = "VexFwkImageCaptionGenerator.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32401 extends AbstractC9534h implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$configure$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$Session;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$configure$1$1", m18691f = "VexFwkImageCaptionGenerator.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$configure$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$configure$1$1$1", m18691f = "VexFwkImageCaptionGenerator.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132381 extends AbstractC9534h implements Function2 {
                private /* synthetic */ Object L$0;
                int label;

                public C132381(Continuation<? super C132381> continuation) {
                    super(2, continuation);
                }

                @Override // su.AbstractC9527a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C132381 c132381 = new C132381(continuation);
                    c132381.L$0 = obj;
                    return c132381;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VexFwkHelperConfiguration.BufferStream bufferStream, Continuation<? super Unit> continuation) {
                    return ((C132381) create(bufferStream, continuation)).invokeSuspend(Unit.f28134a);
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
                session.setUsecase(VexFwkUsecase.IMAGE_CAPTION);
                session.setInputBufferStream(new C132381(null));
                return Unit.f28134a;
            }
        }

        public C32401(Continuation<? super C32401> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32401 c32401 = new C32401(continuation);
            c32401.L$0 = obj;
            return c32401;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperConfiguration vexFwkHelperConfiguration, Continuation<? super Unit> continuation) {
            return ((C32401) create(vexFwkHelperConfiguration, continuation)).invokeSuspend(Unit.f28134a);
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

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$generateCaptionImpl$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionGenerator$Result;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$generateCaptionImpl$1", m18691f = "VexFwkImageCaptionGenerator.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32411 extends AbstractC9534h implements Function2 {
        final /* synthetic */ T $buffer;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$generateCaptionImpl$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$generateCaptionImpl$1$1", m18691f = "VexFwkImageCaptionGenerator.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ T $buffer;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$generateCaptionImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$generateCaptionImpl$1$1$1", m18691f = "VexFwkImageCaptionGenerator.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132391 extends AbstractC9534h implements Function3 {
                final /* synthetic */ T $buffer;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C132391(T t5, Continuation<? super C132391> continuation) {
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
                    C132391 c132391 = new C132391(this.$buffer, continuation);
                    c132391.L$0 = vexFwkSessionRequest2;
                    return c132391.invokeSuspend(Unit.f28134a);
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
                    vexFwkSessionRequest.setInputBuffer(new Function1() { // from class: com.samsung.android.vexfwk.sdk.imagecaption.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VexFwkImageCaptionGenerator.C32411.AnonymousClass1.C132391.invokeSuspend$lambda$0(t5, (VexFwkSessionRequest.BufferSetter) obj2);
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
                request.setUsecase(VexFwkUsecase.IMAGE_CAPTION);
                request.setOnRequestSetup(new C132391(this.$buffer, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32411(T t5, Continuation<? super C32411> continuation) {
            super(2, continuation);
            this.$buffer = t5;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32411 c32411 = new C32411(this.$buffer, continuation);
            c32411.L$0 = obj;
            return c32411;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<Result> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32411) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            Log.d(VexFwkImageCaptionGenerator.TAG, "generateCaptionImpl E");
            vexFwkHelperProcess.setRequest(new AnonymousClass1(this.$buffer, null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(null));
            Log.d(VexFwkImageCaptionGenerator.TAG, "generateCaptionImpl X");
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$generateCaptionImpl$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionGenerator$Result;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.imagecaption.VexFwkImageCaptionGenerator$generateCaptionImpl$1$2", m18691f = "VexFwkImageCaptionGenerator.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final String invokeSuspend$lambda$2() {
                throw new IllegalStateException("Image caption result is missing");
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((kotlin.Result) obj).f28133a, (Continuation<? super Result>) obj2);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) throws Throwable {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((kotlin.Result) this.L$0).f28133a;
                Throwable thM14262a = kotlin.Result.m14262a(obj2);
                if (thM14262a != null) {
                    AbstractC10177l0.m19457w("Failed to process request : ", VexFwkImageCaptionGenerator.TAG, thM14262a);
                    throw thM14262a;
                }
                VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) obj2;
                Object obj3 = vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
                if (obj3 == null) {
                    throw new IllegalStateException("Result code is null for the request");
                }
                VexFwkNodeResultCode vexFwkNodeResultCode = (VexFwkNodeResultCode) obj3;
                if (vexFwkNodeResultCode == VexFwkNodeResultCode.OK) {
                    return new Result.Success((String) vexFwkSessionTotalResult.getResultMetadata().getOrElse(VexFwkMetadataKey.IMAGE_CAPTION_RESULT.INSTANCE, new C3243b()));
                }
                Log.e(VexFwkImageCaptionGenerator.TAG, "Failed to generate caption ResultCode : " + vexFwkNodeResultCode);
                return new Result.Error(vexFwkNodeResultCode);
            }

            public final Object invoke(Object obj, Continuation<? super Result> continuation) {
                return ((AnonymousClass2) create(new kotlin.Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    public VexFwkImageCaptionGenerator(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
    }

    private final <T> ListenableFuture generateCaptionImpl(T buffer) {
        return supplyAsyncProcess(new C32411(buffer, null));
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    public final ListenableFuture configure() {
        return supplyAsyncConfiguration(new C32401(null));
    }

    public final ListenableFuture generateCaption(VexFwkImageCaptionProcessParam processParam) {
        AbstractC6405j.m14278f(processParam, "processParam");
        return generateCaptionImpl(processParam.getBitmap());
    }

    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase
    public Context getContext() {
        return this.context;
    }
}
