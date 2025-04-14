package BusinessLogic;

import GUI.SimulationFrame;
import Model.Server;
import Model.Task;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;

public class SimulationManager implements Runnable {
    public int timeLimit=10;
    public int maxProcessingTime=4;
    public int minProcessingTime=2;
    public int maxArrivalTime=5;
    public int minArrivalTime=2;
    public int numberOfServers=2;
    public int numberOfClients=4;
    private Scheduler scheduler;
    private SimulationFrame frame;
    private List<Task> generatedTasks;
    public SelectionPolicy selectionPolicy=SelectionPolicy.SHORTEST_TIME;
   /* public SimulationManager() {
        generatedTasks = new ArrayList<>();
        scheduler=new Scheduler(numberOfServers,numberOfClients);
        scheduler.changeStrategy(selectionPolicy);
        frame=new SimulationFrame();
        generatedTasks=new ArrayList<>();
        generateRandomTasks();
    }*/
    public SimulationManager(SimulationFrame frame) {
        this.frame = frame;
        this.timeLimit = frame.getSimulationTime();
        this.numberOfServers = frame.getQueueCount();
        this.numberOfClients = frame.getClientCount();
        this.selectionPolicy = frame.getSelectedStrategy();
        this.maxArrivalTime = frame.getMaxArrivalTime();
        this.minArrivalTime = frame.getMinArrivalTime();
        this.maxProcessingTime = frame.getMaxProcessingTime();
        this.minProcessingTime = frame.getMinProcessingTime();

        this.scheduler = new Scheduler(numberOfServers, numberOfClients);
        scheduler.changeStrategy(selectionPolicy);
        this.generatedTasks = new ArrayList<>();

        generateRandomTasks();
    }
    public void generateRandomTasks()
    {
        Random random=new Random();
        for(int i=1;i<=numberOfClients;i++)
        {
            int processingTime=random.ints(minProcessingTime,maxProcessingTime+1).findFirst().getAsInt();
            int arrivalTime=random.ints(minArrivalTime,maxArrivalTime+1).findFirst().getAsInt();
            Task t=new Task(i,processingTime,arrivalTime);
            generatedTasks.add(t);
        }
        Collections.sort(generatedTasks);
    }

    @Override
    public void run() {
        int currentTime=0;
        System.out.println("Simulation started.");
        Path path = Paths.get("LogOfEvents.txt");
        List<String> lines= new ArrayList<>();

        while(currentTime<=timeLimit)
        {
            System.out.println("\nTime=" + currentTime + ":");
            lines.add("Time=" + currentTime + ":");

            List<Task>removedTasks=new ArrayList<>();
            for(Task t:generatedTasks)
            {
                if(t.getArrivalTime()==currentTime)
                {
                    scheduler.dispatchTask(t);
                    removedTasks.add(t);
                }
            }
            for(Task t:removedTasks)
            {
                generatedTasks.remove(t);
            }
            int i=1;
            int ok=0;
            for(Server server:scheduler.getServers())
            {
                if(server.getWaitingPeriod()!=0) ///verif if queues are empty
                    ok=1;
                System.out.println("Queue "+i+": "+server);
                lines.add("Queue "+i+": "+server);
                i++;
            }
            System.out.println("Waiting queue: ");
            lines.add("Waiting queue: ");
            for(Task t:generatedTasks)
            {
                System.out.print(t+ " ");
                lines.add(t+" ");
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            frame.updateSimulationPanel(this.scheduler.getServers(),new ArrayList<Task>(generatedTasks),currentTime);

            if(ok==0&& generatedTasks.isEmpty())
                break;
            currentTime++;
        }
        System.out.println("\nSimulation finished.");

        try {
                Files.write(path, lines);
        } catch (IOException e) {
            System.err.println("Eroare: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SimulationFrame frame=new SimulationFrame();
        frame.setVisible(true);

            frame.getStartButton().addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try{
                        SimulationManager simManager = new SimulationManager(frame);
                        frame.startSimulation(e);
                        Thread t1 = new Thread(simManager);
                        t1.start();
                    }
                    catch(Exception ex)
                    {
                        JOptionPane.showMessageDialog(frame, "Values are incorrect", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });
    }
}
