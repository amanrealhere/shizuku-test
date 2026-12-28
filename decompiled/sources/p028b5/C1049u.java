package p028b5;

import ac.AbstractC0220f;
import ac.C0236v;
import android.net.Uri;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.u */
/* JADX INFO: loaded from: classes.dex */
public final class C1049u {

    /* JADX INFO: renamed from: i */
    public static final String f4690i;

    /* JADX INFO: renamed from: j */
    public static final String f4691j;

    /* JADX INFO: renamed from: k */
    public static final String f4692k;

    /* JADX INFO: renamed from: l */
    public static final String f4693l;

    /* JADX INFO: renamed from: m */
    public static final String f4694m;

    /* JADX INFO: renamed from: n */
    public static final String f4695n;

    /* JADX INFO: renamed from: o */
    public static final String f4696o;

    /* JADX INFO: renamed from: p */
    public static final String f4697p;

    /* JADX INFO: renamed from: a */
    public final UUID f4698a;

    /* JADX INFO: renamed from: b */
    public final Uri f4699b;

    /* JADX INFO: renamed from: c */
    public final C0236v f4700c;

    /* JADX INFO: renamed from: d */
    public final boolean f4701d;

    /* JADX INFO: renamed from: e */
    public final boolean f4702e;

    /* JADX INFO: renamed from: f */
    public final boolean f4703f;

    /* JADX INFO: renamed from: g */
    public final AbstractC0220f f4704g;

    /* JADX INFO: renamed from: h */
    public final byte[] f4705h;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4690i = Integer.toString(0, 36);
        f4691j = Integer.toString(1, 36);
        f4692k = Integer.toString(2, 36);
        f4693l = Integer.toString(3, 36);
        f4694m = Integer.toString(4, 36);
        f4695n = Integer.toString(5, 36);
        f4696o = Integer.toString(6, 36);
        f4697p = Integer.toString(7, 36);
    }

    public C1049u(C1047t c1047t) {
        AbstractC3927a.m11354e((c1047t.f4673c && ((Uri) c1047t.f4675e) == null) ? false : true);
        UUID uuid = (UUID) c1047t.f4674d;
        uuid.getClass();
        this.f4698a = uuid;
        this.f4699b = (Uri) c1047t.f4675e;
        this.f4700c = (C0236v) c1047t.f4676f;
        this.f4701d = c1047t.f4671a;
        this.f4703f = c1047t.f4673c;
        this.f4702e = c1047t.f4672b;
        this.f4704g = (AbstractC0220f) c1047t.f4677g;
        byte[] bArr = (byte[]) c1047t.f4678h;
        this.f4705h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1049u)) {
            return false;
        }
        C1049u c1049u = (C1049u) obj;
        if (this.f4698a.equals(c1049u.f4698a)) {
            Uri uri = c1049u.f4699b;
            int i11 = AbstractC3933g.f20530a;
            if (Objects.equals(this.f4699b, uri) && Objects.equals(this.f4700c, c1049u.f4700c) && this.f4701d == c1049u.f4701d && this.f4703f == c1049u.f4703f && this.f4702e == c1049u.f4702e && this.f4704g.equals(c1049u.f4704g) && Arrays.equals(this.f4705h, c1049u.f4705h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f4698a.hashCode() * 31;
        Uri uri = this.f4699b;
        return Arrays.hashCode(this.f4705h) + ((this.f4704g.hashCode() + ((((((((this.f4700c.hashCode() + ((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31)) * 31) + (this.f4701d ? 1 : 0)) * 31) + (this.f4703f ? 1 : 0)) * 31) + (this.f4702e ? 1 : 0)) * 31)) * 31);
    }
}
