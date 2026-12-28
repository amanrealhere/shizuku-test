package p243jn;

import com.google.protobuf.C1757a4;
import com.google.protobuf.C1890l4;
import com.google.protobuf.C1964r6;
import com.google.protobuf.InterfaceC1759a6;
import com.google.protobuf.InterfaceC1784c6;

/* JADX INFO: renamed from: jn.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6162k {

    /* JADX INFO: renamed from: a */
    public static final C1757a4 f27483a;

    /* JADX INFO: renamed from: b */
    public static final C1964r6 f27484b;

    /* JADX INFO: renamed from: c */
    public static final C1757a4 f27485c;

    /* JADX INFO: renamed from: d */
    public static final C1964r6 f27486d;

    /* JADX INFO: renamed from: e */
    public static final C1757a4 f27487e;

    /* JADX INFO: renamed from: f */
    public static final C1964r6 f27488f;

    static {
        C1890l4 c1890l4M4261n = C1890l4.m4261n(new String[]{"\n\u0010scs_config.proto\u0012\nscs.config\"m\n\rConfigRequest\u0012\u0012\n\nmodel_type\u0018\u0001 \u0001(\u0005\u0012\u0014\n\fpackage_name\u0018\u0002 \u0001(\t\u0012\u0015\n\rdevice_locale\u0018\u0003 \u0001(\t\u0012\u001b\n\u0013device_country_code\u0018\u0004 \u0001(\t\"i\n\u000eConfigResponse\u0012\u000e\n\u0006config\u0018\u0001 \u0001(\t\u0012\u001a\n\u0012next_callable_time\u0018\t \u0001(\u0005\u0012\u0013\n\u000bresult_code\u0018\n \u0001(\t\u0012\u0016\n\u000eresult_message\u0018\u000b \u0001(\t\"%\n\u000fEndpointRequest\u0012\u0012\n\nmodel_type\u0018\u0001 \u0001(\u0005\"\u0016\n\u0014DebugEndpointRequest\"\u0081\u0001\n\u0010EndpointResponse\u0012$\n\u0006result\u0018\u0001 \u0001(\u000b2\u0014.scs.config.Endpoint\u0012\u001a\n\u0012next_callable_time\u0018\t \u0001(\u0005\u0012\u0013\n\u000bresult_code\u0018\n \u0001(\t\u0012\u0016\n\u000eresult_message\u0018\u000b \u0001(\t\"@\n\u0015DebugEndpointResponse\u0012'\n\tendpoints\u0018\u0001 \u0003(\u000b2\u0014.scs.config.Endpoint\")\n\bEndpoint\u0012\u0010\n\bendpoint\u0018\u0001 \u0001(\t\u0012\u000b\n\u0003env\u0018\u0002 \u0001(\t\"\u001d\n\u001bTranslateSupportLangRequest\"Y\n\u001cTranslateSupportLangResponse\u0012\f\n\u0004info\u0018\u0001 \u0001(\t\u0012\u0013\n\u000bresult_code\u0018\n \u0001(\t\u0012\u0016\n\u000eresult_message\u0018\u000b \u0001(\t\"=\n\u000fFeedbackRequest\u0012*\n\bfeedback\u0018\u0001 \u0001(\u000b2\u0018.scs.config.FeedBackData\"e\n\fFeedBackData\u0012\u0012\n\nmodel_type\u0018\u0001 \u0001(\u0005\u0012\u0014\n\fpackage_name\u0018\u0002 \u0001(\t\u0012\u0013\n\u000bdomain_name\u0018\u0003 \u0001(\t\u0012\u0016\n\u000efeedback_score\u0018\u0004 \u0001(\u0005\"?\n\u0010FeedbackResponse\u0012\u0013\n\u000bresult_code\u0018\n \u0001(\t\u0012\u0016\n\u000eresult_message\u0018\u000b \u0001(\t\"\u0019\n\u0017LLMSupportedLangRequest\"W\n\u0018LLMSupportedLangResponse\u0012\u000e\n\u0006result\u0018\u0001 \u0001(\t\u0012\u0013\n\u000bresult_code\u0018\n \u0001(\t\u0012\u0016\n\u000eresult_message\u0018\u000b \u0001(\t2\u0099\u0004\n\tScsConfig\u0012B\n\tGetConfig\u0012\u0019.scs.config.ConfigRequest\u001a\u001a.scs.config.ConfigResponse\u0012H\n\u000bGetEndpoint\u0012\u001b.scs.config.EndpointRequest\u001a\u001c.scs.config.EndpointResponse\u0012W\n\u0010GetDebugEndpoint\u0012 .scs.config.DebugEndpointRequest\u001a!.scs.config.DebugEndpointResponse\u0012p\n\u001bGetTranslateSupportLanguage\u0012'.scs.config.TranslateSupportLangRequest\u001a(.scs.config.TranslateSupportLangResponse\u0012K\n\u000eCreateFeedback\u0012\u001b.scs.config.FeedbackRequest\u001a\u001c.scs.config.FeedbackResponse\u0012f\n\u0019GetLLMSupportLanguageList\u0012#.scs.config.LLMSupportedLangRequest\u001a$.scs.config.LLMSupportedLangResponseB\u001a\n\u0016com.samsung.scs.configP\u0001b\u0006proto3"}, new C1890l4[0]);
        C1757a4 c1757a4 = (C1757a4) c1890l4M4261n.m4263m().get(0);
        InterfaceC1759a6[] interfaceC1759a6Arr = new InterfaceC1759a6[c1757a4.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr = new InterfaceC1784c6[c1757a4.m3907p().size()];
        C1757a4 c1757a5 = (C1757a4) c1890l4M4261n.m4263m().get(1);
        InterfaceC1759a6[] interfaceC1759a6Arr2 = new InterfaceC1759a6[c1757a5.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr2 = new InterfaceC1784c6[c1757a5.m3907p().size()];
        C1757a4 c1757a6 = (C1757a4) c1890l4M4261n.m4263m().get(2);
        f27483a = c1757a6;
        f27484b = new C1964r6(c1757a6, new String[]{"ModelType"});
        C1757a4 c1757a7 = (C1757a4) c1890l4M4261n.m4263m().get(3);
        InterfaceC1759a6[] interfaceC1759a6Arr3 = new InterfaceC1759a6[c1757a7.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr3 = new InterfaceC1784c6[c1757a7.m3907p().size()];
        C1757a4 c1757a8 = (C1757a4) c1890l4M4261n.m4263m().get(4);
        f27485c = c1757a8;
        f27486d = new C1964r6(c1757a8, new String[]{"Result", "NextCallableTime", "ResultCode", "ResultMessage"});
        C1757a4 c1757a9 = (C1757a4) c1890l4M4261n.m4263m().get(5);
        InterfaceC1759a6[] interfaceC1759a6Arr4 = new InterfaceC1759a6[c1757a9.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr4 = new InterfaceC1784c6[c1757a9.m3907p().size()];
        C1757a4 c1757a10 = (C1757a4) c1890l4M4261n.m4263m().get(6);
        f27487e = c1757a10;
        f27488f = new C1964r6(c1757a10, new String[]{"Endpoint", "Env"});
        C1757a4 c1757a11 = (C1757a4) c1890l4M4261n.m4263m().get(7);
        InterfaceC1759a6[] interfaceC1759a6Arr5 = new InterfaceC1759a6[c1757a11.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr5 = new InterfaceC1784c6[c1757a11.m3907p().size()];
        C1757a4 c1757a12 = (C1757a4) c1890l4M4261n.m4263m().get(8);
        InterfaceC1759a6[] interfaceC1759a6Arr6 = new InterfaceC1759a6[c1757a12.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr6 = new InterfaceC1784c6[c1757a12.m3907p().size()];
        C1757a4 c1757a13 = (C1757a4) c1890l4M4261n.m4263m().get(9);
        InterfaceC1759a6[] interfaceC1759a6Arr7 = new InterfaceC1759a6[c1757a13.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr7 = new InterfaceC1784c6[c1757a13.m3907p().size()];
        C1757a4 c1757a14 = (C1757a4) c1890l4M4261n.m4263m().get(10);
        InterfaceC1759a6[] interfaceC1759a6Arr8 = new InterfaceC1759a6[c1757a14.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr8 = new InterfaceC1784c6[c1757a14.m3907p().size()];
        C1757a4 c1757a15 = (C1757a4) c1890l4M4261n.m4263m().get(11);
        InterfaceC1759a6[] interfaceC1759a6Arr9 = new InterfaceC1759a6[c1757a15.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr9 = new InterfaceC1784c6[c1757a15.m3907p().size()];
        C1757a4 c1757a16 = (C1757a4) c1890l4M4261n.m4263m().get(12);
        InterfaceC1759a6[] interfaceC1759a6Arr10 = new InterfaceC1759a6[c1757a16.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr10 = new InterfaceC1784c6[c1757a16.m3907p().size()];
        C1757a4 c1757a17 = (C1757a4) c1890l4M4261n.m4263m().get(13);
        InterfaceC1759a6[] interfaceC1759a6Arr11 = new InterfaceC1759a6[c1757a17.m3905n().size()];
        InterfaceC1784c6[] interfaceC1784c6Arr11 = new InterfaceC1784c6[c1757a17.m3907p().size()];
    }
}
