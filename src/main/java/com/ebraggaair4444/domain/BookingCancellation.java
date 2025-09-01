package com.ebraggaair4444.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="booking_cancellations")
@Getter @Setter @NoArgsConstructor
public class BookingCancellation {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="booking_cancellation_id")
	private Integer bookingCancellationId;
    
  	@Column(name="cancellation_date")
	private Date cancellationDate;
    
  	@Column(name="cancellation_fee")
	private double cancellationFee;
    

}
