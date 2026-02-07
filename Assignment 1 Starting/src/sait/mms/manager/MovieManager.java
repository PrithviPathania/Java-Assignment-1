package sait.mms.manager;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.*;

import sait.mms.problemdomain.Movie;

public class MovieManager 
{
	//attributes
	private ArrayList<Movie> movies = new ArrayList<>();
	private File file = new File("res/movies.txt");
	private Scanner keyboard = new Scanner(System.in);
	
	//constructor
	public MovieManager()
	{
		loadMovieList();
		displayMenu();
		
	}
	
	private void saveMovieListToFile() {
		// TODO Auto-generated method stub
		
	}

	private void generateMovieListInYear() {
		System.out.println("Enter in a year");
		int year = Integer.parseInt(keyboard.nextLine());
		for(Movie m : movies)
		{
			if( m.getYear() == year )
			{
				System.out.println(m);
				
			}
		}
	}

	private void addMovie() {
		System.out.println("Enter duration");
		int duration = Integer.parseInt(keyboard.nextLine());
		System.out.println("Enter Movie Title:");
		String movieTitle = keyboard.nextLine();
		System.out.println("Enter year");
		int year = Integer.parseInt(keyboard.nextLine());
		Movie m = new Movie(duration,movieTitle,year);
		movies.add(m);
		
		
		
		

	}

	//loadMovieList,
	private void loadMovieList() {
		Scanner in;
		try {
			in = new Scanner(file);
			while (in.hasNext())
			{
				String line = in.nextLine();
				System.out.println(line);
				String[] tokens = line.split(",");

				Movie m = new Movie(Integer.parseInt(tokens[0]),tokens[1],Integer.parseInt(tokens[2]));
				movies.add(m);
				
				
					
				
			}
			in.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	//displayMenu, 
	private void displayMenu() {
		int choice = 0; 
		
		while (choice != 4) {
		System.out.println("1 	add movie ");
		System.out.println("2	Generate List of Movies Released in a Year");
		System.out.println("3	Generate List of Random Movies");
		System.out.println("4	Exit");
		choice = Integer.parseInt(keyboard.nextLine());
		if (choice == 1)
			addMovie();
		
		else if (choice == 2)
			generateMovieListInYear();
		else if (choice == 3)
			generateRandomMovieList(); 
		else if (choice == 4)
			saveMovieListToFile();
		else {
			System.out.println("Invalid Option");
		}
		
	}} 

	private void generateRandomMovieList() {
		System.out.println("Enter number of movies");
		int nom = Integer.parseInt(keyboard.nextLine());
		for (int i = 0; i < nom; i++) {
			int random = (int) (Math.random() * movies.size());
			System.out.println(movies.get(random));
	}
	
	
	//addMovie,
	//generateMovieListInYear,
	//generateRandomMovieList, 
	//saveMovieListToFile

	

	
}}
