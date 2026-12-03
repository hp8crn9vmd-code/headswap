package com.drivestream.lab;
public final class TransportDisplayTest {
    static void c(boolean ok){if(!ok)throw new AssertionError();}
    public static void main(String[] args){
        c(UsbWritePlan.next(32777,0)==8);
        c(UsbWritePlan.next(32777,3)==5);
        c(UsbWritePlan.next(32777,8)==16384);
        c(UsbWritePlan.next(32777,32776)==1);
        try{UsbWritePlan.next(8,0);throw new AssertionError();}catch(IllegalArgumentException expected){}
        ScreenModes.Mode p=ScreenModes.select(800,1280,60,false,(w,h,f)->true);
        c(p!=null&&p.w<p.h&&p.fps==30&&(long)p.w*p.h<=921600);
        ScreenModes.Mode ultra=ScreenModes.select(3200,900,30,true,(w,h,f)->true);
        c(ultra!=null&&ultra.w>ultra.h&&ultra.fps==15&&(long)ultra.w*ultra.h<=230400);
        ScreenModes.Mode fallback=ScreenModes.select(1280,720,30,false,(w,h,f)->w<=900&&f<=15);
        c(fallback!=null&&fallback.w<=900&&fallback.fps<=15);
        c(ScreenModes.select(720,1280,30,false,(w,h,f)->false)==null);
        ScreenModes.Mode square=ScreenModes.select(800,800,24,false,(w,h,f)->true);
        c(square.w==square.h&&square.fps==24);
        System.out.println("USB chunk plan and adaptive geometry candidate selection PASS");
    }
}
