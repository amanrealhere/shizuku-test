package p442s7;

import ac.C0222h;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import p417r7.AbstractC8915c;
import p417r7.C8914b;
import p472u7.C10047a;
import p472u7.C10049c;
import p472u7.C10050d;
import p545x9.AbstractC11686c8;
import p545x9.AbstractC11830o8;
import p545x9.AbstractC11842p8;
import p545x9.AbstractC11866r8;
import p545x9.AbstractC11867r9;
import p545x9.AbstractC11878s8;

/* JADX INFO: renamed from: s7.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9420g {

    /* JADX INFO: renamed from: a */
    public static final Object f38795a = new Object();

    /* JADX INFO: renamed from: b */
    public static final DocumentBuilderFactory f38796b;

    static {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setNamespaceAware(true);
        documentBuilderFactoryNewInstance.setIgnoringComments(true);
        documentBuilderFactoryNewInstance.setExpandEntityReferences(false);
        try {
            documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            documentBuilderFactoryNewInstance.setFeature("http://xerces.apache.org/xerces2-j/features.html#disallow-doctype-decl", false);
            documentBuilderFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            documentBuilderFactoryNewInstance.setFeature("http://xerces.apache.org/xerces2-j/features.html#external-parameter-entities", false);
            documentBuilderFactoryNewInstance.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            documentBuilderFactoryNewInstance.setXIncludeAware(false);
            documentBuilderFactoryNewInstance.setExpandEntityReferences(false);
        } catch (Throwable unused) {
        }
        f38796b = documentBuilderFactoryNewInstance;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX INFO: renamed from: a */
    public static Object[] m18546a(Node node, boolean z9, Object[] objArr) {
        NodeList childNodes = node.getChildNodes();
        for (int i11 = 0; i11 < childNodes.getLength(); i11++) {
            Node nodeItem = childNodes.item(i11);
            if (7 == nodeItem.getNodeType()) {
                ProcessingInstruction processingInstruction = (ProcessingInstruction) nodeItem;
                if ("xpacket".equals(processingInstruction.getTarget())) {
                    objArr[2] = processingInstruction.getData();
                } else if (3 != nodeItem.getNodeType() && 7 != nodeItem.getNodeType()) {
                    String namespaceURI = nodeItem.getNamespaceURI();
                    String localName = nodeItem.getLocalName();
                    if (("xmpmeta".equals(localName) || "xapmeta".equals(localName)) && "adobe:ns:meta/".equals(namespaceURI)) {
                        return m18546a(nodeItem, false, objArr);
                    }
                    if (!z9 && "RDF".equals(localName) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                        objArr[0] = nodeItem;
                        objArr[1] = f38795a;
                        return objArr;
                    }
                    Object[] objArrM18546a = m18546a(nodeItem, z9, objArr);
                    if (objArrM18546a != null) {
                        return objArrM18546a;
                    }
                }
            } else if (3 != nodeItem.getNodeType()) {
                continue;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0200  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static C9419f m18547b(Serializable serializable) throws C8914b {
        Document documentM18548c;
        boolean z9;
        C9422i c9422iM18556g;
        char c11;
        char c12;
        char c13;
        if (serializable == 0) {
            throw new C8914b("Parameter must not be null", 4);
        }
        if ((serializable instanceof String) && ((String) serializable).length() == 0) {
            throw new C8914b("Parameter must not be null or empty", 4);
        }
        C10049c c10049c = new C10049c();
        c10049c.f41089b = new HashMap();
        c10049c.m19314e(88, true);
        int i11 = 13;
        String str = null;
        char c14 = 0;
        if (serializable instanceof InputStream) {
            InputStream inputStream = (InputStream) serializable;
            if (c10049c.m19313c(16) || c10049c.m19313c(8) || c10049c.m19313c(64)) {
                try {
                    C0222h c0222h = new C0222h(c14, i11);
                    c0222h.f678d = null;
                    c0222h.f676b = 0;
                    c0222h.f677c = new byte[16384];
                    while (true) {
                        int i12 = inputStream.read((byte[]) c0222h.f677c, c0222h.f676b, 16384);
                        if (i12 <= 0) {
                            break;
                        }
                        int i13 = c0222h.f676b + i12;
                        c0222h.f676b = i13;
                        if (i12 != 16384) {
                            break;
                        }
                        c0222h.m539l(i13 + 16384);
                    }
                    documentM18548c = m18549d(c0222h, c10049c);
                } catch (IOException e2) {
                    throw new C8914b(204, "Error reading the XML-file", e2);
                }
            } else {
                documentM18548c = m18548c(new InputSource(inputStream));
            }
        } else if (serializable instanceof byte[]) {
            byte[] bArr = (byte[]) serializable;
            C0222h c0222h2 = new C0222h(c14, i11);
            c0222h2.f678d = null;
            c0222h2.f677c = bArr;
            c0222h2.f676b = bArr.length;
            documentM18548c = m18549d(c0222h2, c10049c);
        } else {
            String str2 = (String) serializable;
            try {
                if (c10049c.m19313c(64)) {
                    try {
                        f38796b.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
                    } catch (Throwable unused) {
                    }
                }
                documentM18548c = m18548c(new InputSource(new StringReader(str2)));
            } catch (C8914b e11) {
                if (e11.f37107a != 201 || !c10049c.m19313c(8)) {
                    throw e11;
                }
                documentM18548c = m18548c(new InputSource(new C9415b(new StringReader(str2))));
            }
        }
        Object[] objArrM18546a = m18546a(documentM18548c, c10049c.m19313c(1), new Object[3]);
        if (objArrM18546a == null || objArrM18546a[1] != f38795a) {
            return new C9419f();
        }
        Node node = (Node) objArrM18546a[0];
        C9419f c9419f = new C9419f();
        if (!node.hasAttributes()) {
            throw new C8914b("Invalid attributes of rdf:RDF element", 202);
        }
        C9422i c9422i = c9419f.f38794a;
        for (int i14 = 0; i14 < node.getChildNodes().getLength(); i14++) {
            Node nodeItem = node.getChildNodes().item(i14);
            if (!AbstractC11866r8.m21217e(nodeItem)) {
                AbstractC11866r8.m21220h(c9419f, c9422i, nodeItem, true, c10049c);
            }
        }
        if (!c10049c.m19313c(32)) {
            HashMap map = AbstractC9423j.f38809a;
            C9422i c9422i2 = c9419f.f38794a;
            AbstractC11878s8.m21252e(c9422i2, "http://purl.org/dc/elements/1.1/", null, true);
            C9422i c9422i3 = c9419f.f38794a;
            Iterator itM18565p = c9422i3.m18565p();
            while (itM18565p.hasNext()) {
                C9422i c9422i4 = (C9422i) itM18565p.next();
                if ("http://purl.org/dc/elements/1.1/".equals(c9422i4.f38802a)) {
                    int i15 = 1;
                    while (i15 <= c9422i4.m18558i()) {
                        C9422i c9422iM18556g2 = c9422i4.m18556g(i15);
                        C10050d c10050d = (C10050d) AbstractC9423j.f38809a.get(c9422iM18556g2.f38802a);
                        if (c10050d != null) {
                            if ((c9422iM18556g2.m18559j().f41088a & 768) == 0) {
                                C9422i c9422i5 = new C9422i(c9422iM18556g2.f38802a, str, c10050d);
                                c9422iM18556g2.f38802a = "[]";
                                c9422i5.m18552b(c9422iM18556g2);
                                c9422i5.f38804c = c9422i4;
                                ((ArrayList) c9422i4.m18557h()).set(i15 - 1, c9422i5);
                                if (c10050d.m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB) && !c9422iM18556g2.m18559j().m19313c(64)) {
                                    c9422iM18556g2.m18553c(new C9422i("xml:lang", "x-default", null));
                                }
                            } else {
                                c9422iM18556g2.m18559j().m19314e(7680, false);
                                C10050d c10050dM18559j = c9422iM18556g2.m18559j();
                                int i16 = c10050dM18559j.f41088a | c10050d.f41088a;
                                c10050dM18559j.m19312b(i16);
                                c10050dM18559j.f41088a = i16;
                                if (c10050d.m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB)) {
                                    AbstractC9423j.m18570b(c9422iM18556g2);
                                }
                            }
                        }
                        i15++;
                        str = null;
                        c14 = 0;
                    }
                    c13 = c14;
                    c11 = ' ';
                    c12 = 2;
                } else {
                    if ("http://ns.adobe.com/exif/1.0/".equals(c9422i4.f38802a)) {
                        C9422i c9422iM21250c = AbstractC11878s8.m21250c(c9422i4, "exif:GPSTimeStamp", false);
                        if (c9422iM21250c == null) {
                            c12 = 2;
                        } else {
                            try {
                                C9418e c9418eM20966a = AbstractC11686c8.m20966a(c9422iM21250c.f38803b);
                                if (c9418eM20966a.f38787a == 0 && c9418eM20966a.f38788b == 0 && c9418eM20966a.f38789c == 0) {
                                    C9422i c9422iM21250c2 = AbstractC11878s8.m21250c(c9422i4, "exif:DateTimeOriginal", false);
                                    if (c9422iM21250c2 == null) {
                                        c9422iM21250c2 = AbstractC11878s8.m21250c(c9422i4, "exif:DateTimeDigitized", false);
                                    }
                                    if (c9422iM21250c2 == null) {
                                        c12 = 2;
                                    } else {
                                        C9418e c9418eM20966a2 = AbstractC11686c8.m20966a(c9422iM21250c2.f38803b);
                                        GregorianCalendar gregorianCalendarM18540a = c9418eM20966a.m18540a();
                                        gregorianCalendarM18540a.set(1, c9418eM20966a2.f38787a);
                                        c12 = 2;
                                        try {
                                            gregorianCalendarM18540a.set(2, c9418eM20966a2.f38788b);
                                            gregorianCalendarM18540a.set(5, c9418eM20966a2.f38789c);
                                            c9422iM21250c.f38803b = AbstractC11830o8.m21148a(new C9418e(gregorianCalendarM18540a));
                                        } catch (C8914b unused2) {
                                        }
                                    }
                                } else {
                                    c12 = 2;
                                }
                            } catch (C8914b unused3) {
                            }
                        }
                        C9422i c9422iM21250c3 = AbstractC11878s8.m21250c(c9422i4, "exif:UserComment", false);
                        if (c9422iM21250c3 != null) {
                            if ((c9422iM21250c3.m18559j().f41088a & 768) == 0) {
                                C9422i c9422i6 = new C9422i("[]", c9422iM21250c3.f38803b, c9422iM21250c3.m18559j());
                                c9422i6.f38804c = c9422iM21250c3;
                                for (int iM18562m = c9422iM21250c3.m18562m(); iM18562m > 0; iM18562m--) {
                                    c9422i6.m18553c(c9422iM21250c3.m18561l(c9422iM21250c3.m18562m() - iM18562m));
                                }
                                C10050d c10050dM18559j2 = c9422iM21250c3.m18559j();
                                c10050dM18559j2.m19314e(16, false);
                                c10050dM18559j2.m19314e(64, false);
                                c10050dM18559j2.m19314e(128, false);
                                c9422iM21250c3.f38806e = null;
                                if (c9422i6.m18559j().m19313c(64)) {
                                    c11 = ' ';
                                } else {
                                    C10050d c10050d2 = new C10050d();
                                    c11 = ' ';
                                    c10050d2.m19314e(32, true);
                                    c9422i6.m18553c(new C9422i("xml:lang", "x-default", c10050d2));
                                    c9422i6.m18559j().m19314e(16, true);
                                    c9422i6.m18559j().m19314e(64, true);
                                }
                                c9422iM21250c3.m18552b(c9422i6);
                                c9422iM21250c3.f38807f = new C10050d(7680);
                                c9422iM21250c3.f38803b = "";
                            } else {
                                c11 = ' ';
                            }
                            AbstractC9423j.m18570b(c9422iM21250c3);
                        } else {
                            c11 = ' ';
                        }
                    } else {
                        c11 = ' ';
                        c12 = 2;
                        if ("http://ns.adobe.com/xmp/1.0/DynamicMedia/".equals(c9422i4.f38802a)) {
                            C9422i c9422iM21250c4 = AbstractC11878s8.m21250c(c9422i4, "xmpDM:copyright", false);
                            if (c9422iM21250c4 != null) {
                                try {
                                    C9422i c9422iM21252e = AbstractC11878s8.m21252e(c9422i3, "http://purl.org/dc/elements/1.1/", null, true);
                                    String str3 = c9422iM21250c4.f38803b;
                                    C9422i c9422iM21250c5 = AbstractC11878s8.m21250c(c9422iM21252e, "dc:rights", false);
                                    if (c9422iM21250c5 == null || !c9422iM21250c5.m18563n()) {
                                        c9419f.m18543b("\n\n" + str3);
                                    } else {
                                        int iM21254g = AbstractC11878s8.m21254g(c9422iM21250c5, "x-default");
                                        if (iM21254g < 0) {
                                            c9419f.m18543b(c9422iM21250c5.m18556g(1).f38803b);
                                            iM21254g = AbstractC11878s8.m21254g(c9422iM21250c5, "x-default");
                                        }
                                        C9422i c9422iM18556g3 = c9422iM21250c5.m18556g(iM21254g);
                                        String str4 = c9422iM18556g3.f38803b;
                                        int iIndexOf = str4.indexOf("\n\n");
                                        if (iIndexOf >= 0) {
                                            int i17 = iIndexOf + 2;
                                            if (!str4.substring(i17).equals(str3)) {
                                                c9422iM18556g3.f38803b = str4.substring(0, i17) + str3;
                                            }
                                        } else if (!str3.equals(str4)) {
                                            c9422iM18556g3.f38803b = str4 + "\n\n" + str3;
                                        }
                                    }
                                    C9422i c9422i7 = c9422iM21250c4.f38804c;
                                    ((ArrayList) c9422i7.m18557h()).remove(c9422iM21250c4);
                                    if (c9422i7.f38805d.isEmpty()) {
                                        c9422i7.f38805d = null;
                                    }
                                } catch (C8914b unused4) {
                                }
                            }
                        } else if ("http://ns.adobe.com/xap/1.0/rights/".equals(c9422i4.f38802a)) {
                            c13 = 0;
                            C9422i c9422iM21250c6 = AbstractC11878s8.m21250c(c9422i4, "xmpRights:UsageTerms", false);
                            if (c9422iM21250c6 != null) {
                                AbstractC9423j.m18570b(c9422iM21250c6);
                            }
                        }
                    }
                    c13 = 0;
                }
                c14 = c13;
                str = null;
            }
            boolean z11 = c14;
            if (c9422i2.f38799H) {
                c9422i2.f38799H = z11;
                boolean zM19313c = c10049c.m19313c(4);
                for (C9422i c9422i8 : Collections.unmodifiableList(new ArrayList(c9422i2.m18557h()))) {
                    if (c9422i8.f38799H) {
                        Iterator itM18565p2 = c9422i8.m18565p();
                        while (itM18565p2.hasNext()) {
                            C9422i c9422i9 = (C9422i) itM18565p2.next();
                            if (c9422i9.f38800L) {
                                c9422i9.f38800L = false;
                                C9424k c9424kM2231Q = AbstractC8915c.f37108a.m2231Q(c9422i9.f38802a);
                                if (c9424kM2231Q != null) {
                                    String str5 = c9424kM2231Q.f38812c;
                                    String str6 = c9424kM2231Q.f38811b;
                                    C10047a c10047a = c9424kM2231Q.f38813d;
                                    C9422i c9422iM21252e2 = AbstractC11878s8.m21252e(c9422i2, c9424kM2231Q.f38810a, null, true);
                                    c9422iM21252e2.f38808s = false;
                                    C9422i c9422iM21250c7 = AbstractC11878s8.m21250c(c9422iM21252e2, str6.concat(str5), false);
                                    if (c9422iM21250c7 == null) {
                                        if (c10047a.f41088a == 0) {
                                            c9422i9.f38802a = str6.concat(str5);
                                            c9422iM21252e2.m18552b(c9422i9);
                                            itM18565p2.remove();
                                        } else {
                                            C9422i c9422i10 = new C9422i(str6.concat(str5), null, new C10050d(c10047a.f41088a));
                                            c9422iM21252e2.m18552b(c9422i10);
                                            AbstractC9423j.m18571c(itM18565p2, c9422i9, c9422i10);
                                        }
                                    } else if (c10047a.f41088a == 0) {
                                        if (zM19313c) {
                                            AbstractC9423j.m18569a(c9422i9, c9422iM21250c7, true);
                                        }
                                        itM18565p2.remove();
                                    } else {
                                        if (c10047a.m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB)) {
                                            int iM21254g2 = AbstractC11878s8.m21254g(c9422iM21250c7, "x-default");
                                            c9422iM18556g = iM21254g2 != -1 ? c9422iM21250c7.m18556g(iM21254g2) : null;
                                            z9 = true;
                                        } else {
                                            z9 = true;
                                            c9422iM18556g = c9422iM21250c7.m18563n() ? c9422iM21250c7.m18556g(1) : null;
                                        }
                                        if (c9422iM18556g == null) {
                                            AbstractC9423j.m18571c(itM18565p2, c9422i9, c9422iM21250c7);
                                        } else {
                                            if (zM19313c) {
                                                AbstractC9423j.m18569a(c9422i9, c9422iM18556g, z9);
                                            }
                                            itM18565p2.remove();
                                        }
                                    }
                                }
                            }
                        }
                        c9422i8.f38799H = false;
                    }
                }
            }
            String str7 = c9422i2.f38802a;
            if (str7 != null && str7.length() >= 36) {
                String lowerCase = c9422i2.f38802a.toLowerCase();
                if (lowerCase.startsWith("uuid:")) {
                    lowerCase = lowerCase.substring(5);
                }
                boolean[] zArr = AbstractC9417d.f38781a;
                if (lowerCase != null) {
                    boolean z12 = true;
                    int i18 = 0;
                    int i19 = 0;
                    while (i19 < lowerCase.length()) {
                        if (lowerCase.charAt(i19) == '-') {
                            i18++;
                            z12 = z12 && (i19 == 8 || i19 == 13 || i19 == 18 || i19 == 23);
                        }
                        i19++;
                    }
                    if (z12 && 4 == i18 && 36 == i19) {
                        C9422i c9422iM21251d = AbstractC11878s8.m21251d(c9422i2, AbstractC11867r9.m21222a("http://ns.adobe.com/xap/1.0/mm/", "InstanceID"), true, null);
                        if (c9422iM21251d == null) {
                            throw new C8914b("Failure creating xmpMM:InstanceID", 9);
                        }
                        c9422iM21251d.f38807f = null;
                        c9422iM21251d.f38803b = "uuid:".concat(lowerCase);
                        c9422iM21251d.f38805d = null;
                        C10050d c10050dM18559j3 = c9422iM21251d.m18559j();
                        c10050dM18559j3.m19314e(16, false);
                        c10050dM18559j3.m19314e(64, false);
                        c10050dM18559j3.m19314e(128, false);
                        c9422iM21251d.f38806e = null;
                        c9422i2.f38802a = null;
                    }
                }
            }
            Iterator itM18565p3 = c9422i2.m18565p();
            while (itM18565p3.hasNext()) {
                if (!((C9422i) itM18565p3.next()).m18563n()) {
                    itM18565p3.remove();
                }
            }
        }
        return c9419f;
    }

    /* JADX INFO: renamed from: c */
    public static Document m18548c(InputSource inputSource) throws C8914b {
        try {
            DocumentBuilder documentBuilderNewDocumentBuilder = f38796b.newDocumentBuilder();
            documentBuilderNewDocumentBuilder.setErrorHandler(null);
            return documentBuilderNewDocumentBuilder.parse(inputSource);
        } catch (IOException e2) {
            throw new C8914b(204, "Error reading the XML-file", e2);
        } catch (ParserConfigurationException e11) {
            throw new C8914b(0, "XML Parser not correctly configured", e11);
        } catch (SAXException e12) {
            throw new C8914b(201, "XML parsing failure", e12);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Document m18549d(C0222h c0222h, C10049c c10049c) throws C8914b {
        try {
            InputSource inputSource = new InputSource(new ByteArrayInputStream((byte[]) c0222h.f677c, 0, c0222h.f676b));
            try {
                if (c10049c.m19313c(64)) {
                    try {
                        f38796b.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
                    } catch (Throwable unused) {
                    }
                }
                return m18548c(inputSource);
            } catch (C8914b e2) {
                if ("DOCTYPE is disallowed".equals(e2.getCause().getMessage())) {
                    throw new C8914b(e2.getCause().getMessage(), 201);
                }
                int i11 = e2.f37107a;
                if (i11 != 201 && i11 != 204) {
                    throw e2;
                }
                if (c10049c.m19313c(16)) {
                    c0222h = AbstractC11842p8.m21161a(c0222h);
                }
                if (!c10049c.m19313c(8)) {
                    return m18548c(new InputSource(new ByteArrayInputStream((byte[]) c0222h.f677c, 0, c0222h.f676b)));
                }
                return m18548c(new InputSource(new C9415b(new InputStreamReader(new ByteArrayInputStream((byte[]) c0222h.f677c, 0, c0222h.f676b), c0222h.m541n()))));
            }
        } catch (UnsupportedEncodingException e11) {
            throw new C8914b(9, "Unsupported Encoding", e11);
        }
    }
}
