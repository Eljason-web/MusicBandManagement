package org.example.commands;

import org.example.managers.CollectionManager;

public class InsertNullElement implements Commands{
    private final CollectionManager manager;

    public InsertNullElement(CollectionManager manager) {
        this.manager = manager;
    }

    @Override
    public void execute() {

    }

    @Override
    public void execute(String arg) {
        try {
            int id = Integer.parseInt(arg);
        }

    }
}
