package com.stackroute.Moviejpa.service;

import com.stackroute.Moviejpa.exception.MovieIdAlreadyExistException;
import com.stackroute.Moviejpa.exception.MovieIdNotExistException;
import com.stackroute.Moviejpa.model.Movie;
import com.stackroute.Moviejpa.repository.MovieRepository;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class MovieServiceTest {

    @Mock
    MovieRepository repo;

    @InjectMocks
    MovieServiceImpl service;

    Movie movie=new Movie();
    List<Movie> movies=new ArrayList<Movie>();
    @BeforeEach
    public void init()
    {
        MockitoAnnotations.openMocks(this);
        movie.setMovieId(10);
        movie.setMovieName("good");
        movie.setReleaseYear(1990);

    }

    @Test
    public void whenaddthensuccess()
    {
        Mockito.when(repo.save(movie)).thenReturn(movie);

        Movie result=repo.save(movie);

        assertEquals(result.getMovieName(),"good");


      Mockito.verify(repo,Mockito.times(1)).save(movie);
    }

    @Test
    public void whenaddthenfail()
    {
        Mockito.when(repo.existsById(movie.getMovieId())).thenReturn(true);



         Exception exception= Assertions.assertThrows(MovieIdAlreadyExistException.class,()->service.addMovie(movie));

         assertEquals("Duplicate Id",exception.getMessage());

         Mockito.verify(repo,Mockito.times(0)).save(movie);
    }

    @Test
    public void whenDeleteThenSuccess() throws MovieIdNotExistException {
        //stubbing
        Mockito.when(repo.findById(movie.getMovieId())).thenReturn(Optional.of(movie));

        boolean result=  service.deleteMovie(movie.getMovieId());

        assertTrue(result);
    }

    @Test
    public void whenDeleteThenFailure() throws MovieIdNotExistException {
        //stubbing
        Mockito.when(repo.findById(movie.getMovieId())).thenReturn(Optional.empty());

        assertThrows(MovieIdNotExistException.class,
                ()->service.deleteMovie(movie.getMovieId())
                );

    }

}
