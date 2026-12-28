package com.sec.spac.core.domain.model.tuf;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult;", "", "Success", "HashMismatchFailure", "DownloadFailure", "EndpointMismatchFailure", "RevokedArtifactFailure", "UnknownFailure", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult$DownloadFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult$EndpointMismatchFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult$HashMismatchFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult$RevokedArtifactFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult$Success;", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult$UnknownFailure;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class TufTargetVerificationResult {

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00060\u0007j\u0002`\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult$DownloadFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult;", "", "targetPath", "Ljava/lang/String;", "getTargetPath", "()Ljava/lang/String;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "getCause", "()Ljava/lang/Exception;", Contract.MESSAGE, "getMessage", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class DownloadFailure extends TufTargetVerificationResult {
        private final Exception cause;
        private final String message;
        private final String targetPath;

        public DownloadFailure(String targetPath, IllegalStateException illegalStateException) {
            String message = "Failed to download target: " + targetPath;
            AbstractC6405j.m14278f(targetPath, "targetPath");
            AbstractC6405j.m14278f(message, "message");
            this.targetPath = targetPath;
            this.cause = illegalStateException;
            this.message = message;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DownloadFailure)) {
                return false;
            }
            DownloadFailure downloadFailure = (DownloadFailure) obj;
            return AbstractC6405j.m14274b(this.targetPath, downloadFailure.targetPath) && AbstractC6405j.m14274b(this.cause, downloadFailure.cause) && AbstractC6405j.m14274b(this.message, downloadFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + ((this.cause.hashCode() + (this.targetPath.hashCode() * 31)) * 31);
        }

        public final String toString() {
            String str = this.targetPath;
            Exception exc = this.cause;
            String str2 = this.message;
            StringBuilder sb2 = new StringBuilder("DownloadFailure(targetPath=");
            sb2.append(str);
            sb2.append(", cause=");
            sb2.append(exc);
            sb2.append(", message=");
            return AbstractC0073a.m167s(sb2, str2, ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult$EndpointMismatchFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult;", "", "endpointAddress", "Ljava/lang/String;", "getEndpointAddress", "()Ljava/lang/String;", Contract.MESSAGE, "getMessage", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class EndpointMismatchFailure extends TufTargetVerificationResult {
        private final String endpointAddress = ModelDownloader.MODEL_FEATURE_UNKNOWN;
        private final String message;

        public EndpointMismatchFailure(String str) {
            this.message = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EndpointMismatchFailure)) {
                return false;
            }
            EndpointMismatchFailure endpointMismatchFailure = (EndpointMismatchFailure) obj;
            return AbstractC6405j.m14274b(this.endpointAddress, endpointMismatchFailure.endpointAddress) && AbstractC6405j.m14274b(this.message, endpointMismatchFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + (this.endpointAddress.hashCode() * 31);
        }

        public final String toString() {
            return AbstractC2834b.m8494k("EndpointMismatchFailure(endpointAddress=", this.endpointAddress, ", message=", this.message, ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult$HashMismatchFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult;", "", "targetPath", "Ljava/lang/String;", "getTargetPath", "()Ljava/lang/String;", Contract.MESSAGE, "getMessage", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class HashMismatchFailure extends TufTargetVerificationResult {
        private final String message;
        private final String targetPath = ModelDownloader.MODEL_FEATURE_UNKNOWN;

        public HashMismatchFailure(String str) {
            this.message = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HashMismatchFailure)) {
                return false;
            }
            HashMismatchFailure hashMismatchFailure = (HashMismatchFailure) obj;
            return AbstractC6405j.m14274b(this.targetPath, hashMismatchFailure.targetPath) && AbstractC6405j.m14274b(this.message, hashMismatchFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + (this.targetPath.hashCode() * 31);
        }

        public final String toString() {
            return AbstractC2834b.m8494k("HashMismatchFailure(targetPath=", this.targetPath, ", message=", this.message, ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult$RevokedArtifactFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult;", "", "artifactPath", "Ljava/lang/String;", "getArtifactPath", "()Ljava/lang/String;", Contract.MESSAGE, "getMessage", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class RevokedArtifactFailure extends TufTargetVerificationResult {
        private final String artifactPath = ModelDownloader.MODEL_FEATURE_UNKNOWN;
        private final String message;

        public RevokedArtifactFailure(String str) {
            this.message = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RevokedArtifactFailure)) {
                return false;
            }
            RevokedArtifactFailure revokedArtifactFailure = (RevokedArtifactFailure) obj;
            return AbstractC6405j.m14274b(this.artifactPath, revokedArtifactFailure.artifactPath) && AbstractC6405j.m14274b(this.message, revokedArtifactFailure.message);
        }

        public final int hashCode() {
            return this.message.hashCode() + (this.artifactPath.hashCode() * 31);
        }

        public final String toString() {
            return AbstractC2834b.m8494k("RevokedArtifactFailure(artifactPath=", this.artifactPath, ", message=", this.message, ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult$Success;", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult;", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataBundle;", "bundle", "Lcom/sec/spac/core/domain/model/tuf/TufMetadataBundle;", "a", "()Lcom/sec/spac/core/domain/model/tuf/TufMetadataBundle;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Success extends TufTargetVerificationResult {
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

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult$UnknownFailure;", "Lcom/sec/spac/core/domain/model/tuf/TufTargetVerificationResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "Ljava/lang/Exception;", "getCause", "()Ljava/lang/Exception;", "", Contract.MESSAGE, "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class UnknownFailure extends TufTargetVerificationResult {
        private final Exception cause;
        private final String message;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ UnknownFailure(Exception exc) {
            String message = exc.getMessage();
            this(exc, message == null ? "Unknown error during TUF target verification" : message);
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

        public UnknownFailure(Exception exc, String message) {
            AbstractC6405j.m14278f(message, "message");
            this.cause = exc;
            this.message = message;
        }
    }
}
