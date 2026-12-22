package com.flame.client;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextArea;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class UserInterface { // Just a random lib made to code everything easier later.
	private JFrame frame;
	private int[] frameSize = {400, 225}; // Default values (x, y)
	private int[] frameLocation = {400, 225}; // Default values (x, y)
	private boolean isShown = false;


	public UserInterface (String frameName) {
		this.frame = new JFrame(frameName);
	}
	public UserInterface (String frameName, int[] frameSizeXY) {
		frame = new JFrame(frameName);
		if (frameSizeXY.length >= 2) {
			this.frameSize = new int[] {frameSizeXY[0], frameSizeXY[1]};
		}
	}
	public UserInterface (String frameName, int[] frameSizeXY, int[] frameLocationXY) {
		frame = new JFrame(frameName);
		if (frameSizeXY.length >= 2) {
			this.frameSize = new int[] {frameSizeXY[0], frameSizeXY[1]};
		}
		if (frameLocationXY.length >= 2) {
			this.frameLocation = new int[] {frameLocationXY[0], frameLocationXY[1]};
		}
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
