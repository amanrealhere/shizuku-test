package p545x9;

import aq.C0726b0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.w3c.dom.Attr;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import p004a3.AbstractC0073a;
import p417r7.AbstractC8915c;
import p417r7.C8914b;
import p442s7.AbstractC9417d;
import p442s7.C9419f;
import p442s7.C9422i;
import p472u7.C10049c;
import p472u7.C10050d;

/* JADX INFO: renamed from: x9.r8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11866r8 {
    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[PHI: r8
      0x0058: PHI (r8v2 s7.i) = (r8v0 s7.i), (r8v8 s7.i) binds: [B:15:0x0044, B:17:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public static C9422i m21213a(C9419f c9419f, C9422i c9422i, Node node, String str, boolean z9) throws C8914b {
        boolean z11;
        C9422i c9422i2 = c9419f.f38794a;
        C0726b0 c0726b0 = AbstractC8915c.f37108a;
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI == null) {
            throw new C8914b("XML namespace required for all elements and attributes", 202);
        }
        if ("http://purl.org/dc/1.1/".equals(namespaceURI)) {
            namespaceURI = "http://purl.org/dc/elements/1.1/";
        }
        String strM2236V = c0726b0.m2236V(namespaceURI);
        if (strM2236V == null) {
            strM2236V = c0726b0.m2252f0(namespaceURI, node.getPrefix() != null ? node.getPrefix() : "_dflt");
        }
        StringBuilder sbM170v = AbstractC0073a.m170v(strM2236V);
        sbM170v.append(node.getLocalName());
        String string = sbM170v.toString();
        C10050d c10050d = new C10050d();
        if (z9) {
            c9422i = AbstractC11878s8.m21252e(c9422i2, namespaceURI, "_dflt", true);
            c9422i.f38808s = false;
            if (c0726b0.m2231Q(string) != null) {
                c9422i2.f38799H = true;
                c9422i.f38799H = true;
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        boolean zEquals = "rdf:li".equals(string);
        if (string.startsWith("rdf:_")) {
            boolean z12 = true;
            for (int i11 = 5; i11 < string.length(); i11++) {
                z12 = z12 && string.charAt(i11) >= '0' && string.charAt(i11) <= '9';
            }
            zEquals = z12;
        }
        boolean zEquals2 = "rdf:value".equals(string);
        C9422i c9422i3 = new C9422i(string, str, c10050d);
        c9422i3.f38800L = z11;
        if (zEquals2) {
            c9422i.m18551a(1, c9422i3);
        } else {
            c9422i.m18552b(c9422i3);
        }
        if (zEquals2) {
            if (z9 || !c9422i.m18559j().m19313c(256)) {
                throw new C8914b("Misplaced rdf:value element", 202);
            }
            c9422i.f38801M = true;
        }
        boolean zM19313c = c9422i.m18559j().m19313c(512);
        if (zM19313c && zEquals) {
            c9422i3.f38802a = "[]";
            return c9422i3;
        }
        if (!zM19313c && zEquals) {
            throw new C8914b("Misplaced rdf:li element", 202);
        }
        if (!zM19313c || zEquals) {
            return c9422i3;
        }
        throw new C8914b("Arrays cannot have arbitrary child names", 202);
    }

    /* JADX INFO: renamed from: b */
    public static void m21214b(C9422i c9422i, String str, String str2) throws C8914b {
        if ("xml:lang".equals(str)) {
            str2 = AbstractC9417d.m18538e(str2);
        }
        c9422i.m18553c(new C9422i(str, str2, null));
    }

    /* JADX INFO: renamed from: c */
    public static void m21215c(C9422i c9422i) throws C8914b {
        C9422i c9422iM18556g = c9422i.m18556g(1);
        if (c9422iM18556g.m18559j().m19313c(64)) {
            if (c9422i.m18559j().m19313c(64)) {
                throw new C8914b("Redundant xml:lang for rdf:value element", 203);
            }
            C9422i c9422iM18561l = c9422iM18556g.m18561l(1);
            c9422iM18556g.m18567r(c9422iM18561l);
            c9422i.m18553c(c9422iM18561l);
        }
        for (int i11 = 1; i11 <= c9422iM18556g.m18562m(); i11++) {
            c9422i.m18553c(c9422iM18556g.m18561l(i11));
        }
        for (int i12 = 2; i12 <= c9422i.m18558i(); i12++) {
            c9422i.m18553c(c9422i.m18556g(i12));
        }
        c9422i.f38801M = false;
        c9422i.m18559j().m19316g(false);
        C10050d c10050dM18559j = c9422i.m18559j();
        C10050d c10050dM18559j2 = c9422iM18556g.m18559j();
        if (c10050dM18559j2 != null) {
            int i13 = c10050dM18559j2.f41088a | c10050dM18559j.f41088a;
            c10050dM18559j.m19312b(i13);
            c10050dM18559j.f41088a = i13;
        } else {
            c10050dM18559j.getClass();
        }
        c9422i.f38803b = c9422iM18556g.f38803b;
        c9422i.f38805d = null;
        Iterator itM18565p = c9422iM18556g.m18565p();
        while (itM18565p.hasNext()) {
            c9422i.m18552b((C9422i) itM18565p.next());
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m21216d(Node node) {
        String localName = node.getLocalName();
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI == null && (("about".equals(localName) || "ID".equals(localName)) && (node instanceof Attr) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(((Attr) node).getOwnerElement().getNamespaceURI()))) {
            namespaceURI = "http://www.w3.org/1999/02/22-rdf-syntax-ns#";
        }
        if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
            return 0;
        }
        if ("li".equals(localName)) {
            return 9;
        }
        if ("parseType".equals(localName)) {
            return 4;
        }
        if ("Description".equals(localName)) {
            return 8;
        }
        if ("about".equals(localName)) {
            return 3;
        }
        if ("resource".equals(localName)) {
            return 5;
        }
        if ("RDF".equals(localName)) {
            return 1;
        }
        if ("ID".equals(localName)) {
            return 2;
        }
        if ("nodeID".equals(localName)) {
            return 6;
        }
        if ("datatype".equals(localName)) {
            return 7;
        }
        if ("aboutEach".equals(localName)) {
            return 10;
        }
        if ("aboutEachPrefix".equals(localName)) {
            return 11;
        }
        return "bagID".equals(localName) ? 12 : 0;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m21217e(Node node) {
        if (node.getNodeType() != 3) {
            return false;
        }
        String nodeValue = node.getNodeValue();
        for (int i11 = 0; i11 < nodeValue.length(); i11++) {
            if (!Character.isWhitespace(nodeValue.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:70:0x0111  */
    /* JADX INFO: renamed from: f */
    public static void m21218f(C9419f c9419f, C9422i c9422i, Node node, boolean z9) throws C8914b {
        boolean z11;
        int i11;
        Node nodeItem;
        if (node.hasChildNodes()) {
            throw new C8914b("Nested content not allowed with rdf:resource or property attributes", 202);
        }
        Node node2 = null;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        for (int i12 = 0; i12 < node.getAttributes().getLength(); i12++) {
            Node nodeItem2 = node.getAttributes().item(i12);
            if (!"xmlns".equals(nodeItem2.getPrefix()) && (nodeItem2.getPrefix() != null || !"xmlns".equals(nodeItem2.getNodeName()))) {
                int iM21216d = m21216d(nodeItem2);
                if (iM21216d != 0) {
                    if (iM21216d == 2) {
                        continue;
                    } else if (iM21216d != 5) {
                        if (iM21216d != 6) {
                            throw new C8914b("Unrecognized attribute of empty property element", 202);
                        }
                        if (z13) {
                            throw new C8914b("Empty property element can't have both rdf:resource and rdf:nodeID", 202);
                        }
                        z15 = true;
                    } else {
                        if (z15) {
                            throw new C8914b("Empty property element can't have both rdf:resource and rdf:nodeID", 202);
                        }
                        if (z12) {
                            throw new C8914b("Empty property element can't have both rdf:value and rdf:resource", 203);
                        }
                        if (!z12) {
                            node2 = nodeItem2;
                        }
                        z13 = true;
                    }
                } else if ("value".equals(nodeItem2.getLocalName()) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(nodeItem2.getNamespaceURI())) {
                    if (z13) {
                        throw new C8914b("Empty property element can't have both rdf:value and rdf:resource", 203);
                    }
                    node2 = nodeItem2;
                    z12 = true;
                } else if (!"xml:lang".equals(nodeItem2.getNodeName())) {
                    z14 = true;
                }
            }
        }
        C9422i c9422iM21213a = m21213a(c9419f, c9422i, node, "", z9);
        if (!z12 && !z13) {
            if (z14) {
                c9422iM21213a.m18559j().m19316g(true);
                z11 = true;
            }
            for (i11 = 0; i11 < node.getAttributes().getLength(); i11++) {
                nodeItem = node.getAttributes().item(i11);
                if (nodeItem == node2 && !"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                    int iM21216d2 = m21216d(nodeItem);
                    if (iM21216d2 != 0) {
                        if (iM21216d2 != 2) {
                            if (iM21216d2 == 5) {
                                m21214b(c9422iM21213a, "rdf:resource", nodeItem.getNodeValue());
                            } else if (iM21216d2 != 6) {
                                throw new C8914b("Unrecognized attribute of empty property element", 202);
                            }
                        }
                    } else if (!z11) {
                        m21214b(c9422iM21213a, nodeItem.getNodeName(), nodeItem.getNodeValue());
                    } else if ("xml:lang".equals(nodeItem.getNodeName())) {
                        m21214b(c9422iM21213a, "xml:lang", nodeItem.getNodeValue());
                    } else {
                        m21213a(c9419f, c9422iM21213a, nodeItem, nodeItem.getNodeValue(), false);
                    }
                }
            }
        }
        c9422iM21213a.f38803b = node2 != null ? node2.getNodeValue() : "";
        if (!z12) {
            c9422iM21213a.m18559j().m19314e(2, true);
        }
        z11 = false;
        while (i11 < node.getAttributes().getLength()) {
            nodeItem = node.getAttributes().item(i11);
            if (nodeItem == node2) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m21219g(C9419f c9419f, C9422i c9422i, Node node, boolean z9) throws C8914b {
        C9422i c9422iM21213a = m21213a(c9419f, c9422i, node, null, z9);
        for (int i11 = 0; i11 < node.getAttributes().getLength(); i11++) {
            Node nodeItem = node.getAttributes().item(i11);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                String namespaceURI = nodeItem.getNamespaceURI();
                String localName = nodeItem.getLocalName();
                if ("xml:lang".equals(nodeItem.getNodeName())) {
                    m21214b(c9422iM21213a, "xml:lang", nodeItem.getNodeValue());
                } else if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI) || (!"ID".equals(localName) && !"datatype".equals(localName))) {
                    throw new C8914b("Invalid attribute for literal property element", 202);
                }
            }
        }
        String string = "";
        for (int i12 = 0; i12 < node.getChildNodes().getLength(); i12++) {
            Node nodeItem2 = node.getChildNodes().item(i12);
            if (nodeItem2.getNodeType() != 3) {
                throw new C8914b("Invalid child of literal property element", 202);
            }
            StringBuilder sbM170v = AbstractC0073a.m170v(string);
            sbM170v.append(nodeItem2.getNodeValue());
            string = sbM170v.toString();
        }
        c9422iM21213a.f38803b = string;
    }

    /* JADX INFO: renamed from: h */
    public static void m21220h(C9419f c9419f, C9422i c9422i, Node node, boolean z9, C10049c c10049c) {
        int iM21216d = m21216d(node);
        if (iM21216d != 8 && iM21216d != 0) {
            throw new C8914b("Node element must be rdf:Description or typed node", 202);
        }
        if (z9 && iM21216d == 0) {
            throw new C8914b("Top level typed node not allowed", 203);
        }
        int i11 = 0;
        for (int i12 = 0; i12 < node.getAttributes().getLength(); i12++) {
            Node nodeItem = node.getAttributes().item(i12);
            if (!"xmlns".equals(nodeItem.getPrefix()) && (nodeItem.getPrefix() != null || !"xmlns".equals(nodeItem.getNodeName()))) {
                int iM21216d2 = m21216d(nodeItem);
                if (iM21216d2 == 0) {
                    m21213a(c9419f, c9422i, nodeItem, nodeItem.getNodeValue(), z9);
                } else {
                    if (iM21216d2 != 6 && iM21216d2 != 2 && iM21216d2 != 3) {
                        throw new C8914b("Invalid nodeElement attribute", 202);
                    }
                    if (i11 > 0) {
                        throw new C8914b("Mutally exclusive about, ID, nodeID attributes", 202);
                    }
                    i11++;
                    if (z9 && iM21216d2 == 3) {
                        String str = c9422i.f38802a;
                        if (str == null || str.length() <= 0) {
                            c9422i.f38802a = nodeItem.getNodeValue();
                        } else if (!c9422i.f38802a.equals(nodeItem.getNodeValue())) {
                            throw new C8914b("Mismatched top level rdf:about values", 203);
                        }
                    }
                }
            }
        }
        m21221i(c9419f, c9422i, node, z9, c10049c);
    }

    /* JADX INFO: renamed from: i */
    public static void m21221i(C9419f c9419f, C9422i c9422i, Node node, boolean z9, C10049c c10049c) throws C8914b {
        int i11;
        boolean z11;
        boolean z12;
        Integer num;
        int i12 = 0;
        while (i12 < node.getChildNodes().getLength()) {
            Node nodeItem = node.getChildNodes().item(i12);
            if (m21217e(nodeItem)) {
                i11 = i12;
            } else {
                if (nodeItem.getNodeType() != 1) {
                    throw new C8914b("Expected property element node not found", 202);
                }
                if (c9422i.m18559j().f41090b != -1 && i12 > c9422i.m18559j().f41090b) {
                    return;
                }
                int iM21216d = m21216d(nodeItem);
                if (!((iM21216d == 8 || (10 <= iM21216d && iM21216d <= 12)) ? false : !(1 <= iM21216d && iM21216d <= 7))) {
                    throw new C8914b("Invalid property element name", 202);
                }
                NamedNodeMap attributes = nodeItem.getAttributes();
                ArrayList arrayList = null;
                for (int i13 = 0; i13 < attributes.getLength(); i13++) {
                    Node nodeItem2 = attributes.item(i13);
                    if ("xmlns".equals(nodeItem2.getPrefix()) || (nodeItem2.getPrefix() == null && "xmlns".equals(nodeItem2.getNodeName()))) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(nodeItem2.getNodeName());
                    }
                }
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        attributes.removeNamedItem((String) it.next());
                    }
                }
                if (attributes.getLength() > 3) {
                    m21218f(c9419f, c9422i, nodeItem, z9);
                    i11 = i12;
                } else {
                    int i14 = 0;
                    while (true) {
                        if (i14 < attributes.getLength()) {
                            Node nodeItem3 = attributes.item(i14);
                            String localName = nodeItem3.getLocalName();
                            String namespaceURI = nodeItem3.getNamespaceURI();
                            i11 = i12;
                            String nodeValue = nodeItem3.getNodeValue();
                            if ("xml:lang".equals(nodeItem3.getNodeName()) && !("ID".equals(localName) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI))) {
                                i14++;
                                i12 = i11;
                            } else if ("datatype".equals(localName) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                                m21219g(c9419f, c9422i, nodeItem, z9);
                            } else if ("parseType".equals(localName) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                                if ("Literal".equals(nodeValue)) {
                                    throw new C8914b("ParseTypeLiteral property element not allowed", 203);
                                }
                                if (!"Resource".equals(nodeValue)) {
                                    if (!"Collection".equals(nodeValue)) {
                                        throw new C8914b("ParseTypeOther property element not allowed", 203);
                                    }
                                    throw new C8914b("ParseTypeCollection property element not allowed", 203);
                                }
                                C9422i c9422iM21213a = m21213a(c9419f, c9422i, nodeItem, "", z9);
                                c9422iM21213a.m18559j().m19316g(true);
                                for (int i15 = 0; i15 < nodeItem.getAttributes().getLength(); i15++) {
                                    Node nodeItem4 = nodeItem.getAttributes().item(i15);
                                    if (!"xmlns".equals(nodeItem4.getPrefix()) && (nodeItem4.getPrefix() != null || !"xmlns".equals(nodeItem4.getNodeName()))) {
                                        String localName2 = nodeItem4.getLocalName();
                                        String namespaceURI2 = nodeItem4.getNamespaceURI();
                                        if ("xml:lang".equals(nodeItem4.getNodeName())) {
                                            m21214b(c9422iM21213a, "xml:lang", nodeItem4.getNodeValue());
                                        } else if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI2) || (!"ID".equals(localName2) && !"parseType".equals(localName2))) {
                                            throw new C8914b("Invalid attribute for ParseTypeResource property element", 202);
                                        }
                                    }
                                }
                                m21221i(c9419f, c9422iM21213a, nodeItem, false, c10049c);
                                if (c9422iM21213a.f38801M) {
                                    m21215c(c9422iM21213a);
                                }
                            } else {
                                m21218f(c9419f, c9422i, nodeItem, z9);
                            }
                        } else {
                            i11 = i12;
                            if (nodeItem.hasChildNodes()) {
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= nodeItem.getChildNodes().getLength()) {
                                        m21219g(c9419f, c9422i, nodeItem, z9);
                                    } else if (nodeItem.getChildNodes().item(i16).getNodeType() == 3) {
                                        i16++;
                                    } else if (!z9 || !"iX:changes".equals(nodeItem.getNodeName())) {
                                        C9422i c9422iM21213a2 = m21213a(c9419f, c9422i, nodeItem, "", z9);
                                        for (int i17 = 0; i17 < nodeItem.getAttributes().getLength(); i17++) {
                                            Node nodeItem5 = nodeItem.getAttributes().item(i17);
                                            if (!"xmlns".equals(nodeItem5.getPrefix()) && (nodeItem5.getPrefix() != null || !"xmlns".equals(nodeItem5.getNodeName()))) {
                                                String localName3 = nodeItem5.getLocalName();
                                                String namespaceURI3 = nodeItem5.getNamespaceURI();
                                                if ("xml:lang".equals(nodeItem5.getNodeName())) {
                                                    m21214b(c9422iM21213a2, "xml:lang", nodeItem5.getNodeValue());
                                                } else if (!"ID".equals(localName3) || !"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI3)) {
                                                    throw new C8914b("Invalid attribute for resource property element", 202);
                                                }
                                            }
                                        }
                                        boolean z13 = false;
                                        for (int i18 = 0; i18 < nodeItem.getChildNodes().getLength(); i18++) {
                                            Node nodeItem6 = nodeItem.getChildNodes().item(i18);
                                            if (!m21217e(nodeItem6)) {
                                                if (nodeItem6.getNodeType() != 1 || z13) {
                                                    if (!z13) {
                                                        throw new C8914b("Children of resource property element must be XML elements", 202);
                                                    }
                                                    throw new C8914b("Invalid child of resource property element", 202);
                                                }
                                                boolean zEquals = "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(nodeItem6.getNamespaceURI());
                                                String localName4 = nodeItem6.getLocalName();
                                                if (zEquals && "Bag".equals(localName4)) {
                                                    c9422iM21213a2.m18559j().m19314e(512, true);
                                                } else if (zEquals && "Seq".equals(localName4)) {
                                                    C10050d c10050dM18559j = c9422iM21213a2.m18559j();
                                                    c10050dM18559j.m19314e(512, true);
                                                    c10050dM18559j.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
                                                } else if (zEquals && "Alt".equals(localName4)) {
                                                    C10050d c10050dM18559j2 = c9422iM21213a2.m18559j();
                                                    c10050dM18559j2.m19314e(512, true);
                                                    c10050dM18559j2.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
                                                    c10050dM18559j2.m19314e(SpenSettingSelectionInfo.FIND_TYPE_TABLE, true);
                                                } else {
                                                    c9422iM21213a2.m18559j().m19316g(true);
                                                    if (!zEquals && !"Description".equals(localName4)) {
                                                        String namespaceURI4 = nodeItem6.getNamespaceURI();
                                                        if (namespaceURI4 == null) {
                                                            throw new C8914b("All XML elements must be in a namespace", 203);
                                                        }
                                                        m21214b(c9422iM21213a2, "rdf:type", namespaceURI4 + ':' + localName4);
                                                    }
                                                }
                                                if (c9422iM21213a2.m18559j().m19313c(512) && (num = (Integer) Collections.unmodifiableMap(c10049c.f41089b).get(c9422iM21213a2.f38802a)) != null) {
                                                    c9422iM21213a2.m18559j().f41090b = num.intValue();
                                                }
                                                m21220h(c9419f, c9422iM21213a2, nodeItem6, false, c10049c);
                                                if (c9422iM21213a2.f38801M) {
                                                    m21215c(c9422iM21213a2);
                                                } else {
                                                    if (c9422iM21213a2.m18559j().m19313c(SpenSettingSelectionInfo.FIND_TYPE_TABLE) && c9422iM21213a2.m18559j().m19313c(SpenSettingSelectionInfo.FIND_TYPE_TABLE) && c9422iM21213a2.m18563n()) {
                                                        Iterator itM18565p = c9422iM21213a2.m18565p();
                                                        while (true) {
                                                            if (itM18565p.hasNext()) {
                                                                if (((C9422i) itM18565p.next()).m18559j().m19313c(64)) {
                                                                    z12 = true;
                                                                    c9422iM21213a2.m18559j().m19314e(SpenSettingSelectionInfo.FIND_TYPE_WEB, true);
                                                                    AbstractC11878s8.m21255h(c9422iM21213a2);
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    z13 = z12;
                                                }
                                                z12 = true;
                                                z13 = z12;
                                            }
                                        }
                                        z11 = false;
                                        if (!z13) {
                                            throw new C8914b("Missing child of resource property element", 202);
                                        }
                                    }
                                }
                            } else {
                                m21218f(c9419f, c9422i, nodeItem, z9);
                            }
                        }
                        z11 = false;
                    }
                }
            }
            i12 = i11 + 1;
        }
    }
}
