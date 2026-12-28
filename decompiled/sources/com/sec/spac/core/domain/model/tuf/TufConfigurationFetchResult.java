package com.sec.spac.core.domain.model.tuf;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult;", "", "Success", "NetworkFailure", "ParseFailure", "UnknownFailure", "Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult$NetworkFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult$ParseFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult$Success;", "Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult$UnknownFailure;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class TufConfigurationFetchResult {

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult$NetworkFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "a", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class NetworkFailure extends TufConfigurationFetchResult {
        private final Exception cause;
        private final String message;

        public NetworkFailure(Exception exc) {
            String message = exc.getMessage();
            message = message == null ? "Failed to reach policy server" : message;
            this.cause = exc;
            this.message = message;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Exception getCause() {
            return this.cause;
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

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult$ParseFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "a", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class ParseFailure extends TufConfigurationFetchResult {
        private final Exception cause;
        private final String message;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Exception getCause() {
            return this.cause;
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

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult$Success;", "Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult;", "Lcom/sec/spac/core/domain/model/tuf/TufConfiguration;", "configuration", "Lcom/sec/spac/core/domain/model/tuf/TufConfiguration;", "a", "()Lcom/sec/spac/core/domain/model/tuf/TufConfiguration;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Success extends TufConfigurationFetchResult {
        private final TufConfiguration configuration;

        public Success(TufConfiguration tufConfiguration) {
            this.configuration = tufConfiguration;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TufConfiguration getConfiguration() {
            return this.configuration;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && AbstractC6405j.m14274b(this.configuration, ((Success) obj).configuration);
        }

        public final int hashCode() {
            return this.configuration.hashCode();
        }

        public final String toString() {
            return "Success(configuration=" + this.configuration + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult$UnknownFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufConfigurationFetchResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "a", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class UnknownFailure extends TufConfigurationFetchResult {
        private final Exception cause;
        private final String message;

        public UnknownFailure(Exception exc) {
            String message = exc.getMessage();
            message = message == null ? "Unknown error during TUF configuration fetch" : message;
            this.cause = exc;
            this.message = message;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Exception getCause() {
            return this.cause;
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
}
