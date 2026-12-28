package com.sec.spac.core.domain.model.tuf;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\t\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u0082\u0001\t\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "", "Success", "Unchanged", "NetworkFailure", "RootVerificationFailure", "TimestampVerificationFailure", "SnapshotVerificationFailure", "TargetsVerificationFailure", "StorageFailure", "UnknownFailure", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$NetworkFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$RootVerificationFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$SnapshotVerificationFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$StorageFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$Success;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$TargetsVerificationFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$TimestampVerificationFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$Unchanged;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$UnknownFailure;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class TufMetadataUpdateResult {

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00060\u0007j\u0002`\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$NetworkFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "", "path", "Ljava/lang/String;", "getPath", "()Ljava/lang/String;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "getCause", "()Ljava/lang/Exception;", Contract.MESSAGE, "getMessage", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class NetworkFailure extends TufMetadataUpdateResult {
        private final Exception cause;
        private final String message;
        private final String path;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NetworkFailure)) {
                return false;
            }
            NetworkFailure networkFailure = (NetworkFailure) obj;
            return AbstractC6405j.m14274b(this.path, networkFailure.path) && AbstractC6405j.m14274b(this.cause, networkFailure.cause) && AbstractC6405j.m14274b(this.message, networkFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + ((this.cause.hashCode() + (this.path.hashCode() * 31)) * 31);
        }

        public final String toString() {
            String str = this.path;
            Exception exc = this.cause;
            String str2 = this.message;
            StringBuilder sb2 = new StringBuilder("NetworkFailure(path=");
            sb2.append(str);
            sb2.append(", cause=");
            sb2.append(exc);
            sb2.append(", message=");
            return AbstractC0073a.m167s(sb2, str2, ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00060\u0007j\u0002`\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$RootVerificationFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "", "version", "I", "getVersion", "()I", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "getCause", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class RootVerificationFailure extends TufMetadataUpdateResult {
        private final Exception cause;
        private final String message;
        private final int version;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RootVerificationFailure)) {
                return false;
            }
            RootVerificationFailure rootVerificationFailure = (RootVerificationFailure) obj;
            return this.version == rootVerificationFailure.version && AbstractC6405j.m14274b(this.cause, rootVerificationFailure.cause) && AbstractC6405j.m14274b(this.message, rootVerificationFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + ((this.cause.hashCode() + (Integer.hashCode(this.version) * 31)) * 31);
        }

        public final String toString() {
            int i11 = this.version;
            Exception exc = this.cause;
            String str = this.message;
            StringBuilder sb2 = new StringBuilder("RootVerificationFailure(version=");
            sb2.append(i11);
            sb2.append(", cause=");
            sb2.append(exc);
            sb2.append(", message=");
            return AbstractC0073a.m167s(sb2, str, ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00060\u0007j\u0002`\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$SnapshotVerificationFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "", "version", "I", "getVersion", "()I", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "getCause", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class SnapshotVerificationFailure extends TufMetadataUpdateResult {
        private final Exception cause;
        private final int version = 0;
        private final String message = "Snapshot metadata verification failed for version 0";

        public SnapshotVerificationFailure(IllegalStateException illegalStateException) {
            this.cause = illegalStateException;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SnapshotVerificationFailure)) {
                return false;
            }
            SnapshotVerificationFailure snapshotVerificationFailure = (SnapshotVerificationFailure) obj;
            return this.version == snapshotVerificationFailure.version && AbstractC6405j.m14274b(this.cause, snapshotVerificationFailure.cause) && AbstractC6405j.m14274b(this.message, snapshotVerificationFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + ((this.cause.hashCode() + (Integer.hashCode(this.version) * 31)) * 31);
        }

        public final String toString() {
            int i11 = this.version;
            Exception exc = this.cause;
            String str = this.message;
            StringBuilder sb2 = new StringBuilder("SnapshotVerificationFailure(version=");
            sb2.append(i11);
            sb2.append(", cause=");
            sb2.append(exc);
            sb2.append(", message=");
            return AbstractC0073a.m167s(sb2, str, ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$StorageFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "getCause", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class StorageFailure extends TufMetadataUpdateResult {
        private final Exception cause;
        private final String message;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StorageFailure)) {
                return false;
            }
            StorageFailure storageFailure = (StorageFailure) obj;
            return AbstractC6405j.m14274b(this.cause, storageFailure.cause) && AbstractC6405j.m14274b(this.message, storageFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + (this.cause.hashCode() * 31);
        }

        public final String toString() {
            return "StorageFailure(cause=" + this.cause + ", message=" + this.message + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$Success;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataBundle;", "bundle", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataBundle;", "a", "()Lcom/sec/spac/core/domain/model/tuf/TufMetadataBundle;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Success extends TufMetadataUpdateResult {
        private final TufMetadataBundle bundle;

        public Success(TufMetadataBundle tufMetadataBundle) {
            this.bundle = tufMetadataBundle;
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

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00060\u0007j\u0002`\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$TargetsVerificationFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "", "version", "I", "getVersion", "()I", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "getCause", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class TargetsVerificationFailure extends TufMetadataUpdateResult {
        private final Exception cause;
        private final int version = 0;
        private final String message = "Targets metadata verification failed for version 0";

        public TargetsVerificationFailure(IllegalStateException illegalStateException) {
            this.cause = illegalStateException;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TargetsVerificationFailure)) {
                return false;
            }
            TargetsVerificationFailure targetsVerificationFailure = (TargetsVerificationFailure) obj;
            return this.version == targetsVerificationFailure.version && AbstractC6405j.m14274b(this.cause, targetsVerificationFailure.cause) && AbstractC6405j.m14274b(this.message, targetsVerificationFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + ((this.cause.hashCode() + (Integer.hashCode(this.version) * 31)) * 31);
        }

        public final String toString() {
            int i11 = this.version;
            Exception exc = this.cause;
            String str = this.message;
            StringBuilder sb2 = new StringBuilder("TargetsVerificationFailure(version=");
            sb2.append(i11);
            sb2.append(", cause=");
            sb2.append(exc);
            sb2.append(", message=");
            return AbstractC0073a.m167s(sb2, str, ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$TimestampVerificationFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "getCause", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class TimestampVerificationFailure extends TufMetadataUpdateResult {
        private final Exception cause;
        private final String message;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TimestampVerificationFailure)) {
                return false;
            }
            TimestampVerificationFailure timestampVerificationFailure = (TimestampVerificationFailure) obj;
            return AbstractC6405j.m14274b(this.cause, timestampVerificationFailure.cause) && AbstractC6405j.m14274b(this.message, timestampVerificationFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + (this.cause.hashCode() * 31);
        }

        public final String toString() {
            return "TimestampVerificationFailure(cause=" + this.cause + ", message=" + this.message + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$Unchanged;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Unchanged extends TufMetadataUpdateResult {
        public static final Unchanged INSTANCE = new Unchanged();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unchanged);
        }

        public final int hashCode() {
            return 498549497;
        }

        public final String toString() {
            return "Unchanged";
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult$UnknownFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataUpdateResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "getCause", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class UnknownFailure extends TufMetadataUpdateResult {
        private final Exception cause;
        private final String message;

        public UnknownFailure(Exception exc) {
            String message = exc.getMessage();
            message = message == null ? "Unknown error during TUF metadata update" : message;
            this.cause = exc;
            this.message = message;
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
