package se.yrgo.services.calls;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.yrgo.domain.Action;
import se.yrgo.domain.Call;
import se.yrgo.services.customers.CustomerNotFoundException;
import se.yrgo.services.customers.CustomerManagementService;
import se.yrgo.services.diary.DiaryManagementService;
import java.util.ArrayList;


@Service
@Transactional
public class CallHandlingServiceImpl implements CallHandlingService {

    private CustomerManagementService customerService;
    private DiaryManagementService diaryService;

    @Autowired
    public CallHandlingServiceImpl(CustomerManagementService customerService,
                                   DiaryManagementService diaryService) {
        this.customerService = customerService;
        this.diaryService = diaryService;
    }

    @Override
    public void recordCall(String customerId, Call newCall, Collection<Action> actions)
            throws CustomerNotFoundException {
        customerService.recordCall(customerId, newCall);

        for (Action a : actions) {
            diaryService.recordAction(a);
        }
    }

}
