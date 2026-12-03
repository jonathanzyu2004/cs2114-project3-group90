import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;

// -------------------------------------------------------------------------
/**
 * Acts the activity object storing the time name date and location
 * 
 * @author Alexander Chai
 * @version 2026.11.12
 */
public class Activity
{
    private String name;
    private String location;
    private LocalDate date;
    private LocalTime time;
    private String description;
    private boolean completed;
    private LocalTime endTime;

    /**
     * Constructs a new Activity
     * 
     * @param name
     *            Activity name
     * @param location
     *            Activity location
     * @param date
     *            Activity date
     * @param time
     *            Activity start time
     * @param description
     *            Activity description
     * @param endTime
     */
    public Activity(
        String name,
        String location,
        LocalDate date,
        LocalTime time,
        String description,
        LocalTime endTime)
    {
        this.name = name;
        this.location = location;
        this.date = date;
        this.time = time;
        this.endTime = endTime;

        if (description == null || description.trim().isEmpty())
        {
            this.description = "No description";
        }
        else
        {
            this.description = description;
        }
        this.completed = false;
    }


    // ----------------------------------------------------------
    /**
     * Return name
     * 
     * @return name
     */
    public String getName()
    {
        return name;
    }


    // ----------------------------------------------------------
    /**
     * Return location
     * 
     * @return location
     */
    public String getLocation()
    {
        return location;
    }


    // ----------------------------------------------------------
    /**
     * Return date
     * 
     * @return date
     */
    public LocalDate getDate()
    {
        return date;
    }


    // ----------------------------------------------------------
    /**
     * Return time
     * 
     * @return time
     */
    public LocalTime getTime()
    {
        return time;
    }


    // ----------------------------------------------------------
    /**
     * Return description
     * 
     * @return description
     */
    public String getDescription()
    {
        return description;
    }


    // ----------------------------------------------------------
    /**
     * Return if completed
     * 
     * @return competed
     */
    public boolean isCompleted()
    {
        return completed;
    }


    // ----------------------------------------------------------
    /**
     * set the name
     * 
     * @param name
     */
    public void setName(String name)
    {
        if (name != null && !name.trim().isEmpty())
        {
            this.name = name;
        }
    }


    // ----------------------------------------------------------
    /**
     * set the location
     * 
     * @param location
     */
    public void setLocation(String location)
    {
        if (location != null)
        {
            this.location = location;
        }
    }


    // ----------------------------------------------------------
    /**
     * set the date
     * 
     * @param date
     */
    public void setDate(LocalDate date)
    {
        if (date != null)
        {
            this.date = date;
        }
    }


    // ----------------------------------------------------------
    /**
     * set the time
     * 
     * @param time
     */
    public void setTime(LocalTime time)
    {
        if (time != null)
        {
            this.time = time;
        }
    }


    // ----------------------------------------------------------
    /**
     * set the description
     * 
     * @param description
     */
    public void setDescription(String description)
    {
        if (description != null)
        {
            this.description = description;
        }
    }


    /**
     * Updates completion status
     * 
     * @return boolean updated completion status
     */
    public boolean setCompleted()
    {
        this.completed = true;
        return this.completed;
    }


    // ----------------------------------------------------------
    /**
     * return end time
     * 
     * @return end time
     */
    public LocalTime getEndTime()
    {
        return endTime;
    }


    // ----------------------------------------------------------
    /**
     * return the duration if it exists
     * 
     * @return duration
     */
    public Duration getDuration()
    {
        if (time == null || endTime == null)
        {
            return Duration.ZERO;
        }

        return Duration.between(time, endTime);
    }


    // ----------------------------------------------------------
    /**
     * check valid time range
     * 
     * @return if time range is valid
     */
    public boolean hasValidTimeRange()
    {
        return time != null && endTime != null && endTime.isAfter(time);
    }


    // ----------------------------------------------------------
    /**
     * change the end time of an activity
     * 
     * @param endTime
     */
    public void setEndTime(LocalTime endTime)
    {
        if (endTime != null)
        {
            this.endTime = endTime;
        }
    }
}
