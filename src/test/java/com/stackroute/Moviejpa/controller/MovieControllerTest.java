package com.stackroute.Moviejpa.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.stackroute.Moviejpa.exception.MovieIdAlreadyExistException;
import com.stackroute.Moviejpa.model.Movie;
import com.stackroute.Moviejpa.repository.MovieRepository;
import com.stackroute.Moviejpa.service.MovieService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;
//@AutoConfigureMockMvc
 @SpringBootTest
//@ExtendWith(SpringExtension.class)

public class MovieControllerTest {

    @Mock
    MovieService service;

    @InjectMocks
    MovieController controller;

    Movie movie=new Movie();

    MockMvc mockmvc;
    List<Movie> movies=new ArrayList<Movie>();
    @BeforeEach
    public void init()
    {
        MockitoAnnotations.openMocks(this);
        mockmvc= MockMvcBuilders.standaloneSetup(controller).build();

        movie.setMovieId(10);
        movie.setMovieName("good");
        movie.setReleaseYear(1990);

    }

    @Test
	public void whenaddthenreturnsuccess() throws Exception
    {
        //STUBBING
    when(service.addMovie(any())).thenReturn(movie);
        mockmvc.perform(MockMvcRequestBuilders.post("/api/movie/add")
												.contentType(MediaType.APPLICATION_JSON)
												.content(convertObject(movie)))
											    .andExpect(MockMvcResultMatchers.status().isCreated());
		verify(service,times(1)).addMovie(any());


    }

    @Test
    public void whenaddthenreturnfail() throws Exception
    {
        when(service.addMovie(any())).thenThrow(MovieIdAlreadyExistException.class);
        mockmvc.perform(MockMvcRequestBuilders.post("/api/movie/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(convertObject(movie)))
                .andExpect(MockMvcResultMatchers.status().isConflict());
     }

    public  String convertObject(Object object) throws JsonProcessingException {
        ObjectMapper obmapper=new ObjectMapper();
	String result= obmapper.writeValueAsString(object);
	return result;
    }

    }


