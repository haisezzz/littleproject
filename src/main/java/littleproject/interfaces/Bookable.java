package littleproject.interfaces;

import littleproject.classes.Member;
import littleproject.exceptions.ActivityFullException;

public interface Bookable {
    boolean bookMember(Member member) throws ActivityFullException;
    boolean cancelMember(Member member);
}