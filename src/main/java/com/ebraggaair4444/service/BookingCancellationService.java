package com.ebraggaair4444.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggaair4444.domain.BookingCancellation;
import com.ebraggaair4444.dto.BookingCancellationDTO;
import com.ebraggaair4444.dto.BookingCancellationSearchDTO;
import com.ebraggaair4444.dto.BookingCancellationPageDTO;
import com.ebraggaair4444.dto.BookingCancellationConvertCriteriaDTO;
import com.ebraggaair4444.service.GenericService;
import com.ebraggaair4444.dto.common.RequestDTO;
import com.ebraggaair4444.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BookingCancellationService extends GenericService<BookingCancellation, Integer> {

	List<BookingCancellation> findAll();

	ResultDTO addBookingCancellation(BookingCancellationDTO bookingCancellationDTO, RequestDTO requestDTO);

	ResultDTO updateBookingCancellation(BookingCancellationDTO bookingCancellationDTO, RequestDTO requestDTO);

    Page<BookingCancellation> getAllBookingCancellations(Pageable pageable);

    Page<BookingCancellation> getAllBookingCancellations(Specification<BookingCancellation> spec, Pageable pageable);

	ResponseEntity<BookingCancellationPageDTO> getBookingCancellations(BookingCancellationSearchDTO bookingCancellationSearchDTO);
	
	List<BookingCancellationDTO> convertBookingCancellationsToBookingCancellationDTOs(List<BookingCancellation> bookingCancellations, BookingCancellationConvertCriteriaDTO convertCriteria);

	BookingCancellationDTO getBookingCancellationDTOById(Integer bookingCancellationId);



	
}
