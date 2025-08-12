package k;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.widget.C0138y0;
import androidx.appcompat.widget.m1;
import e.C0310a;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: k.i  reason: case insensitive filesystem */
public final class C0362i extends MenuInflater {

    /* renamed from: e  reason: collision with root package name */
    public static final Class[] f5165e;

    /* renamed from: f  reason: collision with root package name */
    public static final Class[] f5166f;

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f5167a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f5168b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f5169c;

    /* renamed from: d  reason: collision with root package name */
    public Object f5170d;

    static {
        Class[] clsArr = {Context.class};
        f5165e = clsArr;
        f5166f = clsArr;
    }

    public C0362i(Context context) {
        super(context);
        this.f5169c = context;
        Object[] objArr = {context};
        this.f5167a = objArr;
        this.f5168b = objArr;
    }

    public static Object a(Context context) {
        if (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return context;
    }

    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        boolean z2;
        int i2;
        boolean z3;
        char c3;
        char c4;
        int i3;
        boolean z4;
        r rVar;
        ColorStateList colorStateList;
        AttributeSet attributeSet2 = attributeSet;
        C0361h hVar = new C0361h(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            z2 = true;
            i2 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlResourceParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
                XmlResourceParser xmlResourceParser2 = xmlResourceParser;
            }
        }
        boolean z5 = false;
        boolean z6 = false;
        String str = null;
        while (!z5) {
            if (eventType != z2) {
                if (eventType != i2) {
                    if (eventType == 3) {
                        String name2 = xmlResourceParser.getName();
                        if (z6 && name2.equals(str)) {
                            XmlResourceParser xmlResourceParser3 = xmlResourceParser;
                            z3 = z2;
                            z6 = false;
                            str = null;
                            eventType = xmlResourceParser.next();
                            z2 = z3;
                            i2 = 2;
                        } else if (name2.equals("group")) {
                            hVar.f5142b = 0;
                            hVar.f5143c = 0;
                            hVar.f5144d = 0;
                            hVar.f5145e = 0;
                            hVar.f5146f = z2;
                            hVar.g = z2;
                        } else if (name2.equals("item")) {
                            if (!hVar.f5147h) {
                                r rVar2 = hVar.f5164z;
                                if (rVar2 == null || !rVar2.f2153b.hasSubMenu()) {
                                    hVar.f5147h = z2;
                                    hVar.b(hVar.f5141a.add(hVar.f5142b, hVar.f5148i, hVar.f5149j, hVar.f5150k));
                                } else {
                                    hVar.f5147h = z2;
                                    hVar.b(hVar.f5141a.addSubMenu(hVar.f5142b, hVar.f5148i, hVar.f5149j, hVar.f5150k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            XmlResourceParser xmlResourceParser4 = xmlResourceParser;
                            z3 = z2;
                            z5 = z3;
                            eventType = xmlResourceParser.next();
                            z2 = z3;
                            i2 = 2;
                        }
                    }
                } else if (!z6) {
                    String name3 = xmlResourceParser.getName();
                    boolean equals = name3.equals("group");
                    C0362i iVar = hVar.f5140E;
                    if (equals) {
                        TypedArray obtainStyledAttributes = iVar.f5169c.obtainStyledAttributes(attributeSet2, C0310a.f4621q);
                        hVar.f5142b = obtainStyledAttributes.getResourceId(z2 ? 1 : 0, 0);
                        hVar.f5143c = obtainStyledAttributes.getInt(3, 0);
                        hVar.f5144d = obtainStyledAttributes.getInt(4, 0);
                        hVar.f5145e = obtainStyledAttributes.getInt(5, 0);
                        hVar.f5146f = obtainStyledAttributes.getBoolean(2, z2);
                        hVar.g = obtainStyledAttributes.getBoolean(0, z2);
                        obtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            m1 e2 = m1.e(iVar.f5169c, attributeSet2, C0310a.f4622r);
                            TypedArray typedArray = e2.f2451b;
                            hVar.f5148i = typedArray.getResourceId(2, 0);
                            hVar.f5149j = (typedArray.getInt(5, hVar.f5143c) & -65536) | (typedArray.getInt(6, hVar.f5144d) & 65535);
                            hVar.f5150k = typedArray.getText(7);
                            hVar.f5151l = typedArray.getText(8);
                            hVar.f5152m = typedArray.getResourceId(0, 0);
                            String string = typedArray.getString(9);
                            if (string == null) {
                                c3 = 0;
                            } else {
                                c3 = string.charAt(0);
                            }
                            hVar.n = c3;
                            hVar.f5153o = typedArray.getInt(16, 4096);
                            String string2 = typedArray.getString(10);
                            if (string2 == null) {
                                c4 = 0;
                            } else {
                                c4 = string2.charAt(0);
                            }
                            hVar.f5154p = c4;
                            hVar.f5155q = typedArray.getInt(20, 4096);
                            if (typedArray.hasValue(11)) {
                                i3 = typedArray.getBoolean(11, false);
                            } else {
                                i3 = hVar.f5145e;
                            }
                            hVar.f5156r = i3;
                            hVar.f5157s = typedArray.getBoolean(3, false);
                            hVar.f5158t = typedArray.getBoolean(4, hVar.f5146f);
                            hVar.f5159u = typedArray.getBoolean(1, hVar.g);
                            hVar.f5160v = typedArray.getInt(21, -1);
                            hVar.f5163y = typedArray.getString(12);
                            hVar.f5161w = typedArray.getResourceId(13, 0);
                            hVar.f5162x = typedArray.getString(15);
                            String string3 = typedArray.getString(14);
                            if (string3 != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4 && hVar.f5161w == 0 && hVar.f5162x == null) {
                                rVar = (r) hVar.a(string3, f5166f, iVar.f5168b);
                            } else {
                                if (z4) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                rVar = null;
                            }
                            hVar.f5164z = rVar;
                            hVar.f5136A = typedArray.getText(17);
                            hVar.f5137B = typedArray.getText(22);
                            if (typedArray.hasValue(19)) {
                                hVar.f5139D = C0138y0.c(typedArray.getInt(19, -1), hVar.f5139D);
                                colorStateList = null;
                            } else {
                                colorStateList = null;
                                hVar.f5139D = null;
                            }
                            if (typedArray.hasValue(18)) {
                                hVar.f5138C = e2.a(18);
                            } else {
                                hVar.f5138C = colorStateList;
                            }
                            e2.g();
                            hVar.f5147h = false;
                            XmlResourceParser xmlResourceParser5 = xmlResourceParser;
                            z3 = true;
                        } else if (name3.equals("menu")) {
                            z3 = true;
                            hVar.f5147h = true;
                            SubMenu addSubMenu = hVar.f5141a.addSubMenu(hVar.f5142b, hVar.f5148i, hVar.f5149j, hVar.f5150k);
                            hVar.b(addSubMenu.getItem());
                            b(xmlResourceParser, attributeSet2, addSubMenu);
                        } else {
                            XmlResourceParser xmlResourceParser6 = xmlResourceParser;
                            z3 = true;
                            str = name3;
                            z6 = true;
                        }
                        eventType = xmlResourceParser.next();
                        z2 = z3;
                        i2 = 2;
                    }
                }
                XmlResourceParser xmlResourceParser7 = xmlResourceParser;
                z3 = z2;
                eventType = xmlResourceParser.next();
                z2 = z3;
                i2 = 2;
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    public final void inflate(int i2, Menu menu) {
        if (!(menu instanceof o)) {
            super.inflate(i2, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z2 = false;
        try {
            XmlResourceParser layout = this.f5169c.getResources().getLayout(i2);
            AttributeSet asAttributeSet = Xml.asAttributeSet(layout);
            if (menu instanceof o) {
                o oVar = (o) menu;
                if (oVar.isDispatchingItemsChanged()) {
                    oVar.stopDispatchingItemsChanged();
                    z2 = true;
                }
            }
            b(layout, asAttributeSet, menu);
            if (z2) {
                ((o) menu).startDispatchingItemsChanged();
            }
            layout.close();
        } catch (XmlPullParserException e2) {
            throw new InflateException("Error inflating menu XML", e2);
        } catch (IOException e3) {
            throw new InflateException("Error inflating menu XML", e3);
        } catch (Throwable th) {
            if (0 != 0) {
                ((o) menu).startDispatchingItemsChanged();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
