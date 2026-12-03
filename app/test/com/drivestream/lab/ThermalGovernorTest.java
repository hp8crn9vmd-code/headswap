package com.drivestream.lab;
public final class ThermalGovernorTest {
    static void c(boolean ok){if(!ok)throw new AssertionError();}
    public static void main(String[] args){
        ThermalGovernor g=new ThermalGovernor();
        g.update(0,3);c(g.level()==ThermalGovernor.Level.HOT);
        g.update(1000,0);g.update(60999,0);c(g.level()==ThermalGovernor.Level.HOT);
        g.update(61000,0);c(g.level()==ThermalGovernor.Level.WARM);
        g.update(121000,0);c(g.level()==ThermalGovernor.Level.NORMAL);
        g.update(120000,3);c(g.level()==ThermalGovernor.Level.NORMAL);
        g.update(122000,2);c(g.level()==ThermalGovernor.Level.WARM);
        System.out.println("Thermal policy PASS");
    }
}
