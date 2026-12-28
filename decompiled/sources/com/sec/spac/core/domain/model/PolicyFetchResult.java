package com.sec.spac.core.domain.model;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import io.C5692e;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p403qr.C8668t1;
import p403qr.C8677w1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/PolicyFetchResult;", "", "Success", "NetworkFailure", "CancellationFailure", "VerificationFailure", "ParseFailure", "UnknownFailure", "Lcom/sec/spac/core/domain/model/PolicyFetchResult$CancellationFailure;", "Lcom/sec/spac/core/domain/model/PolicyFetchResult$NetworkFailure;", "Lcom/sec/spac/core/domain/model/PolicyFetchResult$ParseFailure;", "Lcom/sec/spac/core/domain/model/PolicyFetchResult$Success;", "Lcom/sec/spac/core/domain/model/PolicyFetchResult$UnknownFailure;", "Lcom/sec/spac/core/domain/model/PolicyFetchResult$VerificationFailure;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class PolicyFetchResult {

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \f2\u00020\u0001:\u0001\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/PolicyFetchResult$CancellationFailure;", "Lcom/sec/spac/core/domain/model/PolicyFetchResult;", "Lqr/w1;", "cause", "Lqr/w1;", "getCause", "()Lqr/w1;", "", Contract.MESSAGE, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "Companion", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class CancellationFailure extends PolicyFetchResult {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion();
        private final C8677w1 cause;
        private final String message;

        @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/PolicyFetchResult$CancellationFailure$Companion;", "", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Companion {
        }

        public CancellationFailure(C8677w1 c8677w1) {
            C8668t1 c8668t1 = c8677w1.f36480a;
            String str = (c8668t1 == null || (str = c8668t1.f36461b) == null) ? "Operation was cancelled" : str;
            this.cause = c8677w1;
            this.message = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CancellationFailure)) {
                return false;
            }
            CancellationFailure cancellationFailure = (CancellationFailure) obj;
            return AbstractC6405j.m14274b(this.cause, cancellationFailure.cause) && AbstractC6405j.m14274b(this.message, cancellationFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + (this.cause.hashCode() * 31);
        }

        public final String toString() {
            return "CancellationFailure(cause=" + this.cause + ", message=" + this.message + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \f2\u00020\u0001:\u0001\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/PolicyFetchResult$NetworkFailure;", "Lcom/sec/spac/core/domain/model/PolicyFetchResult;", "Lqr/w1;", "cause", "Lqr/w1;", "a", "()Lqr/w1;", "", Contract.MESSAGE, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Companion", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class NetworkFailure extends PolicyFetchResult {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion();
        private final C8677w1 cause;
        private final String message;

        @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/PolicyFetchResult$NetworkFailure$Companion;", "", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Companion {
        }

        public NetworkFailure(C8677w1 c8677w1) {
            C8668t1 c8668t1 = c8677w1.f36480a;
            String str = (c8668t1 == null || (str = c8668t1.f36461b) == null) ? "Network error occurred" : str;
            this.cause = c8677w1;
            this.message = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final C8677w1 getCause() {
            return this.cause;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NetworkFailure)) {
                return false;
            }
            NetworkFailure networkFailure = (NetworkFailure) obj;
            return AbstractC6405j.m14274b(this.cause, networkFailure.cause) && AbstractC6405j.m14274b(this.message, networkFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + (this.cause.hashCode() * 31);
        }

        public final String toString() {
            return "NetworkFailure(cause=" + this.cause + ", message=" + this.message + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/PolicyFetchResult$ParseFailure;", "Lcom/sec/spac/core/domain/model/PolicyFetchResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "a", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class ParseFailure extends PolicyFetchResult {
        private final Exception cause;
        private final String message;

        public ParseFailure(C8677w1 c8677w1) {
            String message = c8677w1.getMessage();
            message = message == null ? "Failed to parse policy data" : message;
            this.cause = c8677w1;
            this.message = message;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Exception getCause() {
            return this.cause;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParseFailure)) {
                return false;
            }
            ParseFailure parseFailure = (ParseFailure) obj;
            return AbstractC6405j.m14274b(this.cause, parseFailure.cause) && AbstractC6405j.m14274b(this.message, parseFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + (this.cause.hashCode() * 31);
        }

        public final String toString() {
            return "ParseFailure(cause=" + this.cause + ", message=" + this.message + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/PolicyFetchResult$Success;", "Lcom/sec/spac/core/domain/model/PolicyFetchResult;", "Lcom/sec/spac/core/domain/model/Policies;", "policies", "Lcom/sec/spac/core/domain/model/Policies;", "a", "()Lcom/sec/spac/core/domain/model/Policies;", "Lio/e;", "rawResponse", "Lio/e;", "b", "()Lio/e;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Success extends PolicyFetchResult {
        private final Policies policies;
        private final C5692e rawResponse;

        public Success(Policies policies, C5692e c5692e) {
            this.policies = policies;
            this.rawResponse = c5692e;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Policies getPolicies() {
            return this.policies;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final C5692e getRawResponse() {
            return this.rawResponse;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            Success success = (Success) obj;
            return AbstractC6405j.m14274b(this.policies, success.policies) && AbstractC6405j.m14274b(this.rawResponse, success.rawResponse);
        }

        public final int hashCode() {
            return this.rawResponse.hashCode() + (this.policies.hashCode() * 31);
        }

        public final String toString() {
            return "Success(policies=" + this.policies + ", rawResponse=" + this.rawResponse + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/PolicyFetchResult$UnknownFailure;", "Lcom/sec/spac/core/domain/model/PolicyFetchResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "a", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class UnknownFailure extends PolicyFetchResult {
        private final Exception cause;
        private final String message;

        public UnknownFailure(Exception exc) {
            String message = exc.getMessage();
            message = message == null ? "Unknown error occurred" : message;
            this.cause = exc;
            this.message = message;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Exception getCause() {
            return this.cause;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UnknownFailure)) {
                return false;
            }
            UnknownFailure unknownFailure = (UnknownFailure) obj;
            return AbstractC6405j.m14274b(this.cause, unknownFailure.cause) && AbstractC6405j.m14274b(this.message, unknownFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + (this.cause.hashCode() * 31);
        }

        public final String toString() {
            return "UnknownFailure(cause=" + this.cause + ", message=" + this.message + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/PolicyFetchResult$VerificationFailure;", "Lcom/sec/spac/core/domain/model/PolicyFetchResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "getCause", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class VerificationFailure extends PolicyFetchResult {
        private final Exception cause;
        private final String message;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VerificationFailure)) {
                return false;
            }
            VerificationFailure verificationFailure = (VerificationFailure) obj;
            return AbstractC6405j.m14274b(this.cause, verificationFailure.cause) && AbstractC6405j.m14274b(this.message, verificationFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + (this.cause.hashCode() * 31);
        }

        public final String toString() {
            return "VerificationFailure(cause=" + this.cause + ", message=" + this.message + ")";
        }
    }
}
