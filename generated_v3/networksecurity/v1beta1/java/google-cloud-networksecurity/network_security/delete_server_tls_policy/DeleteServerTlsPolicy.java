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

// [START networksecurity_v1beta1_networksecurity_servertlspolicy_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networksecurity.v1beta1.NetworkSecurityClient;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteServerTlsPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String serverTlsPolicyId = "example-server_tls_policy_id";
    deleteServerTlsPolicy(projectId, locationId, serverTlsPolicyId);
  }

  public static void deleteServerTlsPolicy(
      String projectId, String locationId, String serverTlsPolicyId) throws Exception {
    try (NetworkSecurityClient client = NetworkSecurityClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/serverTlsPolicies/%s",
              projectId, locationId, serverTlsPolicyId);
      // DeleteServerTlsPolicy is a long-running operation; wait for it to complete.
      client.deleteServerTlsPolicyAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted server TLS policy: " + serverTlsPolicyId);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteServerTlsPolicy request failed for server TLS policy "
              + serverTlsPolicyId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: DeleteServerTlsPolicy request failed for server TLS policy "
                + serverTlsPolicyId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: DeleteServerTlsPolicy request failed for server TLS policy "
                + serverTlsPolicyId
                + " in location "
                + locationId
                + " and project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException | TimeoutException e) {
      System.err.println(
          "Error: DeleteServerTlsPolicy operation interrupted or timed out for server TLS policy "
              + serverTlsPolicyId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    }
  }
}
// [END networksecurity_v1beta1_networksecurity_servertlspolicy_delete]