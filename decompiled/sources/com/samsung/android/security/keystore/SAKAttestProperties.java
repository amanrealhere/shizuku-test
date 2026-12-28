package com.samsung.android.security.keystore;

/* JADX INFO: loaded from: classes2.dex */
public class SAKAttestProperties {
    public static final String SN_C2PA_SIGN = "C2PASigning";
    public static final String SN_CLIENT_AUTH = "clientAuth";
    public static final String SN_CODE_SIGN = "codeSigning";
    public static final String SN_DOCUMENT_SIGNING = "documentSigning";
    public static final String SN_DVCS = "DVCS";
    public static final String SN_EAP_OVER_LAN = "eapOverLan";
    public static final String SN_EAP_OVER_PPP = "eapOverPPP";
    public static final String SN_EMAIL_PROTECT = "emailProtection";
    public static final String SN_IP_SEC_END_SYSTEM = "ipsecEndSystem";
    public static final String SN_IP_SEC_TUNNEL = "ipsecTunnel";
    public static final String SN_IP_SEC_USER = "ipsecUser";
    public static final String SN_OCSP_SIGN = "OCSPSigning";
    public static final String SN_SERVER_AUTH = "serverAuth";
    public static final String SN_TIME_STAMP = "timeStamping";

    public static String convertEKUStringToOID(String str) {
        str.getClass();
        switch (str) {
            case "ipsecEndSystem":
                return "1.3.6.1.5.5.7.3.5";
            case "serverAuth":
                return "1.3.6.1.5.5.7.3.1";
            case "ipsecTunnel":
                return "1.3.6.1.5.5.7.3.6";
            case "ipsecUser":
                return "1.3.6.1.5.5.7.3.7";
            case "DVCS":
                return "1.3.6.1.5.5.7.3.10";
            case "emailProtection":
                return "1.3.6.1.5.5.7.3.4";
            case "eapOverLan":
                return "1.3.6.1.5.5.7.3.14";
            case "eapOverPPP":
                return "1.3.6.1.5.5.7.3.13";
            case "documentSigning":
                return "1.3.6.1.5.5.7.3.36";
            case "clientAuth":
                return "1.3.6.1.5.5.7.3.2";
            case "C2PASigning":
                return "1.3.6.1.4.1.311.76.59.1.9";
            case "codeSigning":
                return "1.3.6.1.5.5.7.3.3";
            case "OCSPSigning":
                return "1.3.6.1.5.5.7.3.9";
            case "timeStamping":
                return "1.3.6.1.5.5.7.3.8";
            default:
                return null;
        }
    }
}
