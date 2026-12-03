package com.drivestream.lab;
/** GPL-3.0; adapted from HeadSwap ThermalThrottle.kt by YegorkaPomidorka.
 * Immediate escalation and delayed stepwise relaxation. */
final class ThermalGovernor {
    enum Level { NORMAL, WARM, HOT }
    private Level level=Level.NORMAL;
    private long last=-1,lowerSince=-1;
    Level level(){return level;}
    void update(long now,int status){
        if(now<0||now<last||status<0||status>6)return;
        last=now;
        Level want=status>=3?Level.HOT:status==2?Level.WARM:Level.NORMAL;
        if(want.ordinal()>level.ordinal()){level=want;lowerSince=-1;return;}
        if(want==level){lowerSince=-1;return;}
        if(lowerSince<0){lowerSince=now;return;}
        if(now-lowerSince>=60000){level=Level.values()[level.ordinal()-1];lowerSince=want==level?-1:now;}
    }
}
