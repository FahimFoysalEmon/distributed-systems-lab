package lab.distributedsystems.virtualthreads;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/threads")
@RequiredArgsConstructor
public class VirtualThreadController {

    private final ThreadTestService threadTestService;

    @GetMapping("/test")
    public String test() throws InterruptedException {
        return threadTestService.process();
    }


    @GetMapping("/virtual")
    public String testVirtualThread() throws Exception {
        return threadTestService.runVirtualThread();
    }
}
