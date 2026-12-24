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

package com.google.cloud.talent.v4;

// [START jobs_v4_completion_complete_query]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.talent.v4.CompleteQueryRequest;
import com.google.cloud.talent.v4.CompleteQueryResponse;
import com.google.cloud.talent.v4.CompletionClient;
import com.google.cloud.talent.v4.TenantName;
import java.io.IOException;

public class CompleteQuery {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String tenantId = "example-tenant_id";
    completeQuery(projectId, tenantId);
  }

  public static void completeQuery(String projectId, String tenantId) throws Exception {
    try (CompletionClient client = CompletionClient.create()) {
      String query = "goog";
      String tenant = TenantName.of(projectId, tenantId).toString();
      int pageSize = 5;

      CompleteQueryRequest request =
          CompleteQueryRequest.newBuilder()
              .setTenant(tenant)
              .setQuery(query)
              .setPageSize(pageSize)
              .build();

      CompleteQueryResponse response = client.completeQuery(request);
      for (CompleteQueryResponse.CompletionResult result : response.getCompletionResultsList()) {
        System.out.println("Suggestion: " + result.getSuggestion());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: CompleteQuery request failed for tenant "
              + tenantId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END jobs_v4_completion_complete_query]