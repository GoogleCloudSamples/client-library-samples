// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.talent.v4beta1;

// [START jobs_v4beta1_completion_complete_query]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.talent.v4beta1.CompleteQueryRequest;
import com.google.cloud.talent.v4beta1.CompleteQueryResponse;
import com.google.cloud.talent.v4beta1.CompletionClient;
import com.google.cloud.talent.v4beta1.TenantName;
import java.io.IOException;

public class CompleteQuery {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    completeQuery(projectId, tenantId);
  }

  public static void completeQuery(String projectId, String tenantId) throws Exception {
    try (CompletionClient client = CompletionClient.create()) {
      int pageSize = 5;
      String parent = TenantName.of(projectId, tenantId).toString();
      String query = "eng";

      CompleteQueryRequest request =
          CompleteQueryRequest.newBuilder()
              .setParent(parent)
              .setQuery(query)
              .setPageSize(pageSize)
              .addLanguageCodes("en-US")
              .build();

      CompleteQueryResponse response = client.completeQuery(request);

      for (CompleteQueryResponse.CompletionResult result : response.getCompletionResultsList()) {
        System.out.println("Suggestion: " + result.getSuggestion());
        System.out.println("Type: " + result.getType());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the tenant exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CompleteQuery request failed for tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create CompletionClient: " + e.getMessage());
    }
  }
}
// [END jobs_v4beta1_completion_complete_query]