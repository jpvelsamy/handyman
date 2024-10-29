package in.handyman.raven.lib.model.triton;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ConsumerProcessApiStatus {

    COMPLETED("COMPLETED"), FAILED("FAILED"), ABSENT("ABSENT");
    private final String statusDescription;

}
