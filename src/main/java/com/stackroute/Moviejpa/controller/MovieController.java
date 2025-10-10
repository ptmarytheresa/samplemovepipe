package com.stackroute.Moviejpa.controller;

import com.stackroute.Moviejpa.exception.MovieIdAlreadyExistException;
import com.stackroute.Moviejpa.exception.MovieIdNotExistException;
import com.stackroute.Moviejpa.model.Movie;
import com.stackroute.Moviejpa.repository.MovieRepository;
import com.stackroute.Moviejpa.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movie")
public class MovieController {

    @Autowired
    MovieService movieService;

    @Autowired
    MovieRepository movierepo;

    @PostMapping("/add")
    public ResponseEntity<?> addMovie(@RequestBody Movie movie)
    {
        // will this work?
        // Movie movieobj=movierepo.save(movie);

        Movie movieresult= null;
        try {
            movieresult = movieService.addMovie(movie);
            return  new ResponseEntity<>(movieresult, HttpStatus.CREATED);
        } catch (MovieIdAlreadyExistException e) {
            return  new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }


    }

    @GetMapping("/viewall")
    public  ResponseEntity<?> getallmovies()
    {
        List<Movie> movies=movieService.viewAllMovies();
        return  new ResponseEntity<>(movies,HttpStatus.OK);
    }

    @PutMapping("/update")
    public  ResponseEntity<?> updateMovie(@RequestBody Movie movie)
    {
        try {
         Movie movieobj=   movieService.updateMovie(movie);
            return  new ResponseEntity<>(movieobj,HttpStatus.OK);
        } catch (MovieIdNotExistException e) {
            return  new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{movieid}")
    public  ResponseEntity deletemovie(@PathVariable("movieid") int movieid)
    {
        try {
            boolean result=  movieService.deleteMovie(movieid);
            return  new ResponseEntity<>("deleted",HttpStatus.OK);
        } catch (MovieIdNotExistException e) {
            return  new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }

}


