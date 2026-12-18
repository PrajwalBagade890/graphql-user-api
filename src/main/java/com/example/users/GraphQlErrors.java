package com.example.users;
import graphql.GraphQLError;
import graphql.schema.DataFetchingEnvironment;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.graphql.execution.ErrorType;
import org.springframework.stereotype.Component;
@Component
public class GraphQlErrors extends DataFetcherExceptionResolverAdapter {
 @Override protected GraphQLError resolveToSingleError(Throwable ex,DataFetchingEnvironment env){
  if(ex instanceof IllegalArgumentException) return GraphQLError.newError().message(ex.getMessage()).errorType(ErrorType.BAD_REQUEST).path(env.getExecutionStepInfo().getPath()).location(env.getField().getSourceLocation()).build();
  return null;
 }
}
