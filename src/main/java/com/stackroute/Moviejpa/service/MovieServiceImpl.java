package com.stackroute.Moviejpa.service;

import com.stackroute.Moviejpa.exception.MovieIdAlreadyExistException;
import com.stackroute.Moviejpa.exception.MovieIdNotExistException;
import com.stackroute.Moviejpa.model.Movie;
import com.stackroute.Moviejpa.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class MovieServiceImpl implements MovieService{

    @Autowired
    MovieRepository movieRepository;
    @Override
    public Movie addMovie(Movie movie) throws MovieIdAlreadyExistException {

      boolean isExist=  movieRepository.existsById(movie.getMovieId());
if (isExist)
    throw new MovieIdAlreadyExistException("Duplicate Id");
else {
    Movie moviecreated = movieRepository.save(movie);
    return moviecreated;
}
    }

    @Override
    public List<Movie> viewAllMovies() {

     List<Movie> movies=   movieRepository.findAll();
        return movies;
    }

    @Override
    public Movie updateMovie(Movie movie) throws MovieIdNotExistException {

      Optional<Movie> movieOptional=movieRepository.findById(movie.getMovieId());

      if(movieOptional.isPresent()) {
          return movieRepository.save(movie);
      }
      else
          throw new MovieIdNotExistException("Movie not found");
    }

    @Override
    public boolean deleteMovie(int movieid) throws MovieIdNotExistException {
        Optional<Movie> movieOptional=movieRepository.findById(movieid);

        if(movieOptional.isPresent()) {
             movieRepository.deleteById(movieid);
            return  true;
        }
        else
            throw new MovieIdNotExistException("Movie not found");
    }
}
