package com.johnnyworks.foxmosawatchface;

import static org.junit.Assert.assertEquals;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class ApplicationTest {
	@Test
	public void useAppContext() {
		Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
		assertEquals("com.johnnyworks.foxmosawatchface", appContext.getPackageName());
	}
}
