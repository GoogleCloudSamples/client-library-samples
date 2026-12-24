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

// [START saasservicemgmt_v1beta1_saasdeployments_saas_delete]
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasDeploymentsClient;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasDeploymentsSettings;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasName;
import java.io.IOException;

public class DeleteSaas {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String saasId = "example-saas-id";
    deleteSaas(projectId, locationId, saasId);
  }

  /** Deletes a SaaS deployment. */
  public static void deleteSaas(String projectId, String locationId, String saasId)
      throws IOException {
    SaasDeploymentsSettings settings = SaasDeploymentsSettings.newHttpJsonBuilder().build();
    try (SaasDeploymentsClient client = SaasDeploymentsClient.create(settings)) {
      String name = SaasName.of(projectId, locationId, saasId).toString();

      client.deleteSaas(name);
      System.out.printf("Deleted SaaS deployment: %s%n", name);
    }
  }
}
// [END saasservicemgmt_v1beta1_saasdeployments_saas_delete]