package androidx.transition;

import A.a;
import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import s.f;

public class G extends C0284y {

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f3790c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public boolean f3791d = true;

    /* renamed from: f  reason: collision with root package name */
    public int f3792f;
    public boolean g = false;

    /* renamed from: i  reason: collision with root package name */
    public int f3793i = 0;

    public final C0284y addListener(C0282w wVar) {
        return (G) super.addListener(wVar);
    }

    public final C0284y addTarget(int i2) {
        for (int i3 = 0; i3 < this.f3790c.size(); i3++) {
            ((C0284y) this.f3790c.get(i3)).addTarget(i2);
        }
        return (G) super.addTarget(i2);
    }

    public final void cancel() {
        super.cancel();
        int size = this.f3790c.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0284y) this.f3790c.get(i2)).cancel();
        }
    }

    public final void captureEndValues(J j2) {
        if (isValidTarget(j2.f3796b)) {
            Iterator it = this.f3790c.iterator();
            while (it.hasNext()) {
                C0284y yVar = (C0284y) it.next();
                if (yVar.isValidTarget(j2.f3796b)) {
                    yVar.captureEndValues(j2);
                    j2.f3797c.add(yVar);
                }
            }
        }
    }

    public final void capturePropagationValues(J j2) {
        super.capturePropagationValues(j2);
        int size = this.f3790c.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0284y) this.f3790c.get(i2)).capturePropagationValues(j2);
        }
    }

    public final void captureStartValues(J j2) {
        if (isValidTarget(j2.f3796b)) {
            Iterator it = this.f3790c.iterator();
            while (it.hasNext()) {
                C0284y yVar = (C0284y) it.next();
                if (yVar.isValidTarget(j2.f3796b)) {
                    yVar.captureStartValues(j2);
                    j2.f3797c.add(yVar);
                }
            }
        }
    }

    public final C0284y clone() {
        G g2 = (G) super.clone();
        g2.f3790c = new ArrayList();
        int size = this.f3790c.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0284y clone = ((C0284y) this.f3790c.get(i2)).clone();
            g2.f3790c.add(clone);
            clone.mParent = g2;
        }
        return g2;
    }

    public final void createAnimators(ViewGroup viewGroup, K k2, K k3, ArrayList arrayList, ArrayList arrayList2) {
        long startDelay = getStartDelay();
        int size = this.f3790c.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0284y yVar = (C0284y) this.f3790c.get(i2);
            if (startDelay > 0 && (this.f3791d || i2 == 0)) {
                long startDelay2 = yVar.getStartDelay();
                if (startDelay2 > 0) {
                    yVar.setStartDelay(startDelay2 + startDelay);
                } else {
                    yVar.setStartDelay(startDelay);
                }
            }
            yVar.createAnimators(viewGroup, k2, k3, arrayList, arrayList2);
        }
    }

    public final C0284y excludeTarget(int i2, boolean z2) {
        for (int i3 = 0; i3 < this.f3790c.size(); i3++) {
            ((C0284y) this.f3790c.get(i3)).excludeTarget(i2, z2);
        }
        return super.excludeTarget(i2, z2);
    }

    public final void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.f3790c.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0284y) this.f3790c.get(i2)).forceToEnd(viewGroup);
        }
    }

    public final boolean hasAnimators() {
        for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
            if (((C0284y) this.f3790c.get(i2)).hasAnimators()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isSeekingSupported() {
        int size = this.f3790c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!((C0284y) this.f3790c.get(i2)).isSeekingSupported()) {
                return false;
            }
        }
        return true;
    }

    public final void pause(View view) {
        super.pause(view);
        int size = this.f3790c.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0284y) this.f3790c.get(i2)).pause(view);
        }
    }

    public final void prepareAnimatorsForSeeking() {
        this.mTotalDuration = 0;
        F f2 = new F(this, 0);
        for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
            C0284y yVar = (C0284y) this.f3790c.get(i2);
            yVar.addListener(f2);
            yVar.prepareAnimatorsForSeeking();
            long totalDurationMillis = yVar.getTotalDurationMillis();
            if (this.f3791d) {
                this.mTotalDuration = Math.max(this.mTotalDuration, totalDurationMillis);
            } else {
                long j2 = this.mTotalDuration;
                yVar.mSeekOffsetInParent = j2;
                this.mTotalDuration = j2 + totalDurationMillis;
            }
        }
    }

    public final C0284y removeListener(C0282w wVar) {
        return (G) super.removeListener(wVar);
    }

    public final C0284y removeTarget(int i2) {
        for (int i3 = 0; i3 < this.f3790c.size(); i3++) {
            ((C0284y) this.f3790c.get(i3)).removeTarget(i2);
        }
        return (G) super.removeTarget(i2);
    }

    public final void resume(View view) {
        super.resume(view);
        int size = this.f3790c.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0284y) this.f3790c.get(i2)).resume(view);
        }
    }

    public final void runAnimators() {
        if (this.f3790c.isEmpty()) {
            start();
            end();
            return;
        }
        F f2 = new F();
        f2.f3789b = this;
        Iterator it = this.f3790c.iterator();
        while (it.hasNext()) {
            ((C0284y) it.next()).addListener(f2);
        }
        this.f3792f = this.f3790c.size();
        if (!this.f3791d) {
            for (int i2 = 1; i2 < this.f3790c.size(); i2++) {
                ((C0284y) this.f3790c.get(i2 - 1)).addListener(new F((C0284y) this.f3790c.get(i2), 2));
            }
            C0284y yVar = (C0284y) this.f3790c.get(0);
            if (yVar != null) {
                yVar.runAnimators();
                return;
            }
            return;
        }
        Iterator it2 = this.f3790c.iterator();
        while (it2.hasNext()) {
            ((C0284y) it2.next()).runAnimators();
        }
    }

    public final void setCanRemoveViews(boolean z2) {
        super.setCanRemoveViews(z2);
        int size = this.f3790c.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0284y) this.f3790c.get(i2)).setCanRemoveViews(z2);
        }
    }

    public final void setCurrentPlayTimeMillis(long j2, long j3) {
        boolean z2;
        long j4 = j2;
        long j5 = j3;
        long totalDurationMillis = getTotalDurationMillis();
        if (this.mParent != null) {
            if (j4 < 0 && j5 < 0) {
                return;
            }
            if (j4 > totalDurationMillis && j5 > totalDurationMillis) {
                return;
            }
        }
        int i2 = (j4 > j5 ? 1 : (j4 == j5 ? 0 : -1));
        if (i2 < 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (j4 > 0 ? 1 : (j4 == 0 ? 0 : -1));
        if ((i3 >= 0 && j5 < 0) || (j4 <= totalDurationMillis && j5 > totalDurationMillis)) {
            this.mEnded = false;
            notifyListeners(C0283x.f3864a, z2);
        }
        if (this.f3791d) {
            for (int i4 = 0; i4 < this.f3790c.size(); i4++) {
                ((C0284y) this.f3790c.get(i4)).setCurrentPlayTimeMillis(j4, j5);
            }
        } else {
            int i5 = 1;
            while (true) {
                if (i5 >= this.f3790c.size()) {
                    i5 = this.f3790c.size();
                    break;
                } else if (((C0284y) this.f3790c.get(i5)).mSeekOffsetInParent > j5) {
                    break;
                } else {
                    i5++;
                }
            }
            int i6 = i5 - 1;
            if (i2 >= 0) {
                while (i6 < this.f3790c.size()) {
                    C0284y yVar = (C0284y) this.f3790c.get(i6);
                    long j6 = yVar.mSeekOffsetInParent;
                    int i7 = i6;
                    long j7 = j4 - j6;
                    if (j7 < 0) {
                        break;
                    }
                    yVar.setCurrentPlayTimeMillis(j7, j5 - j6);
                    i6 = i7 + 1;
                }
            } else {
                while (i6 >= 0) {
                    C0284y yVar2 = (C0284y) this.f3790c.get(i6);
                    long j8 = yVar2.mSeekOffsetInParent;
                    long j9 = j4 - j8;
                    yVar2.setCurrentPlayTimeMillis(j9, j5 - j8);
                    if (j9 >= 0) {
                        break;
                    }
                    i6--;
                }
            }
        }
        if (this.mParent != null) {
            int i8 = (j4 > totalDurationMillis ? 1 : (j4 == totalDurationMillis ? 0 : -1));
            if ((i8 > 0 && j5 <= totalDurationMillis) || (i3 < 0 && j5 >= 0)) {
                if (i8 > 0) {
                    this.mEnded = true;
                }
                notifyListeners(C0283x.f3865b, z2);
            }
        }
    }

    public final /* bridge */ /* synthetic */ C0284y setDuration(long j2) {
        w(j2);
        return this;
    }

    public final void setEpicenterCallback(C0279t tVar) {
        super.setEpicenterCallback(tVar);
        this.f3793i |= 8;
        int size = this.f3790c.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0284y) this.f3790c.get(i2)).setEpicenterCallback(tVar);
        }
    }

    public final void setPathMotion(C0275o oVar) {
        super.setPathMotion(oVar);
        this.f3793i |= 4;
        if (this.f3790c != null) {
            for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
                ((C0284y) this.f3790c.get(i2)).setPathMotion(oVar);
            }
        }
    }

    public final void setPropagation(D d2) {
        super.setPropagation((D) null);
        this.f3793i |= 2;
        int size = this.f3790c.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((C0284y) this.f3790c.get(i2)).setPropagation((D) null);
        }
    }

    public final C0284y setStartDelay(long j2) {
        return (G) super.setStartDelay(j2);
    }

    public final String toString(String str) {
        String yVar = super.toString(str);
        for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
            StringBuilder c3 = f.c(yVar, "\n");
            c3.append(((C0284y) this.f3790c.get(i2)).toString(str + "  "));
            yVar = c3.toString();
        }
        return yVar;
    }

    public final void u(C0284y yVar) {
        this.f3790c.add(yVar);
        yVar.mParent = this;
        long j2 = this.mDuration;
        if (j2 >= 0) {
            yVar.setDuration(j2);
        }
        if ((this.f3793i & 1) != 0) {
            yVar.setInterpolator(getInterpolator());
        }
        if ((this.f3793i & 2) != 0) {
            getPropagation();
            yVar.setPropagation((D) null);
        }
        if ((this.f3793i & 4) != 0) {
            yVar.setPathMotion(getPathMotion());
        }
        if ((this.f3793i & 8) != 0) {
            yVar.setEpicenterCallback(getEpicenterCallback());
        }
    }

    public final void v(C0284y yVar) {
        this.f3790c.remove(yVar);
        yVar.mParent = null;
    }

    public final void w(long j2) {
        ArrayList arrayList;
        super.setDuration(j2);
        if (this.mDuration >= 0 && (arrayList = this.f3790c) != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((C0284y) this.f3790c.get(i2)).setDuration(j2);
            }
        }
    }

    /* renamed from: x */
    public final G setInterpolator(TimeInterpolator timeInterpolator) {
        this.f3793i |= 1;
        ArrayList arrayList = this.f3790c;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((C0284y) this.f3790c.get(i2)).setInterpolator(timeInterpolator);
            }
        }
        return (G) super.setInterpolator(timeInterpolator);
    }

    public final void y(int i2) {
        if (i2 == 0) {
            this.f3791d = true;
        } else if (i2 == 1) {
            this.f3791d = false;
        } else {
            throw new AndroidRuntimeException(a.n(i2, "Invalid parameter for TransitionSet ordering: "));
        }
    }

    public final C0284y addTarget(View view) {
        for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
            ((C0284y) this.f3790c.get(i2)).addTarget(view);
        }
        return (G) super.addTarget(view);
    }

    public final C0284y excludeTarget(View view, boolean z2) {
        for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
            ((C0284y) this.f3790c.get(i2)).excludeTarget(view, z2);
        }
        return super.excludeTarget(view, z2);
    }

    public final C0284y removeTarget(View view) {
        for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
            ((C0284y) this.f3790c.get(i2)).removeTarget(view);
        }
        return (G) super.removeTarget(view);
    }

    public final C0284y addTarget(Class cls) {
        for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
            ((C0284y) this.f3790c.get(i2)).addTarget((Class<?>) cls);
        }
        return (G) super.addTarget((Class<?>) cls);
    }

    public final C0284y excludeTarget(Class cls, boolean z2) {
        for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
            ((C0284y) this.f3790c.get(i2)).excludeTarget((Class<?>) cls, z2);
        }
        return super.excludeTarget((Class<?>) cls, z2);
    }

    public final C0284y removeTarget(Class cls) {
        for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
            ((C0284y) this.f3790c.get(i2)).removeTarget((Class<?>) cls);
        }
        return (G) super.removeTarget((Class<?>) cls);
    }

    public final C0284y addTarget(String str) {
        for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
            ((C0284y) this.f3790c.get(i2)).addTarget(str);
        }
        return (G) super.addTarget(str);
    }

    public final C0284y excludeTarget(String str, boolean z2) {
        for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
            ((C0284y) this.f3790c.get(i2)).excludeTarget(str, z2);
        }
        return super.excludeTarget(str, z2);
    }

    public final C0284y removeTarget(String str) {
        for (int i2 = 0; i2 < this.f3790c.size(); i2++) {
            ((C0284y) this.f3790c.get(i2)).removeTarget(str);
        }
        return (G) super.removeTarget(str);
    }
}
