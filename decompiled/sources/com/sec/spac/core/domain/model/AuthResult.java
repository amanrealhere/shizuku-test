package com.sec.spac.core.domain.model;

import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/AuthResult;", "", "Lcom/sec/spac/core/domain/model/AuthResult$Status;", IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, "Lcom/sec/spac/core/domain/model/AuthResult$Status;", "c", "()Lcom/sec/spac/core/domain/model/AuthResult$Status;", "Lcom/sec/spac/core/domain/model/Token;", "body", "Lcom/sec/spac/core/domain/model/Token;", "a", "()Lcom/sec/spac/core/domain/model/Token;", "", "msg", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Status", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class AuthResult {
    private final Token body;
    private final String msg;
    private final Status status;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/sec/spac/core/domain/model/AuthResult$Status;", "", "SUCCESS", "FAILURE", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status FAILURE;
        public static final Status SUCCESS;

        static {
            Status status = new Status("SUCCESS", 0);
            SUCCESS = status;
            Status status2 = new Status("FAILURE", 1);
            FAILURE = status2;
            Status[] statusArr = {status, status2};
            $VALUES = statusArr;
            $ENTRIES = AbstractC11664aa.m20951a(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    public AuthResult(Status status, Token token, String str) {
        AbstractC6405j.m14278f(status, "status");
        this.status = status;
        this.body = token;
        this.msg = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Token getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthResult)) {
            return false;
        }
        AuthResult authResult = (AuthResult) obj;
        return this.status == authResult.status && AbstractC6405j.m14274b(this.body, authResult.body) && AbstractC6405j.m14274b(this.msg, authResult.msg);
    }

    public final int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        Token token = this.body;
        int iHashCode2 = (iHashCode + (token == null ? 0 : token.hashCode())) * 31;
        String str = this.msg;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        Status status = this.status;
        Token token = this.body;
        String str = this.msg;
        StringBuilder sb2 = new StringBuilder("AuthResult(status=");
        sb2.append(status);
        sb2.append(", body=");
        sb2.append(token);
        sb2.append(", msg=");
        return AbstractC0073a.m167s(sb2, str, ")");
    }
}
