package com.karth.moneyManager.Services;


import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.karth.moneyManager.Dto.ExpenseDto;
import com.karth.moneyManager.Entity.ProfileEntity;
import com.karth.moneyManager.Repos.ProfileRepo;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotifyService {

	private final ProfileRepo pr;
	private final ExpenseService es;
	private final EmailService emailservice;
	
	@Value("${moneymanager.frontend.url}")
	private String frontendUrl;
	
    @Scheduled(cron="0 0 22 * * *",zone = "IST")
	public void sendDailyIncomeExpenseRemainder() {
		log.info("Job started:sendDailyIncomeExpenseRemainder");
		List<ProfileEntity> profiles=pr.findAll();
		for(ProfileEntity pr:profiles) {
			String body="Hi "+pr.getFullName()+" ,<br><br>"+
		       "This is a friendly remainder to add your income and expenses for today in MoneyManger"+
			  "<a href="+frontendUrl+"style='display:inline-block;padding:10px 20px;background-color:#4CAF50;color:#fff;border-radius:5px;font-weight:bold;'>Go To Money manager</a>"
			  +"<br> <br> Best Regards, <br> Money Manager Team";
			emailservice.sendEmail(pr.getEmail(),"Daily Remaider: Add your Income and Expenses",body);
		}
		
		log.info("Job Finished");
	}
    @Transactional
    @Scheduled(cron ="0 0 23  * * *",zone = "IST" )
    public void SendDailyExpenseSummary() {
        log.info("Job started: sendDailyExpenseSummary");

        List<ProfileEntity> profiles = pr.findAll();

        for (ProfileEntity profile : profiles) {

            List<ExpenseDto> lists =
                    es.getExpensesUserOnDate(profile.getId(), LocalDate.now());

            if (!lists.isEmpty()) {

                StringBuilder table = new StringBuilder();

                // Table start
                table.append("<table style='border-collapse:collapse;width:100%;font-family:Arial;'>");

                // Header row
                table.append("<tr style='background-color:#4CAF50;color:white;'>")
                     .append("<th style='padding:8px;border:1px solid #ddd;'>Name</th>")
                     .append("<th style='padding:8px;border:1px solid #ddd;'>Amount</th>")
                     .append("<th style='padding:8px;border:1px solid #ddd;'>Category</th>")
                     .append("</tr>");

                // Data rows
                for (ExpenseDto e : lists) {
                    table.append("<tr>")
                         .append("<td style='padding:8px;border:1px solid #ddd;'>")
                         .append(e.getName()).append("</td>")
                         .append("<td style='padding:8px;border:1px solid #ddd;'>")
                         .append(e.getAmount()).append("</td>")
                         .append("<td style='padding:8px;border:1px solid #ddd;'>")
                         .append(e.getCategoryName()).append("</td>")
                         .append("</tr>");
                }

                // Table end
                table.append("</table>");

                // Email body
                String body = "Hi " + profile.getFullName() + ",<br><br>" +
                        "Here is your today's expense summary:<br><br>" +
                        table.toString() +
                        "<br><br>Best Regards,<br>Money Manager Team";

                // Send email
                emailservice.sendEmail(
                        profile.getEmail(),
                        "Daily Expense Summary",
                        body
                );
            }
        }

        log.info("Job finished: sendDailyExpenseSummary");
    }
    	
    
	
	
}
