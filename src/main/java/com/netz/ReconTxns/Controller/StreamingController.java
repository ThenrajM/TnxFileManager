package com.netz.ReconTxns.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Pojo.SimpleStreamingCopy;

@RestController
public class StreamingController {

    @GetMapping("/stream-copy")
    public String streamCopy() {
        String input = "/home/kumar/Desktop/toShare/17-11-2025/inputstream.csv";
        String output = "/home/kumar/Desktop/toShare/17-11-2025/outputstream.csv";

        SimpleStreamingCopy copier = new SimpleStreamingCopy();

        try {
            copier.copy(input, output);
            return "Streaming Copy Completed Successfully!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error Occurred: " + e.getMessage();
        }
    }
}
