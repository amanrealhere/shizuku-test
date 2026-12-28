package com.samsung.android.app.sdk.deepsky.contract.search;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001c\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000bR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/RequestData;", "", "bundle", "Landroid/os/Bundle;", "<init>", "(Landroid/os/Bundle;)V", "getBundle", "()Landroid/os/Bundle;", "query", "", "getQuery", "()Ljava/lang/String;", Contract.PROMISE, "Lcom/samsung/android/app/sdk/deepsky/contract/search/Promise;", "getPromise", "()Lcom/samsung/android/app/sdk/deepsky/contract/search/Promise;", Contract.PROMISE_ID, "", "getPromiseId", "()Ljava/lang/Integer;", Contract.VARIABLE, "getVariable", Contract.HEADERS, "getHeaders", "command", "Lcom/samsung/android/app/sdk/deepsky/contract/search/Command;", "getCommand", "()Lcom/samsung/android/app/sdk/deepsky/contract/search/Command;", "Companion", "Builder", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class RequestData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Bundle bundle;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u0000J\u0006\u0010\u000f\u001a\u00020\u0000J\u0006\u0010\u0010\u001a\u00020\u0011R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/RequestData$Builder;", "", "<init>", "()V", "query", "", Contract.VARIABLE, Contract.HEADERS, Contract.PROMISE, "command", "setQuery", "setVariable", "setHeaders", "setPromise", "setCancelCommand", "setStateCommand", "build", "Lcom/samsung/android/app/sdk/deepsky/contract/search/RequestData;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Builder {
        private String command;
        private String headers;
        private String promise;
        private String query;
        private String variable;

        public final RequestData build() {
            Bundle bundle = new Bundle();
            String str = this.query;
            if (str != null) {
                bundle.putString("query", str);
            }
            String str2 = this.variable;
            if (str2 != null) {
                bundle.putString(Contract.VARIABLE, str2);
            }
            String str3 = this.headers;
            if (str3 != null) {
                bundle.putString(Contract.HEADERS, str3);
            }
            String str4 = this.promise;
            if (str4 != null) {
                bundle.putString(Contract.PROMISE, str4);
            }
            String str5 = this.command;
            if (str5 != null) {
                bundle.putString("command", str5);
            }
            return new RequestData(bundle);
        }

        public final Builder setCancelCommand() {
            this.command = Contract.COMMAND_ID_CANCEL;
            return this;
        }

        public final Builder setHeaders(String headers) {
            AbstractC6405j.m14278f(headers, "headers");
            this.headers = headers;
            return this;
        }

        public final Builder setPromise(String promise) {
            AbstractC6405j.m14278f(promise, "promise");
            this.promise = promise;
            return this;
        }

        public final Builder setQuery(String query) {
            AbstractC6405j.m14278f(query, "query");
            this.query = query;
            return this;
        }

        public final Builder setStateCommand() {
            this.command = "state";
            return this;
        }

        public final Builder setVariable(String variable) {
            AbstractC6405j.m14278f(variable, "variable");
            this.variable = variable;
            return this;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/RequestData$Companion;", "", "<init>", "()V", "from", "Lcom/samsung/android/app/sdk/deepsky/contract/search/RequestData;", "bundle", "Landroid/os/Bundle;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RequestData from(Bundle bundle) {
            AbstractC6405j.m14278f(bundle, "bundle");
            return new RequestData(bundle);
        }

        private Companion() {
        }
    }

    public RequestData(Bundle bundle) {
        AbstractC6405j.m14278f(bundle, "bundle");
        this.bundle = bundle;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final Command getCommand() {
        String string = this.bundle.getString("command");
        if (string != null) {
            return Command.INSTANCE.fromId(string);
        }
        return null;
    }

    public final String getHeaders() {
        return this.bundle.getString(Contract.HEADERS);
    }

    public final Promise getPromise() {
        String string = this.bundle.getString(Contract.PROMISE);
        if (string != null) {
            return Promise.INSTANCE.parse(string);
        }
        return null;
    }

    public final Integer getPromiseId() {
        Promise promise;
        String id2;
        String string = this.bundle.getString(Contract.PROMISE);
        if (string == null || (promise = Promise.INSTANCE.parse(string)) == null || (id2 = promise.getId()) == null) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(id2));
    }

    public final String getQuery() {
        return this.bundle.getString("query");
    }

    public final String getVariable() {
        return this.bundle.getString(Contract.VARIABLE);
    }
}
