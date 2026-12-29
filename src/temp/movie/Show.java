package temp.movie;

public class Show {
    private String startTime;
    private String movieName;
    private String showId;

    public Show(String movieName, String showId, String startTime) {
        this.movieName = movieName;
        this.showId = showId;
        this.startTime = startTime;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getShowId() {
        return showId;
    }

    public void setShowId(String showId) {
        this.showId = showId;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }
}
