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

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_networksecurity_gatewaysecuritypolicy_delete]
import com.google.cloud.networksecurity.v1.GatewaySecurityPolicyName;
import com.google.cloud.networksecurity.v1.NetworkSecurityClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteGatewaySecurityPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String gatewaySecurityPolicyId = "example-gateway_security_policy_id";
    deleteGatewaySecurityPolicy(projectId, locationId, gatewaySecurityPolicyId);
  }

  public static void deleteGatewaySecurityPolicy(
      String projectId, String locationId, String gatewaySecurityPolicyId) throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String name =
          GatewaySecurityPolicyName.of(projectId, locationId, gatewaySecurityPolicyId).toString();

      client.deleteGatewaySecurityPolicyAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted gateway security policy: " + name);
    }
  }
}
// [END networksecurity_v1_networksecurity_gatewaysecuritypolicy_delete]