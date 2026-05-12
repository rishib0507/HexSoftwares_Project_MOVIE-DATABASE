package com.moviedb.config;

import com.moviedb.entity.Movie;
import com.moviedb.repository.MovieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final MovieRepository movieRepository;

    public DataLoader(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public void run(String... args) {

        if (movieRepository.count() > 0) {
            return;
        }

        add("3 Idiots", "Comedy Drama", "Rajkumar Hirani", 2009, 8.4, "Hindi", "Motivational",
                "A story about friendship, education pressure, dreams and real success.",
                "https://upload.wikimedia.org/wikipedia/en/d/df/3_idiots_poster.jpg",
                "https://www.youtube.com/embed/K0eDlFX9GMc");

        add("Dangal", "Sports Drama", "Nitesh Tiwari", 2016, 8.3, "Hindi", "Motivational",
                "A father trains his daughters to become world-class wrestlers.",
                "https://upload.wikimedia.org/wikipedia/en/9/99/Dangal_Poster.jpg",
                "https://www.youtube.com/embed/x_7YlGv9u1g");

        add("Taare Zameen Par", "Drama", "Aamir Khan", 2007, 8.3, "Hindi", "Emotional",
                "A teacher helps a dyslexic child discover his hidden talent.",
                "https://upload.wikimedia.org/wikipedia/en/b/b4/Taare_Zameen_Par_Like_Stars_on_Earth_poster.png",
                "https://www.youtube.com/embed/tn_2Ie_jtX8");

        add("Zindagi Na Milegi Dobara", "Adventure Drama", "Zoya Akhtar", 2011, 8.2, "Hindi", "Feel Good",
                "Three friends rediscover life and friendship during a road trip.",
                "https://upload.wikimedia.org/wikipedia/en/3/3d/Zindaginamilegidobara.jpg",
                "https://www.youtube.com/embed/FJrpcDgC3zU");

        add("Chhichhore", "Comedy Drama", "Nitesh Tiwari", 2019, 8.3, "Hindi", "Motivational",
                "A movie about friendship, failure, college life and hope.",
                "https://upload.wikimedia.org/wikipedia/en/3/3d/Chhichhore_Poster.jpg",
                "https://www.youtube.com/embed/tsxemFX0a7k");

        add("PK", "Comedy Drama", "Rajkumar Hirani", 2014, 8.1, "Hindi", "Comedy",
                "An alien questions human beliefs in a funny and emotional way.",
                "https://upload.wikimedia.org/wikipedia/en/c/c3/PK_poster.jpg",
                "https://www.youtube.com/embed/SOXWc32k4zA");

        add("Swades", "Drama", "Ashutosh Gowariker", 2004, 8.2, "Hindi", "Inspirational",
                "An NRI returns to India and works for rural development.",
                "https://upload.wikimedia.org/wikipedia/en/8/85/Swades_poster.jpg",
                "https://www.youtube.com/embed/vc7AZNWvs0M");

        add("Lagaan", "Sports Drama", "Ashutosh Gowariker", 2001, 8.1, "Hindi", "Motivational",
                "Villagers challenge British officers to a cricket match.",
                "https://upload.wikimedia.org/wikipedia/en/b/b6/Lagaan.jpg",
                "https://www.youtube.com/embed/oSIGQ0YkFxs");

        add("Jawan", "Action Thriller", "Atlee", 2023, 7.0, "Hindi", "Action",
                "A man fights corruption and injustice with a powerful mission.",
                "https://upload.wikimedia.org/wikipedia/en/3/39/Jawan_film_poster.jpg",
                "https://www.youtube.com/embed/MWOlnZSnXJo");

        add("Pathaan", "Action Thriller", "Siddharth Anand", 2023, 5.8, "Hindi", "Action",
                "An Indian spy returns to stop a global threat.",
                "https://upload.wikimedia.org/wikipedia/en/c/c3/Pathaan_film_poster.jpg",
                "https://www.youtube.com/embed/vqu4z34wENw");

        add("Rockstar", "Romantic Drama", "Imtiaz Ali", 2011, 7.7, "Hindi", "Emotional",
                "A passionate musician experiences love, heartbreak and fame.",
                "https://encrypted-tbn2.gstatic.com/images?q=tbn:ANd9GcQMJVG9VNiLA0_FkCRYLY-mNYV8-ISc-V8weY-Otj5fU3wu0dM1",
                "https://www.youtube.com/embed/bD5FShPZdpw");

        add("Aashiqui 2", "Romantic Drama", "Mohit Suri", 2013, 7.0, "Hindi", "Romantic",
                "A love story between a singer and a rising star struggling with fame.",
                "https://upload.wikimedia.org/wikipedia/en/9/90/Aashiqui_2_poster.jpg",
                "https://www.youtube.com/embed/FyXXgpPqe6w");

        add("Yeh Jawaani Hai Deewani", "Romance Drama", "Ayan Mukerji", 2013, 7.2, "Hindi", "Feel Good",
                "A story of friendship, dreams, love and growing up.",
                "https://upload.wikimedia.org/wikipedia/en/1/15/Yeh_jawaani_hai_deewani.jpg",
                "https://www.youtube.com/embed/Rbp2XUSeUNE");

        add("Barfi", "Romance Drama", "Anurag Basu", 2012, 8.1, "Hindi", "Emotional",
                "A heart-touching story of love, innocence and relationships.",
                "https://upload.wikimedia.org/wikipedia/en/2/2e/Barfi%21_poster.jpg",
                "https://www.youtube.com/embed/nQ3FYUgSjC8");

        add("Tamasha", "Romance Drama", "Imtiaz Ali", 2015, 7.3, "Hindi", "Emotional",
                "A man rediscovers his real self through love and storytelling.",
                "https://upload.wikimedia.org/wikipedia/en/0/0c/Tamasha_%28film_poster%29.jpg",
                "https://www.youtube.com/embed/o-e5eWVCzx8");

        add("Wake Up Sid", "Coming of Age", "Ayan Mukerji", 2009, 7.6, "Hindi", "Feel Good",
                "A lazy rich boy learns responsibility and finds his purpose.",
                "https://upload.wikimedia.org/wikipedia/en/9/9f/Wake_Up_Sid.jpg",
                "https://www.youtube.com/embed/Ngimy3GpHS0");

        add("Queen", "Comedy Drama", "Vikas Bahl", 2014, 8.1, "Hindi", "Inspirational",
                "A young woman discovers confidence and independence after heartbreak.",
                "https://upload.wikimedia.org/wikipedia/en/4/45/QueenMoviePoster7thMarch.jpg",
                "https://www.youtube.com/embed/KGC6vl3lzf0");

        add("Drishyam 2", "Crime Thriller", "Abhishek Pathak", 2022, 8.2, "Hindi", "Suspense",
                "A family faces a reopened investigation from the past.",
                "https://upload.wikimedia.org/wikipedia/en/9/9e/Drishyam_2_2022_film_poster.jpg",
                "https://www.youtube.com/embed/cxA2y9Tgl7o");

        add("Andhadhun", "Crime Thriller", "Sriram Raghavan", 2018, 8.2, "Hindi", "Suspense",
                "A blind pianist becomes involved in a mysterious murder case.",
                "https://upload.wikimedia.org/wikipedia/en/4/47/Andhadhun_poster.jpg",
                "https://www.youtube.com/embed/2iVYI99VGaw");

        add("Gully Boy", "Musical Drama", "Zoya Akhtar", 2019, 7.9, "Hindi", "Inspirational",
                "A street rapper rises from Mumbai's underground music scene.",
                "https://upload.wikimedia.org/wikipedia/en/0/07/Gully_Boy_poster.jpg",
                "https://www.youtube.com/embed/JfbxcD6biOk");

        add("Inception", "Sci-Fi Thriller", "Christopher Nolan", 2010, 8.8, "English", "Mind Bending",
                "A thief enters dreams to steal and plant ideas.",
                "https://upload.wikimedia.org/wikipedia/en/7/7f/Inception_ver3.jpg",
                "https://www.youtube.com/embed/YoHD9XEInc0");

        add("Interstellar", "Sci-Fi Drama", "Christopher Nolan", 2014, 8.7, "English", "Emotional",
                "Astronauts travel through space to save humanity.",
                "https://upload.wikimedia.org/wikipedia/en/b/bc/Interstellar_film_poster.jpg",
                "https://www.youtube.com/embed/zSWdZVtXT7E");

        add("The Dark Knight", "Action Crime", "Christopher Nolan", 2008, 9.0, "English", "Action",
                "Batman faces the Joker, a criminal mastermind.",
                "https://upload.wikimedia.org/wikipedia/en/8/8a/Dark_Knight.jpg",
                "https://www.youtube.com/embed/EXeTwQWrcwY");

        add("The Shawshank Redemption", "Drama", "Frank Darabont", 1994, 9.3, "English", "Inspirational",
                "A wrongly convicted man keeps hope alive inside prison.",
                "https://upload.wikimedia.org/wikipedia/en/8/81/ShawshankRedemptionMoviePoster.jpg",
                "https://www.youtube.com/embed/6hB3S9bIaco");

        add("Forrest Gump", "Drama Romance", "Robert Zemeckis", 1994, 8.8, "English", "Feel Good",
                "A simple man experiences extraordinary moments in history.",
                "https://upload.wikimedia.org/wikipedia/en/6/67/Forrest_Gump_poster.jpg",
                "https://www.youtube.com/embed/bLvqoHBptjg");

        add("Titanic", "Romance Drama", "James Cameron", 1997, 7.9, "English", "Romantic",
                "A love story unfolds during the tragic voyage of Titanic.",
                "https://upload.wikimedia.org/wikipedia/en/2/22/Titanic_poster.jpg",
                "https://www.youtube.com/embed/kVrqfYjkTdQ");

        add("Avatar", "Sci-Fi Adventure", "James Cameron", 2009, 7.9, "English", "Adventure",
                "A marine explores Pandora and becomes part of its world.",
                "https://upload.wikimedia.org/wikipedia/en/b/b0/Avatar-Teaser-Poster.jpg",
                "https://www.youtube.com/embed/5PSNL1qE6VY");

        add("Avengers Endgame", "Action Sci-Fi", "Russo Brothers", 2019, 8.4, "English", "Action",
                "The Avengers unite for one final battle against Thanos.",
                "https://upload.wikimedia.org/wikipedia/en/0/0d/Avengers_Endgame_poster.jpg",
                "https://www.youtube.com/embed/TcMBFSGVi1c");

        add("Iron Man", "Action Sci-Fi", "Jon Favreau", 2008, 7.9, "English", "Action",
                "Tony Stark becomes the armored superhero Iron Man.",
                "https://upload.wikimedia.org/wikipedia/en/7/70/Ironmanposter.JPG",
                "https://www.youtube.com/embed/8ugaeA-nMTc");

        add("Spider-Man No Way Home", "Action Adventure", "Jon Watts", 2021, 8.2, "English", "Action",
                "Spider-Man faces multiverse villains after a spell goes wrong.",
                "https://upload.wikimedia.org/wikipedia/en/0/00/Spider-Man_No_Way_Home_poster.jpg",
                "https://www.youtube.com/embed/JfVOs4VSpmA");

        add("The Conjuring", "Horror", "James Wan", 2013, 7.5, "English", "Scary",
                "Paranormal investigators help a haunted family.",
                "https://upload.wikimedia.org/wikipedia/en/1/1f/Conjuring_poster.jpg",
                "https://www.youtube.com/embed/k10ETZ41q5o");

        add("A Quiet Place", "Horror Thriller", "John Krasinski", 2018, 7.5, "English", "Suspense",
                "A family survives silently from sound-hunting creatures.",
                "https://upload.wikimedia.org/wikipedia/en/a/a0/A_Quiet_Place_film_poster.png",
                "https://www.youtube.com/embed/WR7cc5t7tv8");

        add("Joker", "Crime Drama", "Todd Phillips", 2019, 8.4, "English", "Dark",
                "A troubled comedian slowly transforms into Joker.",
                "https://upload.wikimedia.org/wikipedia/en/e/e1/Joker_%282019_film%29_poster.jpg",
                "https://www.youtube.com/embed/zAGVQLHvwOY");

        add("Oppenheimer", "Biographical Drama", "Christopher Nolan", 2023, 8.3, "English", "Serious",
                "The story of J. Robert Oppenheimer and the atomic bomb.",
                "https://upload.wikimedia.org/wikipedia/en/4/4a/Oppenheimer_%28film%29.jpg",
                "https://www.youtube.com/embed/uYPbbksJxIg");

        add("The Social Network", "Biographical Drama", "David Fincher", 2010, 7.8, "English", "Inspirational",
                "The story behind the creation of Facebook.",
                "https://upload.wikimedia.org/wikipedia/en/8/8c/The_Social_Network_film_poster.png",
                "https://www.youtube.com/embed/lB95KLmpLR4");

        add("Fight Club", "Drama Thriller", "David Fincher", 1999, 8.8, "English", "Mind Bending",
                "An office worker and a soap maker form an underground fight club.",
                "https://upload.wikimedia.org/wikipedia/en/f/fc/Fight_Club_poster.jpg",
                "https://www.youtube.com/embed/qtRKdVHc-cE");

        add("The Matrix", "Sci-Fi Action", "The Wachowskis", 1999, 8.7, "English", "Mind Bending",
                "A hacker discovers that reality is a simulated world.",
                "https://upload.wikimedia.org/wikipedia/en/c/c1/The_Matrix_Poster.jpg",
                "https://www.youtube.com/embed/vKQi3bBA1y8");

        add("La La Land", "Musical Romance", "Damien Chazelle", 2016, 8.0, "English", "Romantic",
                "A musician and an actress chase dreams and love in Los Angeles.",
                "https://upload.wikimedia.org/wikipedia/en/a/ab/La_La_Land_%28film%29.png",
                "https://www.youtube.com/embed/0pdqf4P9MB8");

        add("RRR", "Action Drama", "S. S. Rajamouli", 2022, 7.8, "Telugu", "Action",
                "Two revolutionaries fight against British rule.",
                "https://upload.wikimedia.org/wikipedia/en/d/d7/RRR_Poster.jpg",
                "https://www.youtube.com/embed/NgBoMJy386M");

        add("Baahubali", "Action Fantasy", "S. S. Rajamouli", 2015, 8.0, "Telugu", "Epic",
                "A young man discovers his royal destiny.",
                "https://upload.wikimedia.org/wikipedia/en/5/5f/Baahubali_The_Beginning_poster.jpg",
                "https://www.youtube.com/embed/sOEg_YZQsTI");

        add("Baahubali 2", "Action Fantasy", "S. S. Rajamouli", 2017, 8.2, "Telugu", "Epic",
                "The powerful continuation of Baahubali's story.",
                "https://upload.wikimedia.org/wikipedia/en/f/f9/Baahubali_the_Conclusion.jpg",
                "https://www.youtube.com/embed/G62HrubdD6o");

        add("Pushpa", "Action Drama", "Sukumar", 2021, 7.6, "Telugu", "Action",
                "A laborer rises in the red sandalwood smuggling world.",
                "https://upload.wikimedia.org/wikipedia/en/7/75/Pushpa_-_The_Rise_%282021_film%29.jpg",
                "https://www.youtube.com/embed/pKctjlxbFDQ");

        add("Arjun Reddy", "Romantic Drama", "Sandeep Reddy Vanga", 2017, 8.0, "Telugu", "Emotional",
                "A surgeon struggles with heartbreak and self-destruction.",
                "https://upload.wikimedia.org/wikipedia/en/4/46/Arjun_Reddy.jpg",
                "https://www.youtube.com/embed/aozErj9NqeE");

        add("KGF Chapter 1", "Action Drama", "Prashanth Neel", 2018, 8.2, "Kannada", "Action",
                "A young man rises from poverty to power.",
                "https://upload.wikimedia.org/wikipedia/en/6/6e/K.G.F_Chapter_1_poster.jpg",
                "https://www.youtube.com/embed/-KfsY-qwBS0");

        add("KGF Chapter 2", "Action Drama", "Prashanth Neel", 2022, 8.3, "Kannada", "Action",
                "Rocky becomes more powerful while facing dangerous enemies.",
                "https://upload.wikimedia.org/wikipedia/en/d/d0/K.G.F_Chapter_2.jpg",
                "https://www.youtube.com/embed/JKa05nyUmuQ");

        add("Kantara", "Action Thriller", "Rishab Shetty", 2022, 8.2, "Kannada", "Thriller",
                "A village conflict connects with tradition, faith and justice.",
                "https://upload.wikimedia.org/wikipedia/en/8/84/Kantara_poster.jpeg",
                "https://www.youtube.com/embed/ppYoIoW73PI");

        add("777 Charlie", "Adventure Drama", "Kiranraj K", 2022, 8.7, "Kannada", "Emotional",
                "A lonely man forms a life-changing bond with a dog.",
                "https://upload.wikimedia.org/wikipedia/en/5/5b/777_Charlie_poster.jpeg",
                "https://www.youtube.com/embed/lZR1cy1QOEY");

        add("Vikram", "Action Thriller", "Lokesh Kanagaraj", 2022, 8.3, "Tamil", "Action",
                "A special agent investigates a dangerous drug network.",
                "https://upload.wikimedia.org/wikipedia/en/9/93/Vikram_2022_poster.jpg",
                "https://www.youtube.com/embed/OKBMCL-frPU");

        add("96", "Romance Drama", "C. Prem Kumar", 2018, 8.5, "Tamil", "Romantic",
                "Two school friends meet again after many years.",
                "https://upload.wikimedia.org/wikipedia/en/4/4c/96_film_poster.jpg",
                "https://www.youtube.com/embed/r0synl-lI4I");

        add("Super Deluxe", "Drama Thriller", "Thiagarajan Kumararaja", 2019, 8.2, "Tamil", "Thriller",
                "Multiple stories connect through emotions and unexpected events.",
                "https://upload.wikimedia.org/wikipedia/en/a/a1/Super_Deluxe_film_poster.jpg",
                "https://www.youtube.com/embed/3-Xq_Zz3nPA");

        add("Kaithi", "Action Thriller", "Lokesh Kanagaraj", 2019, 8.4, "Tamil", "Action",
                "A prisoner helps police fight a dangerous drug gang.",
                "https://upload.wikimedia.org/wikipedia/en/7/79/Kaithi_2019_poster.jpg",
                "https://www.youtube.com/embed/g79CvhHaj5I");

        add("Master", "Action Drama", "Lokesh Kanagaraj", 2021, 7.3, "Tamil", "Action",
                "A professor battles a ruthless gangster in a juvenile school.",
                "https://upload.wikimedia.org/wikipedia/en/5/53/Master_2021_poster.jpg",
                "https://www.youtube.com/embed/UTiXQcrLlv4");

        add("Drishyam", "Crime Thriller", "Jeethu Joseph", 2013, 8.3, "Malayalam", "Suspense",
                "A father protects his family using intelligence and planning.",
                "https://upload.wikimedia.org/wikipedia/en/8/8a/Drishyam_2013_film.jpg",
                "https://www.youtube.com/embed/AuuX2j14NBg");

        add("Premam", "Romance Drama", "Alphonse Puthren", 2015, 8.3, "Malayalam", "Romantic",
                "A young man experiences love at different stages of life.",
                "https://upload.wikimedia.org/wikipedia/en/3/32/Monochrome_poster_of_Premam.jpg",
                "https://www.youtube.com/embed/pbgUXHYyq0I");

        add("Bangalore Days", "Comedy Drama", "Anjali Menon", 2014, 8.3, "Malayalam", "Feel Good",
                "Three cousins move to Bangalore and discover life and love.",
                "https://upload.wikimedia.org/wikipedia/en/5/5c/Bangalore_Days_poster.jpg",
                "https://www.youtube.com/embed/uVpHL5g4buY");

        add("Kumbalangi Nights", "Drama", "Madhu C. Narayanan", 2019, 8.5, "Malayalam", "Emotional",
                "Four brothers discover family, love and healing.",
                "https://upload.wikimedia.org/wikipedia/en/2/22/Kumbalangi_Nights_poster.jpg",
                "https://www.youtube.com/embed/3P4BFBSafF0");

        add("Charlie", "Adventure Drama", "Martin Prakkat", 2015, 8.0, "Malayalam", "Feel Good",
                "A woman follows the traces of a mysterious free-spirited man.",
                "https://upload.wikimedia.org/wikipedia/en/9/9e/Charlie_2015-Malayalam_film_poster.jpg",
                "https://www.youtube.com/embed/aA5v9j8j6EQ");
    }

    private void add(String title, String genre, String director, int releaseYear,
                     double rating, String language, String mood,
                     String description, String imageUrl, String trailerUrl) {

        movieRepository.save(new Movie(
                title,
                genre,
                director,
                releaseYear,
                rating,
                language,
                mood,
                description,
                imageUrl,
                trailerUrl
        ));
    }
}