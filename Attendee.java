/* This class file will represent a person attending the Event
  * Consider the company or organizxation they belong to
  * Consider Name, Table, Seat Number and other data that may be populated
  * during the data load itself, or during the method that places people at their seats.
  */

// Attendee.java     Date: 12/1/2026
// @Author niujas

public class Attendee {
 String name;
 int coId;
 int seatId;
 public Attendee(String attendName, int attendCoId, int attendSeatId) {
  name = attendName;
  coId = attendCoId;
  seatId = attendSeatId;
 }
public String toString() {
        return name+" (coId "+coId+"): "+seatId;
    }
}
