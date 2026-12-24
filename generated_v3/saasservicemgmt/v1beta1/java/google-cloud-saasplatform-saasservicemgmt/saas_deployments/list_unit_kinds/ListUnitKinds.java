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

// [START saasservicemgmt_v1beta1_saasdeployments_unitkinds_list]
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasDeploymentsClient;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasDeploymentsSettings;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.UnitKind;
import java.io.IOException;

public class ListUnitKinds {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    listUnitKinds(projectId, locationId);
  }

  /**
   * Lists unit kinds in the specified Google Cloud project and location.
   */
  public static void listUnitKinds(String projectId, String locationId) throws IOException {
    String parent = String.format("projects/%s/locations/%s", projectId, locationId);
    SaasDeploymentsSettings settings = SaasDeploymentsSettings.newHttpJsonBuilder().build();

    try (SaasDeploymentsClient client = SaasDeploymentsClient.create(settings)) {
      for (UnitKind unitKind : client.listUnitKinds(parent).iterateAll()) {
        System.out.println("UnitKind Name: " + unitKind.getName());
        System.out.println("  Create Time: " + unitKind.getCreateTime());
        System.out.println("  Saas: " + unitKind.getSaas());
        System.out.println("  UID: " + unitKind.getUid());
      }
    }
  }
}
// [END saasservicemgmt_v1beta1_saasdeployments_unitkinds_list]