package kn;

import com.google.protobuf.C1757a4;
import com.google.protobuf.C1890l4;
import com.google.protobuf.C1964r6;
import com.google.protobuf.InterfaceC1759a6;
import com.google.protobuf.InterfaceC1784c6;

/* JADX INFO: renamed from: kn.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6382h {

    /* JADX INFO: renamed from: a */
    public static final C1757a4 f28123a;

    /* JADX INFO: renamed from: b */
    public static final C1964r6 f28124b;

    /* JADX INFO: renamed from: c */
    public static final C1757a4 f28125c;

    /* JADX INFO: renamed from: d */
    public static final C1964r6 f28126d;

    static {
        C1890l4 c1890l4M4261n = C1890l4.m4261n(new String[]{"\n\u000fscs_token.proto\u0012\tscs.token\")\n\u0015ScsTokenCreateRequest\u0012\u0010\n\bldu_duid\u0018\u0001 \u0001(\t\"n\n\u0016ScsTokenCreateResponse\u0012\u0014\n\faccess_token\u0018\u0001 \u0001(\t\u0012\u0014\n\fcreated_time\u0018\u0002 \u0001(\t\u0012\u0014\n\fexpired_time\u0018\u0003 \u0001(\t\u0012\u0012\n\nserver_url\u0018\u0004 \u0001(\t\"\u0019\n\u0017ScsTokenValidateRequest\">\n\u0018ScsTokenValidateResponse\u0012\u0011\n\tisSuccess\u0018\u0001 \u0001(\b\u0012\u000f\n\u0007message\u0018\u0002 \u0001(\t2¾\u0001\n\bScsToken\u0012U\n\u000eScsTokenCreate\u0012 .scs.token.ScsTokenCreateRequest\u001a!.scs.token.ScsTokenCreateResponse\u0012[\n\u0010ScsTokenValidate\u0012\".scs.token.ScsTokenValidateRequest\u001a#.scs.token.ScsTokenValidateResponseB\u0019\n\u0015com.samsung.scs.tokenP\u0001b\u0006proto3"}, new C1890l4[0]);
        C1757a4 c1757a4 = (C1757a4) c1890l4M4261n.m4263m().get(0);
        f28123a = c1757a4;
        f28124b = new C1964r6(c1757a4, new String[]{"LduDuid"});
        C1757a4 c1757a5 = (C1757a4) c1890l4M4261n.m4263m().get(1);
        f28125c = c1757a5;
        f28126d = new C1964r6(c1757a5, new String[]{"AccessToken", "CreatedTime", "ExpiredTime", "ServerUrl"});
        C1757a4 c1757a6 = (C1757a4) c1890l4M4261n.m4263m().get(2);
        InterfaceC1759a6[] interfaceC1759a6Arr = new InterfaceC1759a6[c1757a6.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr = new InterfaceC1784c6[c1757a6.m3907p().size()];
        C1757a4 c1757a7 = (C1757a4) c1890l4M4261n.m4263m().get(3);
        InterfaceC1759a6[] interfaceC1759a6Arr2 = new InterfaceC1759a6[c1757a7.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr2 = new InterfaceC1784c6[c1757a7.m3907p().size()];
    }
}
