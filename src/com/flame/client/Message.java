package com.flame.client;

import java.time.LocalDateTime;

public class Message {
	private String sendingLocalDateTime;
	private String senderUsername;
	private String senderID;
	private String text;

	// [0] = hour, [1] = minute, [2] = second. Don't use [3]
	private String[] sendingTime = {"hourNotDefined", "minuteNotDefined", "secondNotDefined"};

	// [0] = day, [1] = month, [2] = year.
	private String[] sendingDate = {"dayNotDefined", "monthNotDefined", "yearNotDefined"};

	Message (String content) {
		this.text = content;
		this.sendingLocalDateTime = (LocalDateTime.now()).toString();
		formatDate ();
	}

	public String toString () {
		String date = this.sendingDate[0] + "/" + this.sendingDate[1] + "/" + this.sendingDate[2];
		String time = this.sendingTime[0] + ":" + this.sendingTime[1] + ":" + this.sendingTime[2];
		String fullMessage = "[Sent on the " + date + " at " + time + "] " + this.text;
		return fullMessage;
	}

	private void formatDate () {
		String date = this.sendingLocalDateTime.replace("-", "/");
		date = date.replace(":", ".");
		date = date.replace("T", " ");

		// Here [0] is the date and [1] the time.
		String[] dateSplitted = date.split(" ");

		// Here [0] is the year, [1] is the month, and [2] is the day.
		String[] dateSplittedButBetter = dateSplitted[0].split("/");

		// Here [0] is the hour, [1] is the minute, [2] is the second, and [3]... just don't use that. Ok? (Those are nanoseconds)
		String[] timeSplittedButBetter = dateSplitted[1].split("\\.");

		// Storing stuff in the class variables (no, not the nanoseconds).
		this.sendingDate[0] = dateSplittedButBetter[2];
		this.sendingDate[1] = dateSplittedButBetter[1];
		this.sendingDate[2] = dateSplittedButBetter[0];

		this.sendingTime[0] = timeSplittedButBetter[0];
		this.sendingTime[1] = timeSplittedButBetter[1];
		this.sendingTime[2] = timeSplittedButBetter[2];
	}

}
