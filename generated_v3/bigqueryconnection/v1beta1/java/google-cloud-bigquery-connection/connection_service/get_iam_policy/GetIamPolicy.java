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

package com.google.cloud.bigquery.connection.v1beta1;

// [START bigqueryconnection_v1beta1_connectionservice_iampolicy_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.iam.v1.GetIamPolicyRequest;
import com.google.iam.v1.Policy;
import java.io.IOException;

public class GetIamPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String connectionId = "example-connection_id";
    getIamPolicy(projectId, locationId, connectionId);
  }

  public static void getIamPolicy(String projectId, String locationId, String connectionId)
      throws Exception {
    try (ConnectionServiceClient client = ConnectionServiceClient.create()) {
      String resource = ConnectionName.of(projectId, locationId, connectionId).toString();
      GetIamPolicyRequest request = GetIamPolicyRequest.newBuilder().setResource(resource).build();

      Policy policy = client.getIamPolicy(request);

      System.out.println("IAM policy retrieved successfully for: " + resource);
      System.out.println("Policy version: " + policy.getVersion());
      System.out.println("Bindings count: " + policy.getBindingsCount());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetIamPolicy request failed for connection "
              + connectionId
              + " in location "
              + locationId
              + " for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END bigqueryconnection_v1beta1_connectionservice_iampolicy_get]