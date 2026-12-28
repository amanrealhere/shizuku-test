package com.sec.spac.core.domain.model.tuf;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult;", "", "Success", "ConfigurationFetchFailure", "TrustedRootLoadFailure", "Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult$ConfigurationFetchFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult$Success;", "Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult$TrustedRootLoadFailure;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class TufBootstrapResult {

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult$ConfigurationFetchFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "getCause", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class ConfigurationFetchFailure extends TufBootstrapResult {
        private final Exception cause;
        private final String message;

        public ConfigurationFetchFailure(Exception cause) {
            String message = cause.getMessage();
            message = message == null ? "Failed to fetch TUF configuration from policy server" : message;
            AbstractC6405j.m14278f(cause, "cause");
            this.cause = cause;
            this.message = message;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfigurationFetchFailure)) {
                return false;
            }
            ConfigurationFetchFailure configurationFetchFailure = (ConfigurationFetchFailure) obj;
            return AbstractC6405j.m14274b(this.cause, configurationFetchFailure.cause) && AbstractC6405j.m14274b(this.message, configurationFetchFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + (this.cause.hashCode() * 31);
        }

        public final String toString() {
            return "ConfigurationFetchFailure(cause=" + this.cause + ", message=" + this.message + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult$Success;", "Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult;", "Lcom/sec/spac/core/domain/model/tuf/TufConfiguration;", "configuration", "Lcom/sec/spac/core/domain/model/tuf/TufConfiguration;", "a", "()Lcom/sec/spac/core/domain/model/tuf/TufConfiguration;", "Lcom/sec/spac/core/domain/model/tuf/TufSignedMetadata;", "trustedRoot", "Lcom/sec/spac/core/domain/model/tuf/TufSignedMetadata;", "getTrustedRoot", "()Lcom/sec/spac/core/domain/model/tuf/TufSignedMetadata;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Success extends TufBootstrapResult {
        private final TufConfiguration configuration;
        private final TufSignedMetadata trustedRoot;

        public Success(TufConfiguration configuration, TufSignedMetadata trustedRoot) {
            AbstractC6405j.m14278f(configuration, "configuration");
            AbstractC6405j.m14278f(trustedRoot, "trustedRoot");
            this.configuration = configuration;
            this.trustedRoot = trustedRoot;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TufConfiguration getConfiguration() {
            return this.configuration;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            Success success = (Success) obj;
            return AbstractC6405j.m14274b(this.configuration, success.configuration) && AbstractC6405j.m14274b(this.trustedRoot, success.trustedRoot);
        }

        public final int hashCode() {
            return this.trustedRoot.hashCode() + (this.configuration.hashCode() * 31);
        }

        public final String toString() {
            return "Success(configuration=" + this.configuration + ", trustedRoot=" + this.trustedRoot + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult$TrustedRootLoadFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "getCause", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class TrustedRootLoadFailure extends TufBootstrapResult {
        private final Exception cause;
        private final String message;

        public TrustedRootLoadFailure(Exception exc) {
            String message = exc.getMessage();
            message = message == null ? "Failed to load trusted root.json from device" : message;
            this.cause = exc;
            this.message = message;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TrustedRootLoadFailure)) {
                return false;
            }
            TrustedRootLoadFailure trustedRootLoadFailure = (TrustedRootLoadFailure) obj;
            return AbstractC6405j.m14274b(this.cause, trustedRootLoadFailure.cause) && AbstractC6405j.m14274b(this.message, trustedRootLoadFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + (this.cause.hashCode() * 31);
        }

        public final String toString() {
            return "TrustedRootLoadFailure(cause=" + this.cause + ", message=" + this.message + ")";
        }
    }
}
