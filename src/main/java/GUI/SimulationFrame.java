package GUI;
import BusinessLogic.SelectionPolicy;
import BusinessLogic.SimulationManager;
import Model.Server;
import Model.Task;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class SimulationFrame extends JFrame {
    private JComboBox<SelectionPolicy> strategyCombo;
    private JSpinner clientsSpinner;
    private JSpinner queuesSpinner;
    private JSpinner timeSpinner;
    private JSpinner maxProcessingTimeSpinner;
    private JSpinner minProcessingTimeSpinner;
    private JSpinner maxArrivalTimeSpinner;
    private JSpinner minArrivalTimeSpinner;
    private JButton startButton;
    private JPanel simulationPanel;

    public SimulationFrame() {
        setTitle("Queue Simulation Settings");
        setSize(1000, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel settingsPanel = new JPanel(new GridLayout(8, 2, 5, 5));

        strategyCombo = new JComboBox<>(new SelectionPolicy[]{SelectionPolicy.SHORTEST_TIME, SelectionPolicy.SHORTEST_QUEUE});
        clientsSpinner = new JSpinner(new SpinnerNumberModel(10, 1, 1000, 1));
        queuesSpinner = new JSpinner(new SpinnerNumberModel(2, 1, 20, 1));
        timeSpinner = new JSpinner(new SpinnerNumberModel(30, 1, 500, 1));
        maxProcessingTimeSpinner = new JSpinner(new SpinnerNumberModel(5, 1, 500, 1));
        minProcessingTimeSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 500, 1));
        maxArrivalTimeSpinner = new JSpinner(new SpinnerNumberModel(4, 1, 500, 1));
        minArrivalTimeSpinner = new JSpinner(new SpinnerNumberModel(2, 1, 500, 1));
        startButton = new JButton("Start Simulation");


        settingsPanel.add(new JLabel("Strategy:"));
        settingsPanel.add(strategyCombo);
        settingsPanel.add(new JLabel("Number of Clients:"));
        settingsPanel.add(clientsSpinner);
        settingsPanel.add(new JLabel("Number of Queues:"));
        settingsPanel.add(queuesSpinner);
        settingsPanel.add(new JLabel("Simulation Time:"));
        settingsPanel.add(timeSpinner);
        settingsPanel.add(new JLabel("Max Processing Time:"));
        settingsPanel.add(maxProcessingTimeSpinner);
        settingsPanel.add(new JLabel("Min Processing Time:"));
        settingsPanel.add(minProcessingTimeSpinner);
        settingsPanel.add(new JLabel("Max Arrival Time:"));
        settingsPanel.add(maxArrivalTimeSpinner);
        settingsPanel.add(new JLabel("Min Arrival Time:"));
        settingsPanel.add(minArrivalTimeSpinner);

        simulationPanel = new JPanel();
        simulationPanel.setBackground(Color.WHITE);
        simulationPanel.setPreferredSize(new Dimension(400, 300));

        add(settingsPanel, BorderLayout.NORTH);
        add(startButton, BorderLayout.SOUTH);
        add(simulationPanel, BorderLayout.CENTER);

    }

   public void startSimulation(ActionEvent e) {

            SelectionPolicy strategy = (SelectionPolicy) strategyCombo.getSelectedItem();
            int clients = (Integer) clientsSpinner.getValue();
            int queues = (Integer) queuesSpinner.getValue();
            int time = (Integer) timeSpinner.getValue();
            int maxProcessingTime = (Integer) maxProcessingTimeSpinner.getValue();
            int minProcessingTime = (Integer) minProcessingTimeSpinner.getValue();
            int maxArrivalTime = (Integer) maxArrivalTimeSpinner.getValue();
            int minArrivalTime = (Integer) minArrivalTimeSpinner.getValue();

            JOptionPane.showMessageDialog(this,
                    "Simulation started with:\n" +
                            "Strategy: " + strategy + "\n" +
                            "Clients: " + clients + "\n" +
                            "Queues: " + queues + "\n" +
                            "Time: " + time+"\n"+
                            "Max Processing Time: "+maxProcessingTime+"\n"+
                            "Min Processing Time: "+minProcessingTime+"\n"+
                            "Max Arrival Time: "+maxArrivalTime+"\n"+
                            "Min Arrival Time: "+minArrivalTime+"\n",
                    "Simulation Settings", JOptionPane.INFORMATION_MESSAGE);



    }
    public void updateSimulationPanel(java.util.List<Server> servers, ArrayList<Task> waitingTasks, int currentTime) {
        simulationPanel.removeAll();
        simulationPanel.setLayout(new BorderLayout());
        JLabel timeLabel = new JLabel("Simulation time: "+currentTime+"/"+timeSpinner.getValue());

        simulationPanel.add(timeLabel, BorderLayout.NORTH);

        JPanel serversPanel = new JPanel();
        serversPanel.setLayout(new GridLayout(servers.size(), 1, 10, 10));
        int i=1;
        for (Server server : servers) {
            JPanel serverPanel = new JPanel();
            serverPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
            serverPanel.setBackground(Color.LIGHT_GRAY);
            serverPanel.setBorder(BorderFactory.createTitledBorder("Queue "+i ));

            for (Task task : server.getTasks()) {
                JPanel taskSquare=createTaskPanel(task);
                serverPanel.add(taskSquare);
            }
            serversPanel.add(serverPanel);
            i++;
        }

        JPanel waitingQueuePanel = new JPanel();
        waitingQueuePanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        waitingQueuePanel.setBackground(Color.LIGHT_GRAY);
        waitingQueuePanel.setBorder(BorderFactory.createTitledBorder("Waiting Queue"));

        for (Task task : waitingTasks) {
            JPanel taskSquare = createTaskPanel(task);
            waitingQueuePanel.add(taskSquare);
        }
        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.add(serversPanel, BorderLayout.CENTER);
        mainContent.add(waitingQueuePanel, BorderLayout.SOUTH);
        simulationPanel.add(mainContent, BorderLayout.CENTER);

        simulationPanel.revalidate();
        simulationPanel.repaint();
    }

    private JPanel createTaskPanel(Task task) {
        JPanel taskSquare = new JPanel();
        taskSquare.setPreferredSize(new Dimension(50, 50));
        taskSquare.setBackground(Color.GREEN);
        taskSquare.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        taskSquare.setToolTipText("Task " + task.getID());

        taskSquare.setBorder(BorderFactory.createEmptyBorder());
        taskSquare.setLayout(new BorderLayout());
        JLabel label = new JLabel(task.toString());
        label.setForeground(Color.WHITE);
        taskSquare.add(label, BorderLayout.CENTER);
        return taskSquare;
    }

    public SelectionPolicy getSelectedStrategy() {
        return (SelectionPolicy) strategyCombo.getSelectedItem();
    }

    public int getClientCount() {
        return (Integer) clientsSpinner.getValue();
    }

    public int getQueueCount() {
        return (Integer) queuesSpinner.getValue();
    }

    public int getSimulationTime() {
        return (Integer) timeSpinner.getValue();
    }
    public int getMaxProcessingTime() {
        return (Integer) maxProcessingTimeSpinner.getValue();
    }
    public int getMinProcessingTime() {
        return (Integer) minProcessingTimeSpinner.getValue();
    }
    public int getMaxArrivalTime() {
        return (Integer) maxArrivalTimeSpinner.getValue();
    }
    public int getMinArrivalTime() {
        return (Integer) minArrivalTimeSpinner.getValue();
    }
    public JButton getStartButton() {
        return startButton;
    }
}