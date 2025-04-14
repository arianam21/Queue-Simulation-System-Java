package BusinessLogic;

import Model.Server;
import Model.Task;

import java.util.List;

public class TimeStrategy implements Strategy {
    public void addTask(List<Server> servers, Task task)
    {
        if(servers.isEmpty())
            return;
        Server chosenServer = servers.get(0);
        int minWaitingTime= chosenServer.getWaitingPeriod();
        for(Server server : servers)
        {
            if(server.getWaitingPeriod() < minWaitingTime)
            {
                minWaitingTime = server.getWaitingPeriod();
                chosenServer = server;
            }
        }
        chosenServer.addTask(task);
    }
}
