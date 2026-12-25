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

package com.google.cloud.saasservicemgmt.v1beta1;

// [START saasservicemgmt_v1beta1_saasdeployments_release_update]
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.Release;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasDeploymentsClient;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasDeploymentsSettings;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.UpdateReleaseRequest;
import com.google.protobuf.FieldMask;

public class UpdateRelease {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String releaseId = "example-release-id";
    updateRelease(projectId, locationId, releaseId);
  }

  /** Updates the labels of an existing SaaS release. */
  public static void updateRelease(String projectId, String locationId, String releaseId)
      throws Exception {
    SaasDeploymentsSettings settings = SaasDeploymentsSettings.newHttpJsonBuilder().build();
    try (SaasDeploymentsClient client = SaasDeploymentsClient.create(settings)) {
      Release release =
          Release.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/releases/%s", projectId, locationId, releaseId))
              .putLabels("env", "production")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      UpdateReleaseRequest request =
          UpdateReleaseRequest.newBuilder()
              .setRelease(release)
              .setUpdateMask(updateMask)
              .build();

      // Send the update request and print the updated release details.
      Release response = client.updateRelease(request);
      System.out.println("Updated release: " + response.getName());
      System.out.println("Create time: " + response.getCreateTime());
      System.out.println("Labels: " + response.getLabelsMap());
    }
  }
}
// [END saasservicemgmt_v1beta1_saasdeployments_release_update]