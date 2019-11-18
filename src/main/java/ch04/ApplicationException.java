package ch04;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ApplicationException extends Exception {

    private int errorNumber;
    private String message;

}
