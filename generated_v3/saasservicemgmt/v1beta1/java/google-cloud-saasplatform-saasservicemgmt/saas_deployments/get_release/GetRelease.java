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

package com.google.cloud.saasplatform.saasservicemgmt.v1beta1;

// [START saasservicemgmt_v1beta1_saasdeployments_release_get]
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.GetReleaseRequest;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.Release;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasDeploymentsClient;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasDeploymentsSettings;
import java.io.IOException;
import java.time.Instant;

public class GetRelease {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String releaseId = "example-release-id";
    getRelease(projectId, locationId, releaseId);
  }

  /** Retrieves a SaaS deployment release by project, location, and release ID. */
  public static void getRelease(String projectId, String locationId, String releaseId)
      throws IOException {
    SaasDeploymentsSettings settings = SaasDeploymentsSettings.newHttpJsonBuilder().build();
    try (SaasDeploymentsClient client = SaasDeploymentsClient.create(settings)) {
      String name =
          String.format("projects/%s/locations/%s/releases/%s", projectId, locationId, releaseId);
      GetReleaseRequest request = GetReleaseRequest.newBuilder().setName(name).build();

      Release response = client.getRelease(request);
      String createTime =
          response.hasCreateTime()
              ? Instant.ofEpochSecond(
                      response.getCreateTime().getSeconds(), response.getCreateTime().getNanos())
                  .toString()
              : "";
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Creation Date: " + createTime);
      System.out.println("UID: " + response.getUid());
      System.out.println("Unit Kind: " + response.getUnitKind());
    }
  }
}
// [END saasservicemgmt_v1beta1_saasdeployments_release_get]