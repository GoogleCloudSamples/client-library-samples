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

// [START networkservices_v1beta1_networkservices_endpointpolicy_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkservices.v1beta1.EndpointMatcher.MetadataLabelMatcher.MetadataLabelMatchCriteria;
import com.google.cloud.networkservices.v1beta1.EndpointMatcher.MetadataLabelMatcher.MetadataLabels;
import com.google.cloud.networkservices.v1beta1.EndpointPolicy.EndpointPolicyType;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateEndpointPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String endpointPolicyId = "example-endpoint-policy-id";
    // The EndpointPolicy resource requires the 'global' location.
    String locationId = "global";
    createEndpointPolicy(projectId, endpointPolicyId, locationId);
  }

  public static void createEndpointPolicy(
      String projectId, String endpointPolicyId, String locationId) throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      MetadataLabels metadataLabels =
          MetadataLabels.newBuilder()
              .setLabelName("env")
              .setLabelValue("prod")
              .build();

      EndpointMatcher endpointMatcher =
          EndpointMatcher.newBuilder()
              .setMetadataLabelMatcher(
                  EndpointMatcher.MetadataLabelMatcher.newBuilder()
                      .setMetadataLabelMatchCriteria(MetadataLabelMatchCriteria.MATCH_ALL)
                      .addMetadataLabels(metadataLabels)
                      .build())
              .build();

      EndpointPolicy endpointPolicy =
          EndpointPolicy.newBuilder()
              .setType(EndpointPolicyType.SIDECAR_PROXY)
              .setEndpointMatcher(endpointMatcher)
              .build();

      // Initiate the long-running operation and wait for its completion.
      EndpointPolicy response =
          client.createEndpointPolicyAsync(parent, endpointPolicy, endpointPolicyId).get();
      System.out.println("Created EndpointPolicy: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Provide a unique endpoint policy ID or delete the existing resource: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateEndpointPolicy request failed for endpoint policy %s in location %s and project %s: %s",
              endpointPolicyId, locationId, projectId, e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: CreateEndpointPolicy operation was interrupted for endpoint policy %s in location %s and project %s: %s",
              endpointPolicyId, locationId, projectId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: CreateEndpointPolicy operation failed for endpoint policy %s in location %s and project %s: %s",
              endpointPolicyId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create NetworkServicesClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END networkservices_v1beta1_networkservices_endpointpolicy_create]