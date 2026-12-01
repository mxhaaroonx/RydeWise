package com.haaroon.Rydeme.strategy;

import java.util.List;

import com.haaroon.Rydeme.entity.Driver;
import com.haaroon.Rydeme.entity.Rider;

public interface RideMatchingStrategy {
	
	Driver findDriver(Rider rider, List<Driver> drivers);
}