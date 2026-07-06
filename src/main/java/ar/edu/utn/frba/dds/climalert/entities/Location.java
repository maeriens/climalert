package ar.edu.utn.frba.dds.climalert.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Location {
    private String name;
    private String region;
    private String country;
    private Double localtime_epoch;
}