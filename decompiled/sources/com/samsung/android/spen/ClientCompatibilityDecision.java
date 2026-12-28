package com.samsung.android.spen;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/spen/ClientCompatibilityDecision;", "", "<init>", "()V", "Compatible", "ClientUpdateRequired", "CoreUpdateRequired", "InvalidConfiguration", "Lcom/samsung/android/spen/ClientCompatibilityDecision$ClientUpdateRequired;", "Lcom/samsung/android/spen/ClientCompatibilityDecision$Compatible;", "Lcom/samsung/android/spen/ClientCompatibilityDecision$CoreUpdateRequired;", "Lcom/samsung/android/spen/ClientCompatibilityDecision$InvalidConfiguration;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class ClientCompatibilityDecision {

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/spen/ClientCompatibilityDecision$ClientUpdateRequired;", "Lcom/samsung/android/spen/ClientCompatibilityDecision;", "clientVersionName", "", "minSupportedClientVersionName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getClientVersionName", "()Ljava/lang/String;", "getMinSupportedClientVersionName", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class ClientUpdateRequired extends ClientCompatibilityDecision {
        private final String clientVersionName;
        private final String minSupportedClientVersionName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClientUpdateRequired(String clientVersionName, String minSupportedClientVersionName) {
            super(null);
            AbstractC6405j.m14278f(clientVersionName, "clientVersionName");
            AbstractC6405j.m14278f(minSupportedClientVersionName, "minSupportedClientVersionName");
            this.clientVersionName = clientVersionName;
            this.minSupportedClientVersionName = minSupportedClientVersionName;
        }

        public static /* synthetic */ ClientUpdateRequired copy$default(ClientUpdateRequired clientUpdateRequired, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = clientUpdateRequired.clientVersionName;
            }
            if ((i11 & 2) != 0) {
                str2 = clientUpdateRequired.minSupportedClientVersionName;
            }
            return clientUpdateRequired.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getClientVersionName() {
            return this.clientVersionName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMinSupportedClientVersionName() {
            return this.minSupportedClientVersionName;
        }

        public final ClientUpdateRequired copy(String clientVersionName, String minSupportedClientVersionName) {
            AbstractC6405j.m14278f(clientVersionName, "clientVersionName");
            AbstractC6405j.m14278f(minSupportedClientVersionName, "minSupportedClientVersionName");
            return new ClientUpdateRequired(clientVersionName, minSupportedClientVersionName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientUpdateRequired)) {
                return false;
            }
            ClientUpdateRequired clientUpdateRequired = (ClientUpdateRequired) other;
            return AbstractC6405j.m14274b(this.clientVersionName, clientUpdateRequired.clientVersionName) && AbstractC6405j.m14274b(this.minSupportedClientVersionName, clientUpdateRequired.minSupportedClientVersionName);
        }

        public final String getClientVersionName() {
            return this.clientVersionName;
        }

        public final String getMinSupportedClientVersionName() {
            return this.minSupportedClientVersionName;
        }

        public int hashCode() {
            return this.minSupportedClientVersionName.hashCode() + (this.clientVersionName.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("ClientUpdateRequired(clientVersionName=");
            sb2.append(this.clientVersionName);
            sb2.append(", minSupportedClientVersionName=");
            return AbstractC8471a.m17550k(sb2, this.minSupportedClientVersionName, ')');
        }
    }

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/spen/ClientCompatibilityDecision$Compatible;", "Lcom/samsung/android/spen/ClientCompatibilityDecision;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class Compatible extends ClientCompatibilityDecision {
        public static final Compatible INSTANCE = new Compatible();

        private Compatible() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Compatible);
        }

        public int hashCode() {
            return -591878135;
        }

        public String toString() {
            return "Compatible";
        }
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/spen/ClientCompatibilityDecision$CoreUpdateRequired;", "Lcom/samsung/android/spen/ClientCompatibilityDecision;", "clientVersionName", "", "maxSupportedClientVersionName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getClientVersionName", "()Ljava/lang/String;", "getMaxSupportedClientVersionName", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class CoreUpdateRequired extends ClientCompatibilityDecision {
        private final String clientVersionName;
        private final String maxSupportedClientVersionName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CoreUpdateRequired(String clientVersionName, String maxSupportedClientVersionName) {
            super(null);
            AbstractC6405j.m14278f(clientVersionName, "clientVersionName");
            AbstractC6405j.m14278f(maxSupportedClientVersionName, "maxSupportedClientVersionName");
            this.clientVersionName = clientVersionName;
            this.maxSupportedClientVersionName = maxSupportedClientVersionName;
        }

        public static /* synthetic */ CoreUpdateRequired copy$default(CoreUpdateRequired coreUpdateRequired, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = coreUpdateRequired.clientVersionName;
            }
            if ((i11 & 2) != 0) {
                str2 = coreUpdateRequired.maxSupportedClientVersionName;
            }
            return coreUpdateRequired.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getClientVersionName() {
            return this.clientVersionName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMaxSupportedClientVersionName() {
            return this.maxSupportedClientVersionName;
        }

        public final CoreUpdateRequired copy(String clientVersionName, String maxSupportedClientVersionName) {
            AbstractC6405j.m14278f(clientVersionName, "clientVersionName");
            AbstractC6405j.m14278f(maxSupportedClientVersionName, "maxSupportedClientVersionName");
            return new CoreUpdateRequired(clientVersionName, maxSupportedClientVersionName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CoreUpdateRequired)) {
                return false;
            }
            CoreUpdateRequired coreUpdateRequired = (CoreUpdateRequired) other;
            return AbstractC6405j.m14274b(this.clientVersionName, coreUpdateRequired.clientVersionName) && AbstractC6405j.m14274b(this.maxSupportedClientVersionName, coreUpdateRequired.maxSupportedClientVersionName);
        }

        public final String getClientVersionName() {
            return this.clientVersionName;
        }

        public final String getMaxSupportedClientVersionName() {
            return this.maxSupportedClientVersionName;
        }

        public int hashCode() {
            return this.maxSupportedClientVersionName.hashCode() + (this.clientVersionName.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("CoreUpdateRequired(clientVersionName=");
            sb2.append(this.clientVersionName);
            sb2.append(", maxSupportedClientVersionName=");
            return AbstractC8471a.m17550k(sb2, this.maxSupportedClientVersionName, ')');
        }
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/spen/ClientCompatibilityDecision$InvalidConfiguration;", "Lcom/samsung/android/spen/ClientCompatibilityDecision;", Contract.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class InvalidConfiguration extends ClientCompatibilityDecision {
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvalidConfiguration(String message) {
            super(null);
            AbstractC6405j.m14278f(message, "message");
            this.message = message;
        }

        public static /* synthetic */ InvalidConfiguration copy$default(InvalidConfiguration invalidConfiguration, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = invalidConfiguration.message;
            }
            return invalidConfiguration.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final InvalidConfiguration copy(String message) {
            AbstractC6405j.m14278f(message, "message");
            return new InvalidConfiguration(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InvalidConfiguration) && AbstractC6405j.m14274b(this.message, ((InvalidConfiguration) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        public String toString() {
            return AbstractC8471a.m17550k(new StringBuilder("InvalidConfiguration(message="), this.message, ')');
        }
    }

    public /* synthetic */ ClientCompatibilityDecision(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ClientCompatibilityDecision() {
    }
}
