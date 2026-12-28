package p365p2;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p384q2.C8493b;

/* JADX INFO: renamed from: p2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8106b {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f34286e = 0;

    /* JADX INFO: renamed from: a */
    public final boolean f34287a;

    /* JADX INFO: renamed from: b */
    public final int f34288b;

    /* JADX INFO: renamed from: c */
    public final int f34289c;

    /* JADX INFO: renamed from: d */
    public final C8493b f34290d;

    static {
        new C8106b();
    }

    public C8106b() {
        C8493b c8493b = C8493b.f36007c;
        this.f34287a = true;
        this.f34288b = 1;
        this.f34289c = 1;
        this.f34290d = c8493b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8106b)) {
            return false;
        }
        C8106b c8106b = (C8106b) obj;
        return this.f34287a == c8106b.f34287a && this.f34288b == c8106b.f34288b && this.f34289c == c8106b.f34289c && AbstractC6405j.m14274b(this.f34290d, c8106b.f34290d);
    }

    public final int hashCode() {
        return this.f34290d.f36008a.hashCode() + AbstractC2834b.m8485b(this.f34289c, AbstractC2834b.m8485b(this.f34288b, AbstractC0073a.m151c(AbstractC2834b.m8485b(0, Boolean.hashCode(false) * 31, 31), 31, this.f34287a), 31), 961);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ImeOptions(singleLine=false, capitalization=");
        String str2 = "None";
        sb2.append((Object) "None");
        sb2.append(", autoCorrect=");
        sb2.append(this.f34287a);
        sb2.append(", keyboardType=");
        int i11 = this.f34288b;
        if (i11 == 0) {
            str = "Unspecified";
        } else if (i11 == 1) {
            str = "Text";
        } else if (i11 == 2) {
            str = "Ascii";
        } else if (i11 == 3) {
            str = "Number";
        } else if (i11 == 4) {
            str = "Phone";
        } else if (i11 == 5) {
            str = "Uri";
        } else if (i11 == 6) {
            str = "Email";
        } else if (i11 == 7) {
            str = "Password";
        } else if (i11 == 8) {
            str = "NumberPassword";
        } else {
            str = i11 == 9 ? "Decimal" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", imeAction=");
        int i12 = this.f34289c;
        if (i12 == -1) {
            str2 = "Unspecified";
        } else if (i12 != 0) {
            if (i12 == 1) {
                str2 = "Default";
            } else if (i12 == 2) {
                str2 = "Go";
            } else if (i12 == 3) {
                str2 = "Search";
            } else if (i12 == 4) {
                str2 = "Send";
            } else if (i12 == 5) {
                str2 = "Previous";
            } else if (i12 == 6) {
                str2 = "Next";
            } else {
                str2 = i12 == 7 ? "Done" : "Invalid";
            }
        }
        sb2.append((Object) str2);
        sb2.append(", platformImeOptions=null, hintLocales=");
        sb2.append(this.f34290d);
        sb2.append(')');
        return sb2.toString();
    }
}
