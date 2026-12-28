package org.bouncycastle.jce.provider;

import java.security.cert.PolicyNode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class PKIXPolicyNode implements PolicyNode {

    /* JADX INFO: renamed from: a */
    public final ArrayList f33768a;

    /* JADX INFO: renamed from: b */
    public final int f33769b;

    /* JADX INFO: renamed from: c */
    public Set f33770c;

    /* JADX INFO: renamed from: d */
    public PolicyNode f33771d;

    /* JADX INFO: renamed from: e */
    public final Set f33772e;

    /* JADX INFO: renamed from: f */
    public final String f33773f;

    /* JADX INFO: renamed from: g */
    public boolean f33774g;

    public PKIXPolicyNode(ArrayList arrayList, int i11, HashSet hashSet, PolicyNode policyNode, HashSet hashSet2, String str, boolean z9) {
        this.f33768a = arrayList;
        this.f33769b = i11;
        this.f33770c = hashSet;
        this.f33771d = policyNode;
        this.f33772e = hashSet2;
        this.f33773f = str;
        this.f33774g = z9;
    }

    /* JADX INFO: renamed from: a */
    public final PKIXPolicyNode m16967a() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f33770c.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next());
        }
        HashSet hashSet2 = new HashSet();
        Iterator it2 = this.f33772e.iterator();
        while (it2.hasNext()) {
            hashSet2.add(it2.next());
        }
        PKIXPolicyNode pKIXPolicyNode = new PKIXPolicyNode(new ArrayList(), this.f33769b, hashSet, null, hashSet2, this.f33773f, this.f33774g);
        Iterator it3 = this.f33768a.iterator();
        while (it3.hasNext()) {
            PKIXPolicyNode pKIXPolicyNodeM16967a = ((PKIXPolicyNode) it3.next()).m16967a();
            pKIXPolicyNode.f33768a.add(pKIXPolicyNodeM16967a);
            pKIXPolicyNodeM16967a.f33771d = pKIXPolicyNode;
        }
        return pKIXPolicyNode;
    }

    /* JADX INFO: renamed from: b */
    public final String m16968b(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(this.f33773f);
        stringBuffer.append(" {\n");
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f33768a;
            if (i11 >= arrayList.size()) {
                stringBuffer.append(str);
                stringBuffer.append("}\n");
                return stringBuffer.toString();
            }
            stringBuffer.append(((PKIXPolicyNode) arrayList.get(i11)).m16968b(str + "    "));
            i11++;
        }
    }

    public final Object clone() {
        return m16967a();
    }

    @Override // java.security.cert.PolicyNode
    public final Iterator getChildren() {
        return this.f33768a.iterator();
    }

    @Override // java.security.cert.PolicyNode
    public final int getDepth() {
        return this.f33769b;
    }

    @Override // java.security.cert.PolicyNode
    public final Set getExpectedPolicies() {
        return this.f33770c;
    }

    @Override // java.security.cert.PolicyNode
    public final PolicyNode getParent() {
        return this.f33771d;
    }

    @Override // java.security.cert.PolicyNode
    public final Set getPolicyQualifiers() {
        return this.f33772e;
    }

    @Override // java.security.cert.PolicyNode
    public final String getValidPolicy() {
        return this.f33773f;
    }

    @Override // java.security.cert.PolicyNode
    public final boolean isCritical() {
        return this.f33774g;
    }

    public final String toString() {
        return m16968b("");
    }
}
