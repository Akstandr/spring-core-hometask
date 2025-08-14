package dev.learning.processor;

import javax.swing.plaf.PanelUI;

public interface OperationsProcessor {
    public void executeOperation();
    public OperationType getOperationType();
}
