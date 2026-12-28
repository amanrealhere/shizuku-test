package com.sec.spac.core.domain.model.tuf;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult;", "", "Success", "BootstrapFailure", "MetadataUpdateFailure", "TargetVerificationFailure", "Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult$BootstrapFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult$MetadataUpdateFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult$Success;", "Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult$TargetVerificationFailure;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class TufUpdateResult {

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult$BootstrapFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult;", "Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult;", "result", "Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult;", "getResult", "()Lcom/sec/spac/core/domain/model/tuf/TufBootstrapResult;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class BootstrapFailure extends TufUpdateResult {
        private final TufBootstrapResult result;

        public BootstrapFailure(TufBootstrapResult result) {
            AbstractC6405j.m14278f(result, "result");
            this.result = result;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BootstrapFailure) && AbstractC6405j.m14274b(this.result, ((BootstrapFailure) obj).result);
        }

        public final int hashCode() {
            return this.result.hashCode();
        }

        public final String toString() {
            return "BootstrapFailure(result=" + this.result + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult$MetadataUpdateFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "result", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "getResult", "()Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class MetadataUpdateFailure extends TufUpdateResult {
        private final TufMetadataUpdateResult result;

        public MetadataUpdateFailure(TufMetadataUpdateResult result) {
            AbstractC6405j.m14278f(result, "result");
            this.result = result;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MetadataUpdateFailure) && AbstractC6405j.m14274b(this.result, ((MetadataUpdateFailure) obj).result);
        }

        public final int hashCode() {
            return this.result.hashCode();
        }

        public final String toString() {
            return "MetadataUpdateFailure(result=" + this.result + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult$Success;", "Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataBundle;", "bundle", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataBundle;", "a", "()Lcom/sec/spac/core/domain/model/tuf/TufMetadataBundle;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Success extends TufUpdateResult {
        private final TufMetadataBundle bundle;

        public Success(TufMetadataBundle bundle) {
            AbstractC6405j.m14278f(bundle, "bundle");
            this.bundle = bundle;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TufMetadataBundle getBundle() {
            return this.bundle;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && AbstractC6405j.m14274b(this.bundle, ((Success) obj).bundle);
        }

        public final int hashCode() {
            return this.bundle.hashCode();
        }

        public final String toString() {
            return "Success(bundle=" + this.bundle + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult$TargetVerificationFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufUpdateResult;", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult;", "result", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult;", "getResult", "()Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class TargetVerificationFailure extends TufUpdateResult {
        private final TufTargetVerificationResult result;

        public TargetVerificationFailure(TufTargetVerificationResult result) {
            AbstractC6405j.m14278f(result, "result");
            this.result = result;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TargetVerificationFailure) && AbstractC6405j.m14274b(this.result, ((TargetVerificationFailure) obj).result);
        }

        public final int hashCode() {
            return this.result.hashCode();
        }

        public final String toString() {
            return "TargetVerificationFailure(result=" + this.result + ")";
        }
    }
}
