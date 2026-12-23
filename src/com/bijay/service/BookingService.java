package com.bijay.service;

import java.util.List;

import com.bijay.beans.HistoryBean;
import com.bijay.beans.TrainException;

public interface BookingService {

	public List<HistoryBean> getAllBookingsByCustomerId(String customerEmailId) throws TrainException;

	public HistoryBean createHistory(HistoryBean bookingDetails) throws TrainException;

}
