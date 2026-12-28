package com.samsung.android.app.sdk.deepsky.contract.search;

import android.os.Bundle;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import org.json.JSONArray;
import org.json.JSONObject;
import p200hv.C5478g;
import p200hv.C5479h;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12453id;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\r¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/ResponseData;", "", "bundle", "Landroid/os/Bundle;", "<init>", "(Landroid/os/Bundle;)V", Contract.RESPONSE, "", "getResponse", "()Ljava/lang/String;", "hasError", "", "getHasError", "()Z", "hasResponse", "getHasResponse", Contract.PROMISE, "Lcom/samsung/android/app/sdk/deepsky/contract/search/Promise;", "getPromise", "()Lcom/samsung/android/app/sdk/deepsky/contract/search/Promise;", "isFulfilled", "unzip", "content", "", "Companion", "Builder", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ResponseData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Bundle bundle;

    @Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/ResponseData$Builder;", "", "<init>", "()V", Contract.PROMISE, "", Contract.RESPONSE, "responseBytes", "setPromise", "setResponse", "setResponseBytes", "build", "Lcom/samsung/android/app/sdk/deepsky/contract/search/RequestData;", "zip", "", "content", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Builder {
        private String promise;
        private String response;
        private String responseBytes;

        private final byte[] zip(String content) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new GZIPOutputStream(byteArrayOutputStream), AbstractC12151a.f46090a), SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
            try {
                bufferedWriter.write(content);
                bufferedWriter.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC6405j.m14277e(byteArray, "toByteArray(...)");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(bufferedWriter, th2);
                    throw th3;
                }
            }
        }

        public final RequestData build() {
            Bundle bundle = new Bundle();
            String str = this.promise;
            if (str != null) {
                bundle.putString(Contract.PROMISE, str);
            }
            String str2 = this.response;
            if (str2 != null) {
                bundle.putString(Contract.RESPONSE, str2);
            }
            String str3 = this.responseBytes;
            if (str3 != null) {
                bundle.putByteArray(Contract.RESPONSE_GZIP, zip(str3));
            }
            return new RequestData(bundle);
        }

        public final Builder setPromise(String promise) {
            AbstractC6405j.m14278f(promise, "promise");
            this.promise = promise;
            return this;
        }

        public final Builder setResponse(String response) {
            AbstractC6405j.m14278f(response, "response");
            this.response = response;
            return this;
        }

        public final Builder setResponseBytes(String response) {
            AbstractC6405j.m14278f(response, "response");
            this.responseBytes = response;
            return this;
        }
    }

    @Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010\u000f\u001a\u000e\u0012\b\u0012\u00060\u0011j\u0002`\u0012\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\tJ\u0010\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010*\u00020\u0016¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/ResponseData$Companion;", "", "<init>", "()V", "from", "Lcom/samsung/android/app/sdk/deepsky/contract/search/ResponseData;", "bundle", "Landroid/os/Bundle;", "createErrors", "", "msg", "classification", "createBundleErrors", "it", "", "convertErrorList", "", "Ljava/lang/Error;", "Lkotlin/Error;", Contract.RESPONSE, "asObjList", "Lorg/json/JSONObject;", "Lorg/json/JSONArray;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String createErrors(String msg, String classification) {
            String string = new JSONObject(AbstractC7313b0.m15640g(new Pair(Contract.ERRORS, new JSONArray((Collection) AbstractC7333p.m15779i(AbstractC7313b0.m15640g(new Pair(Contract.MESSAGE, msg), new Pair("locations", new JSONArray()), new Pair("extensions", AbstractC7315c0.m15648b(new Pair("classification", classification))))))), new Pair("data", null))).toString();
            AbstractC6405j.m14277e(string, "toString(...)");
            return string;
        }

        public final List<JSONObject> asObjList(JSONArray jSONArray) {
            AbstractC6405j.m14278f(jSONArray, "<this>");
            C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c5479hM20600g, 10));
            Iterator it = c5479hM20600g.iterator();
            while (it.hasNext()) {
                arrayList.add(jSONArray.optJSONObject(((C5478g) it).nextInt()));
            }
            return AbstractC7332o.m15762v0(arrayList);
        }

        public final List<Error> convertErrorList(String response) {
            Object objM20541a;
            AbstractC6405j.m14278f(response, "response");
            try {
                JSONArray jSONArray = new JSONObject(response).getJSONArray(Contract.ERRORS);
                AbstractC6405j.m14277e(jSONArray, "getJSONArray(...)");
                List<JSONObject> listAsObjList = asObjList(jSONArray);
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listAsObjList, 10));
                Iterator<T> it = listAsObjList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((JSONObject) it.next()).getString(Contract.MESSAGE));
                }
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new Error((String) it2.next()));
                }
                objM20541a = AbstractC7332o.m15762v0(arrayList2);
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            if (objM20541a instanceof C6864m) {
                objM20541a = null;
            }
            return (List) objM20541a;
        }

        public final Bundle createBundleErrors(Throwable it) {
            AbstractC6405j.m14278f(it, "it");
            Bundle bundle = new Bundle();
            Companion companion = ResponseData.INSTANCE;
            String message = it.getMessage();
            if (message == null) {
                message = "no-message";
            }
            bundle.putString(Contract.RESPONSE, companion.createErrors(message, String.valueOf(AbstractC6416u.f28156a.mo14287b(it.getClass()).mo14268k())));
            return bundle;
        }

        public final ResponseData from(Bundle bundle) {
            AbstractC6405j.m14278f(bundle, "bundle");
            return new ResponseData(bundle);
        }

        private Companion() {
        }
    }

    public ResponseData(Bundle bundle) {
        AbstractC6405j.m14278f(bundle, "bundle");
        this.bundle = bundle;
    }

    private final String unzip(byte[] content) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(content);
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, AbstractC12151a.f46090a), SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
                try {
                    String strM21966a = AbstractC12453id.m21966a(bufferedReader);
                    bufferedReader.close();
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return strM21966a;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(bufferedReader, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    AbstractC12417gd.m21935a(gZIPInputStream, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                AbstractC12417gd.m21935a(byteArrayInputStream, th6);
                throw th7;
            }
        }
    }

    public final boolean getHasError() {
        String string = this.bundle.getString(Contract.RESPONSE);
        if (string == null) {
            byte[] byteArray = this.bundle.getByteArray(Contract.RESPONSE_GZIP);
            string = byteArray != null ? unzip(byteArray) : null;
        }
        if (string == null) {
            return false;
        }
        List<Error> listConvertErrorList = INSTANCE.convertErrorList(string);
        Boolean boolValueOf = listConvertErrorList != null ? Boolean.valueOf(!listConvertErrorList.isEmpty()) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final boolean getHasResponse() {
        return this.bundle.containsKey(Contract.RESPONSE_GZIP) | this.bundle.containsKey(Contract.RESPONSE);
    }

    public final Promise getPromise() {
        String string = this.bundle.getString(Contract.PROMISE);
        if (string != null) {
            return Promise.INSTANCE.parse(string);
        }
        return null;
    }

    public final String getResponse() {
        String string = this.bundle.getString(Contract.RESPONSE);
        if (string != null) {
            return string;
        }
        byte[] byteArray = this.bundle.getByteArray(Contract.RESPONSE_GZIP);
        String strUnzip = byteArray != null ? unzip(byteArray) : null;
        return strUnzip == null ? INSTANCE.createErrors("failed to fetch data", "EmptyResponse") : strUnzip;
    }

    public final boolean isFulfilled() {
        String string = this.bundle.getString(Contract.RESPONSE);
        if (string != null) {
            return string.equalsIgnoreCase("fulfilled");
        }
        return false;
    }
}
