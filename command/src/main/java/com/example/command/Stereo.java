package com.example.command;

// Receiver
public class Stereo {
    private final String location;

    public Stereo(String location) {
        this.location = location;
    }

    public void on() {
        System.out.println("🎵 " + location + " stereo is ON");
    }

    public void off() {
        System.out.println("🎵 " + location + " stereo is OFF");
    }

    public void setCD() {
        System.out.println("🎵 " + location + " stereo set for CD input");
    }

    public void setVolume(int v) {
        System.out.println("🎵 " + location + " stereo volume set to " + v);
    }
}