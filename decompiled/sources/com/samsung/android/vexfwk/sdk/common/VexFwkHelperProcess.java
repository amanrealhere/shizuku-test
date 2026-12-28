package com.samsung.android.vexfwk.sdk.common;

import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004R9\u0010\n\u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rRn\u0010\u0010\u001aN\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0006j&\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u009c\u0001\u0010\u0019\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006j\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062B\u0010\u0016\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006j\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess;", "T", "", "<init>", "()V", "", "Lkotlin/Function2;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;", "Lkotlin/coroutines/Continuation;", "", "requests", "Ljava/util/List;", "getRequests", "()Ljava/util/List;", "Lkotlin/Result;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "finally", "Lkotlin/jvm/functions/Function2;", "getFinally", "()Lkotlin/jvm/functions/Function2;", "setFinally", "(Lkotlin/jvm/functions/Function2;)V", "value", "getRequest", "setRequest", "request", "Request", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkHelperProcess<T> {
    private Function2 finally;
    private final List<Function2> requests = new ArrayList();

    @Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012X\b\u0002\u0010\b\u001aR\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004j(\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004\u0012H\b\u0002\u0010\u000b\u001aB\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t\u0012H\b\u0002\u0010\r\u001aB\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J`\u0010\u0012\u001aR\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004j(\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JP\u0010\u0014\u001aB\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JP\u0010\u0016\u001aB\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u008a\u0002\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022X\b\u0002\u0010\b\u001aR\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004j(\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00042H\b\u0002\u0010\u000b\u001aB\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t2H\b\u0002\u0010\r\u001aB\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010&Rr\u0010\b\u001aR\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0004j(\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010*Rb\u0010\u000b\u001aB\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010.Rb\u0010\r\u001aB\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tj \b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010+\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010.¨\u00061"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;", "", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "usecase", "Lkotlin/Function3;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest;", "Lkotlin/coroutines/Continuation;", "", "onRequestSetup", "Lkotlin/Function2;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionPartialResult;", "onRequestProgressed", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "onRequestCompleted", "<init>", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "component1", "()Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "component2", "()Lkotlin/jvm/functions/Function3;", "component3", "()Lkotlin/jvm/functions/Function2;", "component4", "copy", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lcom/samsung/android/vexfwk/sdk/common/VexFwkHelperProcess$Request;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/samsung/android/vexfwk/session/VexFwkUsecase;", "getUsecase", "setUsecase", "(Lcom/samsung/android/vexfwk/session/VexFwkUsecase;)V", "Lkotlin/jvm/functions/Function3;", "getOnRequestSetup", "setOnRequestSetup", "(Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function2;", "getOnRequestProgressed", "setOnRequestProgressed", "(Lkotlin/jvm/functions/Function2;)V", "getOnRequestCompleted", "setOnRequestCompleted", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Request {
        private Function2 onRequestCompleted;
        private Function2 onRequestProgressed;
        private Function3 onRequestSetup;
        private VexFwkUsecase usecase;

        public Request() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ Request copy$default(Request request, VexFwkUsecase vexFwkUsecase, Function3 function3, Function2 function2, Function2 function4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                vexFwkUsecase = request.usecase;
            }
            if ((i11 & 2) != 0) {
                function3 = request.onRequestSetup;
            }
            if ((i11 & 4) != 0) {
                function2 = request.onRequestProgressed;
            }
            if ((i11 & 8) != 0) {
                function4 = request.onRequestCompleted;
            }
            return request.copy(vexFwkUsecase, function3, function2, function4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VexFwkUsecase getUsecase() {
            return this.usecase;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Function3 getOnRequestSetup() {
            return this.onRequestSetup;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Function2 getOnRequestProgressed() {
            return this.onRequestProgressed;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Function2 getOnRequestCompleted() {
            return this.onRequestCompleted;
        }

        public final Request copy(VexFwkUsecase usecase, Function3 onRequestSetup, Function2 onRequestProgressed, Function2 onRequestCompleted) {
            return new Request(usecase, onRequestSetup, onRequestProgressed, onRequestCompleted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Request)) {
                return false;
            }
            Request request = (Request) other;
            return this.usecase == request.usecase && AbstractC6405j.m14274b(this.onRequestSetup, request.onRequestSetup) && AbstractC6405j.m14274b(this.onRequestProgressed, request.onRequestProgressed) && AbstractC6405j.m14274b(this.onRequestCompleted, request.onRequestCompleted);
        }

        public final Function2 getOnRequestCompleted() {
            return this.onRequestCompleted;
        }

        public final Function2 getOnRequestProgressed() {
            return this.onRequestProgressed;
        }

        public final Function3 getOnRequestSetup() {
            return this.onRequestSetup;
        }

        public final VexFwkUsecase getUsecase() {
            return this.usecase;
        }

        public int hashCode() {
            VexFwkUsecase vexFwkUsecase = this.usecase;
            int iHashCode = (vexFwkUsecase == null ? 0 : vexFwkUsecase.hashCode()) * 31;
            Function3 function3 = this.onRequestSetup;
            int iHashCode2 = (iHashCode + (function3 == null ? 0 : function3.hashCode())) * 31;
            Function2 function2 = this.onRequestProgressed;
            int iHashCode3 = (iHashCode2 + (function2 == null ? 0 : function2.hashCode())) * 31;
            Function2 function4 = this.onRequestCompleted;
            return iHashCode3 + (function4 != null ? function4.hashCode() : 0);
        }

        public final void setOnRequestCompleted(Function2 function2) {
            this.onRequestCompleted = function2;
        }

        public final void setOnRequestProgressed(Function2 function2) {
            this.onRequestProgressed = function2;
        }

        public final void setOnRequestSetup(Function3 function3) {
            this.onRequestSetup = function3;
        }

        public final void setUsecase(VexFwkUsecase vexFwkUsecase) {
            this.usecase = vexFwkUsecase;
        }

        public String toString() {
            return "Request(usecase=" + this.usecase + ", onRequestSetup=" + this.onRequestSetup + ", onRequestProgressed=" + this.onRequestProgressed + ", onRequestCompleted=" + this.onRequestCompleted + ")";
        }

        public Request(VexFwkUsecase vexFwkUsecase, Function3 function3, Function2 function2, Function2 function4) {
            this.usecase = vexFwkUsecase;
            this.onRequestSetup = function3;
            this.onRequestProgressed = function2;
            this.onRequestCompleted = function4;
        }

        public /* synthetic */ Request(VexFwkUsecase vexFwkUsecase, Function3 function3, Function2 function2, Function2 function4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : vexFwkUsecase, (i11 & 2) != 0 ? null : function3, (i11 & 4) != 0 ? null : function2, (i11 & 8) != 0 ? null : function4);
        }
    }

    public final Function2 getFinally() {
        return this.finally;
    }

    public final Function2 getRequest() {
        return (Function2) AbstractC7332o.m15729Q(this.requests);
    }

    public final List<Function2> getRequests() {
        return this.requests;
    }

    public final void setFinally(Function2 function2) {
        this.finally = function2;
    }

    public final void setRequest(Function2 value) {
        AbstractC6405j.m14278f(value, "value");
        this.requests.add(value);
    }
}
