package BusinessLogic;

import Model.Server;
import Model.Task;

import java.util.ArrayList;
import java.util.List;

public class Scheduler {
    private List<Server> servers;
    private int maxNoServers;
    private int maxTasksPerServer;
    private Strategy strategy;
    public Scheduler(int maxNoServers, int maxTasksPerServer) {
        servers = new ArrayList<Server>();
        this.maxNoServers = maxNoServers;
        this.maxTasksPerServer = maxTasksPerServer;
        for(int i=0;i<maxNoServers;i++)
        {
            Server server = new Server();
            servers.add(server);
            Thread thread = new Thread(server);
            thread.start();//?
        }
    }
    public List<Server> getServers() {
        return servers;
    }
    public void setServers(List<Server> servers) {
        this.servers = servers;
    }
    public int getMaxNoServers() {
        return maxNoServers;
    }
    public void setMaxNoServers(int maxNoServers) {
        this.maxNoServers = maxNoServers;
    }
    public int getMaxTasksPerServer() {
        return maxTasksPerServer;
    }
    public void setMaxTasksPerServer(int maxTasksPerServer) {
        this.maxTasksPerServer = maxTasksPerServer;
    }
    public Strategy getStrategy() {
        return strategy;
    }
    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
    public void changeStrategy(SelectionPolicy policy) {
        if(policy==SelectionPolicy.SHORTEST_QUEUE)
        {
            strategy=new ShortestQueueStrategy();
        }
        if(policy==SelectionPolicy.SHORTEST_TIME)
        {
            strategy=new TimeStrategy();
        }
    }
    public void dispatchTask(Task task) {
        if(strategy!=null)
            strategy.addTask(servers,task);
    }

}
