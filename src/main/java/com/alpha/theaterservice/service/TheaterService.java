
package com.alpha.theaterservice.service;

import java.sql.Date;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.theaterservice.dto.CategoryOccupancyDto;
import com.alpha.theaterservice.dto.ConfirmTicketDto;
import com.alpha.theaterservice.dto.CreateTheaterDto;
import com.alpha.theaterservice.dto.FreezeSeatDto;
import com.alpha.theaterservice.dto.OccupancyDto;
import com.alpha.theaterservice.dto.ResponseStructure;
import com.alpha.theaterservice.dto.SeatResponseDto;
import com.alpha.theaterservice.dto.ShowDto;
import com.alpha.theaterservice.dto.ShowSummaryDto;
import com.alpha.theaterservice.dto.UpdateShowDto;
import com.alpha.theaterservice.dto.UpdateTheaterDto;
import com.alpha.theaterservice.entity.Movie;
import com.alpha.theaterservice.entity.Seat;
import com.alpha.theaterservice.entity.Show;
import com.alpha.theaterservice.entity.Theater;
import com.alpha.theaterservice.exception.DeletionNotAllowedException;
import com.alpha.theaterservice.exception.InvalidShowDateException;
import com.alpha.theaterservice.exception.InvalidShowStatusException;
import com.alpha.theaterservice.exception.MovieNotFoundException;
import com.alpha.theaterservice.exception.SeatAlreadySelectedException;
import com.alpha.theaterservice.exception.SeatNotAvailableException;
import com.alpha.theaterservice.exception.SeatNotFoundException;
import com.alpha.theaterservice.exception.ShowAlreadyExistsException;
import com.alpha.theaterservice.exception.ShowNotActiveException;
import com.alpha.theaterservice.exception.ShowNotFoundException;
import com.alpha.theaterservice.exception.TheaterAlreadyExistWithContactException;
import com.alpha.theaterservice.exception.TheaterNotFoundException;
import com.alpha.theaterservice.repository.MovieRepository;
import com.alpha.theaterservice.repository.SeatRepository;
import com.alpha.theaterservice.repository.ShowRepository;
import com.alpha.theaterservice.repository.TheaterRepository;
import com.alpha.theaterservice.dto.RowLayoutDto;
import com.alpha.theaterservice.dto.SeatLayoutDto;

import tools.jackson.databind.json.JsonMapper;

import org.springframework.transaction.annotation.Transactional;

@Service
public class TheaterService {

	@Autowired
	private TheaterRepository theaterRepository;
	@Autowired
	private MovieRepository movieRepository;
	@Autowired
	private ShowRepository showRepository;

	// create
	public ResponseEntity<ResponseStructure<Theater>> createTheaterAccount(CreateTheaterDto createTheaterDto) {

		Optional<Theater> theaterOptional = theaterRepository.findByContactNumber(createTheaterDto.getContact());

		if (theaterOptional.isPresent()) {
			throw new TheaterAlreadyExistWithContactException();
		}

		Theater newTheater = new Theater();

		newTheater.setName(createTheaterDto.getName());
		newTheater.setAddress(createTheaterDto.getAddress());
		newTheater.setCity(createTheaterDto.getCity());
		newTheater.setContactNumber(createTheaterDto.getContact());
		newTheater.setDescription(createTheaterDto.getDescription());
		newTheater.setTotalScreen(createTheaterDto.getTotalScreen());
		newTheater.setStatus("CLOSED");
		newTheater.setMailId(createTheaterDto.getMailId());

		Theater savedTheater = theaterRepository.save(newTheater);

		ResponseStructure<Theater> responseStructure = new ResponseStructure<>();

		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("NEW THEATER CREATED SUCCESSFULLY");
		responseStructure.setData(savedTheater);

		return new ResponseEntity<ResponseStructure<Theater>>(responseStructure, HttpStatus.CREATED);
	}

	// find
	public ResponseEntity<ResponseStructure<Theater>> findTheaterByidt(int id) {

		Theater theater = theaterRepository.findById(id).orElseThrow(() -> new TheaterNotFoundException());

		ResponseStructure<Theater> rs = new ResponseStructure<Theater>();

		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Theater fount by id ");
		rs.setData(theater);

		return new ResponseEntity<ResponseStructure<Theater>>(rs, HttpStatus.OK);

	}
	
	public ResponseEntity<ResponseStructure<Theater>> updateTheaterAccount(
	        int theaterId, UpdateTheaterDto theaterDto) {

	    Optional<Theater> opt = theaterRepository.findById(theaterId);
	    if (opt.isEmpty()) {
	        throw new TheaterNotFoundException();
	    }
	    Theater theater = opt.get();

	    if (theaterDto.getName() != null) {
	        theater.setName(theaterDto.getName());
	    }

	    if (theaterDto.getDescription() != null) {
	        theater.setDescription(theaterDto.getDescription());
	    }

	    if (theaterDto.getCity() != null) {
	        theater.setCity(theaterDto.getCity());
	    }

	    if (theaterDto.getContactNumber() != 0) {
	        theater.setContactNumber(theaterDto.getContactNumber());
	    }

	    if (theaterDto.getMailId() != null) {
	        theater.setMailId(theaterDto.getMailId());
	    }

	    if (theaterDto.getAddress() != null) {
	        theater.setAddress(theaterDto.getAddress());
	    }

	    if (theaterDto.getTotalScreen() > 0) {
	        theater.setTotalScreen(theaterDto.getTotalScreen());
	    }

	    if (theaterDto.getStatus() != null) {
	        theater.setStatus(theaterDto.getStatus());
	    }

	    theaterRepository.save(theater);

	    ResponseStructure<Theater> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Theater Account Updated Successfully");
	    rs.setData(theater);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	// delete theater: not allowed if any of its shows has paid tickets
	@Transactional
	public ResponseEntity<ResponseStructure<Theater>> deleteTheater(int id) {

	    Theater theater = theaterRepository.findById(id).orElseThrow(() -> new TheaterNotFoundException());
	    List<Show> shows = showRepository.findByTheater_IdOrderByDateAscTimeAsc(id);

	    for (Show show : shows) {
	        if (seatRepository.existsByShow_IdAndStatus(show.getId(), "BOOKED")) {
	            throw new DeletionNotAllowedException(
	                    "Theater has shows with booked tickets. Cancel those shows first");
	        }
	    }
	    for (Show show : shows) {
	        releaseShowHolds(show.getId());
	        showRepository.delete(show);
	    }
	    theaterRepository.delete(theater);

	    ResponseStructure<Theater> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Theater Deleted Successfully");
	    rs.setData(theater);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	// Create New Show (with seat generation)
	@Autowired
	private SeatRepository seatRepository;
	
	@Transactional
	public ResponseEntity<ResponseStructure<Show>> createNewShow(ShowDto showDto) {
		
		 int capacity = showDto.getSeatCapacity();
		 
		 LocalDateTime showDateTime = LocalDateTime.of(showDto.getDate().toLocalDate(), showDto.getTime().toLocalTime());
		 if (showDateTime.isBefore(LocalDateTime.now())) {
		     throw new InvalidShowDateException("Show date and time must be in the future");
		 }
	    // 2. duplicate check
	    Optional<Show> existingShow = showRepository.findByDateAndTimeAndScreenNoAndTheater_Id(
	            showDto.getDate(), showDto.getTime(), showDto.getScreenNo(), showDto.getTheaterId());
	    
	    if (existingShow.isPresent()) {
	        throw new ShowAlreadyExistsException();
	    }

	    Movie movie = movieRepository.findById(showDto.getMovieId())
	            .orElseThrow(() -> new MovieNotFoundException());
	    Theater theater = theaterRepository.findById(showDto.getTheaterId())
	            .orElseThrow(() -> new TheaterNotFoundException());

	    // 3. save show
	    Show show = new Show();
	    show.setTitle(showDto.getTitle());
	    show.setDescription(showDto.getDescription());
	    show.setDuration(showDto.getDuration());
	    show.setLanguage(showDto.getLanguage());
	    show.setScreenNo(showDto.getScreenNo());
	    show.setDate(showDto.getDate());
	    show.setTime(showDto.getTime());
	    show.setSeatCapacity(capacity);
	    show.setMovie(movie);
	    show.setTheater(theater);
	    show.setStatus("ACTIVE");
	    Show savedShow = showRepository.save(show);

	    // 4. generate seats (SILVER first, then GOLD, then DIAMOND)
	    int totalRows = capacity / 10;          // 90 seats -> 9 rows
	    int rowsPerCategory = totalRows / 3;    // 9 rows -> 3 rows each

	    List<Seat> seats = new ArrayList<>();
	    int seatNumber = 1;

	    for (int row = 0; row < totalRows; row++) {

	        char rowName = (char) ('A' + row);  // A, B, C ...

	        String category;
	        double price;

	        if (row < rowsPerCategory) {
	            category = "SILVER";
	            price = 150;
	        } else if (row < rowsPerCategory * 2) {
	            category = "GOLD";
	            price = 250;
	        } else {
	            category = "DIAMOND";
	            price = 400;
	        }

	        for (int s = 1; s <= 10; s++) {
	            seats.add(new Seat(rowName + "" + seatNumber, category, price, "AVAILABLE", savedShow));
	            seatNumber++;
	        }
	    }

	    seatRepository.saveAll(seats);

	    ResponseStructure<Show> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.CREATED.value());
	    rs.setMessage("Show Created Successfully with " + seats.size() + " seats");
	    rs.setData(savedShow);

	    return new ResponseEntity<>(rs, HttpStatus.CREATED);
	}
		
	//find show by id
	public ResponseEntity<ResponseStructure<Show>> findShowById(int id) {

	    Show show = showRepository.findById(id).orElseThrow(() -> new ShowNotFoundException());

	    ResponseStructure<Show> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.FOUND.value());
	    rs.setMessage("Show Found Successfully");
	    rs.setData(show);

	    return new ResponseEntity<ResponseStructure<Show>>(rs, HttpStatus.OK);
	}
	
	//findAllShows
	public ResponseEntity<ResponseStructure<List<Show>>> findAllShows() {
		
		List<Show> shows=showRepository.findAll();
		
		 ResponseStructure<List<Show>> rs = new ResponseStructure<>();
		
		 rs.setStatusCode(HttpStatus.OK.value());
		 rs.setMessage("All shows Found Successfully");
		 rs.setData(shows);

		 return new ResponseEntity<ResponseStructure<List<Show>>>(rs, HttpStatus.OK);
	}
	
	
	//Update Show
	public ResponseEntity<ResponseStructure<Show>> updateShow(UpdateShowDto updateShowDto) {

	    Show show = showRepository.findById(updateShowDto.getId()).orElseThrow(() -> new ShowNotFoundException());

	    Optional<Show> existingShow =showRepository.findByDateAndTimeAndScreenNoAndTheater_IdAndIdNot(
	                    updateShowDto.getDate(),
	                    updateShowDto.getTime(),
	                    updateShowDto.getScreenNo(),
	                    show.getTheater().getId(),
	                    updateShowDto.getId());

	    if (existingShow.isPresent()) {
	        throw new ShowAlreadyExistsException();
	    }

	    show.setTitle(updateShowDto.getTitle());
	    show.setDescription(updateShowDto.getDescription());
	    show.setDuration(updateShowDto.getDuration());
	    show.setLanguage(updateShowDto.getLanguage());
	    show.setScreenNo(updateShowDto.getScreenNo());
	    show.setDate(updateShowDto.getDate());
	    show.setTime(updateShowDto.getTime());

	    Show updatedShow = showRepository.save(show);

	    ResponseStructure<Show> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Show Updated Successfully");
	    rs.setData(updatedShow);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	
	// delete show: not allowed if tickets are already paid
	@Transactional
	public ResponseEntity<ResponseStructure<Show>> deleteShow(int showId, int theaterId) {

	    Show show = showRepository.findById(showId).orElseThrow(() -> new ShowNotFoundException());

	    if (show.getTheater().getId() != theaterId) {
	        throw new ShowNotFoundException();
	    }
	    if (seatRepository.existsByShow_IdAndStatus(showId, "BOOKED")) {
	        throw new DeletionNotAllowedException(
	                "Show has booked tickets. Change its status to CANCELLED instead of deleting");
	    }
	    releaseShowHolds(showId);      // remove unpaid Redis holds
	    showRepository.delete(show);   // seats are deleted too (cascade)

	    ResponseStructure<Show> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Show Deleted Successfully");
	    rs.setData(show);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	// find show ny date
	public ResponseEntity<ResponseStructure<List<Show>>> findShowsByDate(int theaterId, Date date) {
	    List<Show> shows = showRepository.findByTheater_IdAndDate(theaterId, date);
	    
	    ResponseStructure<List<Show>> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Shows Found Successfully");
	    rs.setData(shows);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	// find by movieName
	public ResponseEntity<ResponseStructure<List<Show>>> findShowsByMovie(int theaterId, String movie) {

	    List<Show> shows = showRepository.findByTheater_IdAndMovie_TitleContainingIgnoreCase(theaterId, movie);

	    ResponseStructure<List<Show>> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Shows Found Successfully");
	    rs.setData(shows);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	// find by screen no
	public ResponseEntity<ResponseStructure<List<Show>>> findShowsByScreen(int theaterId, int screenNo) {

	    List<Show> shows = showRepository.findByTheater_IdAndScreenNo(theaterId, screenNo);

	    ResponseStructure<List<Show>> rs = new ResponseStructure<>();

	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Shows Found Successfully");
	    rs.setData(shows);
	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
//	Show details
	public ResponseEntity<ResponseStructure<Show>> getShowDetails(int theaterId, int showId) {

	    Show show = showRepository.findByIdAndTheater_Id(showId, theaterId).orElseThrow(() -> new ShowNotFoundException());

	    ResponseStructure<Show> rs = new ResponseStructure<>();

	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Show Details Found Successfully");
	    rs.setData(show);
	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	//find movie by name
	public ResponseEntity<ResponseStructure<List<Movie>>> findMovieByTitle(String title) {

	    List<Movie> movies = movieRepository.findByTitleContainingIgnoreCase(title);

	    if (movies.isEmpty()) {
	        throw new MovieNotFoundException();
	    }

	    ResponseStructure<List<Movie>> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Movies Found Successfully");
	    rs.setData(movies);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	
	// find theater who are playing movie
	public ResponseEntity<ResponseStructure<List<Show>>> buyTickets(
	        String movie, String language, Date date) {

		List<Show> shows = showRepository
		        .findByMovie_TitleContainingIgnoreCaseAndLanguageIgnoreCaseAndDate(movie, language, date);
	    
	    List<Show> activeShows = new ArrayList<>();
	    for (Show s : shows) {
	        if (isActive(s)) {
	            activeShows.add(s);
	        }
	    }

	    ResponseStructure<List<Show>> rs = new ResponseStructure<>();

	    rs.setStatusCode(HttpStatus.OK.value());

	    if (shows.isEmpty()) {
	        rs.setMessage("No Shows Found For This Movie");
	    } else {
	        rs.setMessage("Shows Found Successfully");
	    }

	    rs.setData(shows);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	
	@Autowired
	private StringRedisTemplate redisTemplate;

	@Autowired
	private JsonMapper objectMapper;

	private static final Duration HOLD_TIME = Duration.ofMinutes(2);
	
	// find seats of a show (held seats are shown as LOCKED)
	public ResponseEntity<ResponseStructure<List<SeatResponseDto>>> findSeatsByShowId(int showId) {

	    ResponseStructure<List<SeatResponseDto>> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Seats Found Successfully");
	    rs.setData(loadSeatStatuses(showId));

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	// loads all seats of a show with status AVAILABLE, BOOKED or LOCKED (one Redis call)
	private List<SeatResponseDto> loadSeatStatuses(int showId) {

	    showRepository.findById(showId).orElseThrow(() -> new ShowNotFoundException());

	    List<Seat> seats = seatRepository.findByShow_IdOrderByIdAsc(showId);
	    List<SeatResponseDto> result = new ArrayList<>();

	    if (seats.isEmpty()) {
	        return result;
	    }

	    List<String> keys = new ArrayList<>();
	    for (Seat seat : seats) {
	        keys.add(lockKey(showId, seat.getSeatNo()));
	    }
	    List<String> holders = redisTemplate.opsForValue().multiGet(keys);

	    for (int i = 0; i < seats.size(); i++) {
	        Seat seat = seats.get(i);
	        String status;

	        if ("BOOKED".equals(seat.getStatus())) {
	            status = "BOOKED";
	        } else if (holders != null && holders.get(i) != null) {
	            status = "LOCKED";
	        } else {
	            status = "AVAILABLE";
	        }

	        result.add(new SeatResponseDto(seat.getId(), seat.getSeatNo(), seat.getCategory(),
	                seat.getPrice(), status));
	    }
	    return result;
	}

	// select seats: hold them in Redis for 2 minutes (called by customer service)
	public ResponseEntity<ResponseStructure<ConfirmTicketDto>> freezeSeats(FreezeSeatDto dto) {

	    Show show = showRepository.findById(dto.getShowId()).orElseThrow(() -> new ShowNotFoundException());
	    
	    if (! isActive(show)) {
	        throw new ShowNotActiveException("Show is not active, status is " + show.getStatus());
	    }
	    
	    List<String> requested = uniqueSeatNos(dto.getSeatNos());
	    List<Seat> seats = findSeats(show.getId(), requested);

	    // already booked in database?
	    List<String> booked = new ArrayList<>();
	    double totalAmount = 0;
	    for (Seat seat : seats) {
	        if ("BOOKED".equals(seat.getStatus())) {
	            booked.add(seat.getSeatNo());
	        }
	        totalAmount += seat.getPrice();
	    }
	    if (!booked.isEmpty()) {
	        throw new SeatNotAvailableException("Seats already booked: " + booked);
	    }

	    // 1. hold each seat: lockseat:showId:seatNo -> customer:customerId
	    String owner = "customer:" + dto.getCustomerId();
	    Set<String> newKeys = new LinkedHashSet<>();
	    List<String> createdKeys = new ArrayList<>();

	    try {
	        for (Seat seat : seats) {
	            String key = lockKey(show.getId(), seat.getSeatNo());
	            newKeys.add(key);

	            // atomic: create only if absent, with 2 minute expiry
	            Boolean locked = redisTemplate.opsForValue().setIfAbsent(key, owner, HOLD_TIME);

	            if (Boolean.TRUE.equals(locked)) {
	                createdKeys.add(key);
	            } else {
	                // key already exists (any customer, including the same one)
	                throw new SeatAlreadySelectedException("Seat already selected: " + seat.getSeatNo());
	            }
	        }
	    } catch (RuntimeException e) {
	        // all or nothing: remove only the holds created in this request
	        if (!createdKeys.isEmpty()) {
	            redisTemplate.delete(createdKeys);
	        }
	        throw e;
	    }

	    // 2. release the customer's previous selection (one active selection per customer)
	    ConfirmTicketDto old = readSelection(dto.getCustomerId());
	    if (old != null) {
	        List<String> oldKeys = new ArrayList<>();
	        for (String seatNo : old.getSeatNos()) {
	            String key = lockKey(old.getShowId(), seatNo);
	            if (!newKeys.contains(key) && owner.equals(redisTemplate.opsForValue().get(key))) {
	                oldKeys.add(key);
	            }
	        }
	        if (!oldKeys.isEmpty()) {
	            redisTemplate.delete(oldKeys);
	        }
	    }

	    // 3. build ONE ConfirmTicketDto and store it: confirmticket:customerId -> JSON
	    ConfirmTicketDto ticketDto = new ConfirmTicketDto();
	    ticketDto.setCustomerId(dto.getCustomerId());
	    ticketDto.setCustomerName(dto.getCustomerName());
	    ticketDto.setShowId(show.getId());
	    ticketDto.setMovieName(show.getMovie().getTitle());
	    ticketDto.setLanguage(show.getLanguage());
	    ticketDto.setScreenNo(show.getScreenNo());
	    ticketDto.setDate(show.getDate().toLocalDate());
	    ticketDto.setTime(show.getTime().toLocalTime());
	    ticketDto.setTheaterId(show.getTheater().getId());
	    ticketDto.setTheaterName(show.getTheater().getName());
	    ticketDto.setSeatNos(requested);
	    ticketDto.setTotalAmount(totalAmount);

	    try {
	        redisTemplate.opsForValue().set(selectionKey(dto.getCustomerId()),
	                objectMapper.writeValueAsString(ticketDto), HOLD_TIME);
	    } catch (Exception e) {
	        redisTemplate.delete(createdKeys);
	        throw new RuntimeException("Could not save selection", e);
	    }

	    ResponseStructure<ConfirmTicketDto> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Seats selected. Complete payment within 2 minutes");
	    rs.setData(ticketDto);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	// payment: find the DTO by customer id, book the seats (called by customer service)
	@Transactional
	public ResponseEntity<ResponseStructure<ConfirmTicketDto>> confirmSeats(int customerId) {

	    // 1. find the DTO in Redis
	    ConfirmTicketDto ticketDto = readSelection(customerId);
	    if (ticketDto == null) {
	        throw new SeatNotAvailableException("No active seat selection. It may have expired (2 minutes)");
	    }
	    Show show = showRepository.findById(ticketDto.getShowId()).orElseThrow(() -> new ShowNotFoundException());
	    if (!isActive(show)) {
	        throw new ShowNotActiveException("Show is not active, status is " + show.getStatus());
	    }

	    // 2. every seat hold must still belong to this customer
	    String owner = "customer:" + customerId;
	    List<String> keys = new ArrayList<>();

	    for (String seatNo : ticketDto.getSeatNos()) {
	        String key = lockKey(ticketDto.getShowId(), seatNo);
	        if (!owner.equals(redisTemplate.opsForValue().get(key))) {
	            throw new SeatNotAvailableException("Seat hold expired: " + seatNo);
	        }
	        keys.add(key);
	    }

	    // 3. mark seats BOOKED in database
	    List<Seat> seats = findSeats(ticketDto.getShowId(), ticketDto.getSeatNos());
	    for (Seat seat : seats) {
	        if ("BOOKED".equals(seat.getStatus())) {
	            throw new SeatNotAvailableException("Seat already booked: " + seat.getSeatNo());
	        }
	        seat.setStatus("BOOKED");
	    }
	    seatRepository.saveAll(seats);

	    // 4. remove the seat holds and the DTO from Redis
	    keys.add(selectionKey(customerId));
	    redisTemplate.delete(keys);

	    ResponseStructure<ConfirmTicketDto> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Seats Booked Successfully");
	    rs.setData(ticketDto);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	// ---------- helpers ----------

	private String lockKey(int showId, String seatNo) {
	    return "lockseat:" + showId + ":" + seatNo;
	}

	private String selectionKey(int customerId) {
	    return "confirmticket:" + customerId;
	}

	// read the customer's DTO from Redis (null if none or expired)
	private ConfirmTicketDto readSelection(int customerId) {
	    String json = redisTemplate.opsForValue().get(selectionKey(customerId));
	    if (json == null) {
	        return null;
	    }
	    try {
	        return objectMapper.readValue(json, ConfirmTicketDto.class);
	    } catch (Exception e) {
	        throw new RuntimeException("Could not read selection", e);
	    }
	}

	// remove duplicates (A1, A1 -> A1)
	private List<String> uniqueSeatNos(List<String> seatNos) {
	    if (seatNos == null || seatNos.isEmpty()) {
	        throw new SeatNotFoundException("Please select at least one seat");
	    }
	    return new ArrayList<>(new LinkedHashSet<>(seatNos));
	}

	// load seats of the show, throw if any seat number does not exist
	private List<Seat> findSeats(int showId, List<String> requested) {
	    List<Seat> seats = seatRepository.findByShow_IdAndSeatNoIn(showId, requested);

	    List<String> missing = new ArrayList<>(requested);
	    for (Seat seat : seats) {
	        missing.remove(seat.getSeatNo());
	    }
	    if (!missing.isEmpty()) {
	        throw new SeatNotFoundException("Seats not found for this show: " + missing);
	    }
	    return seats;
	}
   //-------------------------------------------
	
	// customer went back without payment: release the held seats
	public ResponseEntity<ResponseStructure<String>> releaseSeats(int customerId) {

	    ResponseStructure<String> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());

	    // 1. find the customer's DTO in Redis
	    ConfirmTicketDto ticketDto = readSelection(customerId);

	    if (ticketDto == null) {
	        // already released, expired or paid: nothing to do
	        rs.setMessage("No active seat selection");
	        rs.setData("Nothing to release");
	        return new ResponseEntity<>(rs, HttpStatus.OK);
	    }
	    // 2. delete only the seat keys that still belong to this customer
	    String owner = "customer:" + customerId;
	    List<String> keys = new ArrayList<>();
	    
	    for (String seatNo : ticketDto.getSeatNos()) {
	        String key = lockKey(ticketDto.getShowId(), seatNo);
	        if (owner.equals(redisTemplate.opsForValue().get(key))) {
	            keys.add(key);
	        }
	    }
	    // 3. delete the DTO too
	    keys.add(selectionKey(customerId));
	    redisTemplate.delete(keys);

	    rs.setMessage("Seats Released Successfully");
	    rs.setData(ticketDto.getSeatNos().toString());
	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	
	// ticket cancelled: seats BOOKED -> AVAILABLE (called by customer service)
	@Transactional
	public ResponseEntity<ResponseStructure<String>> cancelSeats(FreezeSeatDto dto) {

	    showRepository.findById(dto.getShowId()).orElseThrow(() -> new ShowNotFoundException());

	    List<String> requested = uniqueSeatNos(dto.getSeatNos());
	    List<Seat> seats = findSeats(dto.getShowId(), requested);

	    for (Seat seat : seats) {
	        if ("BOOKED".equals(seat.getStatus())) {
	            seat.setStatus("AVAILABLE");
	        }
	    }
	    seatRepository.saveAll(seats);

	    ResponseStructure<String> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Seats Released Successfully");
	    rs.setData(requested.toString());

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	
	// 1. all shows of a theater (optional date filter)
	public ResponseEntity<ResponseStructure<List<ShowSummaryDto>>> getAllShows(int theaterId, Date date) {

	    theaterRepository.findById(theaterId).orElseThrow(() -> new TheaterNotFoundException());

	    List<Show> shows;
	    if (date == null) {
	        shows = showRepository.findByTheater_IdOrderByDateAscTimeAsc(theaterId);
	    } else {
	        shows = showRepository.findByTheater_IdAndDateOrderByTimeAsc(theaterId, date);
	    }

	    List<ShowSummaryDto> result = new ArrayList<>();
	    for (Show show : shows) {
	        ShowSummaryDto dto = new ShowSummaryDto();
	        dto.setShowId(show.getId());
	        dto.setTitle(show.getTitle());
	        dto.setMovieName(show.getMovie().getTitle());
	        dto.setLanguage(show.getLanguage());
	        dto.setScreenNo(show.getScreenNo());
	        dto.setDate(show.getDate().toLocalDate());
	        dto.setTime(show.getTime().toLocalTime());
	        dto.setSeatCapacity(show.getSeatCapacity());
	        dto.setStatus(show.getStatus() == null ? "ACTIVE" : show.getStatus());
	        result.add(dto);
	    }

	    ResponseStructure<List<ShowSummaryDto>> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage(result.isEmpty() ? "No Shows Found" : "Shows Found Successfully");
	    rs.setData(result);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	// 2. change show status
	@Transactional
	public ResponseEntity<ResponseStructure<ShowSummaryDto>> updateShowStatus(int theaterId, int showId, String status) {

	    String newStatus = status == null ? "" : status.trim().toUpperCase();
	    if (!newStatus.equals("ACTIVE") && !newStatus.equals("CANCELLED") && !newStatus.equals("COMPLETED")) {
	        throw new InvalidShowStatusException("Status must be ACTIVE, CANCELLED or COMPLETED");
	    }

	    Show show = showRepository.findById(showId).orElseThrow(() -> new ShowNotFoundException());

	    // the show must belong to this theater
	    if (show.getTheater().getId() != theaterId) {
	        throw new ShowNotFoundException();
	    }

	    // CANCELLED and COMPLETED are final
	    String current = show.getStatus() == null ? "ACTIVE" : show.getStatus();
	    if (!current.equals("ACTIVE")) {
	        throw new ShowNotActiveException("Show is already " + current + " and cannot be changed");
	    }

	    show.setStatus(newStatus);
	    Show saved = showRepository.save(show);

	    // show is dead: remove the unpaid holds so nobody can pay for it
	    if (!newStatus.equals("ACTIVE")) {
	        releaseShowHolds(showId);
	    }

	    ShowSummaryDto dto = new ShowSummaryDto();
	    dto.setShowId(saved.getId());
	    dto.setTitle(saved.getTitle());
	    dto.setMovieName(saved.getMovie().getTitle());
	    dto.setLanguage(saved.getLanguage());
	    dto.setScreenNo(saved.getScreenNo());
	    dto.setDate(saved.getDate().toLocalDate());
	    dto.setTime(saved.getTime().toLocalTime());
	    dto.setSeatCapacity(saved.getSeatCapacity());
	    dto.setStatus(saved.getStatus());

	    ResponseStructure<ShowSummaryDto> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Show status changed to " + newStatus);
	    rs.setData(dto);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	// 3. seat occupancy of a show
	public ResponseEntity<ResponseStructure<OccupancyDto>> getOccupancy(int showId) {

	    Show show = showRepository.findById(showId).orElseThrow(() -> new ShowNotFoundException());

	    List<Seat> seats = seatRepository.findByShow_IdOrderByIdAsc(showId);

	    // one Redis call for all seats: which seats are held right now
	    List<String> keys = new ArrayList<>();
	    for (Seat seat : seats) {
	        keys.add(lockKey(showId, seat.getSeatNo()));
	    }
	    List<String> holders = keys.isEmpty() ? new ArrayList<>() : redisTemplate.opsForValue().multiGet(keys);

	    Map<String, CategoryOccupancyDto> categoryMap = new LinkedHashMap<>();
	    int booked = 0;
	    int held = 0;
	    int available = 0;
	    double revenue = 0;

	    for (int i = 0; i < seats.size(); i++) {
	        Seat seat = seats.get(i);

	        CategoryOccupancyDto cat = categoryMap.get(seat.getCategory());
	        if (cat == null) {
	            cat = new CategoryOccupancyDto(seat.getCategory());
	            categoryMap.put(seat.getCategory(), cat);
	        }
	        cat.setTotalSeats(cat.getTotalSeats() + 1);

	        if ("BOOKED".equals(seat.getStatus())) {
	            booked++;
	            revenue += seat.getPrice();
	            cat.setBookedSeats(cat.getBookedSeats() + 1);
	            cat.setRevenue(cat.getRevenue() + seat.getPrice());
	        } else if (holders != null && holders.get(i) != null) {
	            held++;
	            cat.setHeldSeats(cat.getHeldSeats() + 1);
	        } else {
	            available++;
	            cat.setAvailableSeats(cat.getAvailableSeats() + 1);
	        }
	    }

	    int total = seats.size();

	    OccupancyDto dto = new OccupancyDto();
	    dto.setShowId(showId);
	    dto.setMovieName(show.getMovie().getTitle());
	    dto.setShowStatus(show.getStatus() == null ? "ACTIVE" : show.getStatus());
	    dto.setTotalSeats(total);
	    dto.setBookedSeats(booked);
	    dto.setHeldSeats(held);
	    dto.setAvailableSeats(available);
	    dto.setOccupancyPercent(total == 0 ? 0 : Math.round(booked * 10000.0 / total) / 100.0);
	    dto.setRevenue(revenue);
	    dto.setCategories(new ArrayList<>(categoryMap.values()));

	    ResponseStructure<OccupancyDto> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Occupancy Found Successfully");
	    rs.setData(dto);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	// ---------- helpers ----------

	// null status (old shows) counts as ACTIVE
	private boolean isActive(Show show) {
	    return show.getStatus() == null || "ACTIVE".equals(show.getStatus());
	}

	// delete all unpaid holds of a show: seat keys and the owners' confirmticket keys
	private void releaseShowHolds(int showId) {

	    List<Seat> seats = seatRepository.findByShow_IdOrderByIdAsc(showId);
	    if (seats.isEmpty()) {
	        return;
	    }

	    List<String> seatKeys = new ArrayList<>();
	    for (Seat seat : seats) {
	        seatKeys.add(lockKey(showId, seat.getSeatNo()));
	    }
	    List<String> owners = redisTemplate.opsForValue().multiGet(seatKeys);
	    if (owners == null) {
	        return;
	    }

	    List<String> toDelete = new ArrayList<>();
	    Set<Integer> customerIds = new LinkedHashSet<>();

	    for (int i = 0; i < seatKeys.size(); i++) {
	        String owner = owners.get(i);              // "customer:102" or null
	        if (owner != null) {
	            toDelete.add(seatKeys.get(i));
	            customerIds.add(Integer.parseInt(owner.substring("customer:".length())));
	        }
	    }

	    // delete the customer's DTO only if it belongs to this show
	    for (int customerId : customerIds) {
	        ConfirmTicketDto dto = readSelection(customerId);
	        if (dto != null && dto.getShowId() == showId) {
	            toDelete.add(selectionKey(customerId));
	        }
	    }

	    if (!toDelete.isEmpty()) {
	        redisTemplate.delete(toDelete);
	    }
	}
	
	// 1. complete seat layout, grouped by row
	public ResponseEntity<ResponseStructure<SeatLayoutDto>> getSeatLayout(int showId) {

	    List<SeatResponseDto> seats = loadSeatStatuses(showId);

	    Map<String, RowLayoutDto> rowMap = new LinkedHashMap<>();
	    int available = 0;
	    int booked = 0;
	    int locked = 0;

	    for (SeatResponseDto seat : seats) {

	        // row name = letters at the start of the seat number (A1 -> A, B11 -> B)
	        String seatNo = seat.getSeatNo();
	        int i = 0;
	        while (i < seatNo.length() && Character.isLetter(seatNo.charAt(i))) {
	            i++;
	        }
	        String rowName = seatNo.substring(0, i);

	        RowLayoutDto row = rowMap.get(rowName);
	        if (row == null) {
	            row = new RowLayoutDto();
	            row.setRowName(rowName);
	            row.setCategory(seat.getCategory());
	            row.setPrice(seat.getPrice());
	            row.setSeats(new ArrayList<>());
	            rowMap.put(rowName, row);
	        }
	        row.getSeats().add(seat);

	        if ("BOOKED".equals(seat.getStatus())) {
	            booked++;
	        } else if ("LOCKED".equals(seat.getStatus())) {
	            locked++;
	        } else {
	            available++;
	        }
	    }

	    SeatLayoutDto layout = new SeatLayoutDto();
	    layout.setShowId(showId);
	    layout.setTotalSeats(seats.size());
	    layout.setAvailableSeats(available);
	    layout.setBookedSeats(booked);
	    layout.setLockedSeats(locked);
	    layout.setRows(new ArrayList<>(rowMap.values()));

	    ResponseStructure<SeatLayoutDto> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Seat Layout Found Successfully");
	    rs.setData(layout);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	// 2. booked seats
	public ResponseEntity<ResponseStructure<List<SeatResponseDto>>> getBookedSeats(int showId) {
	    return seatsWithStatus(showId, "BOOKED");
	}

	// 3. temporarily locked seats
	public ResponseEntity<ResponseStructure<List<SeatResponseDto>>> getLockedSeats(int showId) {
	    return seatsWithStatus(showId, "LOCKED");
	}

	// 4. all seats with status, optional filter
	public ResponseEntity<ResponseStructure<List<SeatResponseDto>>> getSeatStatus(int showId, String status) {

	    if (status == null || status.isBlank()) {
	        List<SeatResponseDto> all = loadSeatStatuses(showId);

	        ResponseStructure<List<SeatResponseDto>> rs = new ResponseStructure<>();
	        rs.setStatusCode(HttpStatus.OK.value());
	        rs.setMessage("Total seats: " + all.size());
	        rs.setData(all);
	        return new ResponseEntity<>(rs, HttpStatus.OK);
	    }

	    String filter = status.trim().toUpperCase();
	    if (!filter.equals("AVAILABLE") && !filter.equals("BOOKED") && !filter.equals("LOCKED")) {
	        throw new InvalidShowStatusException("Status must be AVAILABLE, BOOKED or LOCKED");
	    }
	    return seatsWithStatus(showId, filter);
	}

	// filter seats by one status
	private ResponseEntity<ResponseStructure<List<SeatResponseDto>>> seatsWithStatus(int showId, String status) {

	    List<SeatResponseDto> filtered = new ArrayList<>();
	    for (SeatResponseDto seat : loadSeatStatuses(showId)) {
	        if (status.equals(seat.getStatus())) {
	            filtered.add(seat);
	        }
	    }

	    ResponseStructure<List<SeatResponseDto>> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage(status + " seats: " + filtered.size());
	    rs.setData(filtered);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	
	// all theaters, optional city filter
	public ResponseEntity<ResponseStructure<List<Theater>>> findAllTheaters(String city) {

	    List<Theater> theaters = (city == null || city.isBlank())
	            ? theaterRepository.findAll()
	            : theaterRepository.findByCityIgnoreCase(city.trim());

	    ResponseStructure<List<Theater>> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage(theaters.isEmpty() ? "No Theaters Found" : "Theaters Found Successfully");
	    rs.setData(theaters);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	// open or close a theater
	public ResponseEntity<ResponseStructure<Theater>> updateTheaterStatus(int theaterId, String status) {

	    String newStatus = status == null ? "" : status.trim().toUpperCase();
	    if (!newStatus.equals("OPEN") && !newStatus.equals("CLOSED")) {
	        throw new InvalidShowStatusException("Status must be OPEN or CLOSED");
	    }

	    Theater theater = theaterRepository.findById(theaterId).orElseThrow(() -> new TheaterNotFoundException());
	    theater.setStatus(newStatus);
	    Theater saved = theaterRepository.save(theater);

	    ResponseStructure<Theater> rs = new ResponseStructure<>();
	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Theater status changed to " + newStatus);
	    rs.setData(saved);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	
}


