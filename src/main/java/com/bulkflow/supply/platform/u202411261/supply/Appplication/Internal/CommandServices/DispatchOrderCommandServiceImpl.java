package com.bulkflow.supply.platform.u202411261.supply.Appplication.Internal.CommandServices;


import com.bulkflow.supply.platform.u202411261.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.u202411261.shared.application.result.Result;
import com.bulkflow.supply.platform.u202411261.supply.Appplication.CommandServices.DispatchOrderCommandService;
import com.bulkflow.supply.platform.u202411261.supply.Appplication.Commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.u202411261.supply.Domian.Model.Aggregates.DispatchOrder;
import com.bulkflow.supply.platform.u202411261.supply.Domian.repositories.DispatchOrderRepository;
import org.springframework.stereotype.Service;

@Service
public class DispatchOrderCommandServiceImpl implements DispatchOrderCommandService
{
    private final DispatchOrderRepository dispatchOrderRepository;

    public DispatchOrderCommandServiceImpl(DispatchOrderRepository dispatchOrderRepository) {
        this.dispatchOrderRepository = dispatchOrderRepository;
    }
    @Override
    public Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command) {
        try {

            var dispatchOrder = new DispatchOrder(
                    command.SiloId(),
                    command.quantity(),
                    command.unit(),
                    command.dispatchStatus()
            );
            var saveddispatchOrder = dispatchOrderRepository.save(dispatchOrder);
            return Result.success(saveddispatchOrder);
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("dispatchOrder", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected(
                    "dispatchOrder creation",
                    e.getMessage()));
        }
    }
}
