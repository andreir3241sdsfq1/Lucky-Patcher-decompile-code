package p130;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import p130.AbstractC4328;

/* JADX INFO: renamed from: ᵎᵎ.ⁱ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes.dex */
public class C4346 extends AbstractC4328 {

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    int f11881;

    /* JADX INFO: renamed from: ˉˉ, reason: contains not printable characters */
    private ArrayList<AbstractC4328> f11879 = new ArrayList<>();

    /* JADX INFO: renamed from: ˈˈ, reason: contains not printable characters */
    private boolean f11878 = true;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    boolean f11880 = false;

    /* JADX INFO: renamed from: ˏˏ, reason: contains not printable characters */
    private int f11882 = 0;

    /* JADX INFO: renamed from: ᵎᵎ.ⁱ$ʻ, reason: contains not printable characters */
    class C4347 extends C4336 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        final /* synthetic */ AbstractC4328 f11883;

        C4347(AbstractC4328 abstractC4328) {
            this.f11883 = abstractC4328;
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʾ */
        public void mo9576(AbstractC4328 abstractC4328) {
            this.f11883.mo9690();
            abstractC4328.mo9677(this);
        }
    }

    /* JADX INFO: renamed from: ᵎᵎ.ⁱ$ʼ, reason: contains not printable characters */
    static class C4348 extends C4336 {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        C4346 f11885;

        C4348(C4346 c4346) {
            this.f11885 = c4346;
        }

        @Override // p130.C4336, p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʻ */
        public void mo9580(AbstractC4328 abstractC4328) {
            C4346 c4346 = this.f11885;
            if (c4346.f11880) {
                return;
            }
            c4346.m9664();
            this.f11885.f11880 = true;
        }

        @Override // p130.AbstractC4328.InterfaceC4334
        /* JADX INFO: renamed from: ʾ */
        public void mo9576(AbstractC4328 abstractC4328) {
            C4346 c4346 = this.f11885;
            int i = c4346.f11881 - 1;
            c4346.f11881 = i;
            if (i == 0) {
                c4346.f11880 = false;
                c4346.m9680();
            }
            abstractC4328.mo9677(this);
        }
    }

    /* JADX INFO: renamed from: ʻˊ, reason: contains not printable characters */
    private void m9721(AbstractC4328 abstractC4328) {
        this.f11879.add(abstractC4328);
        abstractC4328.f11846 = this;
    }

    /* JADX INFO: renamed from: ʻᴵ, reason: contains not printable characters */
    private void m9722() {
        C4348 c4348 = new C4348(this);
        Iterator<AbstractC4328> it = this.f11879.iterator();
        while (it.hasNext()) {
            it.next().mo9660(c4348);
        }
        this.f11881 = this.f11879.size();
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ʻʼ */
    public void mo9662(AbstractC4344 abstractC4344) {
        super.mo9662(abstractC4344);
        this.f11882 |= 2;
        int size = this.f11879.size();
        for (int i = 0; i < size; i++) {
            this.f11879.get(i).mo9662(abstractC4344);
        }
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ʻʿ */
    String mo9665(String str) {
        String strMo9665 = super.mo9665(str);
        for (int i = 0; i < this.f11879.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strMo9665);
            sb.append("\n");
            sb.append(this.f11879.get(i).mo9665(str + "  "));
            strMo9665 = sb.toString();
        }
        return strMo9665;
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ʻˆ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C4346 mo9660(AbstractC4328.InterfaceC4334 interfaceC4334) {
        return (C4346) super.mo9660(interfaceC4334);
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ʻˈ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C4346 mo9666(View view) {
        for (int i = 0; i < this.f11879.size(); i++) {
            this.f11879.get(i).mo9666(view);
        }
        return (C4346) super.mo9666(view);
    }

    /* JADX INFO: renamed from: ʻˉ, reason: contains not printable characters */
    public C4346 m9725(AbstractC4328 abstractC4328) {
        m9721(abstractC4328);
        long j = this.f11828;
        if (j >= 0) {
            abstractC4328.mo9692(j);
        }
        if ((this.f11882 & 1) != 0) {
            abstractC4328.mo9681(m9686());
        }
        if ((this.f11882 & 2) != 0) {
            m9693();
            abstractC4328.mo9662(null);
        }
        if ((this.f11882 & 4) != 0) {
            abstractC4328.mo9695(m9691());
        }
        if ((this.f11882 & 8) != 0) {
            abstractC4328.mo9694(m9684());
        }
        return this;
    }

    /* JADX INFO: renamed from: ʻˋ, reason: contains not printable characters */
    public AbstractC4328 m9726(int i) {
        if (i < 0 || i >= this.f11879.size()) {
            return null;
        }
        return this.f11879.get(i);
    }

    /* JADX INFO: renamed from: ʻˎ, reason: contains not printable characters */
    public int m9727() {
        return this.f11879.size();
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ʻˏ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C4346 mo9677(AbstractC4328.InterfaceC4334 interfaceC4334) {
        return (C4346) super.mo9677(interfaceC4334);
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ʻˑ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C4346 mo9688(View view) {
        for (int i = 0; i < this.f11879.size(); i++) {
            this.f11879.get(i).mo9688(view);
        }
        return (C4346) super.mo9688(view);
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ʻי, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C4346 mo9692(long j) {
        ArrayList<AbstractC4328> arrayList;
        super.mo9692(j);
        if (this.f11828 >= 0 && (arrayList = this.f11879) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f11879.get(i).mo9692(j);
            }
        }
        return this;
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ʻـ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C4346 mo9681(TimeInterpolator timeInterpolator) {
        this.f11882 |= 1;
        ArrayList<AbstractC4328> arrayList = this.f11879;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f11879.get(i).mo9681(timeInterpolator);
            }
        }
        return (C4346) super.mo9681(timeInterpolator);
    }

    /* JADX INFO: renamed from: ʻٴ, reason: contains not printable characters */
    public C4346 m9732(int i) {
        if (i == 0) {
            this.f11878 = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
            }
            this.f11878 = false;
        }
        return this;
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ʻᐧ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C4346 mo9663(long j) {
        return (C4346) super.mo9663(j);
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ˈ */
    public void mo9572(C4258 c4258) {
        if (m9668(c4258.f11705)) {
            for (AbstractC4328 abstractC4328 : this.f11879) {
                if (abstractC4328.m9668(c4258.f11705)) {
                    abstractC4328.mo9572(c4258);
                    c4258.f11706.add(abstractC4328);
                }
            }
        }
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ˊ */
    void mo9671(C4258 c4258) {
        super.mo9671(c4258);
        int size = this.f11879.size();
        for (int i = 0; i < size; i++) {
            this.f11879.get(i).mo9671(c4258);
        }
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ˋ */
    public void mo9573(C4258 c4258) {
        if (m9668(c4258.f11705)) {
            for (AbstractC4328 abstractC4328 : this.f11879) {
                if (abstractC4328.m9668(c4258.f11705)) {
                    abstractC4328.mo9573(c4258);
                    c4258.f11706.add(abstractC4328);
                }
            }
        }
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ˏˏ */
    public void mo9675(View view) {
        super.mo9675(view);
        int size = this.f11879.size();
        for (int i = 0; i < size; i++) {
            this.f11879.get(i).mo9675(view);
        }
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ˑ */
    public AbstractC4328 clone() {
        C4346 c4346 = (C4346) super.clone();
        c4346.f11879 = new ArrayList<>();
        int size = this.f11879.size();
        for (int i = 0; i < size; i++) {
            c4346.m9721(this.f11879.get(i).clone());
        }
        return c4346;
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: יי */
    public void mo9678(View view) {
        super.mo9678(view);
        int size = this.f11879.size();
        for (int i = 0; i < size; i++) {
            this.f11879.get(i).mo9678(view);
        }
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ـ */
    protected void mo9679(ViewGroup viewGroup, C4279 c4279, C4279 c42792, ArrayList<C4258> arrayList, ArrayList<C4258> arrayList2) {
        long jM9696 = m9696();
        int size = this.f11879.size();
        for (int i = 0; i < size; i++) {
            AbstractC4328 abstractC4328 = this.f11879.get(i);
            if (jM9696 > 0 && (this.f11878 || i == 0)) {
                long jM96962 = abstractC4328.m9696();
                if (jM96962 > 0) {
                    abstractC4328.mo9663(jM96962 + jM9696);
                } else {
                    abstractC4328.mo9663(jM9696);
                }
            }
            abstractC4328.mo9679(viewGroup, c4279, c42792, arrayList, arrayList2);
        }
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ᵢᵢ */
    protected void mo9690() {
        if (this.f11879.isEmpty()) {
            m9664();
            m9680();
            return;
        }
        m9722();
        if (this.f11878) {
            Iterator<AbstractC4328> it = this.f11879.iterator();
            while (it.hasNext()) {
                it.next().mo9690();
            }
            return;
        }
        for (int i = 1; i < this.f11879.size(); i++) {
            this.f11879.get(i - 1).mo9660(new C4347(this.f11879.get(i)));
        }
        AbstractC4328 abstractC4328 = this.f11879.get(0);
        if (abstractC4328 != null) {
            abstractC4328.mo9690();
        }
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ﹳﹳ */
    public void mo9694(AbstractC4328.AbstractC4333 abstractC4333) {
        super.mo9694(abstractC4333);
        this.f11882 |= 8;
        int size = this.f11879.size();
        for (int i = 0; i < size; i++) {
            this.f11879.get(i).mo9694(abstractC4333);
        }
    }

    @Override // p130.AbstractC4328
    /* JADX INFO: renamed from: ﹶﹶ */
    public void mo9695(AbstractC4314 abstractC4314) {
        super.mo9695(abstractC4314);
        this.f11882 |= 4;
        if (this.f11879 != null) {
            for (int i = 0; i < this.f11879.size(); i++) {
                this.f11879.get(i).mo9695(abstractC4314);
            }
        }
    }
}
