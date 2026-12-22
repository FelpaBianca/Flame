package com.flame.client;

// This won't be used. (Since I genuenly don't know how to use it...)

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextArea;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ExperimentalUserInterface { // Just a random lib made to code everything easier later.
	private JFrame frame;
	private String frameTitle;
	private int[] frameSize = {400, 225}; // Default values (x, y)
	private int[] frameLocation = {400, 225}; // Default values (x, y)
	private boolean isShown = false;


	public ExperimentalUserInterface (String frameName) {
		this.frameTitle = frameName;
	}
	public ExperimentalUserInterface (String frameName, int[] frameSizeXY) {
		this.frameTitle = frameName;
		if (frameSizeXY.length >= 2) {
			this.frameSize = new int[] {frameSizeXY[0], frameSizeXY[1]};
		}
	}
	public ExperimentalUserInterface (String frameName, int[] frameSizeXY, int[] frameLocationXY) {
		this.frameTitle = frameName;
		if (frameSizeXY.length >= 2) {
			this.frameSize = new int[] {frameSizeXY[0], frameSizeXY[1]};
		}
		if (frameLocationXY.length >= 2) {
			this.frameLocation = new int[] {frameLocationXY[0], frameLocationXY[1]};
		}
	}

	public void build () {
		this.frame.setTitle(this.frameTitle);
		this.frame.setSize(this.frameSize[0], this.frameSize[1]);
		this.frame.setLocation(this.frameLocation[0], this.frameLocation[1]);
	}

	public void show () {
		if (!this.isShown) {
			this.frame.setVisible(true);
			this.isShown = true;
		}
	}
	public void hide () {
		if (this.isShown) {
			this.frame.setVisible(false);
			this.isShown = false;
		}
	}
}
