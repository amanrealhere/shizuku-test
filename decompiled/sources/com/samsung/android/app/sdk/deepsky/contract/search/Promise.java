package com.samsung.android.app.sdk.deepsky.contract.search;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7313b0;
import org.json.JSONException;
import org.json.JSONObject;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0002\u0016\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/Promise;", "", "raw", "", "id", Contract.NOTIFY_URL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRaw", "()Ljava/lang/String;", "getId", "getNotifyUri", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "Builder", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class Promise {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String id;
    private final String notifyUri;
    private final String raw;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/Promise$Builder;", "", "<init>", "()V", Contract.PROMISE_ID, "", Contract.NOTIFY_URL, "setPromiseId", "", "setNotifyUri", "toJson", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Builder {
        private String notifyUri;
        private String promiseId;

        public final Builder setNotifyUri(String notifyUri) {
            AbstractC6405j.m14278f(notifyUri, "notifyUri");
            this.notifyUri = notifyUri;
            return this;
        }

        public final Builder setPromiseId(int promiseId) {
            this.promiseId = String.valueOf(promiseId);
            return this;
        }

        public final String toJson() {
            String string = new JSONObject(AbstractC7313b0.m15640g(new Pair(Contract.PROMISE_ID, this.promiseId), new Pair(Contract.NOTIFY_URL, this.notifyUri))).toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return string;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/Promise$Companion;", "", "<init>", "()V", "parse", "Lcom/samsung/android/app/sdk/deepsky/contract/search/Promise;", Contract.PROMISE, "", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Promise parse(String promise) throws JSONException {
            AbstractC6405j.m14278f(promise, "promise");
            JSONObject jSONObject = new JSONObject(promise);
            String string = jSONObject.getString(Contract.PROMISE_ID);
            String string2 = jSONObject.getString(Contract.NOTIFY_URL);
            if (string == null) {
                throw new IllegalArgumentException("promiseId is null");
            }
            if (string2 != null) {
                return new Promise(promise, string, string2);
            }
            throw new IllegalArgumentException("promiseUri is null");
        }

        private Companion() {
        }
    }

    public Promise(String raw, String id2, String notifyUri) {
        AbstractC6405j.m14278f(raw, "raw");
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(notifyUri, "notifyUri");
        this.raw = raw;
        this.id = id2;
        this.notifyUri = notifyUri;
    }

    public static /* synthetic */ Promise copy$default(Promise promise, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = promise.raw;
        }
        if ((i11 & 2) != 0) {
            str2 = promise.id;
        }
        if ((i11 & 4) != 0) {
            str3 = promise.notifyUri;
        }
        return promise.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRaw() {
        return this.raw;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNotifyUri() {
        return this.notifyUri;
    }

    public final Promise copy(String raw, String id2, String notifyUri) {
        AbstractC6405j.m14278f(raw, "raw");
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(notifyUri, "notifyUri");
        return new Promise(raw, id2, notifyUri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Promise)) {
            return false;
        }
        Promise promise = (Promise) other;
        return AbstractC6405j.m14274b(this.raw, promise.raw) && AbstractC6405j.m14274b(this.id, promise.id) && AbstractC6405j.m14274b(this.notifyUri, promise.notifyUri);
    }

    public final String getId() {
        return this.id;
    }

    public final String getNotifyUri() {
        return this.notifyUri;
    }

    public final String getRaw() {
        return this.raw;
    }

    public int hashCode() {
        return this.notifyUri.hashCode() + AbstractC6317a.m14159c(this.raw.hashCode() * 31, 31, this.id);
    }

    public String toString() {
        String str = this.raw;
        String str2 = this.id;
        return AbstractC0073a.m167s(AbstractC8471a.m17555p("Promise(raw=", str, ", id=", str2, ", notifyUri="), this.notifyUri, ")");
    }
}
