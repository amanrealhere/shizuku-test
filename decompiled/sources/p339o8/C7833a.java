package p339o8;

import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p319n8.C7514b;
import p389q8.InterfaceC8543d;
import p545x9.AbstractC11833p;

/* JADX INFO: renamed from: o8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7833a implements InterfaceC8543d {

    /* JADX INFO: renamed from: c */
    public static final String f32642c;

    /* JADX INFO: renamed from: d */
    public static final Set f32643d;

    /* JADX INFO: renamed from: e */
    public static final C7833a f32644e;

    /* JADX INFO: renamed from: a */
    public final String f32645a;

    /* JADX INFO: renamed from: b */
    public final String f32646b;

    static {
        String strM21150a = AbstractC11833p.m21150a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f32642c = strM21150a;
        AbstractC11833p.m21150a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        AbstractC11833p.m21150a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f32643d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new C7514b("proto"), new C7514b(OCRServiceConstant.KEY_PARAM_JSON))));
        f32644e = new C7833a(strM21150a, null);
    }

    public C7833a(String str, String str2) {
        this.f32645a = str;
        this.f32646b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C7833a m16563a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C7833a(str2, str3);
    }
}
