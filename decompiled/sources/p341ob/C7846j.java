package p341ob;

import java.io.IOException;
import p475ub.AbstractC10365z;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ob.j */
/* JADX INFO: loaded from: classes.dex */
public final class C7846j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32708a = 1;

    /* JADX INFO: renamed from: b */
    public String f32709b;

    /* JADX INFO: renamed from: c */
    public String f32710c;

    /* JADX INFO: renamed from: d */
    public int f32711d;

    public /* synthetic */ C7846j() {
    }

    public String toString() {
        switch (this.f32708a) {
            case 1:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f32709b);
                sb2.append("://");
                int i11 = -1;
                if (this.f32710c.indexOf(58) != -1) {
                    sb2.append('[');
                    sb2.append(this.f32710c);
                    sb2.append(']');
                } else {
                    sb2.append(this.f32710c);
                }
                int i12 = this.f32711d;
                if (i12 == -1) {
                    String str = this.f32709b;
                    if (str.equals("http")) {
                        i12 = 80;
                    } else {
                        i12 = str.equals("https") ? 443 : -1;
                    }
                }
                String str2 = this.f32709b;
                if (str2.equals("http")) {
                    i11 = 80;
                } else if (str2.equals("https")) {
                    i11 = 443;
                }
                if (i12 != i11) {
                    sb2.append(':');
                    sb2.append(i12);
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public C7846j(C7845i c7845i) {
        int i11 = c7845i.f32702e;
        String str = c7845i.f32703f;
        C7844h c7844h = c7845i.f32704g;
        C7842f c7842f = c7844h.f32681b;
        AbstractC12580pf.m22107d(i11 >= 0);
        this.f32711d = i11;
        c7842f.getClass();
        try {
            String strM16599e = c7845i.m16599e();
            this.f32709b = strM16599e;
            if (strM16599e.length() == 0) {
                this.f32709b = null;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
        }
        int i12 = C7847k.f32712c;
        StringBuilder sb2 = new StringBuilder();
        if (i11 != 0) {
            sb2.append(i11);
        }
        if (str != null) {
            if (i11 != 0) {
                sb2.append(' ');
            }
            sb2.append(str);
        }
        if (sb2.length() > 0) {
            sb2.append('\n');
        }
        String str2 = c7844h.f32688i;
        if (str2 != null) {
            sb2.append(str2);
            sb2.append(' ');
        }
        sb2.append(c7844h.f32689j);
        if (this.f32709b != null) {
            sb2.append(AbstractC10365z.f41541a);
            sb2.append(this.f32709b);
        }
        this.f32710c = sb2.toString();
    }
}
