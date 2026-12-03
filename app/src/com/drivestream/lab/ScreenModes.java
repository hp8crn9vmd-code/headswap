package com.drivestream.lab;
import java.util.ArrayList;
import java.util.List;

/** Device-independent candidate geometry, then actual codec capability filtering. */
final class ScreenModes {
    interface Supported {boolean supports(int w,int h,int fps);}
    static final class Mode {
        final int w,h,fps;
        Mode(int w,int h,int fps){this.w=w;this.h=h;this.fps=fps;}
        public String toString(){return w+" × "+h+" @ "+fps+" fps";}
    }
    static List<Mode> candidates(int w,int h,int fps,boolean constrained){
        if(w<16||h<16||w>4096||h>4096||fps<1||fps>60)throw new IllegalArgumentException("screen request");
        List<Mode> out=new ArrayList<>();
        int rate=Math.min(fps,constrained?15:30);
        int pixelBudget=constrained?230400:921600;
        double base=Math.min(1,Math.sqrt(pixelBudget/((double)w*h)));
        for(double scale:new double[]{1,0.85,0.7,0.55,0.4}){
            int x=Math.max(16,((int)(w*base*scale))/2*2);
            int y=Math.max(16,((int)(h*base*scale))/2*2);
            if(x>w||y>h||(long)x*y>pixelBudget||Math.abs((double)x/y/((double)w/h)-1)>0.06)continue;
            add(out,new Mode(x,y,rate));
            if(rate>15)add(out,new Mode(x,y,15));
        }
        return out;
    }
    private static void add(List<Mode> modes,Mode m){
        for(Mode x:modes)if(x.w==m.w&&x.h==m.h&&x.fps==m.fps)return;
        modes.add(m);
    }
    static Mode select(int w,int h,int fps,boolean constrained,Supported supported){
        for(Mode m:candidates(w,h,fps,constrained))
            if(supported.supports(m.w,m.h,m.fps))return m;
        return null;
    }
}
