package p370p8;

import android.util.JsonReader;
import android.util.JsonToken;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.io.BufferedReader;
import java.io.IOException;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: p8.m */
/* JADX INFO: loaded from: classes.dex */
public final class C8198m {

    /* JADX INFO: renamed from: a */
    public final long f34632a;

    public C8198m(long j11) {
        this.f34632a = j11;
    }

    /* JADX INFO: renamed from: a */
    public static C8198m m17303a(BufferedReader bufferedReader) throws IOException {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        C8198m c8198m = new C8198m(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return c8198m;
                    }
                    C8198m c8198m2 = new C8198m(jsonReader.nextLong());
                    jsonReader.close();
                    return c8198m2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th2) {
            jsonReader.close();
            throw th2;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C8198m) && this.f34632a == ((C8198m) obj).f34632a;
    }

    public final int hashCode() {
        long j11 = this.f34632a;
        return ((int) ((j11 >>> 32) ^ j11)) ^ 1000003;
    }

    public final String toString() {
        return AbstractC0073a.m157i(this.f34632a, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, new StringBuilder("LogResponse{nextRequestWaitMillis="));
    }
}
