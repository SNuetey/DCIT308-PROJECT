package com.nkwa.queue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import com.nkwa.model.Receipt;

public class ReceiptQueue {
    private Deque<Receipt> uploadQueue = new ArrayDeque<>(); // queue behavior
    private Deque<Receipt> reviewStack = new ArrayDeque<>(); // stack behavior (LIFO review)

    public void enqueueUpload(Receipt r){ uploadQueue.addLast(r); }
    public Receipt dequeueUpload(){ return uploadQueue.pollFirst(); }
    public int uploadSize(){ return uploadQueue.size(); }

    public void pushToReview(Receipt r){ reviewStack.push(r); }
    public Receipt popFromReview(){ return reviewStack.poll(); }
    public int reviewSize(){ return reviewStack.size(); }

    public List<Receipt> snapshotQueue(){
        return new ArrayList<>(uploadQueue);
    }
    public List<Receipt> snapshotStack(){
        return new ArrayList<>(reviewStack);
    }
}
