/* This class file will represent a person attending the Event
  * Consider the company or organizxation they belong to
  * Consider Name, Table, Seat Number and other data that may be populated
  * during the data load itself, or during the method that places people at their seats.
  */

// Attendee.java     Date: 12/1/2026
// @Author niujas

public class Attendee {
 string name;
 int coId;
 int seatId;
 public Attendee(String name, int coID, int seat ID) {
  name = attendName;
  coID = attendCoId;
  seatID = attendSeatId;
 }
public String toString()
    {
        return name+" (coId "+coId+"): "+seatId;
    }

    public static void main(String[] args)
    {
        Attendee aa = new Attendee("AA", 1, 1);
        System.out.println(aa);
    }
}
