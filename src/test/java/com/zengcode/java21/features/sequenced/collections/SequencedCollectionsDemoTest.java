package com.zengcode.java21.features.sequenced.collections;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SequencedCollectionsDemoTest {
    @Test
    void headTailDemo_should_mutate_head_and_tail_and_reflect() {
        List<String> names = SequencedCollectionsDemo.headTailDemo();
        assertEquals("HEAD", names.getFirst());
        assertEquals("TAIL", names.getLast());
    }

    @Test
    void headTailDemo_should_mutate_head_and_tail_and_reflect_in_reversed_view() {
        List<String> names = SequencedCollectionsDemo.headTailDemo2();
        assertEquals("NEW_ONE", names.getFirst());
        assertEquals("TAIL", names.getLast());
    }

    @Test
    void firstLast_should_return_head_and_tail() {
        String out = SequencedCollectionsDemo.firstLast(new ArrayList<>(List.of("X","Y","Z")));
        assertEquals("X:Z", out);
    }

    @Test
    void firstLast_should_return_reverse_head_and_tail() {
        String out = SequencedCollectionsDemo.reverseFirstLast(new ArrayList<>(List.of("X","Y","Z")));
        assertEquals("Z:X", out);
    }
}