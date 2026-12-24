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

// [START networkservices_v1beta1_networkservices_endpointpolicy_update]
import com.google.cloud.networkservices.v1beta1.EndpointMatcher;
import com.google.cloud.networkservices.v1beta1.EndpointPolicy;
import com.google.cloud.networkservices.v1beta1.EndpointPolicyName;
import com.google.cloud.networkservices.v1beta1.NetworkServicesClient;
import com.google.cloud.networkservices.v1beta1.NetworkServicesSettings;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateEndpointPolicy {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String locationId = "global";
    String endpointPolicyId = "example-endpoint-policy-id";
    updateEndpointPolicy(projectId, locationId, endpointPolicyId);
  }

  public static void updateEndpointPolicy(
      String projectId, String locationId, String endpointPolicyId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (NetworkServicesClient client =
        NetworkServicesClient.create(NetworkServicesSettings.newHttpJsonBuilder().build())) {
      EndpointPolicy endpointPolicy =
          EndpointPolicy.newBuilder()
              .setName(EndpointPolicyName.of(projectId, locationId, endpointPolicyId).toString())
              .setType(EndpointPolicy.EndpointPolicyType.SIDECAR_PROXY)
              .setEndpointMatcher(
                  EndpointMatcher.newBuilder()
                      .setMetadataLabelMatcher(
                          EndpointMatcher.MetadataLabelMatcher.newBuilder()
                              .setMetadataLabelMatchCriteria(
                                  EndpointMatcher.MetadataLabelMatcher.MetadataLabelMatchCriteria
                                      .MATCH_ANY)
                              .build())
                      .build())
              .setDescription("Updated description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      EndpointPolicy response =
          client.updateEndpointPolicyAsync(endpointPolicy, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated endpoint policy: " + response.getName());
    }
  }
}
// [END networkservices_v1beta1_networkservices_endpointpolicy_update]