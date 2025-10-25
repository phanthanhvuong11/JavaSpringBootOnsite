package com.example.batch;
import com.example.model.User;
import com.example.service.UserService;
import org.springframework.batch.core.*;
import org.springframework.batch.core.configuration.annotation.*;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.file.*;
import org.springframework.batch.item.file.mapping.*;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.context.annotation.*;
import org.springframework.core.io.FileSystemResource;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableBatchProcessing
@EnableScheduling
public class UserBatchConfig {

  private final JobRepository repo;
  private final PlatformTransactionManager tx;
  private final UserService service;
  public UserBatchConfig(JobRepository repo, PlatformTransactionManager tx, UserService service){
    this.repo=repo; this.tx=tx; this.service=service;
  }

  @Bean
  public FlatFileItemReader<User> reader(){
    var reader = new FlatFileItemReader<User>();
    reader.setResource(new FileSystemResource("import/users.csv"));
    reader.setLinesToSkip(1);
    var tokenizer = new DelimitedLineTokenizer();
    tokenizer.setNames("name","email","department");
    var mapper = new DefaultLineMapper<User>();
    mapper.setLineTokenizer(tokenizer);
    mapper.setFieldSetMapper(f -> {
      User u = new User();
      u.setName(f.readString(0));
      u.setEmail(f.readString(1));
      u.setDepartment(f.readString(2));
      return u;
    });
    reader.setLineMapper(mapper);
    return reader;
  }

  @Bean
  public Step step(JobRepository repo, PlatformTransactionManager tx){
    return new StepBuilder("importUsers", repo)
      .<User,User>chunk(5, tx)
      .reader(reader())
      .processor(item -> item) 
      .writer(items -> items.forEach(service::create))
      .build();
  }

  @Bean
  public Job job(JobRepository repo, Step step){
    return new JobBuilder("importUsersJob", repo).start(step).build();
  }

  @Scheduled(cron="0 0 1 * * *")
  public void runJob(JobLauncher launcher, Job job) throws Exception {
    launcher.run(job, new JobParametersBuilder().addLong("time",System.currentTimeMillis()).toJobParameters());
  }
}