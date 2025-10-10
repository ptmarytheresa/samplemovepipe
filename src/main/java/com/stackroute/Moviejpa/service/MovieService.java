package com.stackroute.Moviejpa.service;

import com.stackroute.Moviejpa.exception.MovieIdAlreadyExistException;
import com.stackroute.Moviejpa.exception.MovieIdNotExistException;
import com.stackroute.Moviejpa.model.Movie;

import java.util.List;

public interface MovieService {

     Movie addMovie(Movie movie) throws MovieIdAlreadyExistException;
      List<Movie> viewAllMovies();

      Movie updateMovie(Movie movie) throws MovieIdNotExistException;

      boolean deleteMovie(int movieid) throws MovieIdNotExistException;
}
