package pl.droidsonroids.gif;

import java.io.IOException;
import java.util.Locale;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
public class GifIOException extends IOException {

    /* JADX INFO: renamed from: a */
    public final EnumC8237d f34748a;

    /* JADX INFO: renamed from: b */
    public final String f34749b;

    public GifIOException(int i11, String str) {
        for (EnumC8237d enumC8237d : EnumC8237d.values()) {
            if (enumC8237d.errorCode == i11) {
                this.f34748a = enumC8237d;
                this.f34749b = str;
            }
        }
        enumC8237d = EnumC8237d.UNKNOWN;
        enumC8237d.errorCode = i11;
        this.f34748a = enumC8237d;
        this.f34749b = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        EnumC8237d enumC8237d = this.f34748a;
        String str = this.f34749b;
        if (str == null) {
            enumC8237d.getClass();
            Locale locale = Locale.ENGLISH;
            return "GifError " + enumC8237d.errorCode + ": " + enumC8237d.description;
        }
        StringBuilder sb2 = new StringBuilder();
        enumC8237d.getClass();
        Locale locale2 = Locale.ENGLISH;
        sb2.append("GifError " + enumC8237d.errorCode + ": " + enumC8237d.description);
        return AbstractC0073a.m167s(sb2, ": ", str);
    }
}
