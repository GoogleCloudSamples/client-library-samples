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

package com.google.cloud.networksecurity.v1beta1;

// [START networksecurity_v1beta1_networksecurity_clienttlspolicy_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networksecurity.v1beta1.ClientTlsPolicy;
import com.google.cloud.networksecurity.v1beta1.NetworkSecurityClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateClientTlsPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clientTlsPolicyId = "example-client_tls_policy_id";
    updateClientTlsPolicy(projectId, locationId, clientTlsPolicyId);
  }

  public static void updateClientTlsPolicy(
      String projectId, String locationId, String clientTlsPolicyId) throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      ClientTlsPolicy clientTlsPolicy =
          ClientTlsPolicy.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/clientTlsPolicies/%s",
                      projectId, locationId, clientTlsPolicyId))
              .setDescription("Updated client TLS policy description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      ClientTlsPolicy response =
          client.updateClientTlsPolicyAsync(clientTlsPolicy, updateMask).get(5, TimeUnit.MINUTES);
      System.out.println("Updated client TLS policy: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateClientTlsPolicy request failed for client TLS policy "
              + clientTlsPolicyId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: UpdateClientTlsPolicy operation execution failed for client TLS policy "
              + clientTlsPolicyId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: UpdateClientTlsPolicy operation was interrupted for client TLS policy "
              + clientTlsPolicyId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: UpdateClientTlsPolicy operation timed out for client TLS policy "
              + clientTlsPolicyId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networksecurity_v1beta1_networksecurity_clienttlspolicy_update]