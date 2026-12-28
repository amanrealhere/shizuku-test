package com.google.mlkit.p053nl.languageid;

import com.google.android.apps.common.proguard.UsedByNative;
import java.util.Arrays;
import p499v8.C10725d;
import p500v9.C10732d;

/* JADX INFO: loaded from: classes.dex */
@UsedByNative("language_id_jni.cc")
public final class IdentifiedLanguage {

    /* JADX INFO: renamed from: a */
    public final String f7386a;

    /* JADX INFO: renamed from: b */
    public final float f7387b;

    @UsedByNative("language_id_jni.cc")
    public IdentifiedLanguage(String str, float f11) {
        this.f7386a = str;
        this.f7387b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IdentifiedLanguage)) {
            return false;
        }
        IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage) obj;
        if (Float.compare(identifiedLanguage.f7387b, this.f7387b) != 0) {
            return false;
        }
        Object obj2 = identifiedLanguage.f7386a;
        String str = this.f7386a;
        if (str != obj2) {
            return str != null && str.equals(obj2);
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7386a, Float.valueOf(this.f7387b)});
    }

    public final String toString() {
        C10725d c10725d = new C10725d("IdentifiedLanguage");
        C10725d c10725d2 = new C10725d(1, false);
        ((C10725d) c10725d.f42841d).f42841d = c10725d2;
        c10725d.f42841d = c10725d2;
        c10725d2.f42840c = this.f7386a;
        c10725d2.f42839b = "languageTag";
        String strValueOf = String.valueOf(this.f7387b);
        C10732d c10732d = new C10732d(1, false);
        ((C10725d) c10725d.f42841d).f42841d = c10732d;
        c10725d.f42841d = c10732d;
        c10732d.f42840c = strValueOf;
        c10732d.f42839b = "confidence";
        return c10725d.toString();
    }
}
