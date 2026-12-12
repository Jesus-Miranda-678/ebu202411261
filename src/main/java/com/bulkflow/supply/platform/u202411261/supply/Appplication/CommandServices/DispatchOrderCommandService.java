package com.bulkflow.supply.platform.u202411261.supply.Appplication.CommandServices;

import com.bulkflow.supply.platform.u202411261.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u202411261.shared.application.result.Result;
import com.bulkflow.supply.platform.u202411261.supply.Appplication.Commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.Aggregates.DispatchOrder;

public interface DispatchOrderCommandService {

    Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command);
}
