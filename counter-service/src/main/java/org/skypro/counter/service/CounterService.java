package org.skypro.counter.service;

import org.springframework.stereotype.Service;

/**
 * аннотация @Service говорит Spring о том, что этот класс нужно взять на контроль,
 * создать его объект и подложить туда, где запросят.
 */
@Service
public class CounterService {
    private  int count;

    public void countdown() {
        this.count++;
    }

    public int getCount() {
        return this.count;
    }
}
