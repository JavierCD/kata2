package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Gender;

import java.util.Map;

public interface SummaryWriter {
    void write(Map<Gender, Long> summary);
}