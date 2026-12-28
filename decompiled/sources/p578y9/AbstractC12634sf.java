package p578y9;

import bd.AbstractC1112h;
import com.google.gson.JsonElement;
import java.io.IOException;
import java.io.StringReader;
import p193hd.C5412a;
import p193hd.C5415d;
import p193hd.EnumC5413b;
import p610zc.C13111o;
import p610zc.C13112p;
import p610zc.C13114r;
import p610zc.C13117u;
import p610zc.EnumC13122z;

/* JADX INFO: renamed from: y9.sf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12634sf {
    /* JADX INFO: renamed from: a */
    public static JsonElement m22161a(C5412a c5412a) {
        EnumC13122z enumC13122z = c5412a.f25086b;
        if (enumC13122z == EnumC13122z.LEGACY_STRICT) {
            c5412a.m12942j0(EnumC13122z.LENIENT);
        }
        try {
            try {
                JsonElement jsonElementM2783i = AbstractC1112h.m2783i(c5412a);
                c5412a.m12942j0(enumC13122z);
                return jsonElementM2783i;
            } catch (OutOfMemoryError | StackOverflowError e2) {
                throw new C13114r("Failed parsing JSON source: " + c5412a + " to Json", e2);
            }
        } catch (Throwable th2) {
            c5412a.m12942j0(enumC13122z);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static JsonElement m22162b(StringReader stringReader) {
        try {
            C5412a c5412a = new C5412a(stringReader);
            JsonElement jsonElementM22161a = m22161a(c5412a);
            jsonElementM22161a.getClass();
            if (!(jsonElementM22161a instanceof C13112p) && c5412a.mo3509g0() != EnumC5413b.END_DOCUMENT) {
                throw new C13117u("Did not consume the entire document.");
            }
            return jsonElementM22161a;
        } catch (C5415d | NumberFormatException e2) {
            throw new C13117u(e2);
        } catch (IOException e11) {
            throw new C13111o(e11);
        }
    }

    /* JADX INFO: renamed from: c */
    public static JsonElement m22163c(String str) {
        return m22162b(new StringReader(str));
    }
}
