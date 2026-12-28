package com.samsung.android.vexfwk.sdk.barcode;

import af.C0244b;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import com.samsung.android.vexfwk.param.VexFwkBarcodeList;
import com.samsung.android.vexfwk.param.VexFwkBarcodeScanResult;
import com.samsung.android.vexfwk.param.VexFwkBarcodeScannerImageType;
import com.samsung.android.vexfwk.param.VexFwkBarcodeScannerMode;
import com.samsung.android.vexfwk.param.VexFwkBarcodeScannerUsecase;
import com.samsung.android.vexfwk.param.VexFwkNodeResultCode;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperConfiguration;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperProcess;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkYuvByteBuffer;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7330m;
import mu.C7339v;
import p083d4.C3905q0;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0019\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\tJ(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u0002H\u0012H\u0002¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010\u0016\u001a\u00020\u0017J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\u0006\u0010\u0013\u001a\u00020\u0018R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/barcode/VexFwkBarcodeScanner;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperBase;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "configure", "Lcom/google/common/util/concurrent/ListenableFuture;", "mode", "Lcom/samsung/android/vexfwk/param/VexFwkBarcodeScannerMode;", "maxCount", "", "barcodeUsecase", "Lcom/samsung/android/vexfwk/param/VexFwkBarcodeScannerUsecase;", "scanImpl", "Lcom/samsung/android/vexfwk/sdk/barcode/VexFwkBarcodeScanner$Result;", "T", "buffer", "(Ljava/lang/Object;)Lcom/google/common/util/concurrent/ListenableFuture;", "scan", "bitmap", "Landroid/graphics/Bitmap;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkYuvByteBuffer;", "Companion", "Result", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkBarcodeScanner extends VexFwkHelperBase<VexFwkBarcodeScanner> {
    private static final int DEFAULT_MAX_COUNT = 1;
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkBarcodeScanner";
    private static final VexFwkBarcodeScannerUsecase DEFAULT_USECASE = VexFwkBarcodeScannerUsecase.QR_DM;
    private static final boolean isAvailable = VexFwkHelperBase.INSTANCE.isAvailable(VexFwkUsecase.BARCODE_SCAN);
    private static final Lazy supportedModesInternal$delegate = AbstractC11248pe.m20529b(new C0244b(8));
    private static final Lazy supportedModes$delegate = AbstractC11248pe.m20529b(new C0244b(9));
    private static final Lazy supportedMaxCount$delegate = AbstractC11248pe.m20529b(new C0244b(10));
    private static final Lazy supportedUseCases$delegate = AbstractC11248pe.m20529b(new C0244b(11));
    private static final Lazy supportedImageTypes$delegate = AbstractC11248pe.m20529b(new C0244b(12));

    @Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\r\u0010\u0010R\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0016\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u001b\u0010\u001cR!\u0010\u001e\u001a\u00020\t8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0016\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b \u0010!R'\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u00188FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0016\u0012\u0004\b$\u0010\u0003\u001a\u0004\b%\u0010\u001cR'\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00188FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b+\u0010\u0016\u0012\u0004\b)\u0010\u0003\u001a\u0004\b*\u0010\u001c¨\u0006,"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/barcode/VexFwkBarcodeScanner$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "DEFAULT_MAX_COUNT", "DEFAULT_USECASE", "Lcom/samsung/android/vexfwk/param/VexFwkBarcodeScannerUsecase;", "isAvailable", "", "isAvailable$annotations", "()Z", "supportedModesInternal", "", "getSupportedModesInternal", "()[I", "supportedModesInternal$delegate", "Lkotlin/Lazy;", "supportedModes", "", "Lcom/samsung/android/vexfwk/param/VexFwkBarcodeScannerMode;", "getSupportedModes$annotations", "getSupportedModes", "()Ljava/util/List;", "supportedModes$delegate", "supportedMaxCount", "getSupportedMaxCount$annotations", "getSupportedMaxCount", "()I", "supportedMaxCount$delegate", "supportedUseCases", "getSupportedUseCases$annotations", "getSupportedUseCases", "supportedUseCases$delegate", "supportedImageTypes", "Lcom/samsung/android/vexfwk/param/VexFwkBarcodeScannerImageType;", "getSupportedImageTypes$annotations", "getSupportedImageTypes", "supportedImageTypes$delegate", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getSupportedImageTypes$annotations() {
        }

        public static /* synthetic */ void getSupportedMaxCount$annotations() {
        }

        public static /* synthetic */ void getSupportedModes$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int[] getSupportedModesInternal() {
            return (int[]) VexFwkBarcodeScanner.supportedModesInternal$delegate.getValue();
        }

        public static /* synthetic */ void getSupportedUseCases$annotations() {
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final List<VexFwkBarcodeScannerImageType> getSupportedImageTypes() {
            return (List) VexFwkBarcodeScanner.supportedImageTypes$delegate.getValue();
        }

        public final int getSupportedMaxCount() {
            return ((Number) VexFwkBarcodeScanner.supportedMaxCount$delegate.getValue()).intValue();
        }

        public final List<VexFwkBarcodeScannerMode> getSupportedModes() {
            return (List) VexFwkBarcodeScanner.supportedModes$delegate.getValue();
        }

        public final List<VexFwkBarcodeScannerUsecase> getSupportedUseCases() {
            return (List) VexFwkBarcodeScanner.supportedUseCases$delegate.getValue();
        }

        public final boolean isAvailable() {
            return VexFwkBarcodeScanner.isAvailable;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/barcode/VexFwkBarcodeScanner$Result;", "", "<init>", "()V", "Success", "Error", "Lcom/samsung/android/vexfwk/sdk/barcode/VexFwkBarcodeScanner$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/barcode/VexFwkBarcodeScanner$Result$Success;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static abstract class Result {

        @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/barcode/VexFwkBarcodeScanner$Result$Error;", "Lcom/samsung/android/vexfwk/sdk/barcode/VexFwkBarcodeScanner$Result;", "resultCode", "Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "<init>", "(Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;)V", "getResultCode", "()Lcom/samsung/android/vexfwk/param/VexFwkNodeResultCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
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

        @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/barcode/VexFwkBarcodeScanner$Result$Success;", "Lcom/samsung/android/vexfwk/sdk/barcode/VexFwkBarcodeScanner$Result;", "results", "", "Lcom/samsung/android/vexfwk/param/VexFwkBarcodeScanResult;", "<init>", "(Ljava/util/List;)V", "getResults", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final /* data */ class Success extends Result {
            private final List<VexFwkBarcodeScanResult> results;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(List<VexFwkBarcodeScanResult> results) {
                super(null);
                AbstractC6405j.m14278f(results, "results");
                this.results = results;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, List list, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    list = success.results;
                }
                return success.copy(list);
            }

            public final List<VexFwkBarcodeScanResult> component1() {
                return this.results;
            }

            public final Success copy(List<VexFwkBarcodeScanResult> results) {
                AbstractC6405j.m14278f(results, "results");
                return new Success(results);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && AbstractC6405j.m14274b(this.results, ((Success) other).results);
            }

            public final List<VexFwkBarcodeScanResult> getResults() {
                return this.results;
            }

            public int hashCode() {
                return this.results.hashCode();
            }

            public String toString() {
                return AbstractC8471a.m17549j("Success(results=", ")", this.results);
            }
        }

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Result() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$configure$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$configure$1", m18691f = "VexFwkBarcodeScanner.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32031 extends AbstractC9534h implements Function2 {
        final /* synthetic */ VexFwkBarcodeScannerUsecase $barcodeUsecase;
        final /* synthetic */ int $maxCount;
        final /* synthetic */ VexFwkBarcodeScannerMode $mode;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$configure$1$4, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$Session;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$configure$1$4", m18691f = "VexFwkBarcodeScanner.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass4 extends AbstractC9534h implements Function2 {
            final /* synthetic */ VexFwkBarcodeScannerUsecase $barcodeUsecase;
            final /* synthetic */ int $maxCount;
            final /* synthetic */ VexFwkBarcodeScannerMode $mode;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$configure$1$4$1, reason: invalid class name */
            @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$configure$1$4$1", m18691f = "VexFwkBarcodeScanner.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
                final /* synthetic */ VexFwkBarcodeScannerUsecase $barcodeUsecase;
                final /* synthetic */ int $maxCount;
                final /* synthetic */ VexFwkBarcodeScannerMode $mode;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(VexFwkBarcodeScannerMode vexFwkBarcodeScannerMode, int i11, VexFwkBarcodeScannerUsecase vexFwkBarcodeScannerUsecase, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$mode = vexFwkBarcodeScannerMode;
                    this.$maxCount = i11;
                    this.$barcodeUsecase = vexFwkBarcodeScannerUsecase;
                }

                @Override // su.AbstractC9527a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$mode, this.$maxCount, this.$barcodeUsecase, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VexFwkMetadataNative vexFwkMetadataNative, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(vexFwkMetadataNative, continuation)).invokeSuspend(Unit.f28134a);
                }

                @Override // su.AbstractC9527a
                public final Object invokeSuspend(Object obj) {
                    EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    VexFwkMetadataNative vexFwkMetadataNative = (VexFwkMetadataNative) this.L$0;
                    vexFwkMetadataNative.set(VexFwkMetadataKey.BARCODE_SCANNER_MODE.INSTANCE, new Integer(this.$mode.getValue()));
                    vexFwkMetadataNative.set(VexFwkMetadataKey.BARCODE_SCANNER_MAX_COUNT.INSTANCE, new Integer(this.$maxCount));
                    vexFwkMetadataNative.set(VexFwkMetadataKey.BARCODE_SCANNER_USECASE.INSTANCE, new Integer(this.$barcodeUsecase.getValue()));
                    return Unit.f28134a;
                }
            }

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$configure$1$4$2, reason: invalid class name */
            @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperConfiguration$BufferStream;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$configure$1$4$2", m18691f = "VexFwkBarcodeScanner.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
                private /* synthetic */ Object L$0;
                int label;

                public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                }

                @Override // su.AbstractC9527a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                    anonymousClass2.L$0 = obj;
                    return anonymousClass2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VexFwkHelperConfiguration.BufferStream bufferStream, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(bufferStream, continuation)).invokeSuspend(Unit.f28134a);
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(VexFwkBarcodeScannerMode vexFwkBarcodeScannerMode, int i11, VexFwkBarcodeScannerUsecase vexFwkBarcodeScannerUsecase, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$mode = vexFwkBarcodeScannerMode;
                this.$maxCount = i11;
                this.$barcodeUsecase = vexFwkBarcodeScannerUsecase;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$mode, this.$maxCount, this.$barcodeUsecase, continuation);
                anonymousClass4.L$0 = obj;
                return anonymousClass4;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(VexFwkHelperConfiguration.Session session, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(session, continuation)).invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                VexFwkHelperConfiguration.Session session = (VexFwkHelperConfiguration.Session) this.L$0;
                session.setUsecase(VexFwkUsecase.BARCODE_SCAN);
                session.setConfigMetadata(new AnonymousClass1(this.$mode, this.$maxCount, this.$barcodeUsecase, null));
                session.setInputBufferStream(new AnonymousClass2(null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32031(VexFwkBarcodeScannerMode vexFwkBarcodeScannerMode, int i11, VexFwkBarcodeScannerUsecase vexFwkBarcodeScannerUsecase, Continuation<? super C32031> continuation) {
            super(2, continuation);
            this.$mode = vexFwkBarcodeScannerMode;
            this.$maxCount = i11;
            this.$barcodeUsecase = vexFwkBarcodeScannerUsecase;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32031 c32031 = new C32031(this.$mode, this.$maxCount, this.$barcodeUsecase, continuation);
            c32031.L$0 = obj;
            return c32031;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperConfiguration vexFwkHelperConfiguration, Continuation<? super Unit> continuation) {
            return ((C32031) create(vexFwkHelperConfiguration, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperConfiguration vexFwkHelperConfiguration = (VexFwkHelperConfiguration) this.L$0;
            Companion companion = VexFwkBarcodeScanner.INSTANCE;
            boolean zContains = companion.getSupportedModes().contains(this.$mode);
            VexFwkBarcodeScannerMode vexFwkBarcodeScannerMode = this.$mode;
            if (!zContains) {
                throw new IllegalStateException(("Unsupported barcode scanner mode " + vexFwkBarcodeScannerMode + ", supported modes are " + companion.getSupportedModes()).toString());
            }
            int i11 = this.$maxCount;
            if (1 > i11 || i11 > companion.getSupportedMaxCount()) {
                throw new IllegalStateException(AbstractC8471a.m17545f(companion.getSupportedMaxCount(), "maxCount must be between 1 and ").toString());
            }
            boolean zContains2 = companion.getSupportedUseCases().contains(this.$barcodeUsecase);
            VexFwkBarcodeScannerUsecase vexFwkBarcodeScannerUsecase = this.$barcodeUsecase;
            if (zContains2) {
                vexFwkHelperConfiguration.setSession(new AnonymousClass4(this.$mode, this.$maxCount, vexFwkBarcodeScannerUsecase, null));
                return Unit.f28134a;
            }
            throw new IllegalStateException(("Unsupported barcode scanner usecase " + vexFwkBarcodeScannerUsecase + ", supported usecases are " + companion.getSupportedUseCases()).toString());
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$scanImpl$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "Lcom/samsung/android/vexfwk/sdk/barcode/VexFwkBarcodeScanner$Result;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$scanImpl$1", m18691f = "VexFwkBarcodeScanner.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C32041 extends AbstractC9534h implements Function2 {
        final /* synthetic */ T $buffer;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$scanImpl$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$scanImpl$1$1", m18691f = "VexFwkBarcodeScanner.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ T $buffer;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$scanImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "<unused var>", "request", "", "<anonymous>", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;)V"}, m14257k = 3, m14258mv = {2, 0, 0})
            @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$scanImpl$1$1$1", m18691f = "VexFwkBarcodeScanner.kt", m18692l = {}, m18693m = "invokeSuspend")
            public static final class C132341 extends AbstractC9534h implements Function3 {
                final /* synthetic */ T $buffer;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C132341(T t5, Continuation<? super C132341> continuation) {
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
                    C132341 c132341 = new C132341(this.$buffer, continuation);
                    c132341.L$0 = vexFwkSessionRequest2;
                    return c132341.invokeSuspend(Unit.f28134a);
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
                    vexFwkSessionRequest.setInputBuffer(new Function1() { // from class: com.samsung.android.vexfwk.sdk.barcode.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VexFwkBarcodeScanner.C32041.AnonymousClass1.C132341.invokeSuspend$lambda$0(t5, (VexFwkSessionRequest.BufferSetter) obj2);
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
                request.setUsecase(VexFwkUsecase.BARCODE_SCAN);
                request.setOnRequestSetup(new C132341(this.$buffer, null));
                return Unit.f28134a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32041(T t5, Continuation<? super C32041> continuation) {
            super(2, continuation);
            this.$buffer = t5;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32041 c32041 = new C32041(this.$buffer, continuation);
            c32041.L$0 = obj;
            return c32041;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VexFwkHelperProcess<Result> vexFwkHelperProcess, Continuation<? super Unit> continuation) {
            return ((C32041) create(vexFwkHelperProcess, continuation)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            VexFwkHelperProcess vexFwkHelperProcess = (VexFwkHelperProcess) this.L$0;
            Log.d(VexFwkBarcodeScanner.TAG, "scanImpl E");
            vexFwkHelperProcess.setRequest(new AnonymousClass1(this.$buffer, null));
            vexFwkHelperProcess.setFinally(new AnonymousClass2(null));
            Log.d(VexFwkBarcodeScanner.TAG, "scanImpl X");
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$scanImpl$1$2, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/vexfwk/sdk/barcode/VexFwkBarcodeScanner$Result;", "totalResult", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.vexfwk.sdk.barcode.VexFwkBarcodeScanner$scanImpl$1$2", m18691f = "VexFwkBarcodeScanner.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass2 extends AbstractC9534h implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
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
                List<VexFwkBarcodeScanResult> results;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                Object obj2 = ((kotlin.Result) this.L$0).f28133a;
                Throwable thM14262a = kotlin.Result.m14262a(obj2);
                if (thM14262a != null) {
                    Log.e(VexFwkBarcodeScanner.TAG, "Failed to process request", thM14262a);
                    throw thM14262a;
                }
                VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) obj2;
                VexFwkNodeResultCode vexFwkNodeResultCode = (VexFwkNodeResultCode) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.RESULT_CODE.INSTANCE);
                if (vexFwkNodeResultCode == null) {
                    return new Result.Error(VexFwkNodeResultCode.PROCESS_FAIL);
                }
                if (vexFwkNodeResultCode != VexFwkNodeResultCode.OK) {
                    return new Result.Error(vexFwkNodeResultCode);
                }
                VexFwkBarcodeList vexFwkBarcodeList = (VexFwkBarcodeList) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.BARCODE_RESULT.INSTANCE);
                if (vexFwkBarcodeList == null || (results = vexFwkBarcodeList.getResults()) == null) {
                    results = C7339v.f30921a;
                }
                return new Result.Success(results);
            }

            public final Object invoke(Object obj, Continuation<? super Result> continuation) {
                return ((AnonymousClass2) create(new kotlin.Result(obj), continuation)).invokeSuspend(Unit.f28134a);
            }
        }
    }

    public VexFwkBarcodeScanner(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
    }

    public static /* synthetic */ ListenableFuture configure$default(VexFwkBarcodeScanner vexFwkBarcodeScanner, VexFwkBarcodeScannerMode vexFwkBarcodeScannerMode, int i11, VexFwkBarcodeScannerUsecase vexFwkBarcodeScannerUsecase, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 1;
        }
        if ((i12 & 4) != 0) {
            vexFwkBarcodeScannerUsecase = DEFAULT_USECASE;
        }
        return vexFwkBarcodeScanner.configure(vexFwkBarcodeScannerMode, i11, vexFwkBarcodeScannerUsecase);
    }

    public static final List<VexFwkBarcodeScannerImageType> getSupportedImageTypes() {
        return INSTANCE.getSupportedImageTypes();
    }

    public static final int getSupportedMaxCount() {
        return INSTANCE.getSupportedMaxCount();
    }

    public static final List<VexFwkBarcodeScannerMode> getSupportedModes() {
        return INSTANCE.getSupportedModes();
    }

    public static final List<VexFwkBarcodeScannerUsecase> getSupportedUseCases() {
        return INSTANCE.getSupportedUseCases();
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    private final <T> ListenableFuture scanImpl(T buffer) {
        return supplyAsyncProcess(new C32041(buffer, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List supportedImageTypes_delegate$lambda$8() {
        if (isAvailable) {
            return INSTANCE.getSupportedModesInternal() == null ? AbstractC7333p.m15779i(VexFwkBarcodeScannerImageType.BITMAP) : AbstractC7333p.m15780j(VexFwkBarcodeScannerImageType.BITMAP, VexFwkBarcodeScannerImageType.YUV_420);
        }
        return C7339v.f30921a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int supportedMaxCount_delegate$lambda$4() {
        Integer num = (Integer) VexFwkHelperBase.INSTANCE.getProperties(VexFwkUsecase.BARCODE_SCAN, VexFwkMetadataKey.PROPERTY_BARCODE_SCANNER_SUPPORTED_MAX_COUNT.INSTANCE);
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int[] supportedModesInternal_delegate$lambda$0() {
        return (int[]) VexFwkHelperBase.INSTANCE.getProperties(VexFwkUsecase.BARCODE_SCAN, VexFwkMetadataKey.PROPERTY_BARCODE_SCANNER_SUPPORTED_MODES.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List supportedModes_delegate$lambda$3() {
        if (!isAvailable) {
            return C7339v.f30921a;
        }
        int[] supportedModesInternal = INSTANCE.getSupportedModesInternal();
        if (supportedModesInternal == null) {
            return AbstractC7333p.m15779i(VexFwkBarcodeScannerMode.SINGLE);
        }
        C7330m c7330m = new C7330m(supportedModesInternal);
        ArrayList arrayList = new ArrayList();
        C3905q0 c3905q0 = new C3905q0(6, c7330m);
        while (c3905q0.hasNext()) {
            VexFwkBarcodeScannerMode vexFwkBarcodeScannerModeFromInt = VexFwkBarcodeScannerMode.INSTANCE.fromInt(((Number) c3905q0.next()).intValue());
            if (vexFwkBarcodeScannerModeFromInt != null) {
                arrayList.add(vexFwkBarcodeScannerModeFromInt);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List supportedUseCases_delegate$lambda$7() {
        int[] iArr = (int[]) VexFwkHelperBase.INSTANCE.getProperties(VexFwkUsecase.BARCODE_SCAN, VexFwkMetadataKey.PROPERTY_BARCODE_SCANNER_SUPPORTED_USECASES.INSTANCE);
        if (iArr == null) {
            return isAvailable ? AbstractC7333p.m15779i(VexFwkBarcodeScannerUsecase.QR_DM) : C7339v.f30921a;
        }
        C7330m c7330m = new C7330m(iArr);
        ArrayList arrayList = new ArrayList();
        C3905q0 c3905q0 = new C3905q0(6, c7330m);
        while (c3905q0.hasNext()) {
            VexFwkBarcodeScannerUsecase vexFwkBarcodeScannerUsecaseFromInt = VexFwkBarcodeScannerUsecase.INSTANCE.fromInt(((Number) c3905q0.next()).intValue());
            if (vexFwkBarcodeScannerUsecaseFromInt != null) {
                arrayList.add(vexFwkBarcodeScannerUsecaseFromInt);
            }
        }
        return arrayList;
    }

    public final ListenableFuture configure() {
        VexFwkBarcodeScannerMode vexFwkBarcodeScannerMode = (VexFwkBarcodeScannerMode) AbstractC7332o.m15722J(INSTANCE.getSupportedModes());
        if (vexFwkBarcodeScannerMode == null) {
            vexFwkBarcodeScannerMode = VexFwkBarcodeScannerMode.SINGLE;
        }
        return configure(vexFwkBarcodeScannerMode, 1, DEFAULT_USECASE);
    }

    @Override // com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase
    public Context getContext() {
        return this.context;
    }

    public final ListenableFuture scan(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return scanImpl(bitmap);
    }

    public final ListenableFuture scan(VexFwkYuvByteBuffer buffer) {
        AbstractC6405j.m14278f(buffer, "buffer");
        return scanImpl(buffer);
    }

    public final ListenableFuture configure(VexFwkBarcodeScannerMode mode, int maxCount, VexFwkBarcodeScannerUsecase barcodeUsecase) {
        AbstractC6405j.m14278f(mode, "mode");
        AbstractC6405j.m14278f(barcodeUsecase, "barcodeUsecase");
        return supplyAsyncConfiguration(new C32031(mode, maxCount, barcodeUsecase, null));
    }
}
