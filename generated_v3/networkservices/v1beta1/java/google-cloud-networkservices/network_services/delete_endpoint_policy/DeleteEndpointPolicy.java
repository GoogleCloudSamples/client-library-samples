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

package com.google.cloud.networkservices.v1beta1;

// [START networkservices_v1beta1_networkservices_endpointpolicy_delete]
import com.google.cloud.networkservices.v1beta1.EndpointPolicyName;
import com.google.cloud.networkservices.v1beta1.NetworkServicesClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteEndpointPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String endpointPolicyId = "example-endpoint-policy-id";
    String locationId = "global";
    deleteEndpointPolicy(projectId, endpointPolicyId, locationId);
  }

  public static void deleteEndpointPolicy(
      String projectId, String endpointPolicyId, String locationId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String name = EndpointPolicyName.of(projectId, locationId, endpointPolicyId).toString();
      client.deleteEndpointPolicyAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted endpoint policy: " + name);
    }
  }
}
// [END networkservices_v1beta1_networkservices_endpointpolicy_delete]