package com.ebraggaair4444.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.ebraggaair4444.dao.GenericDAO;
import com.ebraggaair4444.service.GenericService;
import com.ebraggaair4444.service.impl.GenericServiceImpl;
import com.ebraggaair4444.dao.BookingCancellationDAO;
import com.ebraggaair4444.domain.BookingCancellation;
import com.ebraggaair4444.dto.BookingCancellationDTO;
import com.ebraggaair4444.dto.BookingCancellationSearchDTO;
import com.ebraggaair4444.dto.BookingCancellationPageDTO;
import com.ebraggaair4444.dto.BookingCancellationConvertCriteriaDTO;
import com.ebraggaair4444.dto.common.RequestDTO;
import com.ebraggaair4444.dto.common.ResultDTO;
import com.ebraggaair4444.service.BookingCancellationService;
import com.ebraggaair4444.util.ControllerUtils;


@Service
public class BookingCancellationServiceImpl extends GenericServiceImpl<BookingCancellation, Integer> implements BookingCancellationService {

    private final static Logger logger = LoggerFactory.getLogger(BookingCancellationServiceImpl.class);

	@Autowired
	BookingCancellationDAO bookingCancellationDao;

	

	@Override
	public GenericDAO<BookingCancellation, Integer> getDAO() {
		return (GenericDAO<BookingCancellation, Integer>) bookingCancellationDao;
	}
	
	public List<BookingCancellation> findAll () {
		List<BookingCancellation> bookingCancellations = bookingCancellationDao.findAll();
		
		return bookingCancellations;	
		
	}

	public ResultDTO addBookingCancellation(BookingCancellationDTO bookingCancellationDTO, RequestDTO requestDTO) {

		BookingCancellation bookingCancellation = new BookingCancellation();

		bookingCancellation.setBookingCancellationId(bookingCancellationDTO.getBookingCancellationId());

		bookingCancellation.setCancellationDate(bookingCancellationDTO.getCancellationDate());

		bookingCancellation.setCancellationFee(bookingCancellationDTO.getCancellationFee());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		bookingCancellation = bookingCancellationDao.save(bookingCancellation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<BookingCancellation> getAllBookingCancellations(Pageable pageable) {
		return bookingCancellationDao.findAll(pageable);
	}

	public Page<BookingCancellation> getAllBookingCancellations(Specification<BookingCancellation> spec, Pageable pageable) {
		return bookingCancellationDao.findAll(spec, pageable);
	}

	public ResponseEntity<BookingCancellationPageDTO> getBookingCancellations(BookingCancellationSearchDTO bookingCancellationSearchDTO) {
	
			Integer bookingCancellationId = bookingCancellationSearchDTO.getBookingCancellationId(); 
 			Date cancellationDate = bookingCancellationSearchDTO.getCancellationDate();
  			String sortBy = bookingCancellationSearchDTO.getSortBy();
			String sortOrder = bookingCancellationSearchDTO.getSortOrder();
			String searchQuery = bookingCancellationSearchDTO.getSearchQuery();
			Integer page = bookingCancellationSearchDTO.getPage();
			Integer size = bookingCancellationSearchDTO.getSize();

	        Specification<BookingCancellation> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, bookingCancellationId, "bookingCancellationId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, cancellationDate, "cancellationDate");
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<BookingCancellation> bookingCancellations = this.getAllBookingCancellations(spec, pageable);
		
		//System.out.println(String.valueOf(bookingCancellations.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(bookingCancellations.getTotalPages()));
		
		List<BookingCancellation> bookingCancellationsList = bookingCancellations.getContent();
		
		BookingCancellationConvertCriteriaDTO convertCriteria = new BookingCancellationConvertCriteriaDTO();
		List<BookingCancellationDTO> bookingCancellationDTOs = this.convertBookingCancellationsToBookingCancellationDTOs(bookingCancellationsList,convertCriteria);
		
		BookingCancellationPageDTO bookingCancellationPageDTO = new BookingCancellationPageDTO();
		bookingCancellationPageDTO.setBookingCancellations(bookingCancellationDTOs);
		bookingCancellationPageDTO.setTotalElements(bookingCancellations.getTotalElements());
		return ResponseEntity.ok(bookingCancellationPageDTO);
	}

	public List<BookingCancellationDTO> convertBookingCancellationsToBookingCancellationDTOs(List<BookingCancellation> bookingCancellations, BookingCancellationConvertCriteriaDTO convertCriteria) {
		
		List<BookingCancellationDTO> bookingCancellationDTOs = new ArrayList<BookingCancellationDTO>();
		
		for (BookingCancellation bookingCancellation : bookingCancellations) {
			bookingCancellationDTOs.add(convertBookingCancellationToBookingCancellationDTO(bookingCancellation,convertCriteria));
		}
		
		return bookingCancellationDTOs;

	}
	
	public BookingCancellationDTO convertBookingCancellationToBookingCancellationDTO(BookingCancellation bookingCancellation, BookingCancellationConvertCriteriaDTO convertCriteria) {
		
		BookingCancellationDTO bookingCancellationDTO = new BookingCancellationDTO();

		bookingCancellationDTO.setBookingCancellationId(bookingCancellation.getBookingCancellationId());

		bookingCancellationDTO.setCancellationDate(bookingCancellation.getCancellationDate());

		bookingCancellationDTO.setCancellationFee(bookingCancellation.getCancellationFee());
		
		return bookingCancellationDTO;
	}

	public ResultDTO updateBookingCancellation(BookingCancellationDTO bookingCancellationDTO, RequestDTO requestDTO) {
		
		BookingCancellation bookingCancellation = bookingCancellationDao.getById(bookingCancellationDTO.getBookingCancellationId());
		
		bookingCancellation.setBookingCancellationId(ControllerUtils.setValue(bookingCancellation.getBookingCancellationId(), bookingCancellationDTO.getBookingCancellationId()));
		
		bookingCancellation.setCancellationDate(ControllerUtils.setValue(bookingCancellation.getCancellationDate(), bookingCancellationDTO.getCancellationDate()));
		
		bookingCancellation.setCancellationFee(ControllerUtils.setValue(bookingCancellation.getCancellationFee(), bookingCancellationDTO.getCancellationFee()));

        bookingCancellation = bookingCancellationDao.save(bookingCancellation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public BookingCancellationDTO getBookingCancellationDTOById(Integer bookingCancellationId) {
	
		BookingCancellation bookingCancellation = bookingCancellationDao.getById(bookingCancellationId);
		
		BookingCancellationConvertCriteriaDTO convertCriteria = new BookingCancellationConvertCriteriaDTO();
		return(this.convertBookingCancellationToBookingCancellationDTO(bookingCancellation,convertCriteria));
	}

}
